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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class m00 extends Dialog {
    public static final DecelerateInterpolator t0 = new DecelerateInterpolator(1.5f);
    public static final fg4 u0 = new fg4((byte) 0);
    public byte H;
    public Interpolator I;
    public boolean J;
    public final d00 K;
    public final e00 L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public o1 R;
    public boolean S;
    public int T;
    public DialogInterface.OnDismissListener U;
    public die V;
    public l00 W;
    public boolean X;
    public final c00 Y;
    public boolean Z;
    public final krd a;
    public float a0;
    public final j00 b;
    public float b0;
    public final View c;
    public TimeAnimator c0;
    public c42 d;
    public float d0;
    public final ea5 e;
    public int e0;
    public final ba f;
    public int f0;
    public boolean g0;
    public final boolean h;
    public final c00 h0;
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
    public t42 x;
    public AnimatorSet y;

    public m00(Context context, krd krdVar) {
        super(context, R.style.TransparentDialog);
        this.e = new ea5();
        byte b = 0;
        ba baVar = new ba(new c00(this, b));
        this.f = baVar;
        this.h = true;
        this.n = (byte) 51;
        this.I = d93.h;
        d00 d00Var = new d00(this, new c00(this, (byte) 1), b);
        this.K = d00Var;
        this.M = true;
        this.N = true;
        this.W = l00.j;
        this.Y = new c00(this, (byte) 2);
        this.e0 = -1;
        this.h0 = new c00(this, (byte) 3);
        this.l0 = new Paint();
        this.m0 = new Rect();
        this.q0 = -1;
        this.s0 = new int[2];
        this.a = krdVar;
        Window window = getWindow();
        an.T(window);
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            window.addFlags(-2147483392);
        } else {
            window.addFlags(-2147417856);
        }
        Rect rect = new Rect();
        Drawable e = w50.e(context, R.drawable.sheet_shadow_round);
        this.r = e;
        e.setColorFilter(new PorterDuffColorFilter(ord.u0(ord.b5, krdVar), PorterDuff.Mode.MULTIPLY));
        e.getPadding(rect);
        this.w = rect.left;
        this.s = rect.top;
        j00 j00Var = new j00(this, context);
        this.b = j00Var;
        this.c = new View(context);
        j00Var.setClipChildren(false);
        j00Var.setClipToPadding(false);
        if (i >= 30) {
            j00Var.setSystemUiVisibility(1792);
        } else {
            j00Var.setSystemUiVisibility(1280);
        }
        baVar.setAlpha(0);
        l0 l0Var = new l0(this, (byte) 24);
        WeakHashMap weakHashMap = sne.a;
        kne.i(j00Var, l0Var);
        e00 e00Var = new e00(this, j00Var);
        this.L = e00Var;
        d00Var.H = e00Var;
        d00Var.I = j00Var;
        e00Var.d.add(d00Var);
        d00Var.L = true;
    }

    public abstract void c();

    public void d() {
        try {
            super.dismiss();
        } catch (Exception e) {
            mk4.g(e, false);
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
        q51 q51Var;
        t42 t42Var;
        final m72 m72Var;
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
        if (this.N && (m72Var = (t42Var = (t42) this).F1) != null && t42Var.K1 == m72Var) {
            final pt0 pt0Var = new pt0(t42Var, (byte) 5);
            int i = m72Var.M;
            b1f b1fVar = m72Var.j0;
            t42 t42Var2 = m72Var.d;
            AnimatorSet animatorSet = null;
            if (!m72Var.c0 && (wallettransaction = m72Var.d1) != null && m72Var.e1 == null && m72Var.f1 == null) {
                if (m72Var.g1) {
                    pxe pxeVar = new pxe();
                    pxeVar.setCurrentAccount(i);
                    e eVar = t42Var2.n1;
                    if (eVar != null && eVar.presentFragment(pxeVar, false, true)) {
                        o1f o1fVar = new o1f(t42Var2.b, t42Var2.d, b1fVar.getDiamondView(), pxeVar, m72Var.d1, new Runnable() { // from class: e72
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = b2;
                                pt0 pt0Var2 = pt0Var;
                                m72 m72Var2 = m72Var;
                                switch (b3) {
                                    case 0:
                                        if (!m72Var2.c0) {
                                            pt0Var2.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        if (!m72Var2.c0) {
                                            pt0Var2.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, t42Var2);
                        m72Var.f1 = o1fVar;
                        animatorSet = o1fVar.m;
                    }
                } else if (wallettransaction.localMessageId != 0) {
                    vye diamondView = b1fVar.getDiamondView();
                    if (diamondView.f != null && diamondView.isShown() && diamondView.getAlpha() > 0.01f) {
                        e eVar2 = t42Var2.n1;
                        if (eVar2 instanceof rx1) {
                            rx1 rx1Var = (rx1) eVar2;
                            if (rx1Var.getCurrentAccount() == i) {
                                j = 0;
                                if (rx1Var.a() == m72Var.N.id && rx1Var.k4 == 0 && rx1Var.getFragmentView() != null && rx1Var.getFragmentView().isAttachedToWindow()) {
                                    kye kyeVar = new kye(t42Var2.b, t42Var2.d, b1fVar.getDiamondView(), rx1Var, m72Var.d1, new Runnable() { // from class: e72
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b3 = b;
                                            pt0 pt0Var2 = pt0Var;
                                            m72 m72Var2 = m72Var;
                                            switch (b3) {
                                                case 0:
                                                    if (!m72Var2.c0) {
                                                        pt0Var2.run();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    if (!m72Var2.c0) {
                                                        pt0Var2.run();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    }, t42Var2);
                                    m72Var.e1 = kyeVar;
                                    animatorSet = kyeVar.m;
                                }
                                if (animatorSet != null) {
                                    t42Var.y = animatorSet;
                                    t42Var.H = (byte) 2;
                                    j2 = j;
                                    q51Var = q51.x;
                                    if (q51Var == null && q51Var.m && q51Var.s) {
                                        if (j2 > j) {
                                            q51Var.c((long) (j2 * 0.6f), kq7.g1().getBoolean("view_animations", true));
                                            return;
                                        } else {
                                            q51Var.b();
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
        c42 c42Var = this.d;
        if (c42Var != null) {
            arrayList.add(ObjectAnimator.ofFloat(c42Var, (Property<c42, Float>) View.TRANSLATION_Y, an.M(10.0f) + (c42Var != null ? c42Var.getMeasuredHeight() : 0)));
        }
        arrayList.add(ObjectAnimator.ofInt(this.f, sp.d, 0));
        this.y.playTogether(arrayList);
        j2 = 250;
        this.y.setDuration(250L);
        this.y.setInterpolator(d93.g);
        this.y.addListener(new g0(this, (byte) 16));
        e38.e().k(e38.l1, 512);
        this.y.start();
        q51Var = q51.x;
        if (q51Var == null) {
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
            j00 j00Var = this.b;
            float scaledTouchSlop = ViewConfiguration.get(j00Var.getContext()).getScaledTouchSlop();
            float rawX = motionEvent.getRawX() - this.n0;
            float rawY = motionEvent.getRawY() - this.o0;
            if ((rawY * rawY) + (rawX * rawX) <= scaledTouchSlop * scaledTouchSlop) {
                View findFocus = j00Var.findFocus();
                if (findFocus instanceof EditText) {
                    int[] iArr = this.s0;
                    findFocus.getLocationOnScreen(iArr);
                    float rawX2 = motionEvent.getRawX();
                    float rawY2 = motionEvent.getRawY();
                    if (rawX2 >= iArr[0] && rawX2 < findFocus.getWidth() + r1) {
                        if (rawY2 >= iArr[1] && rawY2 < findFocus.getHeight() + r1 && this.e0 >= 0) {
                            this.g0 = true;
                            c00 c00Var = this.h0;
                            an.r(c00Var);
                            an.i3(c00Var, 400L);
                        }
                    }
                }
            }
        }
        return dispatchTouchEvent;
    }

    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        int i = this.f.b;
        if (i <= 0 || f3 <= f || f4 <= f2 || an.n0) {
            return;
        }
        Paint paint = this.l0;
        paint.setColor(-16777216);
        paint.setAlpha(i);
        canvas.drawRect(f, f2, f3, f4, paint);
    }

    public final void f() {
        an.r(this.h0);
        this.e0 = -1;
        this.g0 = false;
    }

    public abstract boolean g(Rect rect);

    public abstract ArrayList h();

    public final boolean i(w9f w9fVar) {
        if (!this.O) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            return true;
        }
        t9f t9fVar = w9fVar.a;
        int i = t9fVar.f(8).d;
        t26 g = t9fVar.g(2);
        t26 f = t9fVar.f(519);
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
                if (inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0, new h00(this, this.f0)) || !r) {
                    return;
                }
                t();
            } catch (Exception e) {
                mk4.g(e, true);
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
        e00 e00Var = this.L;
        return e00Var != null && e00Var.c > 0;
    }

    public final boolean l() {
        return !m() && o();
    }

    public final boolean m() {
        return Math.min(this.j0, this.k0) >= an.M(600.0f);
    }

    public final boolean n(float f, float f2) {
        c42 c42Var = this.d;
        if (c42Var == null) {
            return false;
        }
        if (!this.Q && (this.R != null || this.S || this.H == 1)) {
            return false;
        }
        int left = c42Var.getLeft();
        int i = this.w;
        if (f >= left + i && f <= this.d.getRight() - i) {
            float y = this.d.getY();
            t42 t42Var = (t42) this;
            t42Var.S();
            if (f2 >= y + t42Var.i3.u) {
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
        j00 j00Var = this.b;
        setContentView(j00Var, layoutParams);
        if (ord.v0(null, ord.m8, true) == -1) {
            j00Var.setSystemUiVisibility(j00Var.getSystemUiVisibility() | TLObject.FLAG_13);
        }
        this.d.setVisibility(4);
        j00Var.addView(this.d, 0, tzg.e(-1, -2, 80));
        View view = this.c;
        view.setFocusable(true);
        view.setFocusableInTouchMode(true);
        view.setImportantForAccessibility(2);
        j00Var.addView(view, new FrameLayout.LayoutParams(0, 0));
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 51;
        attributes.dimAmount = 0.0f;
        attributes.flags &= -3;
        an.m(attributes);
        attributes.preferredRefreshRate = an.s;
        window.setAttributes(attributes);
        x();
    }

    public abstract void q();

    public final boolean r(boolean z) {
        t42 t42Var;
        h42 h42Var;
        h42 h42Var2;
        if (Build.VERSION.SDK_INT >= 30 || this.e0 >= 0 || this.W.g <= 0 || !this.O || !(((h42Var = (t42Var = (t42) this).K1) == null || h42Var.b()) && ((h42Var2 = t42Var.L1) == null || h42Var2.b()))) {
            return false;
        }
        this.e0 = 0;
        this.f0++;
        this.g0 = false;
        w(false, true);
        long j = z ? 2500L : 400L;
        c00 c00Var = this.h0;
        an.r(c00Var);
        an.i3(c00Var, j);
        if (t42Var.d == null) {
            return true;
        }
        h42 h42Var3 = t42Var.K1;
        if (h42Var3 == null || h42Var3.getImeMode() != 1) {
            t42Var.h1(false);
            return true;
        }
        t42Var.y3 = true;
        t42Var.d.requestLayout();
        return true;
    }

    public final void s() {
        this.W = l00.j;
        this.J = false;
        this.Z = false;
        TimeAnimator timeAnimator = this.c0;
        if (timeAnimator != null) {
            this.c0 = null;
            timeAnimator.cancel();
        }
        f();
        this.d0 = 0.0f;
        e00 e00Var = this.L;
        if (e00Var != null) {
            e00Var.c = 0;
        }
        this.X = false;
        c00 c00Var = this.Y;
        j00 j00Var = this.b;
        j00Var.removeCallbacks(c00Var);
        d00 d00Var = this.K;
        an.r(d00Var.y);
        d00Var.s = (byte) 1;
        d00Var.w = 0;
        d00Var.x = 0;
        d00Var.K = 0;
        d00Var.J = 0;
        d00Var.r = null;
        d00Var.k(null, false);
        ((t42) this).Q0();
        if (j00Var.isAttachedToWindow()) {
            j00Var.requestApplyInsets();
        }
    }

    @Override // android.app.Dialog
    public void show() {
        if (an.O1(getContext())) {
            super.show();
            x();
            s();
            this.Q = false;
            c();
            this.f.setAlpha(0);
            this.d.setTranslationY(Math.max(r0.getHeight(), this.b.getHeight()));
            o1 o1Var = this.R;
            if (o1Var != null) {
                an.r(o1Var);
            }
            this.T = 2;
            o1 o1Var2 = new o1(this, (byte) 3);
            this.R = o1Var2;
            an.i3(o1Var2, 150L);
        }
    }

    public final void t() {
        if (this.e0 >= 0) {
            f();
            w(true, false);
            t42 t42Var = (t42) this;
            if (t42Var.d == null) {
                return;
            }
            h42 h42Var = t42Var.K1;
            if (h42Var == null || h42Var.getImeMode() != 1) {
                t42Var.h1(true);
            } else {
                t42Var.y3 = true;
                t42Var.d.requestLayout();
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
        x();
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
            c00 c00Var = this.h0;
            an.r(c00Var);
            an.i3(c00Var, 400L);
        }
        an.J3(view);
    }

    public final void w(boolean z, boolean z2) {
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
        float durationScale = Build.VERSION.SDK_INT >= 33 ? ValueAnimator.getDurationScale() : an.x0();
        final float f = (j + j2) * (durationScale > 0.0f ? durationScale : 1.0f);
        float f2 = durationScale > 0.0f ? durationScale * 34.0f : f;
        TimeAnimator timeAnimator2 = new TimeAnimator();
        final float[] fArr = new float[1];
        final float f3 = f2;
        timeAnimator2.setTimeListener(new TimeAnimator.TimeListener(fArr, f, f3, j, j2, interpolator) { // from class: b00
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
                m00 m00Var = m00.this;
                if (m00Var.c0 != timeAnimator3) {
                    return;
                }
                float[] fArr2 = this.b;
                float min = Math.min(j4, this.d) + fArr2[0];
                float f4 = this.c;
                float min2 = Math.min(f4, min);
                fArr2[0] = min2;
                m00Var.b0 = this.g.getInterpolation(x0h.a((((min2 / f4) * (j5 + j6)) - j5) / j6, 0.0f, 1.0f));
                if (fArr2[0] >= f4) {
                    m00Var.c0 = null;
                    m00Var.Z = false;
                    timeAnimator3.cancel();
                }
                m00Var.q();
            }
        });
        this.c0 = timeAnimator2;
        timeAnimator2.start();
    }

    public final void x() {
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
