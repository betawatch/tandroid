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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class grc implements VoIPService.StateListener, zr7 {
    public static boolean T = false;
    public static grc U;
    public static grc V;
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
    public final ew O;
    public AnimatorSet P;
    public final pvb a;
    public final frc b;
    public WindowManager c;
    public WindowManager.LayoutParams d;
    public boolean e;
    public final int f;
    public final int h;
    public final View n;
    public final jsc r;
    public final jsc s;
    public float w;
    public ValueAnimator x;
    public final s2c y;
    public final float[] E = new float[2];
    public final drc Q = new drc(this, 0);
    public final drc R = new drc(this, 1);
    public final erc S = new erc();

    public grc(Context context, int i, int i2, boolean z) {
        byte b = 13;
        this.y = new s2c(this, b);
        this.O = new ew(b);
        this.f = i;
        this.h = i2;
        float f = i2 * 0.4f;
        int i3 = ((int) ((f * 1.05f) - f)) / 2;
        this.G = i3;
        float f2 = i * 0.4f;
        int i4 = ((int) ((1.05f * f2) - f2)) / 2;
        this.F = i4;
        pvb pvbVar = new pvb(this, context, context.getDrawable(R.drawable.calls_pip_outershadow));
        this.a = pvbVar;
        pvbVar.setWillNotDraw(false);
        pvbVar.setPadding(i4, i3, i4, i3);
        frc frcVar = new frc(this, context);
        this.b = frcVar;
        jsc jscVar = new jsc(context, false, true);
        this.s = jscVar;
        jscVar.b0 = (byte) 3;
        jsc jscVar2 = new jsc(context, false, true);
        this.r = jscVar2;
        jscVar2.d.setMirror(true);
        frcVar.addView(jscVar);
        frcVar.addView(jscVar2);
        frcVar.setBackgroundColor(-7829368);
        pvbVar.addView(frcVar);
        pvbVar.setClipChildren(false);
        pvbVar.setClipToPadding(false);
        if (z) {
            View view = new View(context);
            this.n = view;
            view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{lo2.o(-16777216, 76), 0}));
            frcVar.addView(view, -1, ol.M(60.0f));
            ImageView imageView = new ImageView(context);
            imageView.setImageResource(R.drawable.pip_close);
            imageView.setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), ol.M(8.0f));
            imageView.setContentDescription(of6.M0(2131751998, null));
            frcVar.addView(imageView, sye.d(40, 40.0f, 53, 4.0f, 4.0f, 4.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageResource(R.drawable.pip_enlarge);
            imageView2.setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), ol.M(8.0f));
            imageView2.setContentDescription(of6.M0(2131747531, null));
            frcVar.addView(imageView2, sye.d(40, 40.0f, 51, 4.0f, 4.0f, 4.0f, 0.0f));
            byte b2 = 17;
            imageView.setOnClickListener(new v10(b2));
            imageView2.setOnClickListener(new znb(this, context, b2));
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
        g();
    }

    public static void a(LaunchActivity launchActivity) {
        grc grcVar = U;
        if (grcVar == null || V != null || T || grcVar.a.getParent() == null || Settings.canDrawOverlays(launchActivity) == grcVar.e) {
            return;
        }
        int i = grcVar.N;
        int i2 = grcVar.f;
        int i3 = grcVar.h;
        b();
        f(launchActivity, i, i2, i3, 0);
    }

    public static void b() {
        if (T) {
            return;
        }
        grc grcVar = V;
        if (grcVar != null) {
            grcVar.c();
        }
        grc grcVar2 = U;
        if (grcVar2 != null) {
            grcVar2.c();
        }
        V = null;
        U = null;
        hrc.c();
    }

    public static grc d() {
        grc grcVar = V;
        return grcVar != null ? grcVar : U;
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
        grc grcVar = new grc(activity, i2, i3, false);
        U = grcVar;
        grcVar.e = Settings.canDrawOverlays(activity);
        WindowManager windowManager = U.e ? (WindowManager) a.b.getSystemService("window") : (WindowManager) activity.getSystemService("window");
        grc grcVar2 = U;
        grcVar2.N = i;
        grcVar2.c = windowManager;
        grcVar2.d = layoutParams;
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("voippipconfig", 0);
        float f5 = sharedPreferences.getFloat("relativeX", 1.0f);
        float f6 = sharedPreferences.getFloat("relativeY", 0.0f);
        grc grcVar3 = U;
        grcVar3.getClass();
        Point point = ol.q;
        float f7 = point.x;
        float f8 = point.y;
        float M = ol.M(16.0f);
        float M2 = ol.M(16.0f);
        float M3 = ol.M(60.0f);
        float M4 = ol.M(16.0f);
        float f9 = grcVar3.f * 0.25f;
        float f10 = grcVar3.h * 0.25f;
        frc frcVar = grcVar3.b;
        if (frcVar.getMeasuredWidth() != 0) {
            f9 = frcVar.getMeasuredWidth();
        }
        if (frcVar.getMeasuredWidth() != 0) {
            f10 = frcVar.getMeasuredHeight();
        }
        WindowManager.LayoutParams layoutParams2 = grcVar3.d;
        layoutParams2.x = (int) (((((f7 - M) - M2) - f9) * f5) - (grcVar3.F - M));
        layoutParams2.y = (int) (((((f8 - M3) - M4) - f10) * f6) - (grcVar3.G - M3));
        ol.O3(grcVar3.c, grcVar3.a, layoutParams2);
        ds7.e().a(U, ds7.C2);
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
                grc grcVar4 = U;
                sharedInstance.setSinks(grcVar4.r.d, grcVar4.s.d);
            }
        } else if (i4 == 1) {
            U.a.setAlpha(0.0f);
            if (VoIPService.getSharedInstance() != null) {
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                grc grcVar5 = U;
                sharedInstance2.setBackgroundSinks(grcVar5.r.d, grcVar5.s.d);
            }
        }
        hrc.c();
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
            frc frcVar = this.b;
            float[] fArr = this.E;
            int i = frc.h;
            frcVar.getClass();
            Point point = ol.q;
            float f = point.x;
            float f2 = point.y;
            grc grcVar = frcVar.f;
            int i2 = grcVar.d.x;
            frc frcVar2 = grcVar.b;
            float left = frcVar2.getLeft() + i2;
            float f3 = frcVar.b;
            fArr[0] = (left - f3) / (((f - f3) - frcVar.c) - frcVar2.getMeasuredWidth());
            float top = frcVar2.getTop() + grcVar.d.y;
            float f4 = frcVar.d;
            fArr[1] = (top - f4) / (((f2 - f4) - frcVar.e) - frcVar2.getMeasuredHeight());
            fArr[0] = Math.min(1.0f, Math.max(0.0f, fArr[0]));
            fArr[1] = Math.min(1.0f, Math.max(0.0f, fArr[1]));
            a.b.getSharedPreferences("voippipconfig", 0).edit().putFloat("relativeX", Math.min(1.0f, Math.max(0.0f, this.E[0]))).putFloat("relativeY", Math.min(1.0f, Math.max(0.0f, this.E[1]))).apply();
            try {
                this.c.removeView(this.a);
            } catch (Throwable th) {
                ue4.g(th, true);
            }
        }
        ds7.e().n(this, ds7.C2);
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.C2) {
            b();
        }
    }

    public final void e() {
        VoIPService sharedInstance;
        if (this.e || m2f.a(a.b) || (sharedInstance = VoIPService.getSharedInstance()) == null || !this.H) {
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
            jsc jscVar = this.r;
            jscVar.d.setMirror(sharedInstance.isFrontFaceCamera());
            jscVar.setIsScreencast(sharedInstance.isScreencast());
            jscVar.d(false, 1.0f);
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
            this.x.setDuration(300L).setInterpolator(j63.f);
            this.x.start();
        }
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onCameraSwitch(boolean z) {
        g();
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onMediaStateUpdated(int i, int i2) {
        hrc.c();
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
            ol.e3(new gya(b), 200L);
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
