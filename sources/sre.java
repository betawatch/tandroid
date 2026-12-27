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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class sre implements VoIPService.StateListener, a38 {
    public static boolean W = false;
    public static sre X;
    public static sre Y;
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
    public final mtd a;
    public final rre b;
    public WindowManager c;
    public WindowManager.LayoutParams d;
    public boolean e;
    public final int f;
    public final int h;
    public final View n;
    public final xse r;
    public final xse s;
    public float w;
    public ValueAnimator x;
    public final yrb y = new yrb(this, 25);
    public final float[] H = new float[2];
    public final px R = new px(13);
    public final pre T = new pre(this, 0);
    public final pre U = new pre(this, 1);
    public final qre V = new qre();

    public sre(Context context, int i, int i2, boolean z) {
        this.f = i;
        this.h = i2;
        float f = i2 * 0.4f;
        int i3 = ((int) ((f * 1.05f) - f)) / 2;
        this.J = i3;
        float f2 = i * 0.4f;
        int i4 = ((int) ((1.05f * f2) - f2)) / 2;
        this.I = i4;
        mtd mtdVar = new mtd(this, context, context.getDrawable(R.drawable.calls_pip_outershadow));
        this.a = mtdVar;
        mtdVar.setWillNotDraw(false);
        mtdVar.setPadding(i4, i3, i4, i3);
        rre rreVar = new rre(this, context);
        this.b = rreVar;
        xse xseVar = new xse(context, false, true);
        this.s = xseVar;
        xseVar.e0 = (byte) 3;
        xse xseVar2 = new xse(context, false, true);
        this.r = xseVar2;
        xseVar2.d.setMirror(true);
        rreVar.addView(xseVar);
        rreVar.addView(xseVar2);
        rreVar.setBackgroundColor(-7829368);
        mtdVar.addView(rreVar);
        mtdVar.setClipChildren(false);
        mtdVar.setClipToPadding(false);
        if (z) {
            View view = new View(context);
            this.n = view;
            view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{gr2.p(-16777216, 76), 0}));
            rreVar.addView(view, -1, an.M(60.0f));
            ImageView imageView = new ImageView(context);
            imageView.setImageResource(R.drawable.pip_close);
            imageView.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
            imageView.setContentDescription(qo6.M0(2131751964, null));
            rreVar.addView(imageView, tzg.d(40, 40.0f, 53, 4.0f, 4.0f, 4.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageResource(R.drawable.pip_enlarge);
            imageView2.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
            imageView2.setContentDescription(qo6.M0(2131747382, null));
            rreVar.addView(imageView2, tzg.d(40, 40.0f, 51, 4.0f, 4.0f, 4.0f, 0.0f));
            byte b = 18;
            imageView.setOnClickListener(new o30(b));
            imageView2.setOnClickListener(new tld(this, context, b));
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
        g();
    }

    public static void a(LaunchActivity launchActivity) {
        sre sreVar = X;
        if (sreVar == null || Y != null || W || sreVar.a.getParent() == null || Settings.canDrawOverlays(launchActivity) == sreVar.e) {
            return;
        }
        int i = sreVar.Q;
        int i2 = sreVar.f;
        int i3 = sreVar.h;
        b();
        f(launchActivity, i, i2, i3, 0);
    }

    public static void b() {
        if (W) {
            return;
        }
        sre sreVar = Y;
        if (sreVar != null) {
            sreVar.c();
        }
        sre sreVar2 = X;
        if (sreVar2 != null) {
            sreVar2.c();
        }
        Y = null;
        X = null;
        tre.d();
    }

    public static sre d() {
        sre sreVar = Y;
        return sreVar != null ? sreVar : X;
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
        sre sreVar = new sre(activity, i2, i3, false);
        X = sreVar;
        sreVar.e = Settings.canDrawOverlays(activity);
        WindowManager windowManager = X.e ? (WindowManager) a.b.getSystemService("window") : (WindowManager) activity.getSystemService("window");
        sre sreVar2 = X;
        sreVar2.Q = i;
        sreVar2.c = windowManager;
        sreVar2.d = layoutParams;
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("voippipconfig", 0);
        float f5 = sharedPreferences.getFloat("relativeX", 1.0f);
        float f6 = sharedPreferences.getFloat("relativeY", 0.0f);
        sre sreVar3 = X;
        sreVar3.getClass();
        Point point = an.q;
        float f7 = point.x;
        float f8 = point.y;
        float M = an.M(16.0f);
        float M2 = an.M(16.0f);
        float M3 = an.M(60.0f);
        float M4 = an.M(16.0f);
        float f9 = sreVar3.f * 0.25f;
        float f10 = sreVar3.h * 0.25f;
        rre rreVar = sreVar3.b;
        if (rreVar.getMeasuredWidth() != 0) {
            f9 = rreVar.getMeasuredWidth();
        }
        if (rreVar.getMeasuredWidth() != 0) {
            f10 = rreVar.getMeasuredHeight();
        }
        WindowManager.LayoutParams layoutParams2 = sreVar3.d;
        layoutParams2.x = (int) (((((f7 - M) - M2) - f9) * f5) - (sreVar3.I - M));
        layoutParams2.y = (int) (((((f8 - M3) - M4) - f10) * f6) - (sreVar3.J - M3));
        an.S3(sreVar3.c, sreVar3.a, layoutParams2);
        e38.e().a(X, e38.E2);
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
                sre sreVar4 = X;
                sharedInstance.setSinks(sreVar4.r.d, sreVar4.s.d);
            }
        } else if (i4 == 1) {
            X.a.setAlpha(0.0f);
            if (VoIPService.getSharedInstance() != null) {
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                sre sreVar5 = X;
                sharedInstance2.setBackgroundSinks(sreVar5.r.d, sreVar5.s.d);
            }
        }
        tre.d();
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
            rre rreVar = this.b;
            float[] fArr = this.H;
            int i = rre.h;
            rreVar.getClass();
            Point point = an.q;
            float f = point.x;
            float f2 = point.y;
            sre sreVar = rreVar.f;
            int i2 = sreVar.d.x;
            rre rreVar2 = sreVar.b;
            float left = rreVar2.getLeft() + i2;
            float f3 = rreVar.b;
            fArr[0] = (left - f3) / (((f - f3) - rreVar.c) - rreVar2.getMeasuredWidth());
            float top = rreVar2.getTop() + sreVar.d.y;
            float f4 = rreVar.d;
            fArr[1] = (top - f4) / (((f2 - f4) - rreVar.e) - rreVar2.getMeasuredHeight());
            fArr[0] = Math.min(1.0f, Math.max(0.0f, fArr[0]));
            fArr[1] = Math.min(1.0f, Math.max(0.0f, fArr[1]));
            a.b.getSharedPreferences("voippipconfig", 0).edit().putFloat("relativeX", Math.min(1.0f, Math.max(0.0f, this.H[0]))).putFloat("relativeY", Math.min(1.0f, Math.max(0.0f, this.H[1]))).apply();
            try {
                this.c.removeView(this.a);
            } catch (Throwable th) {
                mk4.g(th, true);
            }
        }
        e38.e().n(this, e38.E2);
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.E2) {
            b();
        }
    }

    public final void e() {
        VoIPService sharedInstance;
        if (this.e || b4h.a(a.b) || (sharedInstance = VoIPService.getSharedInstance()) == null || !this.K) {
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
            xse xseVar = this.r;
            xseVar.d.setMirror(sharedInstance.isFrontFaceCamera());
            xseVar.setIsScreencast(sharedInstance.isScreencast());
            xseVar.d(false, 1.0f);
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
            this.x.setDuration(300L).setInterpolator(d93.f);
            this.x.start();
        }
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onCameraSwitch(boolean z) {
        g();
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onMediaStateUpdated(int i, int i2) {
        tre.d();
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
            an.i3(new wbb(b), 200L);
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
