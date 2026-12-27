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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class m00 extends Dialog {
    public static final DecelerateInterpolator t0 = new DecelerateInterpolator(1.5f);
    public static final eg4 u0 = new eg4((byte) 0);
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
    public rge V;
    public l00 W;
    public boolean X;
    public final c00 Y;
    public boolean Z;
    public final bqd a;
    public float a0;
    public final j00 b;
    public float b0;
    public final View c;
    public TimeAnimator c0;
    public b42 d;
    public float d0;
    public final da5 e;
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
    public s42 x;
    public AnimatorSet y;

    public m00(Context context, bqd bqdVar) {
        super(context, R.style.TransparentDialog);
        this.e = new da5();
        byte b = 0;
        ba baVar = new ba(new c00(this, b));
        this.f = baVar;
        this.h = true;
        this.n = (byte) 51;
        this.I = c93.h;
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
        this.a = bqdVar;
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
        e.setColorFilter(new PorterDuffColorFilter(fqd.u0(fqd.b5, bqdVar), PorterDuff.Mode.MULTIPLY));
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
        WeakHashMap weakHashMap = dme.a;
        vle.i(j00Var, l0Var);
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
            lk4.g(e, false);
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
        p51 p51Var;
        s42 s42Var;
        final l72 l72Var;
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
        if (this.N && (l72Var = (s42Var = (s42) this).F1) != null && s42Var.K1 == l72Var) {
            final pt0 pt0Var = new pt0(s42Var, (byte) 5);
            int i = l72Var.M;
            mze mzeVar = l72Var.j0;
            s42 s42Var2 = l72Var.d;
            AnimatorSet animatorSet = null;
            if (!l72Var.c0 && (wallettransaction = l72Var.d1) != null && l72Var.e1 == null && l72Var.f1 == null) {
                if (l72Var.g1) {
                    bwe bweVar = new bwe();
                    bweVar.setCurrentAccount(i);
                    e eVar = s42Var2.n1;
                    if (eVar != null && eVar.presentFragment(bweVar, false, true)) {
                        zze zzeVar = new zze(s42Var2.b, s42Var2.d, mzeVar.getDiamondView(), bweVar, l72Var.d1, new Runnable() { // from class: d72
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = b2;
                                pt0 pt0Var2 = pt0Var;
                                l72 l72Var2 = l72Var;
                                switch (b3) {
                                    case 0:
                                        if (!l72Var2.c0) {
                                            pt0Var2.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        if (!l72Var2.c0) {
                                            pt0Var2.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, s42Var2);
                        l72Var.f1 = zzeVar;
                        animatorSet = zzeVar.m;
                    }
                } else if (wallettransaction.localMessageId != 0) {
                    gxe diamondView = mzeVar.getDiamondView();
                    if (diamondView.f != null && diamondView.isShown() && diamondView.getAlpha() > 0.01f) {
                        e eVar2 = s42Var2.n1;
                        if (eVar2 instanceof qx1) {
                            qx1 qx1Var = (qx1) eVar2;
                            if (qx1Var.getCurrentAccount() == i) {
                                j = 0;
                                if (qx1Var.a() == l72Var.N.id && qx1Var.k4 == 0 && qx1Var.getFragmentView() != null && qx1Var.getFragmentView().isAttachedToWindow()) {
                                    vwe vweVar = new vwe(s42Var2.b, s42Var2.d, mzeVar.getDiamondView(), qx1Var, l72Var.d1, new Runnable() { // from class: d72
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b3 = b;
                                            pt0 pt0Var2 = pt0Var;
                                            l72 l72Var2 = l72Var;
                                            switch (b3) {
                                                case 0:
                                                    if (!l72Var2.c0) {
                                                        pt0Var2.run();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    if (!l72Var2.c0) {
                                                        pt0Var2.run();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    }, s42Var2);
                                    l72Var.e1 = vweVar;
                                    animatorSet = vweVar.m;
                                }
                                if (animatorSet != null) {
                                    s42Var.y = animatorSet;
                                    s42Var.H = (byte) 2;
                                    j2 = j;
                                    p51Var = p51.x;
                                    if (p51Var == null && p51Var.m && p51Var.s) {
                                        if (j2 > j) {
                                            p51Var.c((long) (j2 * 0.6f), wp7.g1().getBoolean("view_animations", true));
                                            return;
                                        } else {
                                            p51Var.b();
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
        b42 b42Var = this.d;
        if (b42Var != null) {
            arrayList.add(ObjectAnimator.ofFloat(b42Var, (Property<b42, Float>) View.TRANSLATION_Y, an.M(10.0f) + (b42Var != null ? b42Var.getMeasuredHeight() : 0)));
        }
        arrayList.add(ObjectAnimator.ofInt(this.f, sp.d, 0));
        this.y.playTogether(arrayList);
        j2 = 250;
        this.y.setDuration(250L);
        this.y.setInterpolator(c93.g);
        this.y.addListener(new g0(this, (byte) 16));
        q28.e().k(q28.l1, 512);
        this.y.start();
        p51Var = p51.x;
        if (p51Var == null) {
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

    public final boolean i(h8f h8fVar) {
        if (!this.O) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            return true;
        }
        e8f e8fVar = h8fVar.a;
        int i = e8fVar.f(8).d;
        r26 g = e8fVar.g(2);
        r26 f = e8fVar.f(519);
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
                lk4.g(e, true);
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
        b42 b42Var = this.d;
        if (b42Var == null) {
            return false;
        }
        if (!this.Q && (this.R != null || this.S || this.H == 1)) {
            return false;
        }
        int left = b42Var.getLeft();
        int i = this.w;
        if (f >= left + i && f <= this.d.getRight() - i) {
            float y = this.d.getY();
            s42 s42Var = (s42) this;
            s42Var.S();
            if (f2 >= y + s42Var.i3.u) {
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
        if (fqd.v0(null, fqd.m8, true) == -1) {
            j00Var.setSystemUiVisibility(j00Var.getSystemUiVisibility() | TLObject.FLAG_13);
        }
        this.d.setVisibility(4);
        j00Var.addView(this.d, 0, hyg.e(-1, -2, 80));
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
        s42 s42Var;
        g42 g42Var;
        g42 g42Var2;
        if (Build.VERSION.SDK_INT >= 30 || this.e0 >= 0 || this.W.g <= 0 || !this.O || !(((g42Var = (s42Var = (s42) this).K1) == null || g42Var.b()) && ((g42Var2 = s42Var.L1) == null || g42Var2.b()))) {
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
        if (s42Var.d == null) {
            return true;
        }
        g42 g42Var3 = s42Var.K1;
        if (g42Var3 == null || g42Var3.getImeMode() != 1) {
            s42Var.h1(false);
            return true;
        }
        s42Var.y3 = true;
        s42Var.d.requestLayout();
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
        ((s42) this).Q0();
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
            s42 s42Var = (s42) this;
            if (s42Var.d == null) {
                return;
            }
            g42 g42Var = s42Var.K1;
            if (g42Var == null || g42Var.getImeMode() != 1) {
                s42Var.h1(true);
            } else {
                s42Var.y3 = true;
                s42Var.d.requestLayout();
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
                m00Var.b0 = this.g.getInterpolation(lzg.a((((min2 / f4) * (j5 + j6)) - j5) / j6, 0.0f, 1.0f));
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
