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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class cz extends Dialog {
    public static final DecelerateInterpolator q0 = new DecelerateInterpolator(1.5f);
    public static final bb4 r0 = new bb4((byte) 0);
    public byte E;
    public Interpolator F;
    public boolean G;
    public final uy H;
    public final vy I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public p1 O;
    public boolean P;
    public int Q;
    public DialogInterface.OnDismissListener R;
    public zkc S;
    public bz T;
    public boolean U;
    public final ty V;
    public boolean W;
    public float X;
    public float Y;
    public TimeAnimator Z;
    public final nvb a;
    public float a0;
    public final zy b;
    public int b0;
    public final View c;
    public int c0;
    public k22 d;
    public boolean d0;
    public final t25 e;
    public final ty e0;
    public final aa f;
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
    public b32 x;
    public AnimatorSet y;

    public cz(Context context, nvb nvbVar) {
        super(context, R.style.TransparentDialog);
        this.e = new t25();
        aa aaVar = new aa(new ty(this, (byte) 0));
        this.f = aaVar;
        this.h = true;
        this.n = (byte) 51;
        this.F = n63.h;
        uy uyVar = new uy(this, new ty(this, (byte) 1), (byte) 0);
        this.H = uyVar;
        this.J = true;
        this.K = true;
        this.T = bz.j;
        this.V = new ty(this, (byte) 2);
        this.b0 = -1;
        this.e0 = new ty(this, (byte) 3);
        this.i0 = new Paint();
        this.j0 = new Rect();
        this.n0 = -1;
        this.p0 = new int[2];
        this.a = nvbVar;
        Window window = getWindow();
        ul.T(window);
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            window.addFlags(-2147483392);
        } else {
            window.addFlags(-2147417856);
        }
        Rect rect = new Rect();
        Drawable e = f10.e(context, R.drawable.sheet_shadow_round);
        this.r = e;
        e.setColorFilter(new PorterDuffColorFilter(svb.w0(svb.h5, nvbVar), PorterDuff.Mode.MULTIPLY));
        e.getPadding(rect);
        this.w = rect.left;
        this.s = rect.top;
        zy zyVar = new zy(this, context);
        this.b = zyVar;
        this.c = new View(context);
        zyVar.setClipChildren(false);
        zyVar.setClipToPadding(false);
        if (i >= 30) {
            zyVar.setSystemUiVisibility(1792);
        } else {
            zyVar.setSystemUiVisibility(1280);
        }
        aaVar.setAlpha(0);
        m0 m0Var = new m0(this, (byte) 21);
        WeakHashMap weakHashMap = gpc.a;
        yoc.i(zyVar, m0Var);
        vy vyVar = new vy(this, zyVar);
        this.I = vyVar;
        uyVar.E = vyVar;
        uyVar.F = zyVar;
        vyVar.d.add(uyVar);
        uyVar.I = true;
    }

    public abstract void c();

    public void d() {
        try {
            super.dismiss();
        } catch (Exception e) {
            if4.g(e, false);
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
        z31 z31Var;
        b32 b32Var;
        final u52 u52Var;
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
        if (this.K && (u52Var = (b32Var = (b32) this).C1) != null && b32Var.H1 == u52Var) {
            final yr0 yr0Var = new yr0(b32Var, (byte) 5);
            int i = u52Var.J;
            d2d d2dVar = u52Var.g0;
            b32 b32Var2 = u52Var.d;
            AnimatorSet animatorSet = null;
            if (!u52Var.W && (wallettransaction = u52Var.a1) != null && u52Var.b1 == null && u52Var.c1 == null) {
                if (u52Var.d1) {
                    wyc wycVar = new wyc();
                    wycVar.setCurrentAccount(i);
                    e eVar = b32Var2.k1;
                    if (eVar != null && eVar.presentFragment(wycVar, false, true)) {
                        q2d q2dVar = new q2d(b32Var2.b, b32Var2.d, d2dVar.getDiamondView(), wycVar, u52Var.a1, new Runnable() { // from class: m52
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = b2;
                                yr0 yr0Var2 = yr0Var;
                                u52 u52Var2 = u52Var;
                                switch (b3) {
                                    case 0:
                                        if (!u52Var2.W) {
                                            yr0Var2.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        if (!u52Var2.W) {
                                            yr0Var2.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, b32Var2);
                        u52Var.c1 = q2dVar;
                        animatorSet = q2dVar.m;
                    }
                } else if (wallettransaction.localMessageId != 0) {
                    c0d diamondView = d2dVar.getDiamondView();
                    if (diamondView.f != null && diamondView.isShown() && diamondView.getAlpha() > 0.01f) {
                        e eVar2 = b32Var2.k1;
                        if (eVar2 instanceof gw1) {
                            gw1 gw1Var = (gw1) eVar2;
                            if (gw1Var.getCurrentAccount() == i) {
                                j = 0;
                                if (gw1Var.a() == u52Var.K.id && gw1Var.g4 == 0 && gw1Var.getFragmentView() != null && gw1Var.getFragmentView().isAttachedToWindow()) {
                                    rzc rzcVar = new rzc(b32Var2.b, b32Var2.d, d2dVar.getDiamondView(), gw1Var, u52Var.a1, new Runnable() { // from class: m52
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b3 = b;
                                            yr0 yr0Var2 = yr0Var;
                                            u52 u52Var2 = u52Var;
                                            switch (b3) {
                                                case 0:
                                                    if (!u52Var2.W) {
                                                        yr0Var2.run();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    if (!u52Var2.W) {
                                                        yr0Var2.run();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    }, b32Var2);
                                    u52Var.b1 = rzcVar;
                                    animatorSet = rzcVar.m;
                                }
                                if (animatorSet != null) {
                                    b32Var.y = animatorSet;
                                    b32Var.E = (byte) 2;
                                    j2 = j;
                                    z31Var = z31.x;
                                    if (z31Var == null && z31Var.m && z31Var.s) {
                                        if (j2 > j) {
                                            z31Var.c((long) (j2 * 0.6f), qh7.e1().getBoolean("view_animations", true));
                                            return;
                                        } else {
                                            z31Var.b();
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
        k22 k22Var = this.d;
        if (k22Var != null) {
            arrayList.add(ObjectAnimator.ofFloat(k22Var, (Property<k22, Float>) View.TRANSLATION_Y, ul.M(10.0f) + (k22Var != null ? k22Var.getMeasuredHeight() : 0)));
        }
        arrayList.add(ObjectAnimator.ofInt(this.f, lo.d, 0));
        this.y.playTogether(arrayList);
        j2 = 250;
        this.y.setDuration(250L);
        this.y.setInterpolator(n63.g);
        this.y.addListener(new h0(this, (byte) 14));
        yt7.e().k(yt7.l1, 512);
        this.y.start();
        z31Var = z31.x;
        if (z31Var == null) {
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
            zy zyVar = this.b;
            float scaledTouchSlop = ViewConfiguration.get(zyVar.getContext()).getScaledTouchSlop();
            float rawX = motionEvent.getRawX() - this.k0;
            float rawY = motionEvent.getRawY() - this.l0;
            if ((rawY * rawY) + (rawX * rawX) <= scaledTouchSlop * scaledTouchSlop) {
                View findFocus = zyVar.findFocus();
                if (findFocus instanceof EditText) {
                    int[] iArr = this.p0;
                    findFocus.getLocationOnScreen(iArr);
                    float rawX2 = motionEvent.getRawX();
                    float rawY2 = motionEvent.getRawY();
                    if (rawX2 >= iArr[0] && rawX2 < findFocus.getWidth() + r1) {
                        if (rawY2 >= iArr[1] && rawY2 < findFocus.getHeight() + r1 && this.b0 >= 0) {
                            this.d0 = true;
                            ty tyVar = this.e0;
                            ul.r(tyVar);
                            ul.f3(tyVar, 400L);
                        }
                    }
                }
            }
        }
        return dispatchTouchEvent;
    }

    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        int i = this.f.b;
        if (i <= 0 || f3 <= f || f4 <= f2 || ul.n0) {
            return;
        }
        Paint paint = this.i0;
        paint.setColor(-16777216);
        paint.setAlpha(i);
        canvas.drawRect(f, f2, f3, f4, paint);
    }

    public final void f() {
        ul.r(this.e0);
        this.b0 = -1;
        this.d0 = false;
    }

    public abstract boolean g(Rect rect);

    public abstract ArrayList h();

    public final boolean i(zad zadVar) {
        if (!this.L) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            return true;
        }
        wad wadVar = zadVar.a;
        int i = wadVar.f(8).d;
        uu5 g = wadVar.g(2);
        uu5 f = wadVar.f(519);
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
                boolean s = s(false);
                if (inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0, new xy(this, this.c0)) || !s) {
                    return;
                }
                u();
            } catch (Exception e) {
                if4.g(e, true);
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
        vy vyVar = this.I;
        return vyVar != null && vyVar.c > 0;
    }

    public final boolean l() {
        return !m() && o();
    }

    public final boolean m() {
        return Math.min(this.g0, this.h0) >= ul.M(600.0f);
    }

    public final boolean n(float f, float f2) {
        k22 k22Var = this.d;
        if (k22Var == null) {
            return false;
        }
        if (!this.N && (this.O != null || this.P || this.E == 1)) {
            return false;
        }
        int left = k22Var.getLeft();
        int i = this.w;
        if (f >= left + i && f <= this.d.getRight() - i) {
            float y = this.d.getY();
            b32 b32Var = (b32) this;
            b32Var.T();
            if (f2 >= y + b32Var.f3.u) {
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
        zy zyVar = this.b;
        setContentView(zyVar, layoutParams);
        if (svb.x0(null, svb.s8, true) == -1) {
            zyVar.setSystemUiVisibility(zyVar.getSystemUiVisibility() | TLObject.FLAG_13);
        }
        this.d.setVisibility(4);
        zyVar.addView(this.d, 0, n0f.e(-1, -2, 80));
        View view = this.c;
        view.setFocusable(true);
        view.setFocusableInTouchMode(true);
        view.setImportantForAccessibility(2);
        zyVar.addView(view, new FrameLayout.LayoutParams(0, 0));
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 51;
        attributes.dimAmount = 0.0f;
        attributes.flags &= -3;
        ul.m(attributes);
        attributes.preferredRefreshRate = ul.s;
        window.setAttributes(attributes);
        y();
    }

    public abstract void r();

    public final boolean s(boolean z) {
        b32 b32Var;
        p22 p22Var;
        p22 p22Var2;
        if (Build.VERSION.SDK_INT >= 30 || this.b0 >= 0 || this.T.g <= 0 || !this.L || !(((p22Var = (b32Var = (b32) this).H1) == null || p22Var.b()) && ((p22Var2 = b32Var.I1) == null || p22Var2.b()))) {
            return false;
        }
        this.b0 = 0;
        this.c0++;
        this.d0 = false;
        x(false, true);
        long j = z ? 2500L : 400L;
        ty tyVar = this.e0;
        ul.r(tyVar);
        ul.f3(tyVar, j);
        if (b32Var.d == null) {
            return true;
        }
        p22 p22Var3 = b32Var.H1;
        if (p22Var3 == null || p22Var3.getImeMode() != 1) {
            b32Var.h1(false);
            return true;
        }
        b32Var.v3 = true;
        b32Var.d.requestLayout();
        return true;
    }

    @Override // android.app.Dialog
    public void show() {
        if (ul.M1(getContext())) {
            super.show();
            y();
            t();
            this.N = false;
            c();
            this.f.setAlpha(0);
            this.d.setTranslationY(Math.max(r0.getHeight(), this.b.getHeight()));
            p1 p1Var = this.O;
            if (p1Var != null) {
                ul.r(p1Var);
            }
            this.Q = 2;
            p1 p1Var2 = new p1(this, (byte) 3);
            this.O = p1Var2;
            ul.f3(p1Var2, 150L);
        }
    }

    public final void t() {
        this.T = bz.j;
        this.G = false;
        this.W = false;
        TimeAnimator timeAnimator = this.Z;
        if (timeAnimator != null) {
            this.Z = null;
            timeAnimator.cancel();
        }
        f();
        this.a0 = 0.0f;
        vy vyVar = this.I;
        if (vyVar != null) {
            vyVar.c = 0;
        }
        this.U = false;
        ty tyVar = this.V;
        zy zyVar = this.b;
        zyVar.removeCallbacks(tyVar);
        uy uyVar = this.H;
        ul.r(uyVar.y);
        uyVar.s = (byte) 1;
        uyVar.w = 0;
        uyVar.x = 0;
        uyVar.H = 0;
        uyVar.G = 0;
        uyVar.r = null;
        uyVar.k(null, false);
        ((b32) this).Q0();
        if (zyVar.isAttachedToWindow()) {
            zyVar.requestApplyInsets();
        }
    }

    public final void u() {
        if (this.b0 >= 0) {
            f();
            x(true, false);
            b32 b32Var = (b32) this;
            if (b32Var.d == null) {
                return;
            }
            p22 p22Var = b32Var.H1;
            if (p22Var == null || p22Var.getImeMode() != 1) {
                b32Var.h1(true);
            } else {
                b32Var.v3 = true;
                b32Var.d.requestLayout();
            }
        }
    }

    public final void v(boolean z, boolean z2) {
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
            ty tyVar = this.e0;
            ul.r(tyVar);
            ul.f3(tyVar, 400L);
        }
        ul.G3(view);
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
            Typeface typeface = ul.a;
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
        timeAnimator2.setTimeListener(new TimeAnimator.TimeListener(fArr, f2, f4, j, j2, interpolator) { // from class: sy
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
                cz czVar = cz.this;
                if (czVar.Z != timeAnimator3) {
                    return;
                }
                float[] fArr2 = this.b;
                float min = Math.min(j4, this.d) + fArr2[0];
                float f5 = this.c;
                float min2 = Math.min(f5, min);
                fArr2[0] = min2;
                czVar.Y = this.g.getInterpolation(t1f.a((((min2 / f5) * (j5 + j6)) - j5) / j6, 0.0f, 1.0f));
                if (fArr2[0] >= f5) {
                    czVar.Z = null;
                    czVar.W = false;
                    timeAnimator3.cancel();
                }
                czVar.r();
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
