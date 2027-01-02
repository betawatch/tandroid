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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class buf implements VoIPService.StateListener, fq7 {
    public static boolean W = false;
    public static buf X;
    public static buf Y;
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
    public final sz9 a;
    public final auf b;
    public WindowManager c;
    public WindowManager.LayoutParams d;
    public boolean e;
    public final int f;
    public final int h;
    public final View n;
    public final fvf r;
    public final fvf s;
    public float w;
    public ValueAnimator x;
    public final w5b y = new w5b(this, 25);
    public final float[] H = new float[2];
    public final yw R = new yw(13);
    public final ytf T = new ytf(this, 0);
    public final ytf U = new ytf(this, 1);
    public final ztf V = new ztf();

    public buf(Context context, int i, int i2, boolean z) {
        this.f = i;
        this.h = i2;
        float f = i2 * 0.4f;
        int i3 = ((int) ((f * 1.05f) - f)) / 2;
        this.J = i3;
        float f2 = i * 0.4f;
        int i4 = ((int) ((1.05f * f2) - f2)) / 2;
        this.I = i4;
        sz9 sz9Var = new sz9(this, context, context.getDrawable(R.drawable.calls_pip_outershadow));
        this.a = sz9Var;
        sz9Var.setWillNotDraw(false);
        sz9Var.setPadding(i4, i3, i4, i3);
        auf aufVar = new auf(this, context);
        this.b = aufVar;
        fvf fvfVar = new fvf(context, false, true);
        this.s = fvfVar;
        fvfVar.e0 = (byte) 3;
        fvf fvfVar2 = new fvf(context, false, true);
        this.r = fvfVar2;
        fvfVar2.d.setMirror(true);
        aufVar.addView(fvfVar);
        aufVar.addView(fvfVar2);
        aufVar.setBackgroundColor(-7829368);
        sz9Var.addView(aufVar);
        sz9Var.setClipChildren(false);
        sz9Var.setClipToPadding(false);
        if (z) {
            View view = new View(context);
            this.n = view;
            view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{im2.p(-16777216, 76), 0}));
            aufVar.addView(view, -1, pm.M(60.0f));
            ImageView imageView = new ImageView(context);
            imageView.setImageResource(R.drawable.pip_close);
            imageView.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
            imageView.setContentDescription(md6.M0(2131751964, null));
            aufVar.addView(imageView, f2i.d(40, 40.0f, 53, 4.0f, 4.0f, 4.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageResource(R.drawable.pip_enlarge);
            imageView2.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
            imageView2.setContentDescription(md6.M0(2131747349, null));
            aufVar.addView(imageView2, f2i.d(40, 40.0f, 51, 4.0f, 4.0f, 4.0f, 0.0f));
            byte b = 18;
            imageView.setOnClickListener(new t20(b));
            imageView2.setOnClickListener(new ppe(this, context, b));
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
        g();
    }

    public static void a(LaunchActivity launchActivity) {
        buf bufVar = X;
        if (bufVar == null || Y != null || W || bufVar.a.getParent() == null || Settings.canDrawOverlays(launchActivity) == bufVar.e) {
            return;
        }
        int i = bufVar.Q;
        int i2 = bufVar.f;
        int i3 = bufVar.h;
        b();
        f(launchActivity, i, i2, i3, 0);
    }

    public static void b() {
        if (W) {
            return;
        }
        buf bufVar = Y;
        if (bufVar != null) {
            bufVar.c();
        }
        buf bufVar2 = X;
        if (bufVar2 != null) {
            bufVar2.c();
        }
        Y = null;
        X = null;
        cuf.c();
    }

    public static buf d() {
        buf bufVar = Y;
        return bufVar != null ? bufVar : X;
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
        buf bufVar = new buf(activity, i2, i3, false);
        X = bufVar;
        bufVar.e = Settings.canDrawOverlays(activity);
        WindowManager windowManager = X.e ? (WindowManager) a.b.getSystemService("window") : (WindowManager) activity.getSystemService("window");
        buf bufVar2 = X;
        bufVar2.Q = i;
        bufVar2.c = windowManager;
        bufVar2.d = layoutParams;
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("voippipconfig", 0);
        float f5 = sharedPreferences.getFloat("relativeX", 1.0f);
        float f6 = sharedPreferences.getFloat("relativeY", 0.0f);
        buf bufVar3 = X;
        bufVar3.getClass();
        Point point = pm.q;
        float f7 = point.x;
        float f8 = point.y;
        float M = pm.M(16.0f);
        float M2 = pm.M(16.0f);
        float M3 = pm.M(60.0f);
        float M4 = pm.M(16.0f);
        float f9 = bufVar3.f * 0.25f;
        float f10 = bufVar3.h * 0.25f;
        auf aufVar = bufVar3.b;
        if (aufVar.getMeasuredWidth() != 0) {
            f9 = aufVar.getMeasuredWidth();
        }
        if (aufVar.getMeasuredWidth() != 0) {
            f10 = aufVar.getMeasuredHeight();
        }
        WindowManager.LayoutParams layoutParams2 = bufVar3.d;
        layoutParams2.x = (int) (((((f7 - M) - M2) - f9) * f5) - (bufVar3.I - M));
        layoutParams2.y = (int) (((((f8 - M3) - M4) - f10) * f6) - (bufVar3.J - M3));
        pm.S3(bufVar3.c, bufVar3.a, layoutParams2);
        jq7.e().a(X, jq7.E2);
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
                buf bufVar4 = X;
                sharedInstance.setSinks(bufVar4.r.d, bufVar4.s.d);
            }
        } else if (i4 == 1) {
            X.a.setAlpha(0.0f);
            if (VoIPService.getSharedInstance() != null) {
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                buf bufVar5 = X;
                sharedInstance2.setBackgroundSinks(bufVar5.r.d, bufVar5.s.d);
            }
        }
        cuf.c();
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
            auf aufVar = this.b;
            float[] fArr = this.H;
            int i = auf.h;
            aufVar.getClass();
            Point point = pm.q;
            float f = point.x;
            float f2 = point.y;
            buf bufVar = aufVar.f;
            int i2 = bufVar.d.x;
            auf aufVar2 = bufVar.b;
            float left = aufVar2.getLeft() + i2;
            float f3 = aufVar.b;
            fArr[0] = (left - f3) / (((f - f3) - aufVar.c) - aufVar2.getMeasuredWidth());
            float top = aufVar2.getTop() + bufVar.d.y;
            float f4 = aufVar.d;
            fArr[1] = (top - f4) / (((f2 - f4) - aufVar.e) - aufVar2.getMeasuredHeight());
            fArr[0] = Math.min(1.0f, Math.max(0.0f, fArr[0]));
            fArr[1] = Math.min(1.0f, Math.max(0.0f, fArr[1]));
            a.b.getSharedPreferences("voippipconfig", 0).edit().putFloat("relativeX", Math.min(1.0f, Math.max(0.0f, this.H[0]))).putFloat("relativeY", Math.min(1.0f, Math.max(0.0f, this.H[1]))).apply();
            try {
                this.c.removeView(this.a);
            } catch (Throwable th) {
                xc4.g(th, true);
            }
        }
        jq7.e().n(this, jq7.E2);
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.E2) {
            b();
        }
    }

    public final void e() {
        VoIPService sharedInstance;
        if (this.e || w6i.a(a.b) || (sharedInstance = VoIPService.getSharedInstance()) == null || !this.K) {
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
            fvf fvfVar = this.r;
            fvfVar.d.setMirror(sharedInstance.isFrontFaceCamera());
            fvfVar.setIsScreencast(sharedInstance.isScreencast());
            fvfVar.d(false, 1.0f);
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
            this.x.setDuration(300L).setInterpolator(q33.f);
            this.x.start();
        }
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onCameraSwitch(boolean z) {
        g();
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onMediaStateUpdated(int i, int i2) {
        cuf.c();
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
        if (i == 11 || i == 17 || i == 4 || i == 10) {
            pm.i3(new hja((byte) 15), 200L);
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
