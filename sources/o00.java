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
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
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
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class o00 extends Dialog {
    public static final DecelerateInterpolator t0 = new DecelerateInterpolator(1.5f);
    public static final kg4 u0 = new kg4((byte) 0);
    public byte H;
    public Interpolator I;
    public boolean J;
    public final f00 K;
    public final g00 L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public o1 R;
    public boolean S;
    public int T;
    public DialogInterface.OnDismissListener U;
    public pxc V;
    public n00 W;
    public boolean X;
    public final e00 Y;
    public boolean Z;
    public final z6c a;
    public float a0;
    public final l00 b;
    public float b0;
    public final View c;
    public TimeAnimator c0;
    public h42 d;
    public float d0;
    public final ia5 e;
    public int e0;
    public final ba f;
    public int f0;
    public boolean g0;
    public final boolean h;
    public final e00 h0;
    public boolean i0;
    public int j0;
    public int k0;
    public final Paint l0;
    public final Rect m0;
    public final byte n;
    public float n0;
    public float o0;
    public VelocityTracker p0;
    public int q0;
    public final Drawable r;
    public boolean r0;
    public final int s;
    public final int[] s0;
    public final int w;
    public y42 x;
    public AnimatorSet y;

    public o00(Context context, z6c z6cVar) {
        super(context, R.style.TransparentDialog);
        this.e = new ia5();
        byte b = 0;
        ba baVar = new ba(new e00(this, b));
        this.f = baVar;
        this.h = true;
        this.n = (byte) 51;
        this.I = k93.h;
        f00 f00Var = new f00(this, new e00(this, (byte) 1), b);
        this.K = f00Var;
        this.M = true;
        this.N = true;
        this.W = n00.j;
        this.Y = new e00(this, (byte) 2);
        this.e0 = -1;
        this.h0 = new e00(this, (byte) 3);
        this.l0 = new Paint();
        this.m0 = new Rect();
        this.q0 = -1;
        this.s0 = new int[2];
        this.a = z6cVar;
        Window window = getWindow();
        cn.T(window);
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            window.addFlags(-2147483392);
        } else {
            window.addFlags(-2147417856);
        }
        Rect rect = new Rect();
        Drawable e = y50.e(context, R.drawable.sheet_shadow_round);
        this.r = e;
        e.setColorFilter(new PorterDuffColorFilter(d7c.u0(d7c.b5, z6cVar), PorterDuff.Mode.MULTIPLY));
        e.getPadding(rect);
        this.w = rect.left;
        this.s = rect.top;
        l00 l00Var = new l00(this, context);
        this.b = l00Var;
        this.c = new View(context);
        l00Var.setClipChildren(false);
        l00Var.setClipToPadding(false);
        if (i >= 30) {
            l00Var.setSystemUiVisibility(1792);
        } else {
            l00Var.setSystemUiVisibility(1280);
        }
        baVar.setAlpha(0);
        l0 l0Var = new l0(this, (byte) 24);
        WeakHashMap weakHashMap = b3d.a;
        t2d.i(l00Var, l0Var);
        g00 g00Var = new g00(this, l00Var);
        this.L = g00Var;
        f00Var.H = g00Var;
        f00Var.I = l00Var;
        g00Var.d.add(f00Var);
        f00Var.L = true;
    }

    public abstract void c();

    public void d() {
        try {
            super.dismiss();
        } catch (Exception e) {
            rk4.g(e, false);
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
        u51 u51Var;
        y42 y42Var;
        final r72 r72Var;
        TL_wallet.walletTransaction wallettransaction;
        if (this.Q) {
            return;
        }
        final byte b = 1;
        this.Q = true;
        final byte b2 = 0;
        this.S = false;
        DialogInterface.OnDismissListener onDismissListener = this.U;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(this);
        }
        c();
        p();
        if (this.N && (r72Var = (y42Var = (y42) this).F1) != null && y42Var.K1 == r72Var) {
            final tt0 tt0Var = new tt0(y42Var, (byte) 5);
            int i = r72Var.M;
            jgd jgdVar = r72Var.j0;
            y42 y42Var2 = r72Var.d;
            AnimatorSet animatorSet = null;
            if (!r72Var.c0 && (wallettransaction = r72Var.d1) != null && r72Var.e1 == null && r72Var.f1 == null) {
                if (r72Var.g1) {
                    ycd ycdVar = new ycd();
                    ycdVar.setCurrentAccount(i);
                    e eVar = y42Var2.n1;
                    if (eVar != null && eVar.presentFragment(ycdVar, false, true)) {
                        xgd xgdVar = new xgd(y42Var2.b, y42Var2.d, jgdVar.getDiamondView(), ycdVar, r72Var.d1, new Runnable() { // from class: j72
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = b2;
                                tt0 tt0Var2 = tt0Var;
                                r72 r72Var2 = r72Var;
                                switch (b3) {
                                    case 0:
                                        if (!r72Var2.c0) {
                                            tt0Var2.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        if (!r72Var2.c0) {
                                            tt0Var2.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, y42Var2);
                        r72Var.f1 = xgdVar;
                        animatorSet = xgdVar.m;
                    }
                } else if (wallettransaction.localMessageId != 0) {
                    ded diamondView = jgdVar.getDiamondView();
                    if (diamondView.f != null && diamondView.isShown() && diamondView.getAlpha() > 0.01f) {
                        e eVar2 = y42Var2.n1;
                        if (eVar2 instanceof wx1) {
                            wx1 wx1Var = (wx1) eVar2;
                            if (wx1Var.getCurrentAccount() == i) {
                                j = 0;
                                if (wx1Var.a() == r72Var.N.id && wx1Var.k4 == 0 && wx1Var.getFragmentView() != null && wx1Var.getFragmentView().isAttachedToWindow()) {
                                    sdd sddVar = new sdd(y42Var2.b, y42Var2.d, jgdVar.getDiamondView(), wx1Var, r72Var.d1, new Runnable() { // from class: j72
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b3 = b;
                                            tt0 tt0Var2 = tt0Var;
                                            r72 r72Var2 = r72Var;
                                            switch (b3) {
                                                case 0:
                                                    if (!r72Var2.c0) {
                                                        tt0Var2.run();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    if (!r72Var2.c0) {
                                                        tt0Var2.run();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    }, y42Var2);
                                    r72Var.e1 = sddVar;
                                    animatorSet = sddVar.m;
                                }
                                if (animatorSet != null) {
                                    y42Var.y = animatorSet;
                                    y42Var.H = (byte) 2;
                                    j2 = j;
                                    u51Var = u51.x;
                                    if (u51Var == null && u51Var.m && u51Var.s) {
                                        if (j2 > j) {
                                            u51Var.c((long) (j2 * 0.6f), cq7.g1().getBoolean("view_animations", true));
                                            return;
                                        } else {
                                            u51Var.b();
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
        this.H = (byte) 2;
        this.y = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        h42 h42Var = this.d;
        if (h42Var != null) {
            arrayList.add(ObjectAnimator.ofFloat(h42Var, (Property<h42, Float>) View.TRANSLATION_Y, cn.M(10.0f) + (h42Var != null ? h42Var.getMeasuredHeight() : 0)));
        }
        arrayList.add(ObjectAnimator.ofInt(this.f, up.d, 0));
        this.y.playTogether(arrayList);
        j2 = 250;
        this.y.setDuration(250L);
        this.y.setInterpolator(k93.g);
        this.y.addListener(new g0(this, (byte) 16));
        v28.e().k(v28.l1, 512);
        this.y.start();
        u51Var = u51.x;
        if (u51Var == null) {
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.Q) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.n0 = motionEvent.getRawX();
            this.o0 = motionEvent.getRawY();
            this.q0 = motionEvent.getPointerId(0);
            this.r0 = false;
            VelocityTracker velocityTracker = this.p0;
            if (velocityTracker == null) {
                this.p0 = VelocityTracker.obtain();
            } else {
                velocityTracker.clear();
            }
        } else if (actionMasked == 3) {
            this.r0 = true;
        } else if (actionMasked == 5) {
            this.q0 = motionEvent.getPointerId(motionEvent.getActionIndex());
        } else if (actionMasked == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == this.q0) {
            this.q0 = motionEvent.getPointerId(motionEvent.getActionIndex() == 0 ? 1 : 0);
        }
        VelocityTracker velocityTracker2 = this.p0;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (this.e0 >= 0 && motionEvent.getActionMasked() == 1) {
            l00 l00Var = this.b;
            float scaledTouchSlop = ViewConfiguration.get(l00Var.getContext()).getScaledTouchSlop();
            float rawX = motionEvent.getRawX() - this.n0;
            float rawY = motionEvent.getRawY() - this.o0;
            if ((rawY * rawY) + (rawX * rawX) <= scaledTouchSlop * scaledTouchSlop) {
                View findFocus = l00Var.findFocus();
                if (findFocus instanceof EditText) {
                    int[] iArr = this.s0;
                    findFocus.getLocationOnScreen(iArr);
                    float rawX2 = motionEvent.getRawX();
                    float rawY2 = motionEvent.getRawY();
                    if (rawX2 >= iArr[0] && rawX2 < findFocus.getWidth() + r1) {
                        if (rawY2 >= iArr[1] && rawY2 < findFocus.getHeight() + r1 && this.e0 >= 0) {
                            this.g0 = true;
                            e00 e00Var = this.h0;
                            cn.r(e00Var);
                            cn.h3(e00Var, 400L);
                        }
                    }
                }
            }
        }
        return dispatchTouchEvent;
    }

    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        int i = this.f.b;
        if (i <= 0 || f3 <= f || f4 <= f2 || cn.n0) {
            return;
        }
        Paint paint = this.l0;
        paint.setColor(-16777216);
        paint.setAlpha(i);
        canvas.drawRect(f, f2, f3, f4, paint);
    }

    public final void f() {
        cn.r(this.h0);
        this.e0 = -1;
        this.g0 = false;
    }

    public abstract boolean g(Rect rect);

    public abstract ArrayList h();

    public final boolean i(ipd ipdVar) {
        if (!this.O) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            return true;
        }
        fpd fpdVar = ipdVar.a;
        int i = fpdVar.f(8).d;
        x26 g = fpdVar.g(2);
        x26 f = fpdVar.f(519);
        return i > Math.max(Math.max(g.a, g.c), Math.max(g.d, Math.max(f.d, Math.max(f.a, f.c))));
    }

    public final void j(View view) {
        if (view != null) {
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) view.getContext().getSystemService("input_method");
                if (inputMethodManager == null || !inputMethodManager.isActive()) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 30 || this.W.g <= 0 || view.getWindowToken() != this.b.getWindowToken()) {
                    inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
                    return;
                }
                boolean r = r(false);
                if (inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0, new j00(this, this.f0)) || !r) {
                    return;
                }
                t();
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }

    public final boolean k() {
        if (this.Z) {
            return true;
        }
        if (!this.O) {
            return false;
        }
        if (this.X) {
            return true;
        }
        g00 g00Var = this.L;
        return g00Var != null && g00Var.c > 0;
    }

    public final boolean l() {
        return !m() && o();
    }

    public final boolean m() {
        return Math.min(this.j0, this.k0) >= cn.M(600.0f);
    }

    public final boolean n(float f, float f2) {
        h42 h42Var = this.d;
        if (h42Var == null) {
            return false;
        }
        if (!this.Q && (this.R != null || this.S || this.H == 1)) {
            return false;
        }
        int left = h42Var.getLeft();
        int i = this.w;
        if (f >= left + i && f <= this.d.getRight() - i) {
            float y = this.d.getY();
            y42 y42Var = (y42) this;
            y42Var.S();
            if (f2 >= y + y42Var.i3.u) {
                return false;
            }
        }
        return true;
    }

    public final boolean o() {
        return this.j0 > this.k0;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(R.style.DialogNoAnimation);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        l00 l00Var = this.b;
        setContentView(l00Var, layoutParams);
        if (d7c.v0(null, d7c.m8, true) == -1) {
            l00Var.setSystemUiVisibility(l00Var.getSystemUiVisibility() | TLObject.FLAG_13);
        }
        this.d.setVisibility(4);
        l00Var.addView(this.d, 0, eff.e(-1, -2, 80));
        View view = this.c;
        view.setFocusable(true);
        view.setFocusableInTouchMode(true);
        view.setImportantForAccessibility(2);
        l00Var.addView(view, new FrameLayout.LayoutParams(0, 0));
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 51;
        attributes.dimAmount = 0.0f;
        attributes.flags &= -3;
        cn.m(attributes);
        attributes.preferredRefreshRate = cn.s;
        window.setAttributes(attributes);
        y();
    }

    public abstract void q();

    public final boolean r(boolean z) {
        y42 y42Var;
        m42 m42Var;
        m42 m42Var2;
        if (Build.VERSION.SDK_INT >= 30 || this.e0 >= 0 || this.W.g <= 0 || !this.O || !(((m42Var = (y42Var = (y42) this).K1) == null || m42Var.b()) && ((m42Var2 = y42Var.L1) == null || m42Var2.b()))) {
            return false;
        }
        this.e0 = 0;
        this.f0++;
        this.g0 = false;
        x(false, true);
        long j = z ? 2500L : 400L;
        e00 e00Var = this.h0;
        cn.r(e00Var);
        cn.h3(e00Var, j);
        if (y42Var.d == null) {
            return true;
        }
        m42 m42Var3 = y42Var.K1;
        if (m42Var3 == null || m42Var3.getImeMode() != 1) {
            y42Var.h1(false);
            return true;
        }
        y42Var.y3 = true;
        y42Var.d.requestLayout();
        return true;
    }

    public final void s() {
        this.W = n00.j;
        this.J = false;
        this.Z = false;
        TimeAnimator timeAnimator = this.c0;
        if (timeAnimator != null) {
            this.c0 = null;
            timeAnimator.cancel();
        }
        f();
        this.d0 = 0.0f;
        g00 g00Var = this.L;
        if (g00Var != null) {
            g00Var.c = 0;
        }
        this.X = false;
        e00 e00Var = this.Y;
        l00 l00Var = this.b;
        l00Var.removeCallbacks(e00Var);
        f00 f00Var = this.K;
        cn.r(f00Var.y);
        f00Var.s = (byte) 1;
        f00Var.w = 0;
        f00Var.x = 0;
        f00Var.K = 0;
        f00Var.J = 0;
        f00Var.r = null;
        f00Var.k(null, false);
        ((y42) this).Q0();
        if (l00Var.isAttachedToWindow()) {
            l00Var.requestApplyInsets();
        }
    }

    @Override // android.app.Dialog
    public void show() {
        if (cn.O1(getContext())) {
            super.show();
            y();
            s();
            this.Q = false;
            c();
            this.f.setAlpha(0);
            this.d.setTranslationY(Math.max(r0.getHeight(), this.b.getHeight()));
            o1 o1Var = this.R;
            if (o1Var != null) {
                cn.r(o1Var);
            }
            this.T = 2;
            o1 o1Var2 = new o1(this, (byte) 3);
            this.R = o1Var2;
            cn.h3(o1Var2, 150L);
        }
    }

    public final void t() {
        if (this.e0 >= 0) {
            f();
            x(true, false);
            y42 y42Var = (y42) this;
            if (y42Var.d == null) {
                return;
            }
            m42 m42Var = y42Var.K1;
            if (m42Var == null || m42Var.getImeMode() != 1) {
                y42Var.h1(true);
            } else {
                y42Var.y3 = true;
                y42Var.d.requestLayout();
            }
        }
    }

    public final void u(boolean z, boolean z2) {
        boolean z3 = this.O;
        boolean z4 = false;
        if (z3 == z) {
            if (this.P == (z && z2)) {
                return;
            }
        }
        boolean z5 = z3 != z;
        this.O = z;
        if (z && z2) {
            z4 = true;
        }
        this.P = z4;
        y();
        if (z5) {
            this.b.requestApplyInsets();
        }
    }

    public final void v(View view) {
        if (view == null) {
            return;
        }
        if (this.e0 >= 0) {
            this.g0 = true;
            e00 e00Var = this.h0;
            cn.r(e00Var);
            cn.h3(e00Var, 400L);
        }
        cn.I3(view);
    }

    public final void x(boolean z, boolean z2) {
        this.Z = false;
        TimeAnimator timeAnimator = this.c0;
        if (timeAnimator != null) {
            this.c0 = null;
            timeAnimator.cancel();
        }
        this.Z = true;
        this.a0 = this.d0;
        this.b0 = 0.0f;
        final long j = z2 ? 32L : 0L;
        final long j2 = z2 ? 180L : z ? 200L : 160L;
        final Interpolator interpolator = z ? t0 : u0;
        float durationScale = Build.VERSION.SDK_INT >= 33 ? ValueAnimator.getDurationScale() : cn.x0();
        final float f = (j + j2) * (durationScale > 0.0f ? durationScale : 1.0f);
        float f2 = durationScale > 0.0f ? durationScale * 34.0f : f;
        TimeAnimator timeAnimator2 = new TimeAnimator();
        final float[] fArr = new float[1];
        final float f3 = f2;
        timeAnimator2.setTimeListener(new TimeAnimator.TimeListener(fArr, f, f3, j, j2, interpolator) { // from class: d00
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
                o00 o00Var = o00.this;
                if (o00Var.c0 != timeAnimator3) {
                    return;
                }
                float[] fArr2 = this.b;
                float min = Math.min(j4, this.d) + fArr2[0];
                float f4 = this.c;
                float min2 = Math.min(f4, min);
                fArr2[0] = min2;
                o00Var.b0 = this.g.getInterpolation(igf.a((((min2 / f4) * (j5 + j6)) - j5) / j6, 0.0f, 1.0f));
                if (fArr2[0] >= f4) {
                    o00Var.c0 = null;
                    o00Var.Z = false;
                    timeAnimator3.cancel();
                }
                o00Var.q();
            }
        });
        this.c0 = timeAnimator2;
        timeAnimator2.start();
    }

    public final void y() {
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            int i = (Build.VERSION.SDK_INT >= 30 || !this.O) ? 48 : 16;
            boolean z = this.O;
            if (z && this.P) {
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
