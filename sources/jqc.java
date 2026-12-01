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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class jqc implements VoIPService.StateListener, jr7 {
    public static boolean T = false;
    public static jqc U;
    public static jqc V;
    public static int W;
    public final int F;
    public final int G;
    public boolean H;
    public boolean I;
    public float J;
    public float K;
    public boolean L;
    public long M;
    public int N;
    public final rv O;
    public AnimatorSet P;
    public final vub a;
    public final iqc b;
    public WindowManager c;
    public WindowManager.LayoutParams d;
    public boolean e;
    public final int f;
    public final int h;
    public final View n;
    public final nrc r;
    public final nrc s;
    public float w;
    public ValueAnimator x;
    public final y1c y;
    public final float[] E = new float[2];
    public final gqc Q = new gqc(this, 0);
    public final gqc R = new gqc(this, 1);
    public final hqc S = new hqc();

    public jqc(Context context, int i, int i2, boolean z) {
        byte b = 13;
        this.y = new y1c(this, b);
        this.O = new rv(b);
        this.f = i;
        this.h = i2;
        float f = i2 * 0.4f;
        int i3 = ((int) ((f * 1.05f) - f)) / 2;
        this.G = i3;
        float f2 = i * 0.4f;
        int i4 = ((int) ((1.05f * f2) - f2)) / 2;
        this.F = i4;
        vub vubVar = new vub(this, context, context.getDrawable(R.drawable.calls_pip_outershadow));
        this.a = vubVar;
        vubVar.setWillNotDraw(false);
        vubVar.setPadding(i4, i3, i4, i3);
        iqc iqcVar = new iqc(this, context);
        this.b = iqcVar;
        nrc nrcVar = new nrc(context, false, true);
        this.s = nrcVar;
        nrcVar.b0 = (byte) 3;
        nrc nrcVar2 = new nrc(context, false, true);
        this.r = nrcVar2;
        nrcVar2.d.setMirror(true);
        iqcVar.addView(nrcVar);
        iqcVar.addView(nrcVar2);
        iqcVar.setBackgroundColor(-7829368);
        vubVar.addView(iqcVar);
        vubVar.setClipChildren(false);
        vubVar.setClipToPadding(false);
        if (z) {
            View view = new View(context);
            this.n = view;
            view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{yn2.o(-16777216, 76), 0}));
            iqcVar.addView(view, -1, gl.M(60.0f));
            ImageView imageView = new ImageView(context);
            imageView.setImageResource(R.drawable.pip_close);
            imageView.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
            imageView.setContentDescription(ve6.M0(2131751998, null));
            iqcVar.addView(imageView, uxe.d(40, 40.0f, 53, 4.0f, 4.0f, 4.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageResource(R.drawable.pip_enlarge);
            imageView2.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
            imageView2.setContentDescription(ve6.M0(2131747536, null));
            iqcVar.addView(imageView2, uxe.d(40, 40.0f, 51, 4.0f, 4.0f, 4.0f, 0.0f));
            byte b2 = 17;
            imageView.setOnClickListener(new i10(b2));
            imageView2.setOnClickListener(new gnb(this, context, b2));
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
        g();
    }

    public static void a(LaunchActivity launchActivity) {
        jqc jqcVar = U;
        if (jqcVar == null || V != null || T || jqcVar.a.getParent() == null || Settings.canDrawOverlays(launchActivity) == jqcVar.e) {
            return;
        }
        int i = jqcVar.N;
        int i2 = jqcVar.f;
        int i3 = jqcVar.h;
        b();
        f(launchActivity, i, i2, i3, 0);
    }

    public static void b() {
        if (T) {
            return;
        }
        jqc jqcVar = V;
        if (jqcVar != null) {
            jqcVar.c();
        }
        jqc jqcVar2 = U;
        if (jqcVar2 != null) {
            jqcVar2.c();
        }
        V = null;
        U = null;
        kqc.c();
    }

    public static jqc d() {
        jqc jqcVar = V;
        return jqcVar != null ? jqcVar : U;
    }

    public static void f(Activity activity, int i, int i2, int i3, int i4) {
        if (U != null || VideoCapturerDevice.eglBase == null) {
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
        jqc jqcVar = new jqc(activity, i2, i3, false);
        U = jqcVar;
        jqcVar.e = Settings.canDrawOverlays(activity);
        WindowManager windowManager = U.e ? (WindowManager) a.b.getSystemService("window") : (WindowManager) activity.getSystemService("window");
        jqc jqcVar2 = U;
        jqcVar2.N = i;
        jqcVar2.c = windowManager;
        jqcVar2.d = layoutParams;
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("voippipconfig", 0);
        float f5 = sharedPreferences.getFloat("relativeX", 1.0f);
        float f6 = sharedPreferences.getFloat("relativeY", 0.0f);
        jqc jqcVar3 = U;
        jqcVar3.getClass();
        Point point = gl.q;
        float f7 = point.x;
        float f8 = point.y;
        float M = gl.M(16.0f);
        float M2 = gl.M(16.0f);
        float M3 = gl.M(60.0f);
        float M4 = gl.M(16.0f);
        float f9 = jqcVar3.f * 0.25f;
        float f10 = jqcVar3.h * 0.25f;
        iqc iqcVar = jqcVar3.b;
        if (iqcVar.getMeasuredWidth() != 0) {
            f9 = iqcVar.getMeasuredWidth();
        }
        if (iqcVar.getMeasuredWidth() != 0) {
            f10 = iqcVar.getMeasuredHeight();
        }
        WindowManager.LayoutParams layoutParams2 = jqcVar3.d;
        layoutParams2.x = (int) (((((f7 - M) - M2) - f9) * f5) - (jqcVar3.F - M));
        layoutParams2.y = (int) (((((f8 - M3) - M4) - f10) * f6) - (jqcVar3.G - M3));
        gl.O3(jqcVar3.c, jqcVar3.a, layoutParams2);
        nr7.e().a(U, nr7.C2);
        windowManager.addView(U.a, layoutParams);
        U.r.d.b(VideoCapturerDevice.eglBase.getEglBaseContext(), null);
        U.s.d.b(VideoCapturerDevice.eglBase.getEglBaseContext(), U.S);
        if (i4 == 0) {
            U.a.setScaleX(0.5f);
            U.a.setScaleY(0.5f);
            U.a.setAlpha(0.0f);
            U.a.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).start();
            if (VoIPService.getSharedInstance() != null) {
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                jqc jqcVar4 = U;
                sharedInstance.setSinks(jqcVar4.r.d, jqcVar4.s.d);
            }
        } else if (i4 == 1) {
            U.a.setAlpha(0.0f);
            if (VoIPService.getSharedInstance() != null) {
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                jqc jqcVar5 = U;
                sharedInstance2.setBackgroundSinks(jqcVar5.r.d, jqcVar5.s.d);
            }
        }
        kqc.c();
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
            iqc iqcVar = this.b;
            float[] fArr = this.E;
            int i = iqc.h;
            iqcVar.getClass();
            Point point = gl.q;
            float f = point.x;
            float f2 = point.y;
            jqc jqcVar = iqcVar.f;
            int i2 = jqcVar.d.x;
            iqc iqcVar2 = jqcVar.b;
            float left = iqcVar2.getLeft() + i2;
            float f3 = iqcVar.b;
            fArr[0] = (left - f3) / (((f - f3) - iqcVar.c) - iqcVar2.getMeasuredWidth());
            float top = iqcVar2.getTop() + jqcVar.d.y;
            float f4 = iqcVar.d;
            fArr[1] = (top - f4) / (((f2 - f4) - iqcVar.e) - iqcVar2.getMeasuredHeight());
            fArr[0] = Math.min(1.0f, Math.max(0.0f, fArr[0]));
            fArr[1] = Math.min(1.0f, Math.max(0.0f, fArr[1]));
            a.b.getSharedPreferences("voippipconfig", 0).edit().putFloat("relativeX", Math.min(1.0f, Math.max(0.0f, this.E[0]))).putFloat("relativeY", Math.min(1.0f, Math.max(0.0f, this.E[1]))).apply();
            try {
                this.c.removeView(this.a);
            } catch (Throwable th) {
                ae4.g(th, true);
            }
        }
        nr7.e().n(this, nr7.C2);
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.C2) {
            b();
        }
    }

    public final void e() {
        VoIPService sharedInstance;
        if (this.e || o1f.a(a.b) || (sharedInstance = VoIPService.getSharedInstance()) == null || !this.H) {
            return;
        }
        sharedInstance.setVideoState(false, 1);
    }

    public final void g() {
        boolean z = this.b.getMeasuredWidth() != 0;
        boolean z2 = this.I;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            this.I = sharedInstance.getRemoteVideoState() == 2;
            this.H = sharedInstance.getVideoState(false) == 2 || sharedInstance.getVideoState(false) == 1;
            nrc nrcVar = this.r;
            nrcVar.d.setMirror(sharedInstance.isFrontFaceCamera());
            nrcVar.setIsScreencast(sharedInstance.isScreencast());
            nrcVar.d(false, 1.0f);
        }
        boolean z3 = this.I;
        if (!z) {
            this.w = z3 ? 1.0f : 0.0f;
            return;
        }
        if (z2 != z3) {
            ValueAnimator valueAnimator = this.x;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.w, this.I ? 1.0f : 0.0f);
            this.x = ofFloat;
            ofFloat.addUpdateListener(this.y);
            this.x.setDuration(300L).setInterpolator(q53.f);
            this.x.start();
        }
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onCameraSwitch(boolean z) {
        g();
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onMediaStateUpdated(int i, int i2) {
        kqc.c();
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
            } else if (this.H) {
                sharedInstance.setVideoState(false, 1);
            }
        }
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onStateChanged(int i) {
        byte b = 11;
        if (i == 11 || i == 17 || i == 4 || i == 10) {
            gl.e3(new nxa(b), 200L);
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
