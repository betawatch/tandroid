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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class hoc implements VoIPService.StateListener, kp7 {
    public static boolean T = false;
    public static hoc U;
    public static hoc V;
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
    public AnimatorSet P;
    public final vsb a;
    public final goc b;
    public WindowManager c;
    public WindowManager.LayoutParams d;
    public boolean e;
    public final int f;
    public final int h;
    public final View n;
    public final kpc r;
    public final kpc s;
    public float w;
    public ValueAnimator x;
    public final w1c y = new w1c(this, 11);
    public final float[] E = new float[2];
    public final sw O = new sw(13);
    public final eoc Q = new eoc(this, 0);
    public final eoc R = new eoc(this, 1);
    public final foc S = new foc();

    public hoc(Context context, int i, int i2, boolean z) {
        this.f = i;
        this.h = i2;
        float f = i2 * 0.4f;
        int i3 = ((int) ((f * 1.05f) - f)) / 2;
        this.G = i3;
        float f2 = i * 0.4f;
        int i4 = ((int) ((1.05f * f2) - f2)) / 2;
        this.F = i4;
        vsb vsbVar = new vsb(this, context, context.getDrawable(R.drawable.calls_pip_outershadow));
        this.a = vsbVar;
        vsbVar.setWillNotDraw(false);
        vsbVar.setPadding(i4, i3, i4, i3);
        goc gocVar = new goc(this, context);
        this.b = gocVar;
        kpc kpcVar = new kpc(context, false, true);
        this.s = kpcVar;
        kpcVar.b0 = (byte) 3;
        kpc kpcVar2 = new kpc(context, false, true);
        this.r = kpcVar2;
        kpcVar2.d.setMirror(true);
        gocVar.addView(kpcVar);
        gocVar.addView(kpcVar2);
        gocVar.setBackgroundColor(-7829368);
        vsbVar.addView(gocVar);
        vsbVar.setClipChildren(false);
        vsbVar.setClipToPadding(false);
        if (z) {
            View view = new View(context);
            this.n = view;
            view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{co2.p(-16777216, 76), 0}));
            gocVar.addView(view, -1, hm.L(60.0f));
            ImageView imageView = new ImageView(context);
            imageView.setImageResource(R.drawable.pip_close);
            imageView.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), hm.L(8.0f));
            imageView.setContentDescription(nd6.M0(2131751974, null));
            gocVar.addView(imageView, dve.d(40, 40.0f, 53, 4.0f, 4.0f, 4.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageResource(R.drawable.pip_enlarge);
            imageView2.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), hm.L(8.0f));
            imageView2.setContentDescription(nd6.M0(2131747512, null));
            gocVar.addView(imageView2, dve.d(40, 40.0f, 51, 4.0f, 4.0f, 4.0f, 0.0f));
            imageView.setOnClickListener(new x10((byte) 17));
            imageView2.setOnClickListener(new jmb((Object) this, (Object) context, (byte) 15));
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
        g();
    }

    public static void a(LaunchActivity launchActivity) {
        hoc hocVar = U;
        if (hocVar == null || V != null || T || hocVar.a.getParent() == null || Settings.canDrawOverlays(launchActivity) == hocVar.e) {
            return;
        }
        int i = hocVar.N;
        int i2 = hocVar.f;
        int i3 = hocVar.h;
        b();
        f(launchActivity, i, i2, i3, 0);
    }

    public static void b() {
        if (T) {
            return;
        }
        hoc hocVar = V;
        if (hocVar != null) {
            hocVar.c();
        }
        hoc hocVar2 = U;
        if (hocVar2 != null) {
            hocVar2.c();
        }
        V = null;
        U = null;
        ioc.c();
    }

    public static hoc d() {
        hoc hocVar = V;
        return hocVar != null ? hocVar : U;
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
        hoc hocVar = new hoc(activity, i2, i3, false);
        U = hocVar;
        hocVar.e = Settings.canDrawOverlays(activity);
        WindowManager windowManager = U.e ? (WindowManager) a.b.getSystemService("window") : (WindowManager) activity.getSystemService("window");
        hoc hocVar2 = U;
        hocVar2.N = i;
        hocVar2.c = windowManager;
        hocVar2.d = layoutParams;
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("voippipconfig", 0);
        float f5 = sharedPreferences.getFloat("relativeX", 1.0f);
        float f6 = sharedPreferences.getFloat("relativeY", 0.0f);
        hoc hocVar3 = U;
        hocVar3.getClass();
        Point point = hm.q;
        float f7 = point.x;
        float f8 = point.y;
        float L = hm.L(16.0f);
        float L2 = hm.L(16.0f);
        float L3 = hm.L(60.0f);
        float L4 = hm.L(16.0f);
        float f9 = hocVar3.f * 0.25f;
        float f10 = hocVar3.h * 0.25f;
        goc gocVar = hocVar3.b;
        if (gocVar.getMeasuredWidth() != 0) {
            f9 = gocVar.getMeasuredWidth();
        }
        if (gocVar.getMeasuredWidth() != 0) {
            f10 = gocVar.getMeasuredHeight();
        }
        WindowManager.LayoutParams layoutParams2 = hocVar3.d;
        layoutParams2.x = (int) (((((f7 - L) - L2) - f9) * f5) - (hocVar3.F - L));
        layoutParams2.y = (int) (((((f8 - L3) - L4) - f10) * f6) - (hocVar3.G - L3));
        hm.N3(hocVar3.c, hocVar3.a, layoutParams2);
        op7.e().a(U, op7.C2);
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
                hoc hocVar4 = U;
                sharedInstance.setSinks(hocVar4.r.d, hocVar4.s.d);
            }
        } else if (i4 == 1) {
            U.a.setAlpha(0.0f);
            if (VoIPService.getSharedInstance() != null) {
                VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                hoc hocVar5 = U;
                sharedInstance2.setBackgroundSinks(hocVar5.r.d, hocVar5.s.d);
            }
        }
        ioc.c();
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
            goc gocVar = this.b;
            float[] fArr = this.E;
            int i = goc.h;
            gocVar.getClass();
            Point point = hm.q;
            float f = point.x;
            float f2 = point.y;
            hoc hocVar = gocVar.f;
            int i2 = hocVar.d.x;
            goc gocVar2 = hocVar.b;
            float left = gocVar2.getLeft() + i2;
            float f3 = gocVar.b;
            fArr[0] = (left - f3) / (((f - f3) - gocVar.c) - gocVar2.getMeasuredWidth());
            float top = gocVar2.getTop() + hocVar.d.y;
            float f4 = gocVar.d;
            fArr[1] = (top - f4) / (((f2 - f4) - gocVar.e) - gocVar2.getMeasuredHeight());
            fArr[0] = Math.min(1.0f, Math.max(0.0f, fArr[0]));
            fArr[1] = Math.min(1.0f, Math.max(0.0f, fArr[1]));
            a.b.getSharedPreferences("voippipconfig", 0).edit().putFloat("relativeX", Math.min(1.0f, Math.max(0.0f, this.E[0]))).putFloat("relativeY", Math.min(1.0f, Math.max(0.0f, this.E[1]))).apply();
            try {
                this.c.removeView(this.a);
            } catch (Throwable th) {
                fd4.g(th, true);
            }
        }
        op7.e().n(this, op7.C2);
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.C2) {
            b();
        }
    }

    public final void e() {
        VoIPService sharedInstance;
        if (this.e || aze.a(a.b) || (sharedInstance = VoIPService.getSharedInstance()) == null || !this.H) {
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
            kpc kpcVar = this.r;
            kpcVar.d.setMirror(sharedInstance.isFrontFaceCamera());
            kpcVar.setIsScreencast(sharedInstance.isScreencast());
            kpcVar.d(false, 1.0f);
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
            this.x.setDuration(300L).setInterpolator(r53.f);
            this.x.start();
        }
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onCameraSwitch(boolean z) {
        g();
    }

    @Override // org.telegram.messenger.voip.VoIPService.StateListener
    public final void onMediaStateUpdated(int i, int i2) {
        ioc.c();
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
        byte b = 10;
        if (i == 11 || i == 17 || i == 4 || i == 10) {
            hm.d3(new jva(b), 200L);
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
