// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeAnimator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Property;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class jy extends Dialog {
    public static final DecelerateInterpolator q0 = new DecelerateInterpolator(1.5f);
    public static final ea4 r0 = new ea4((byte) 0);
    public byte E;
    public Interpolator F;
    public boolean G;
    public final ay H;
    public final cy I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public p1 O;
    public boolean P;
    public int Q;
    public DialogInterface.OnDismissListener R;
    public fic S;
    public iy T;
    public boolean U;
    public final zx V;
    public boolean W;
    public float X;
    public float Y;
    public TimeAnimator Z;
    public final ysb a;
    public float a0;
    public final gy b;
    public int b0;
    public final View c;
    public int c0;
    public s12 d;
    public boolean d0;
    public final k15 e;
    public final zx e0;
    public final x9 f;
    public boolean f0;
    public int g0;
    public final boolean h;
    public int h0;
    public final Paint i0;
    public final Rect j0;
    public float k0;
    public float l0;
    public VelocityTracker m0;
    public final byte n;
    public int n0;
    public boolean o0;
    public final int[] p0;
    public final Drawable r;
    public final int s;
    public final int w;
    public j22 x;
    public AnimatorSet y;

    public jy(Context context, ysb ysbVar) {
        super(context, R.style.TransparentDialog);
        this.e = new k15();
        x9 x9Var = new x9(new zx(this, (byte) 0));
        this.f = x9Var;
        this.h = true;
        this.n = (byte) 51;
        this.F = q53.h;
        ay ayVar = new ay(this, new zx(this, (byte) 1), (byte) 0);
        this.H = ayVar;
        this.J = true;
        this.K = true;
        this.T = iy.j;
        this.V = new zx(this, (byte) 2);
        this.b0 = -1;
        this.e0 = new zx(this, (byte) 3);
        this.i0 = new Paint();
        this.j0 = new Rect();
        this.n0 = -1;
        this.p0 = new int[2];
        this.a = ysbVar;
        Window window = getWindow();
        gl.T(window);
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            window.addFlags(-2147483392);
        } else {
            window.addFlags(-2147417856);
        }
        Rect rect = new Rect();
        Drawable e = m00.e(context, R.drawable.sheet_shadow_round);
        this.r = e;
        e.setColorFilter(new PorterDuffColorFilter(ctb.v0(ctb.h5, ysbVar), PorterDuff.Mode.MULTIPLY));
        e.getPadding(rect);
        this.w = rect.left;
        this.s = rect.top;
        gy gyVar = new gy(this, context);
        this.b = gyVar;
        this.c = new View(context);
        gyVar.setClipChildren(false);
        gyVar.setClipToPadding(false);
        if (i >= 30) {
            gyVar.setSystemUiVisibility(1792);
        } else {
            gyVar.setSystemUiVisibility(1280);
        }
        x9Var.setAlpha(0);
        m0 m0Var = new m0(this, (byte) 22);
        WeakHashMap weakHashMap = lmc.a;
        dmc.i(gyVar, m0Var);
        cy cyVar = new cy(this, gyVar);
        this.I = cyVar;
        ayVar.E = cyVar;
        ayVar.F = gyVar;
        cyVar.d.add(ayVar);
        ayVar.I = true;
    }

    public abstract void c();

    public void d() {
        try {
            super.dismiss();
        } catch (Exception e) {
            ae4.g(e, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00ed  */
    @Override // android.app.Dialog, android.content.DialogInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void dismiss() {
        long j;
        long j2;
        h31 h31Var;
        j22 j22Var;
        final c52 c52Var;
        TL_wallet.walletTransaction wallettransaction;
        if (this.N) {
            return;
        }
        final byte b = 1;
        this.N = true;
        final byte b2 = 0;
        this.P = false;
        DialogInterface.OnDismissListener onDismissListener = this.R;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(this);
        }
        c();
        p();
        if (this.K && (c52Var = (j22Var = (j22) this).C1) != null && j22Var.H1 == c52Var) {
            final gr0 gr0Var = new gr0(j22Var, (byte) 5);
            int i = c52Var.J;
            mzc mzcVar = c52Var.g0;
            j22 j22Var2 = c52Var.d;
            AnimatorSet animatorSet = null;
            if (!c52Var.W && (wallettransaction = c52Var.a1) != null && c52Var.b1 == null && c52Var.c1 == null) {
                if (c52Var.d1) {
                    cwc cwcVar = new cwc();
                    cwcVar.setCurrentAccount(i);
                    e eVar = j22Var2.k1;
                    if (eVar != null && eVar.presentFragment(cwcVar, false, true)) {
                        a0d a0dVar = new a0d(j22Var2.b, j22Var2.d, mzcVar.getDiamondView(), cwcVar, c52Var.a1, new Runnable() { // from class: u42
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = b2;
                                gr0 gr0Var2 = gr0Var;
                                c52 c52Var2 = c52Var;
                                switch (b3) {
                                    case 0:
                                        if (!c52Var2.W) {
                                            gr0Var2.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        if (!c52Var2.W) {
                                            gr0Var2.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, j22Var2);
                        c52Var.c1 = a0dVar;
                        animatorSet = a0dVar.m;
                    }
                } else if (wallettransaction.localMessageId != 0) {
                    ixc diamondView = mzcVar.getDiamondView();
                    if (diamondView.f != null && diamondView.isShown() && diamondView.getAlpha() > 0.01f) {
                        e eVar2 = j22Var2.k1;
                        if (eVar2 instanceof ov1) {
                            ov1 ov1Var = (ov1) eVar2;
                            if (ov1Var.getCurrentAccount() == i) {
                                j = 0;
                                if (ov1Var.a() == c52Var.K.id && ov1Var.g4 == 0 && ov1Var.getFragmentView() != null && ov1Var.getFragmentView().isAttachedToWindow()) {
                                    wwc wwcVar = new wwc(j22Var2.b, j22Var2.d, mzcVar.getDiamondView(), ov1Var, c52Var.a1, new Runnable() { // from class: u42
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b3 = b;
                                            gr0 gr0Var2 = gr0Var;
                                            c52 c52Var2 = c52Var;
                                            switch (b3) {
                                                case 0:
                                                    if (!c52Var2.W) {
                                                        gr0Var2.run();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    if (!c52Var2.W) {
                                                        gr0Var2.run();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    }, j22Var2);
                                    c52Var.b1 = wwcVar;
                                    animatorSet = wwcVar.m;
                                }
                                if (animatorSet != null) {
                                    j22Var.y = animatorSet;
                                    j22Var.E = (byte) 2;
                                    j2 = j;
                                    h31Var = h31.x;
                                    if (h31Var == null && h31Var.m && h31Var.s) {
                                        if (j2 > j) {
                                            h31Var.c((long) (j2 * 0.6f), fg7.e1().getBoolean("view_animations", true));
                                            return;
                                        } else {
                                            h31Var.b();
                                            return;
                                        }
                                    }
                                    return;
                                }
                            }
                        }
                    }
                }
            }
            j = 0;
            if (animatorSet != null) {
            }
        } else {
            j = 0;
        }
        View view = this.b;
        if (view.findFocus() != null) {
            view = view.findFocus();
        }
        j(view);
        this.E = (byte) 2;
        this.y = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        s12 s12Var = this.d;
        if (s12Var != null) {
            arrayList.add(ObjectAnimator.ofFloat(s12Var, (Property<s12, Float>) View.TRANSLATION_Y, gl.M(10.0f) + (s12Var != null ? s12Var.getMeasuredHeight() : 0)));
        }
        arrayList.add(ObjectAnimator.ofInt(this.f, rn.d, 0));
        this.y.playTogether(arrayList);
        j2 = 250;
        this.y.setDuration(250L);
        this.y.setInterpolator(q53.g);
        this.y.addListener(new h0(this, (byte) 14));
        nr7.e().k(nr7.j1, 512);
        this.y.start();
        h31Var = h31.x;
        if (h31Var == null) {
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.N) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.k0 = motionEvent.getRawX();
            this.l0 = motionEvent.getRawY();
            this.n0 = motionEvent.getPointerId(0);
            this.o0 = false;
            VelocityTracker velocityTracker = this.m0;
            if (velocityTracker == null) {
                this.m0 = VelocityTracker.obtain();
            } else {
                velocityTracker.clear();
            }
        } else if (actionMasked == 3) {
            this.o0 = true;
        } else if (actionMasked == 5) {
            this.n0 = motionEvent.getPointerId(motionEvent.getActionIndex());
        } else if (actionMasked == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == this.n0) {
            this.n0 = motionEvent.getPointerId(motionEvent.getActionIndex() == 0 ? 1 : 0);
        }
        VelocityTracker velocityTracker2 = this.m0;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (this.b0 >= 0 && motionEvent.getActionMasked() == 1) {
            gy gyVar = this.b;
            float scaledTouchSlop = ViewConfiguration.get(gyVar.getContext()).getScaledTouchSlop();
            float rawX = motionEvent.getRawX() - this.k0;
            float rawY = motionEvent.getRawY() - this.l0;
            if ((rawY * rawY) + (rawX * rawX) <= scaledTouchSlop * scaledTouchSlop) {
                View findFocus = gyVar.findFocus();
                if (findFocus instanceof EditText) {
                    int[] iArr = this.p0;
                    findFocus.getLocationOnScreen(iArr);
                    float rawX2 = motionEvent.getRawX();
                    float rawY2 = motionEvent.getRawY();
                    if (rawX2 >= iArr[0] && rawX2 < findFocus.getWidth() + r1) {
                        if (rawY2 >= iArr[1] && rawY2 < findFocus.getHeight() + r1 && this.b0 >= 0) {
                            this.d0 = true;
                            zx zxVar = this.e0;
                            gl.r(zxVar);
                            gl.e3(zxVar, 400L);
                        }
                    }
                }
            }
        }
        return dispatchTouchEvent;
    }

    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        int i = this.f.b;
        if (i <= 0 || f3 <= f || f4 <= f2 || gl.m0) {
            return;
        }
        Paint paint = this.i0;
        paint.setColor(-16777216);
        paint.setAlpha(i);
        canvas.drawRect(f, f2, f3, f4, paint);
    }

    public final void f() {
        gl.r(this.e0);
        this.b0 = -1;
        this.d0 = false;
    }

    public abstract boolean g(Rect rect);

    public abstract ArrayList h();

    public final boolean i(e8d e8dVar) {
        if (!this.L) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            return true;
        }
        b8d b8dVar = e8dVar.a;
        int i = b8dVar.f(8).d;
        lt5 g = b8dVar.g(2);
        lt5 f = b8dVar.f(519);
        return i > Math.max(Math.max(g.a, g.c), Math.max(g.d, Math.max(f.d, Math.max(f.a, f.c))));
    }

    public final void j(View view) {
        if (view != null) {
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) view.getContext().getSystemService("input_method");
                if (inputMethodManager == null || !inputMethodManager.isActive()) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 30 || this.T.g <= 0 || view.getWindowToken() != this.b.getWindowToken()) {
                    inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
                    return;
                }
                boolean r = r(false);
                if (inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0, new ey(this, this.c0)) || !r) {
                    return;
                }
                t();
            } catch (Exception e) {
                ae4.g(e, true);
            }
        }
    }

    public final boolean k() {
        if (this.W) {
            return true;
        }
        if (!this.L) {
            return false;
        }
        if (this.U) {
            return true;
        }
        cy cyVar = this.I;
        return cyVar != null && cyVar.c > 0;
    }

    public final boolean l() {
        return !m() && o();
    }

    public final boolean m() {
        return Math.min(this.g0, this.h0) >= gl.M(600.0f);
    }

    public final boolean n(float f, float f2) {
        s12 s12Var = this.d;
        if (s12Var == null) {
            return false;
        }
        if (!this.N && (this.O != null || this.P || this.E == 1)) {
            return false;
        }
        int left = s12Var.getLeft();
        int i = this.w;
        if (f >= left + i && f <= this.d.getRight() - i) {
            float y = this.d.getY();
            j22 j22Var = (j22) this;
            j22Var.T();
            if (f2 >= y + j22Var.f3.u) {
                return false;
            }
        }
        return true;
    }

    public final boolean o() {
        return this.g0 > this.h0;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        gy gyVar = this.b;
        setContentView(gyVar, layoutParams);
        if (ctb.w0(null, ctb.s8, true) == -1) {
            gyVar.setSystemUiVisibility(gyVar.getSystemUiVisibility() | TLObject.FLAG_13);
        }
        this.d.setVisibility(4);
        gyVar.addView(this.d, 0, uxe.e(-1, -2, 80));
        View view = this.c;
        view.setFocusable(true);
        view.setFocusableInTouchMode(true);
        view.setImportantForAccessibility(2);
        gyVar.addView(view, new FrameLayout.LayoutParams(0, 0));
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 51;
        attributes.dimAmount = 0.0f;
        attributes.flags &= -3;
        gl.m(attributes);
        attributes.preferredRefreshRate = gl.s;
        window.setAttributes(attributes);
        y();
    }

    public abstract void q();

    public final boolean r(boolean z) {
        j22 j22Var;
        x12 x12Var;
        x12 x12Var2;
        if (Build.VERSION.SDK_INT >= 30 || this.b0 >= 0 || this.T.g <= 0 || !this.L || !(((x12Var = (j22Var = (j22) this).H1) == null || x12Var.b()) && ((x12Var2 = j22Var.I1) == null || x12Var2.b()))) {
            return false;
        }
        this.b0 = 0;
        this.c0++;
        this.d0 = false;
        x(false, true);
        long j = z ? 2500L : 400L;
        zx zxVar = this.e0;
        gl.r(zxVar);
        gl.e3(zxVar, j);
        if (j22Var.d == null) {
            return true;
        }
        x12 x12Var3 = j22Var.H1;
        if (x12Var3 == null || x12Var3.getImeMode() != 1) {
            j22Var.h1(false);
            return true;
        }
        j22Var.v3 = true;
        j22Var.d.requestLayout();
        return true;
    }

    public final void s() {
        this.T = iy.j;
        this.G = false;
        this.W = false;
        TimeAnimator timeAnimator = this.Z;
        if (timeAnimator != null) {
            this.Z = null;
            timeAnimator.cancel();
        }
        f();
        this.a0 = 0.0f;
        cy cyVar = this.I;
        if (cyVar != null) {
            cyVar.c = 0;
        }
        this.U = false;
        zx zxVar = this.V;
        gy gyVar = this.b;
        gyVar.removeCallbacks(zxVar);
        ay ayVar = this.H;
        gl.r(ayVar.y);
        ayVar.s = (byte) 1;
        ayVar.w = 0;
        ayVar.x = 0;
        ayVar.H = 0;
        ayVar.G = 0;
        ayVar.r = null;
        ayVar.k(null, false);
        ((j22) this).Q0();
        if (gyVar.isAttachedToWindow()) {
            gyVar.requestApplyInsets();
        }
    }

    @Override // android.app.Dialog
    public void show() {
        if (gl.L1(getContext())) {
            super.show();
            y();
            s();
            this.N = false;
            c();
            this.f.setAlpha(0);
            this.d.setTranslationY(Math.max(r0.getHeight(), this.b.getHeight()));
            p1 p1Var = this.O;
            if (p1Var != null) {
                gl.r(p1Var);
            }
            this.Q = 2;
            p1 p1Var2 = new p1(this, (byte) 3);
            this.O = p1Var2;
            gl.e3(p1Var2, 150L);
        }
    }

    public final void t() {
        if (this.b0 >= 0) {
            f();
            x(true, false);
            j22 j22Var = (j22) this;
            if (j22Var.d == null) {
                return;
            }
            x12 x12Var = j22Var.H1;
            if (x12Var == null || x12Var.getImeMode() != 1) {
                j22Var.h1(true);
            } else {
                j22Var.v3 = true;
                j22Var.d.requestLayout();
            }
        }
    }

    public final void u(boolean z, boolean z2) {
        boolean z3 = this.L;
        boolean z4 = false;
        if (z3 == z) {
            if (this.M == (z && z2)) {
                return;
            }
        }
        boolean z5 = z3 != z;
        this.L = z;
        if (z && z2) {
            z4 = true;
        }
        this.M = z4;
        y();
        if (z5) {
            this.b.requestApplyInsets();
        }
    }

    public final void w(View view) {
        if (view == null) {
            return;
        }
        if (this.b0 >= 0) {
            this.d0 = true;
            zx zxVar = this.e0;
            gl.r(zxVar);
            gl.e3(zxVar, 400L);
        }
        gl.F3(view);
    }

    public final void x(boolean z, boolean z2) {
        float f;
        this.W = false;
        TimeAnimator timeAnimator = this.Z;
        if (timeAnimator != null) {
            this.Z = null;
            timeAnimator.cancel();
        }
        this.W = true;
        this.X = this.a0;
        this.Y = 0.0f;
        final long j = z2 ? 32L : 0L;
        final long j2 = z2 ? 180L : z ? 200L : 160L;
        final Interpolator interpolator = z ? q0 : r0;
        if (Build.VERSION.SDK_INT >= 33) {
            f = ValueAnimator.getDurationScale();
        } else {
            Typeface typeface = gl.a;
            try {
                f = Settings.Global.getFloat(a.b.getContentResolver(), "animator_duration_scale", 1.0f);
            } catch (Exception unused) {
                f = 1.0f;
            }
        }
        final float f2 = (j + j2) * (f > 0.0f ? f : 1.0f);
        float f3 = f > 0.0f ? f * 34.0f : f2;
        TimeAnimator timeAnimator2 = new TimeAnimator();
        final float[] fArr = new float[1];
        final float f4 = f3;
        timeAnimator2.setTimeListener(new TimeAnimator.TimeListener(fArr, f2, f4, j, j2, interpolator) { // from class: yx
            public final /* synthetic */ float[] b;
            public final /* synthetic */ float c;
            public final /* synthetic */ float d;
            public final /* synthetic */ byte e;
            public final /* synthetic */ short f;
            public final /* synthetic */ Interpolator g;

            /* JADX WARN: Type inference failed for: r1v1, types: [byte, int] */
            /* JADX WARN: Type inference failed for: r1v2, types: [int, short] */
            {
                this.e = (int) j;
                this.f = (int) j2;
                this.g = interpolator;
            }

            @Override // android.animation.TimeAnimator.TimeListener
            public final void onTimeUpdate(TimeAnimator timeAnimator3, long j3, long j4) {
                long j5 = this.e;
                long j6 = this.f;
                jy jyVar = jy.this;
                if (jyVar.Z != timeAnimator3) {
                    return;
                }
                float[] fArr2 = this.b;
                float min = Math.min(j4, this.d) + fArr2[0];
                float f5 = this.c;
                float min2 = Math.min(f5, min);
                fArr2[0] = min2;
                jyVar.Y = this.g.getInterpolation(aze.a((((min2 / f5) * (j5 + j6)) - j5) / j6, 0.0f, 1.0f));
                if (fArr2[0] >= f5) {
                    jyVar.Z = null;
                    jyVar.W = false;
                    timeAnimator3.cancel();
                }
                jyVar.q();
            }
        });
        this.Z = timeAnimator2;
        timeAnimator2.start();
    }

    public final void y() {
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            int i = (Build.VERSION.SDK_INT >= 30 || !this.L) ? 48 : 16;
            boolean z = this.L;
            if (z && this.M) {
                i |= 4;
            }
            int i2 = attributes.flags;
            int i3 = z ? (-131073) & i2 : 131072 | i2;
            if (attributes.softInputMode == i && i2 == i3) {
                return;
            }
            attributes.softInputMode = i;
            attributes.flags = i3;
            window.setAttributes(attributes);
        }
    }

    public void p() {
    }
}
