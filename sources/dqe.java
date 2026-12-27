// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.provider.Settings;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dqe implements VoIPService.StateListener, m28 {
    public static boolean W = false;
    public static dqe X;
    public static dqe Y;
    public static int Z;
    public final int I;
    public final int J;
    public boolean K;
    public boolean L;
    public float M;
    public float N;
    public boolean O;
    public long P;
    public int Q;
    public AnimatorSet S;
    public final dsd a;
    public final cqe b;
    public WindowManager c;
    public WindowManager.LayoutParams d;
    public boolean e;
    public final int f;
    public final int h;
    public final View n;
    public final ire r;
    public final ire s;
    public float w;
    public ValueAnimator x;
    public final zqb y = new zqb(this, 25);
    public final float[] H = new float[2];
    public final px R = new px(13);
    public final aqe T = new aqe(this, 0);
    public final aqe U = new aqe(this, 1);
    public final bqe V = new bqe();

    public dqe(Context context, int i, int i2, boolean z) {
        this.f = i;
        this.h = i2;
        float f = i2 * 0.4f;
        int i3 = ((int) ((f * 1.05f) - f)) / 2;
        this.J = i3;
        float f2 = i * 0.4f;
        int i4 = ((int) ((1.05f * f2) - f2)) / 2;
        this.I = i4;
        dsd dsdVar = new dsd(this, context, context.getDrawable(R.drawable.calls_pip_outershadow));
        this.a = dsdVar;
        dsdVar.setWillNotDraw(false);
        dsdVar.setPadding(i4, i3, i4, i3);
        cqe cqeVar = new cqe(this, context);
        this.b = cqeVar;
        ire ireVar = new ire(context, false, true);
        this.s = ireVar;
        ireVar.e0 = (byte) 3;
        ire ireVar2 = new ire(context, false, true);
        this.r = ireVar2;
        ireVar2.d.setMirror(true);
        cqeVar.addView(ireVar);
        cqeVar.addView(ireVar2);
        cqeVar.setBackgroundColor(-7829368);
        dsdVar.addView(cqeVar);
        dsdVar.setClipChildren(false);
        dsdVar.setClipToPadding(false);
        if (z) {
            View view = new View(context);
            this.n = view;
            view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{fr2.p(-16777216, 76), 0}));
            cqeVar.addView(view, -1, an.M(60.0f));
            ImageView imageView = new ImageView(context);
            imageView.setImageResource(R.drawable.pip_close);
            imageView.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
            imageView.setContentDescription(oo6.M0(2131751964, null));
            cqeVar.addView(imageView, hyg.d(40, 40.0f, 53, 4.0f, 4.0f, 4.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageResource(R.drawable.pip_enlarge);
            imageView2.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
            imageView2.setContentDescription(oo6.M0(2131747382, null));
            cqeVar.addView(imageView2, hyg.d(40, 40.0f, 51, 4.0f, 4.0f, 4.0f, 0.0f));
            imageView.setOnClickListener(new o30((byte) 17));
            imageView2.setOnClickListener(new kkd(this, context, (byte) 18));
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
        g();
    }

    public static void a(LaunchActivity launchActivity) {
        dqe dqeVar = X;
        if (dqeVar == null || Y != null || W || dqeVar.a.getParent() == null || Settings.canDrawOverlays(launchActivity) == dqeVar.e) {
            return;
        }
        int i = dqeVar.Q;
        int i2 = dqeVar.f;
        int i3 = dqeVar.h;
        b();
        f(launchActivity, i, i2, i3, 0);
    }

    public static void b() {
        if (W) {
            return;
        }
        dqe dqeVar = Y;
        if (dqeVar != null) {
            dqeVar.c();
        }
        dqe dqeVar2 = X;
        if (dqeVar2 != null) {
            dqeVar2.c();
        }
        Y = null;
        X = null;
        eqe.d();
    }

    public static dqe d() {
        dqe dqeVar = Y;
        return dqeVar != null ? dqeVar : X;
    }

    public static void f(Activity activity, int i, int i2, int i3, int i4) {
        if (X != null || VideoCapturerDevice.eglBase == null) {
            return;
        }
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        float f = i3;
        float f2 = f * 0.4f;
        float f3 = i2;
        float f4 = 0.4f * f3;
        layoutParams.height = (int) ((f * 0.25f) + ((((int) ((f2 * 1.05f) - f2)) / 2) << 1));
        layoutParams.width = (int) ((f3 * 0.25f) + ((((int) ((1.05f * f4) - f4)) / 2) << 1));
        layoutParams.gravity = 51;
        layoutParams.format = -3;
        if (!Settings.canDrawOverlays(activity)) {
            layoutParams.type = 2;
        } else if (Build.VERSION.SDK_INT >= 26) {
            layoutParams.type = 2038;
        } else {
            layoutParams.type = 2003;
        }
        layoutParams.flags = 16778120;
        dqe dqeVar = new dqe(activity, i2, i3, false);
        X = dqeVar;
        dqeVar.e = Settings.canDrawOverlays(activity);
        WindowManager windowManager = X.e ? (WindowManager) a.b.getSystemService("window") : (WindowManager) activity.getSystemService("window");
        dqe dqeVar2 = X;
        dqeVar2.Q = i;
        dqeVar2.c = windowManager;
        dqeVar2.d = layoutParams;
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("voippipconfig", 0);
        float f5 = sharedPreferences.getFloat("relativeX", 1.0f);
        float f6 = sharedPreferences.getFloat("relativeY", 0.0f);
        dqe dqeVar3 = X;
        dqeVar3.getClass();
        Point point = an.q;
        float f7 = point.x;
        float f8 = point.y;
        float M = an.M(16.0f);
        float M2 = an.M(16.0f);
        float M3 = an.M(60.0f);
        float M4 = an.M(16.0f);
        float f9 = dqeVar3.f * 0.25f;
        float f10 = dqeVar3.h * 0.25f;
        cqe cqeVar = dqeVar3.b;
        if (cqeVar.getMeasuredWidth() != 0) {
            f9 = cqeVar.getMeasuredWidth();
        }
        if (cqeVar.getMeasuredWidth() != 0) {
            f10 = cqeVar.getMeasuredHeight();
        }
        WindowManager.LayoutParams layoutParams2 = dqeVar3.d;
        layoutParams2.x = (int) (((((f7 - M) - M2) - f9) * f5) - (dqeVar3.I - M));
        layoutParams2.y = (int) (((((f8 - M3) - M4) - f10) * f6) - (dqeVar3.J - M3));
        an.S3(dqeVar3.c, dqeVar3.a, layoutParams2);
        q28.e().a(X, q28.E2);
        windowManager.addView(X.a, layoutParams);
        X.r.d.b(VideoCapturerDevice.eglBase.getEglBaseContext(), null);
        X.s.d.b(VideoCapturerDevice.eglBase.getEglBaseContext(), X.V);
        if (i4 == 0) {
            X.a.setScaleX(0.5f);
            X.a.setScaleY(0.5f);
            X.a.setAlpha(0.0f);
            X.a.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).start();
            if (VoIPService.getSharedInstance() != null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                dqe dqeVar4 = X;
                sharedInstance.setSinks(dqeVar4.r.d, dqeVar4.s.d);
            }
        } else if (i4 == 1) {
            X.a.setAlpha(0.0f);
            if (VoIPService.getSharedInstance() != null) {
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                dqe dqeVar5 = X;
                sharedInstance2.setBackgroundSinks(dqeVar5.r.d, dqeVar5.s.d);
            }
        }
        eqe.d();
    }

    public final void c() {
        this.r.d.e();
        this.s.d.e();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.unregisterStateListener(this);
        }
        this.a.setVisibility(8);
        if (this.a.getParent() != null) {
            cqe cqeVar = this.b;
            float[] fArr = this.H;
            int i = cqe.h;
            cqeVar.getClass();
            Point point = an.q;
            float f = point.x;
            float f2 = point.y;
            dqe dqeVar = cqeVar.f;
            int i2 = dqeVar.d.x;
            cqe cqeVar2 = dqeVar.b;
            float left = cqeVar2.getLeft() + i2;
            float f3 = cqeVar.b;
            fArr[0] = (left - f3) / (((f - f3) - cqeVar.c) - cqeVar2.getMeasuredWidth());
            float top = cqeVar2.getTop() + dqeVar.d.y;
            float f4 = cqeVar.d;
            fArr[1] = (top - f4) / (((f2 - f4) - cqeVar.e) - cqeVar2.getMeasuredHeight());
            fArr[0] = Math.min(1.0f, Math.max(0.0f, fArr[0]));
            fArr[1] = Math.min(1.0f, Math.max(0.0f, fArr[1]));
            a.b.getSharedPreferences("voippipconfig", 0).edit().putFloat("relativeX", Math.min(1.0f, Math.max(0.0f, this.H[0]))).putFloat("relativeY", Math.min(1.0f, Math.max(0.0f, this.H[1]))).apply();
            try {
                this.c.removeView(this.a);
            } catch (Throwable th) {
                lk4.g(th, true);
            }
        }
        q28.e().n(this, q28.E2);
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.E2) {
            b();
        }
    }

    public final void e() {
        VoIPService sharedInstance;
        if (this.e || n2h.a(a.b) || (sharedInstance = VoIPService.getSharedInstance()) == null || !this.K) {
            return;
        }
        sharedInstance.setVideoState(false, 1);
    }

    public final void g() {
        boolean z = this.b.getMeasuredWidth() != 0;
        boolean z2 = this.L;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            this.L = sharedInstance.getRemoteVideoState() == 2;
            this.K = sharedInstance.getVideoState(false) == 2 || sharedInstance.getVideoState(false) == 1;
            ire ireVar = this.r;
            ireVar.d.setMirror(sharedInstance.isFrontFaceCamera());
            ireVar.setIsScreencast(sharedInstance.isScreencast());
            ireVar.d(false, 1.0f);
        }
        boolean z3 = this.L;
        if (!z) {
            this.w = z3 ? 1.0f : 0.0f;
            return;
        }
        if (z2 != z3) {
            ValueAnimator valueAnimator = this.x;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.w, this.L ? 1.0f : 0.0f);
            this.x = ofFloat;
            ofFloat.addUpdateListener(this.y);
            this.x.setDuration(300L).setInterpolator(c93.f);
            this.x.start();
        }
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onCameraSwitch(boolean z) {
        g();
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onMediaStateUpdated(int i, int i2) {
        eqe.d();
        g();
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onScreenOnChange(boolean z) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (z) {
                if (sharedInstance.getVideoState(false) == 1) {
                    sharedInstance.setVideoState(false, 2);
                }
            } else if (this.K) {
                sharedInstance.setVideoState(false, 1);
            }
        }
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onStateChanged(int i) {
        byte b = 11;
        if (i == 11 || i == 17 || i == 4 || i == 10) {
            an.i3(new xab(b), 200L);
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null) {
            b();
        } else if (i != 3 || sharedInstance.isVideoAvailable()) {
            g();
        } else {
            b();
        }
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onAudioSettingsChanged() {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onCameraFirstFrameAvailable() {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onSignalBarsCountChanged(int i) {
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onVideoAvailableChange(boolean z) {
    }
}
