// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class hb2 extends g42 implements m28 {
    public static final int[] q0 = {1, 2, 16, 8, 256, 4, TLObject.FLAG_14, 32768};
    public final int M;
    public final uy9 N;
    public final zy9 O;
    public f0e P;
    public i94 Q;
    public boolean R;
    public boolean S;
    public int T;
    public jw9 U;
    public int V;
    public w66 W;
    public int a0;
    public int b0;
    public float c0;
    public boolean d0;
    public boolean e0;
    public ValueAnimator f0;
    public int g0;
    public final ya2 h0;
    public boolean i0;
    public int j0;
    public boolean k0;
    public int l0;
    public boolean m0;
    public float n0;
    public hj7 o0;
    public final ya2 p0;

    /* JADX WARN: Multi-variable type inference failed */
    public hb2(int i, s42 s42Var, bqd bqdVar, Context context) {
        super(s42Var, bqdVar, context);
        vv6 vv6Var = new vv6(this);
        this.b0 = -1;
        this.h0 = new ya2(this, (byte) 3);
        this.i0 = true;
        this.p0 = new ya2(this, (byte) 4);
        this.M = i;
        this.r = true;
        this.n = true;
        Object[] objArr = 0;
        uy9 uy9Var = new uy9(context, i, bqdVar, new ea7(this, bqdVar, false, (byte) 14));
        this.N = uy9Var;
        uy9Var.setAdaptiveLinkDialogs(false);
        uy9Var.setAllowTapAboveContent(false);
        addView(uy9Var, hyg.e(-1, -1, q28.D1));
        addView(uy9Var.getOverlayView(), hyg.e(-1, -1, q28.D1));
        a(uy9Var);
        uy9Var.K4();
        jx9 jx9Var = uy9Var.U3;
        if (jx9Var != null) {
            jx9Var.j();
        }
        setFocusable(true);
        setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            setDefaultFocusHighlightEnabled(false);
        }
        setBackground(null);
        setForeground(null);
        zy9 zy9Var = new zy9(context, vv6Var);
        this.O = zy9Var;
        zy9Var.setBackVisible(false);
        zy9Var.setTopGradientVisible(false);
        w0();
        addView(zy9Var, hyg.e(-1, -1, q28.D1));
        zy9Var.setClipChildren(false);
        setClipChildren(false);
        v0();
        x0();
        s0(false);
        getViewTreeObserver().addOnGlobalFocusChangeListener(new cb2(this, objArr == true ? 1 : 0));
    }

    private int getEmojiPanelHeight() {
        s42 s42Var = this.d;
        int J = s42Var.B2.J();
        if (J <= 0) {
            J = wp7.f1().getInt(s42Var.o() ? "kbd_height_land3" : "kbd_height", an.M(200.0f));
        }
        if (J <= 0) {
            J = an.M(200.0f);
        }
        return J + s42Var.W.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void p0(Context context, final String str, final ege egeVar, bqd bqdVar) {
        d01 h = dd9.h(1, bqdVar, context, true);
        LinearLayout j = dd9.j(context, 1);
        final String[] strArr = {str == null ? "" : str};
        ImageView imageView = new ImageView(context);
        imageView.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
        int M = an.M(8.0f);
        int i = fqd.A6;
        ShapeDrawable Z = fqd.Z(M, fqd.q1(0.05f, fqd.u0(i, bqdVar)));
        drd K = hrd.K(0.05f, i);
        imageView.setBackground(Z);
        hrd.j(imageView, Z, K, null, bqdVar);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(imageView, new FrameLayout.LayoutParams(-2, -2, 17));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.setFillViewport(true);
        horizontalScrollView.setVisibility(8);
        horizontalScrollView.addView(frameLayout, new FrameLayout.LayoutParams(-2, -2));
        j.addView(horizontalScrollView, hyg.t(-1, -2, 49, 12, 2, 12, 0));
        y71 g = uwb.g(24, bqdVar, context, true);
        final boolean[] zArr = {false};
        final boolean[] zArr2 = {false};
        iq0 iq0Var = new iq0((Object) strArr, (Object) horizontalScrollView, (Object) g, (Object) zArr2, (Object) new d(strArr, (byte) 29), (Object) imageView, (Object) bqdVar, (Object) new int[]{6}, (byte) 2);
        final p04 p04Var = new p04(context, oo6.M0(2131753961, null), true, false, -1, bqdVar);
        o04 o04Var = p04Var.d;
        o04Var.setImeOptions(6);
        o04Var.setMaxLines(5);
        int M2 = an.M(24.0f);
        int i2 = fqd.X5;
        ShapeDrawable Z2 = fqd.Z(M2, fqd.u0(i2, bqdVar));
        drd M3 = hrd.M(i2);
        p04Var.setBackground(Z2);
        hrd.j(p04Var, Z2, M3, null, bqdVar);
        p04Var.setText(strArr[0]);
        o04Var.addTextChangedListener(new f10(strArr, iq0Var, false, (byte) 3));
        j.addView(p04Var, hyg.t(-1, -2, 55, 12, 8, 12, 0));
        g.setText(oo6.M0(2131751277, null));
        j.addView(g, hyg.t(-1, 48, 55, 12, 12, 12, 12));
        iq0Var.run();
        h.Q = j;
        h.J0 = new DialogInterface.OnDismissListener() { // from class: va2
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                o04 o04Var2 = p04.this.d;
                o04Var2.clearFocus();
                an.x1(o04Var2);
                boolean[] zArr3 = zArr;
                if (zArr3[0] || zArr2[0]) {
                    return;
                }
                String[] strArr2 = strArr;
                if (TextUtils.equals(str, strArr2[0])) {
                    return;
                }
                zArr3[0] = true;
                egeVar.a(strArr2[0]);
            }
        };
        h.show();
        int i3 = fqd.U6;
        h.q0(i3);
        h.G(i3);
        g.setOnClickListener(new hj(g, zArr, egeVar, strArr, h, (byte) 6));
        an.i3(new wa2(p04Var, 0 == true ? 1 : 0), 200L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setListTopProgress(float f) {
        float f2 = 0.0f;
        if (this.d0) {
            f2 = (1.0f - Utilities.i(f, 1.0f, 0.0f)) * this.c0;
        }
        uy9 uy9Var = this.N;
        if (uy9Var.getTranslationY() != f2) {
            uy9Var.setTranslationY(f2);
            this.d.q1(this, 0);
            y0();
        }
    }

    @Override // g42
    public final void B() {
        this.N.removeCallbacks(this.h0);
        ValueAnimator valueAnimator = this.f0;
        if (valueAnimator != null) {
            this.f0 = null;
            valueAnimator.cancel();
        }
        this.d0 = false;
        setListTopProgress(1.0f);
        this.b0 = -1;
    }

    @Override // g42
    public final void C() {
        this.b0 = -1;
        f0e f0eVar = this.P;
        if (f0eVar != null) {
            f0eVar.b();
        }
        if (this.R) {
            i0(false);
        }
    }

    @Override // g42
    public final void E() {
        this.N.removeCallbacks(this.h0);
        ValueAnimator valueAnimator = this.f0;
        if (valueAnimator != null) {
            this.f0 = null;
            valueAnimator.cancel();
        }
        this.d0 = false;
        setListTopProgress(1.0f);
        this.b0 = -1;
    }

    @Override // g42
    public final void F(float f, float f2) {
        this.n0 = f2;
        this.g0++;
        f0(f);
        k0();
    }

    @Override // g42
    public final void G() {
        this.n0 = 0.0f;
        this.N.removeCallbacks(this.h0);
        if (this.f0 == null) {
            if (this.d0 && this.g0 == 0) {
                q0();
            } else {
                this.d0 = false;
                f0(1.0f);
            }
        }
        this.k0 = this.d.x0();
        k0();
        y0();
    }

    @Override // g42
    public final void H(boolean z) {
        this.k0 = z;
        s42 s42Var = this.d;
        int i = s42Var.e0;
        if (i < 0) {
            i = s42Var.W.g;
        }
        this.n0 = Math.max(0, i - s42Var.W.e) - s42Var.r3.a;
        int h0 = h0();
        int i2 = this.b0;
        uy9 uy9Var = this.N;
        float translationY = uy9Var.getChildCount() > 0 ? ((i2 < 0 || this.d0) ? h0 + uy9Var.getTranslationY() : i2) - h0 : 0.0f;
        this.c0 = translationY;
        this.e0 = z;
        this.d0 = translationY != 0.0f;
        ValueAnimator valueAnimator = this.f0;
        if (valueAnimator != null) {
            this.f0 = null;
            valueAnimator.cancel();
        }
        f0(z ? 0.0f : 1.0f);
        this.g0 = 0;
        if (this.d0) {
            ya2 ya2Var = this.h0;
            uy9Var.removeCallbacks(ya2Var);
            uy9Var.postOnAnimation(ya2Var);
        }
        k0();
        if (z && this.R && !this.S) {
            i0(false);
        }
        y0();
    }

    @Override // g42
    public final void L(int i, int i2) {
        int M;
        w66 w66Var;
        boolean z = this.k0;
        s42 s42Var = this.d;
        boolean x0 = s42Var.x0();
        this.k0 = x0;
        if (!x0 && z && (w66Var = this.W) != null) {
            w66Var.v();
            this.W = null;
        }
        if (this.k0 || this.T > an.M(20.0f)) {
            M = an.M(52.0f);
            s42Var.M = false;
        } else {
            M = (s42Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - an.M(52.0f);
            if (M < 0) {
                M = 0;
            }
            s42Var.M = true;
        }
        int currentActionBarHeight = a.getCurrentActionBarHeight() + s42Var.W.c + M;
        uy9 uy9Var = this.N;
        int v = dd9.v(110.0f, (this.k0 || this.T > 0) ? 0 : s42Var.W.e, (uy9Var.p3() || this.R || !s42Var.e2) ? 0 : an.M(62.0f)) + this.T;
        if (uy9Var.getPaddingTop() != currentActionBarHeight || uy9Var.getPaddingBottom() != v) {
            this.m0 = true;
            uy9Var.y1(0, currentActionBarHeight, 0, v);
            this.m0 = false;
        }
        y0();
    }

    @Override // g42
    public final void S() {
        this.b0 = -1;
    }

    @Override // g42
    public final void T(g42 g42Var) {
        this.d.j2.setTitle("");
        this.N.j3.O(false);
        s0(false);
        post(new ya2(this, (byte) 5));
    }

    @Override // g42
    public final void V() {
        this.N.E0(0);
    }

    @Override // g42
    public final boolean W(boolean z, int i, int i2, long j, boolean z2) {
        hh7 hh7Var;
        fx1 fx1Var;
        hma hmaVar;
        long j2;
        hh7 hh7Var2;
        du1 du1Var;
        s12 s12Var;
        du1 du1Var2;
        int i3 = this.M;
        boolean K4 = wp7.w1(i3).K4();
        byte b = 0;
        uy9 uy9Var = this.N;
        if (!K4 && !aee.h(i3).p() && a0a.d(uy9Var.w3, uy9Var.x3)) {
            fx9.z0(this.c, getContext(), new ab2(uy9Var, b), new ya2(this, (byte) 2));
            return false;
        }
        if (uy9Var.p3() && !uy9Var.r3()) {
            if (uy9Var.R3()) {
                boolean K42 = wp7.w1(i3).K4();
                s42 s42Var = this.d;
                if (K42) {
                    ArrayList e3 = uy9Var.e3();
                    if (!e3.isEmpty()) {
                        ArrayList G2 = uy9Var.G2();
                        ArrayList D2 = uy9Var.D2();
                        ArrayList a = zz9.a(i3, e3);
                        e eVar = s42Var.n1;
                        if (eVar instanceof qx1) {
                            qx1 qx1Var = (qx1) eVar;
                            hh7 hh7Var3 = qx1Var.K5;
                            hh7 hh7Var4 = qx1Var.q4;
                            fx1 fx1Var2 = qx1Var.I5;
                            long t7 = qx1Var.t7();
                            hmaVar = qx1Var.h7();
                            hh7Var = hh7Var4;
                            fx1Var = fx1Var2;
                            j2 = t7;
                            hh7Var2 = hh7Var3;
                        } else {
                            hh7Var = null;
                            fx1Var = null;
                            hmaVar = null;
                            j2 = 0;
                            hh7Var2 = null;
                        }
                        xoa.Q(k5.a(s42Var.Q2), e3, G2, D2, a, s42Var.k0(), hh7Var2, hh7Var, fx1Var, z, i, i2, hmaVar, j, j2, 0L);
                        e eVar2 = s42Var.n1;
                        if ((eVar2 instanceof qx1) && (du1Var = ((qx1) eVar2).e0) != null && (s12Var = du1Var.R3) != null) {
                            s12Var.o(null, z, i, i2, 0L);
                        }
                        s42Var.V(true);
                        return true;
                    }
                } else {
                    e eVar3 = s42Var.n1;
                    if ((eVar3 instanceof qx1) && (du1Var2 = ((qx1) eVar3).e0) != null) {
                        du1Var2.J1(a0a.g(uy9Var.w3), z, i, i2);
                        s42Var.V(true);
                        return true;
                    }
                }
            } else {
                zy9 zy9Var = this.O;
                if (zy9Var != null) {
                    zy9Var.setSendEnabled(uy9Var.R3());
                    return false;
                }
            }
        }
        return false;
    }

    @Override // g42
    public final boolean X() {
        return !this.N.p3();
    }

    @Override // g42
    public final boolean a0() {
        return false;
    }

    @Override // g42
    public final boolean b() {
        return true;
    }

    public final void d0(w66 w66Var, jn0 jn0Var, TL_iv.PageBlock pageBlock, int i, String str, int i2, w66 w66Var2) {
        w66Var.i(jn0Var != null && jn0Var.b.getClass() == pageBlock.getClass(), i, null, str, new wq1(this, jn0Var, pageBlock, w66Var2, (byte) 7));
        w66Var.B().a.setTypeface(an.r1("fonts/mw_bold.ttf"));
        w66Var.B().a.setTextSize(1, i2);
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.o5) {
            w0();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        uy9 uy9Var = this.N;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if ((this.d.n1 instanceof qx1) && uy9Var.v2() && m0()) {
                rw2.v(null, 2131745564, new w51(this.O, this.c), R.raw.contact_check, 36);
                return true;
            }
        } else if (!uy9Var.m3(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        i94 i94Var;
        uy9 uy9Var = this.N;
        iy9 iy9Var = uy9Var.y3;
        sod sodVar = uy9Var.z3;
        if (iy9Var.w() && sodVar.onTouchEvent(motionEvent)) {
            return true;
        }
        int height = (((!this.S || (i94Var = this.Q) == null) ? getHeight() - this.T : (int) i94Var.getY()) - an.M(60.0f)) - this.j0;
        if (motionEvent.getAction() == 0 && this.R && motionEvent.getY() < height) {
            i0(false);
        }
        if ((motionEvent.getAction() != 0 || (motionEvent.getY() > an.M(60.0f) && motionEvent.getY() < height)) && sodVar.b(motionEvent)) {
            motionEvent.setAction(3);
        }
        if (motionEvent.getY() >= height || !uy9Var.n3(motionEvent)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    public final void f0(float f) {
        if (this.f0 != null) {
            return;
        }
        if (!this.e0) {
            f = 1.0f - f;
        }
        setListTopProgress(f);
    }

    public final boolean g0() {
        final byte b = 1;
        uy9 uy9Var = this.N;
        if (uy9Var == null || !uy9Var.p3()) {
            return true;
        }
        final byte b2 = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
        String M0 = oo6.M0(2131753946, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = oo6.M0(2131753947, null);
        alertDialog$Builder.g(oo6.M0(2131751521, null), new ve(this) { // from class: ua2
            public final /* synthetic */ hb2 b;

            {
                this.b = this;
            }

            @Override // ve
            public final void o(df dfVar2, int i) {
                byte b3 = b;
                hb2 hb2Var = this.b;
                switch (b3) {
                    case 0:
                        hb2Var.m0();
                        hb2Var.d.dismiss();
                        break;
                    default:
                        hb2Var.d.dismiss();
                        break;
                }
            }
        });
        alertDialog$Builder.j(oo6.M0(2131745508, null), new ve(this) { // from class: ua2
            public final /* synthetic */ hb2 b;

            {
                this.b = this;
            }

            @Override // ve
            public final void o(df dfVar2, int i) {
                byte b3 = b2;
                hb2 hb2Var = this.b;
                switch (b3) {
                    case 0:
                        hb2Var.m0();
                        hb2Var.d.dismiss();
                        break;
                    default:
                        hb2Var.d.dismiss();
                        break;
                }
            }
        });
        alertDialog$Builder.c(-2);
        alertDialog$Builder.o();
        return false;
    }

    @Override // g42
    public int getCurrentItemTop() {
        uy9 uy9Var = this.N;
        if (uy9Var.getChildCount() <= 0) {
            int paddingTop = uy9Var.getPaddingTop();
            this.a0 = paddingTop;
            uy9Var.setTopGlowOffset(paddingTop);
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        boolean z = false;
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < uy9Var.getChildCount(); i2++) {
            View childAt = uy9Var.getChildAt(i2);
            int U = RecyclerView.U(childAt);
            if (U == 0) {
                z = true;
            }
            if (U >= 0 && childAt.getTop() < i) {
                i = childAt.getTop();
            }
        }
        if (i == Integer.MAX_VALUE) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        boolean z2 = this.d0;
        s42 s42Var = this.d;
        if (!z2 && uy9Var.getTranslationY() == 0.0f && !s42Var.k() && !s42Var.y3) {
            this.b0 = i;
        }
        int translationY = i + ((int) uy9Var.getTranslationY());
        uy9Var.setTopGlowOffset(Math.max(0, translationY));
        int i3 = translationY - s42Var.W.c;
        int M = an.M(7.0f);
        if (i3 < an.M(7.0f) || !z) {
            i3 = M;
        }
        this.a0 = i3;
        return i3;
    }

    @Override // g42
    public int getFirstOffset() {
        return an.M(56.0f) + getListTopPadding();
    }

    @Override // g42
    public int getImeMode() {
        return 1;
    }

    @Override // g42
    public int getListTopPadding() {
        int paddingTop = this.N.getPaddingTop();
        s42 s42Var = this.d;
        int i = paddingTop - s42Var.W.c;
        s42Var.getClass();
        return i - a.getCurrentActionBarHeight();
    }

    public hod getTextSelectionHelper() {
        return this.N.getTextSelectionHelper();
    }

    public final int h0() {
        uy9 uy9Var = this.N;
        if (uy9Var.getChildCount() <= 0) {
            return uy9Var.getPaddingTop();
        }
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < uy9Var.getChildCount(); i2++) {
            View childAt = uy9Var.getChildAt(i2);
            if (RecyclerView.U(childAt) >= 0 && childAt.getTop() < i) {
                i = childAt.getTop();
            }
        }
        return i == Integer.MAX_VALUE ? uy9Var.getPaddingTop() : i;
    }

    public final void i0(boolean z) {
        if (this.S) {
            this.S = false;
            i94 i94Var = this.Q;
            if (i94Var != null) {
                i94Var.r(false);
                if (!z) {
                    this.Q.y();
                }
            }
        }
        this.U = null;
        i94 i94Var2 = this.Q;
        if (i94Var2 != null) {
            i94Var2.setTranslationY(0.0f);
            this.Q.setVisibility(8);
        }
        this.R = false;
        this.T = 0;
        zy9 zy9Var = this.O;
        if (zy9Var != null) {
            zy9Var.setEmojiOpened(false);
        }
        s0(false);
        requestLayout();
    }

    @Override // g42
    public final void j(ArrayList arrayList) {
        uy9 uy9Var = this.N;
        arrayList.add(uy9Var);
        arrayList.add(uy9Var.getOverlayView());
    }

    public final /* synthetic */ void j0(ValueAnimator valueAnimator) {
        if (this.f0 == valueAnimator) {
            setListTopProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    @Override // g42
    public final boolean k() {
        return true;
    }

    public final void k0() {
        float f;
        float f2;
        int M = this.S ? an.M(245.0f) : this.T;
        i94 i94Var = this.Q;
        if (i94Var != null) {
            if (this.R) {
                f2 = (this.T - M) + (this.S ? this.n0 : 0.0f);
            } else {
                f2 = 0.0f;
            }
            i94Var.setTranslationY(f2);
        }
        zy9 zy9Var = this.O;
        if (zy9Var != null) {
            boolean z = this.R;
            if (z) {
                f = M;
            } else {
                f = (this.k0 || this.T > 0) ? 0 : this.d.W.e;
            }
            if (!z || this.S) {
                f -= this.n0;
            }
            zy9Var.getBottomContainer().animate().cancel();
            zy9Var.getBottomContainer().setTranslationY(-f);
            boolean z2 = this.R;
            float f3 = z2 ? M : 0.0f;
            if (!z2 || this.S) {
                f3 -= this.n0;
            }
            zy9Var.setBottomGradientTranslationY(-f3);
            if (this.l0 != this.j0) {
                ViewPropertyAnimator animate = zy9Var.getBottomInnerContainer().animate();
                this.l0 = this.j0;
                animate.translationY(-r1).setDuration(320L).setInterpolator(c93.h).start();
            }
        }
    }

    public final void l0(int i, int i2) {
        s42 s42Var = this.d;
        if (s42Var.n1 == null) {
            return;
        }
        s42 s42Var2 = new s42(getContext(), s42Var.n1, false, false, true, this.c);
        s42Var2.g3 = new eb2(this, s42Var2);
        s42Var2.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        s42Var2.X0(1, true);
        s42Var2.Z(i);
        s42Var2.y4 = new za2(this, s42Var2);
        s42Var2.c1 = new za2(this, s42Var2);
        s42Var2.b1 = new fb2(this, s42Var2);
        s42Var2.v0();
        if (i2 != 0) {
            s42Var2.I0(i2);
        }
        s42Var2.u(true, false);
        s42Var2.show();
    }

    public final boolean m0() {
        e eVar = this.d.n1;
        if (!(eVar instanceof qx1)) {
            return false;
        }
        qx1 qx1Var = (qx1) eVar;
        uy9 uy9Var = this.N;
        if (!uy9Var.v2()) {
            return false;
        }
        j6c n2 = uy9Var.n2();
        c57.e0(k5.a(this.M).a).V1(qx1Var.a(), qx1Var.U5(qx1Var.K5), "", null, null, null, null, 0L, false, false, n2);
        du1 du1Var = qx1Var.e0;
        if (du1Var == null) {
            return true;
        }
        du1Var.setRichDraftPreview(n2);
        return true;
    }

    public final jw9 n0() {
        uy9 uy9Var = this.N;
        jw9 focusedEditTextOrNull = uy9Var.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull == null) {
            jw9 jw9Var = this.U;
            return jw9Var != null ? jw9Var : uy9Var.U2();
        }
        this.U = focusedEditTextOrNull;
        this.V = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        return focusedEditTextOrNull;
    }

    public final int o0(jw9 jw9Var) {
        return (jw9Var != this.U || this.N.getFocusedEditTextOrNull() == jw9Var) ? Math.max(0, jw9Var.getSelectionEnd()) : Math.min(this.V, jw9Var.length());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        q28.f(this.M).b(this, q28.o5);
        w0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q28.f(this.M).n(this, q28.o5);
    }

    public final void q0() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new uu1(this, (byte) 8));
        ofFloat.addListener(new k01(this, (byte) 24));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(c93.h);
        this.f0 = ofFloat;
        ofFloat.start();
    }

    @Override // g42
    public final int r() {
        return 0;
    }

    public final void r0() {
        boolean z = this.R;
        s42 s42Var = this.d;
        uy9 uy9Var = this.N;
        if (z) {
            jw9 U2 = uy9Var.U2();
            if (U2 != null) {
                U2.P();
                s42Var.v(U2);
            }
            i0(true);
            return;
        }
        if (this.Q == null) {
            i94 i94Var = new i94(s42Var.n1, true, false, false, getContext(), true, null, s42Var.B2, true, this.c, false, false);
            this.Q = i94Var;
            i94Var.setVisibility(8);
            i94 i94Var2 = this.Q;
            i94Var2.z2 = false;
            i94Var2.setBottomInset(s42Var.W.e);
            View view = this.Q.w;
            if (view != null) {
                view.setVisibility(8);
            }
            this.Q.setDelegate(new gb2(this));
            addView(this.Q, hyg.e(-1, getEmojiPanelHeight(), 87));
        }
        int emojiPanelHeight = getEmojiPanelHeight();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Q.getLayoutParams();
        layoutParams.height = emojiPanelHeight;
        this.Q.setLayoutParams(layoutParams);
        this.Q.setTranslationY(0.0f);
        this.Q.setVisibility(0);
        this.R = true;
        this.T = emojiPanelHeight;
        jw9 U22 = uy9Var.U2();
        if (U22 != null) {
            s42Var.j(U22);
        }
        zy9 zy9Var = this.O;
        if (zy9Var != null) {
            zy9Var.setEmojiOpened(true);
        }
        s0(false);
        requestLayout();
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.m0) {
            return;
        }
        super.requestLayout();
    }

    @Override // g42
    public final boolean s() {
        boolean z = this.S;
        if (z) {
            if (z) {
                this.S = false;
                i94 i94Var = this.Q;
                if (i94Var != null) {
                    i94Var.r(false);
                    this.Q.y();
                }
                k0();
                return false;
            }
        } else {
            if (this.R) {
                i0(false);
                return false;
            }
            if (!this.N.K2() && !g0()) {
                return true;
            }
        }
        return false;
    }

    public final void s0(boolean z) {
        int i = 0;
        boolean z2 = this.N.p3() || this.R;
        s42 s42Var = this.d;
        m32 m32Var = s42Var.E2;
        if (s42Var.z4 != z2) {
            s42Var.z4 = z2;
            if (s42Var.e2) {
                m32Var.animate().cancel();
                if (!z2) {
                    m32Var.setVisibility(0);
                }
                if (z) {
                    m32Var.animate().alpha(z2 ? 0.0f : 1.0f).translationY(z2 ? an.M(48.0f) : 0.0f).setDuration(180L).withEndAction(new c32(s42Var, z2, (byte) 2)).start();
                } else {
                    m32Var.setAlpha(z2 ? 0.0f : 1.0f);
                    m32Var.setTranslationY(z2 ? an.M(48.0f) : 0.0f);
                    m32Var.setVisibility(z2 ? 4 : 0);
                }
            }
        }
        if (!z2 && !s42Var.V0 && s42Var.e2) {
            i = an.M(62.0f);
        }
        this.j0 = i;
        k0();
        if (this.i0 == z2) {
            this.i0 = !z2;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        invalidate();
    }

    public final void t0() {
        int i = 0;
        if (!(this.N.p3() || this.R)) {
            s42 s42Var = this.d;
            if (!s42Var.V0 && s42Var.e2) {
                i = an.M(62.0f);
            }
        }
        if (this.j0 != i) {
            this.j0 = i;
            k0();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01b9 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u0() {
        int i;
        boolean z;
        boolean z2;
        int max;
        int max2;
        int i2;
        uy9 uy9Var = this.N;
        hod textSelectionHelper = uy9Var.getTextSelectionHelper();
        zy9 zy9Var = this.O;
        if (zy9Var == null || textSelectionHelper == null || !textSelectionHelper.w()) {
            return;
        }
        int[] M4 = uy9Var.M4();
        zy9Var.setQuoteState(M4 != null && uy9Var.M3(M4[0], M4[1]));
        boolean Q3 = uy9Var.Q3();
        int[] iArr = q0;
        if (Q3) {
            hod textSelectionHelper2 = uy9Var.getTextSelectionHelper();
            int i3 = textSelectionHelper2.p0;
            int i4 = textSelectionHelper2.q0;
            int i5 = textSelectionHelper2.t0;
            int i6 = textSelectionHelper2.r0;
            int i7 = textSelectionHelper2.u0;
            int i8 = 0;
            for (int i9 = 0; i9 < 8; i9++) {
                int i10 = iArr[i9];
                if (this.N.P3(i10, i3, i4, i6, i5, i7)) {
                    i8 |= i10;
                }
            }
            boolean z3 = i4 == i5;
            jw9 Z4 = z3 ? uy9Var.Z4(i3, i4) : null;
            int max3 = Math.max(0, Math.min(i6, i7));
            int max4 = Z4 == null ? 0 : Math.max(0, Math.min(Math.max(i6, i7), Z4.length()));
            this.O.c(i8, Z4 != null && max3 < max4 && s2a.h(Z4.getText(), max3, max4), Z4 != null && max3 < max4 && s2a.g(Z4.getText(), max3, max4), z3, uy9Var.p2(), true);
            return;
        }
        if (uy9Var.B3()) {
            hod textSelectionHelper3 = uy9Var.getTextSelectionHelper();
            jw9 x2 = uy9Var.x2(textSelectionHelper3.p0);
            int i11 = textSelectionHelper3.r0;
            int i12 = textSelectionHelper3.u0;
            if (x2 == null) {
                max2 = 0;
                max = 0;
            } else {
                max = Math.max(0, Math.min(Math.min(i11, i12), x2.length()));
                max2 = Math.max(0, Math.min(Math.max(i11, i12), x2.length()));
            }
            if (x2 == null || max >= max2) {
                i2 = 0;
            } else {
                int i13 = 0;
                for (int i14 = 0; i14 < 8; i14++) {
                    int i15 = iArr[i14];
                    if ((x2.c(max, max2) & i15) != 0) {
                        i13 |= i15;
                    }
                }
                i2 = i13;
            }
            this.O.c(i2, x2 != null && max < max2 && s2a.h(x2.getText(), max, max2), x2 != null && max < max2 && s2a.g(x2.getText(), max, max2), true, uy9Var.p2(), true);
            return;
        }
        int i16 = textSelectionHelper.p0;
        int i17 = textSelectionHelper.s0;
        int i18 = textSelectionHelper.r0;
        int i19 = textSelectionHelper.u0;
        boolean z4 = i16 >= 0 && i17 >= 0 && i17 >= i16 && i17 < uy9Var.A4.size();
        if (z4) {
            int i20 = 0;
            int i21 = 0;
            while (i20 < 8) {
                int i22 = iArr[i20];
                int i23 = i19;
                if (this.N.O3(i22, i16, i18, i17, i23)) {
                    i21 |= i22;
                }
                i20++;
                i19 = i23;
            }
            i = i21;
        } else {
            i = 0;
        }
        int i24 = i19;
        if (z4) {
            Editable S4 = uy9Var.S4(i16, i18, i17, i24);
            if (S4 == null ? false : s2a.h(S4, Math.max(0, Math.min(i18, i24)), Math.max(i18, i24))) {
                z = true;
                if (z4) {
                    Editable S42 = uy9Var.S4(i16, i18, i17, i24);
                    if (S42 == null ? false : s2a.g(S42, Math.max(0, Math.min(i18, i24)), Math.max(i18, i24))) {
                        z2 = true;
                        this.O.c(i, z, z2, !z4 && i16 == i17, uy9Var.p2(), !uy9Var.N3());
                    }
                }
                z2 = false;
                if (z4) {
                }
                this.O.c(i, z, z2, !z4 && i16 == i17, uy9Var.p2(), !uy9Var.N3());
            }
        }
        z = false;
        if (z4) {
        }
        z2 = false;
        if (z4) {
        }
        this.O.c(i, z, z2, !z4 && i16 == i17, uy9Var.p2(), !uy9Var.N3());
    }

    public final void v0() {
        zy9 zy9Var = this.O;
        if (zy9Var != null) {
            uy9 uy9Var = this.N;
            boolean v2 = uy9Var.v2();
            jx9 jx9Var = uy9Var.U3;
            boolean z = (jx9Var == null || jx9Var.c.isEmpty()) ? false : true;
            ImageView imageView = zy9Var.r;
            ImageView imageView2 = zy9Var.n;
            imageView2.setEnabled(v2);
            imageView2.setAlpha(v2 ? 1.0f : 0.35f);
            imageView.setEnabled(z);
            imageView.setAlpha(z ? 1.0f : 0.35f);
        }
    }

    @Override // g42
    public final void w() {
        hj7 hj7Var = this.o0;
        if (hj7Var != null) {
            hj7Var.g();
            this.o0 = null;
        }
        f0e f0eVar = this.P;
        if (f0eVar != null) {
            f0eVar.b();
        }
        uy9 uy9Var = this.N;
        if (uy9Var != null) {
            uy9Var.A2();
        }
        i94 i94Var = this.Q;
        if (i94Var != null) {
            i94Var.z();
        }
    }

    public final void w0() {
        zy9 zy9Var = this.O;
        if (zy9Var != null) {
            int i = this.M;
            boolean z = false;
            boolean z2 = (wp7.w1(i).K4() || aee.h(i).p()) ? false : true;
            y12 sendButton = zy9Var.getSendButton();
            if (z2) {
                uy9 uy9Var = this.N;
                if (a0a.d(uy9Var.w3, uy9Var.x3)) {
                    z = true;
                }
            }
            sendButton.setLocked(z);
            zy9Var.setPremiumLocked(z2);
        }
    }

    @Override // g42
    public final boolean x() {
        uy9 uy9Var = this.N;
        if (uy9Var == null) {
            return false;
        }
        uy9Var.A2();
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0068, code lost:
    
        if ((r7 instanceof org.telegram.tgnet.tl.TL_iv.pageBlockPullquote) == false) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x0() {
        jn0 V2;
        zy9 zy9Var = this.O;
        if (zy9Var == null) {
            return;
        }
        uy9 uy9Var = this.N;
        hod textSelectionHelper = uy9Var.getTextSelectionHelper();
        if (textSelectionHelper == null || !textSelectionHelper.w()) {
            V2 = uy9Var.V2();
        } else {
            int i = textSelectionHelper.p0;
            V2 = i == textSelectionHelper.s0 ? uy9Var.J4(i) : null;
        }
        int i2 = 4;
        int i3 = 0;
        if (uy9Var.W2() == null) {
            if (V2 != null) {
                if (!V2.a() && !V2.b() && !V2.c()) {
                    TL_iv.PageBlock pageBlock = V2.b;
                    if (!(pageBlock instanceof TL_iv.pageBlockDetails)) {
                        if (!(pageBlock instanceof TL_iv.pageBlockTable)) {
                            if (pageBlock instanceof TL_iv.pageBlockMath) {
                                i2 = 7;
                            } else {
                                if (!uy9.H3(pageBlock)) {
                                    TL_iv.PageBlock pageBlock2 = V2.b;
                                    if (!(pageBlock2 instanceof TL_iv.pageBlockParagraph)) {
                                        if (!(pageBlock2 instanceof TL_iv.pageBlockPreformatted)) {
                                            if (!(pageBlock2 instanceof TL_iv.pageBlockBlockquote)) {
                                            }
                                        }
                                    }
                                }
                                i2 = 1;
                            }
                        }
                    }
                }
                i2 = 2;
            }
            i2 = 0;
        }
        if (V2 != null) {
            if (i2 == 1) {
                TL_iv.PageBlock pageBlock3 = V2.b;
                if (pageBlock3 instanceof TL_iv.pageBlockHeading1) {
                    i3 = R.drawable.iv_h1;
                } else if (pageBlock3 instanceof TL_iv.pageBlockHeading2) {
                    i3 = R.drawable.iv_h2;
                } else if (pageBlock3 instanceof TL_iv.pageBlockHeading3) {
                    i3 = R.drawable.iv_h3;
                } else if (pageBlock3 instanceof TL_iv.pageBlockHeading4) {
                    i3 = R.drawable.iv_h4;
                } else if (pageBlock3 instanceof TL_iv.pageBlockHeading5) {
                    i3 = R.drawable.iv_h5;
                } else if (pageBlock3 instanceof TL_iv.pageBlockHeading6) {
                    i3 = R.drawable.iv_h6;
                } else if (pageBlock3 instanceof TL_iv.pageBlockPreformatted) {
                    i3 = R.drawable.iv_code;
                } else if (pageBlock3 instanceof TL_iv.pageBlockBlockquote) {
                    i3 = R.drawable.iv_quote;
                } else if (pageBlock3 instanceof TL_iv.pageBlockPullquote) {
                    i3 = R.drawable.iv_pullquote;
                } else if (pageBlock3 instanceof TL_iv.pageBlockFooter) {
                    i3 = R.drawable.iv_footer;
                }
            } else if (i2 == 2) {
                if (V2.a()) {
                    i3 = R.drawable.iv_todo;
                } else if (V2.c()) {
                    i3 = R.drawable.iv_ordered_list;
                }
            }
        }
        zy9Var.d(i2, i3);
    }

    public final void y0() {
        zy9 zy9Var = this.O;
        if (zy9Var == null) {
            return;
        }
        s42 s42Var = this.d;
        int i = s42Var.W.c;
        s42Var.getClass();
        zy9Var.setTopButtonsOffset((((a.getCurrentActionBarHeight() - an.M(44.0f)) / 2) + i) - an.M(8.0f));
        zy9Var.setTopButtonsTranslationY(Math.max(0, (h0() + ((int) this.N.getTranslationY())) - r1));
    }

    @Override // g42
    public final boolean z() {
        return g0();
    }
}
