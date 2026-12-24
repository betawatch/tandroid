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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class qb2 extends o42 implements f38 {
    public static final int[] q0 = {1, 2, 16, 8, 256, 4, TLObject.FLAG_14, 32768};
    public final int M;
    public final b0a N;
    public final g0a O;
    public oic P;
    public p94 Q;
    public boolean R;
    public boolean S;
    public int T;
    public px9 U;
    public int V;
    public g76 W;
    public int a0;
    public int b0;
    public float c0;
    public boolean d0;
    public boolean e0;
    public ValueAnimator f0;
    public int g0;
    public final gb2 h0;
    public boolean i0;
    public int j0;
    public boolean k0;
    public int l0;
    public boolean m0;
    public float n0;
    public fk7 o0;
    public final gb2 p0;

    /* JADX WARN: Multi-variable type inference failed */
    public qb2(int i, a52 a52Var, h8c h8cVar, Context context) {
        super(a52Var, h8cVar, context);
        mb2 mb2Var = new mb2(this);
        this.b0 = -1;
        this.h0 = new gb2(this, (byte) 3);
        this.i0 = true;
        this.p0 = new gb2(this, (byte) 4);
        this.M = i;
        this.r = true;
        this.n = true;
        Object[] objArr = 0;
        b0a b0aVar = new b0a(context, i, h8cVar, new ab7(this, h8cVar, false, (byte) 14));
        this.N = b0aVar;
        b0aVar.setAdaptiveLinkDialogs(false);
        b0aVar.setAllowTapAboveContent(false);
        addView(b0aVar, mgf.e(-1, -1, j38.D1));
        addView(b0aVar.getOverlayView(), mgf.e(-1, -1, j38.D1));
        a(b0aVar);
        b0aVar.J4();
        py9 py9Var = b0aVar.U3;
        if (py9Var != null) {
            py9Var.j();
        }
        setFocusable(true);
        setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            setDefaultFocusHighlightEnabled(false);
        }
        setBackground(null);
        setForeground(null);
        g0a g0aVar = new g0a(context, mb2Var);
        this.O = g0aVar;
        g0aVar.setBackVisible(false);
        g0aVar.setTopGradientVisible(false);
        w0();
        addView(g0aVar, mgf.e(-1, -1, j38.D1));
        g0aVar.setClipChildren(false);
        setClipChildren(false);
        u0();
        x0();
        r0(false);
        getViewTreeObserver().addOnGlobalFocusChangeListener(new kb2(this, objArr == true ? 1 : 0));
    }

    private int getEmojiPanelHeight() {
        a52 a52Var = this.d;
        int J = a52Var.B2.J();
        if (J <= 0) {
            J = pq7.e1().getInt(a52Var.o() ? "kbd_height_land3" : "kbd_height", cn.M(200.0f));
        }
        if (J <= 0) {
            J = cn.M(200.0f);
        }
        return J + a52Var.W.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void o0(Context context, final String str, final kyc kycVar, h8c h8cVar) {
        i01 h = dg9.h(1, h8cVar, context, true);
        LinearLayout j = dg9.j(context, 1);
        final String[] strArr = {str == null ? "" : str};
        ImageView imageView = new ImageView(context);
        imageView.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
        int M = cn.M(8.0f);
        int i = l8c.A6;
        ShapeDrawable Z = l8c.Z(M, l8c.q1(0.05f, l8c.u0(i, h8cVar)));
        j9c K = n9c.K(0.05f, i);
        imageView.setBackground(Z);
        n9c.j(imageView, Z, K, null, h8cVar);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(imageView, new FrameLayout.LayoutParams(-2, -2, 17));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.setFillViewport(true);
        horizontalScrollView.setVisibility(8);
        horizontalScrollView.addView(frameLayout, new FrameLayout.LayoutParams(-2, -2));
        j.addView(horizontalScrollView, mgf.t(-1, -2, 49, 12, 2, 12, 0));
        f81 g = xyb.g(24, h8cVar, context, true);
        final boolean[] zArr = {false};
        final boolean[] zArr2 = {false};
        mq0 mq0Var = new mq0((Object) strArr, (Object) horizontalScrollView, (Object) g, (Object) zArr2, (Object) new c(strArr, (byte) 29), (Object) imageView, (Object) h8cVar, (Object) new int[]{6}, (byte) 2);
        final v04 v04Var = new v04(context, xo6.M0(2131753961, null), true, false, -1, h8cVar);
        u04 u04Var = v04Var.d;
        u04Var.setImeOptions(6);
        u04Var.setMaxLines(5);
        int M2 = cn.M(24.0f);
        int i2 = l8c.X5;
        ShapeDrawable Z2 = l8c.Z(M2, l8c.u0(i2, h8cVar));
        j9c M3 = n9c.M(i2);
        v04Var.setBackground(Z2);
        n9c.j(v04Var, Z2, M3, null, h8cVar);
        v04Var.setText(strArr[0]);
        u04Var.addTextChangedListener(new h10(strArr, mq0Var, false, (byte) 3));
        j.addView(v04Var, mgf.t(-1, -2, 55, 12, 8, 12, 0));
        g.setText(xo6.M0(2131751277, null));
        j.addView(g, mgf.t(-1, 48, 55, 12, 12, 12, 12));
        mq0Var.run();
        h.Q = j;
        h.J0 = new DialogInterface.OnDismissListener() { // from class: db2
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                u04 u04Var2 = v04.this.d;
                u04Var2.clearFocus();
                cn.x1(u04Var2);
                boolean[] zArr3 = zArr;
                if (zArr3[0] || zArr2[0]) {
                    return;
                }
                String[] strArr2 = strArr;
                if (TextUtils.equals(str, strArr2[0])) {
                    return;
                }
                zArr3[0] = true;
                kycVar.a(strArr2[0]);
            }
        };
        h.show();
        int i3 = l8c.U6;
        h.p0(i3);
        h.H(i3);
        g.setOnClickListener(new ij(g, zArr, kycVar, strArr, h, (byte) 6));
        cn.h3(new eb2(v04Var, 0 == true ? 1 : 0), 200L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setListTopProgress(float f) {
        float f2 = 0.0f;
        if (this.d0) {
            f2 = (1.0f - Utilities.i(f, 1.0f, 0.0f)) * this.c0;
        }
        b0a b0aVar = this.N;
        if (b0aVar.getTranslationY() != f2) {
            b0aVar.setTranslationY(f2);
            this.d.q1(this, 0);
            y0();
        }
    }

    @Override // o42
    public final boolean A() {
        return f0();
    }

    @Override // o42
    public final void C() {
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

    @Override // o42
    public final void D() {
        this.b0 = -1;
        oic oicVar = this.P;
        if (oicVar != null) {
            oicVar.b();
        }
        if (this.R) {
            h0(false);
        }
    }

    @Override // o42
    public final void F() {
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

    @Override // o42
    public final void G(float f, float f2) {
        this.n0 = f2;
        this.g0++;
        e0(f);
        j0();
    }

    @Override // o42
    public final void H() {
        this.n0 = 0.0f;
        this.N.removeCallbacks(this.h0);
        if (this.f0 == null) {
            if (this.d0 && this.g0 == 0) {
                p0();
            } else {
                this.d0 = false;
                e0(1.0f);
            }
        }
        this.k0 = this.d.x0();
        j0();
        y0();
    }

    @Override // o42
    public final void I(boolean z) {
        this.k0 = z;
        a52 a52Var = this.d;
        int i = a52Var.e0;
        if (i < 0) {
            i = a52Var.W.g;
        }
        this.n0 = Math.max(0, i - a52Var.W.e) - a52Var.r3.a;
        int g0 = g0();
        int i2 = this.b0;
        b0a b0aVar = this.N;
        float translationY = b0aVar.getChildCount() > 0 ? ((i2 < 0 || this.d0) ? g0 + b0aVar.getTranslationY() : i2) - g0 : 0.0f;
        this.c0 = translationY;
        this.e0 = z;
        this.d0 = translationY != 0.0f;
        ValueAnimator valueAnimator = this.f0;
        if (valueAnimator != null) {
            this.f0 = null;
            valueAnimator.cancel();
        }
        e0(z ? 0.0f : 1.0f);
        this.g0 = 0;
        if (this.d0) {
            gb2 gb2Var = this.h0;
            b0aVar.removeCallbacks(gb2Var);
            b0aVar.postOnAnimation(gb2Var);
        }
        j0();
        if (z && this.R && !this.S) {
            h0(false);
        }
        y0();
    }

    @Override // o42
    public final void M(int i, int i2) {
        int M;
        g76 g76Var;
        boolean z = this.k0;
        a52 a52Var = this.d;
        boolean x0 = a52Var.x0();
        this.k0 = x0;
        if (!x0 && z && (g76Var = this.W) != null) {
            g76Var.v();
            this.W = null;
        }
        if (this.k0 || this.T > cn.M(20.0f)) {
            M = cn.M(52.0f);
            a52Var.M = false;
        } else {
            M = (a52Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - cn.M(52.0f);
            if (M < 0) {
                M = 0;
            }
            a52Var.M = true;
        }
        int currentActionBarHeight = a.getCurrentActionBarHeight() + a52Var.W.c + M;
        b0a b0aVar = this.N;
        int w = dg9.w(110.0f, (this.k0 || this.T > 0) ? 0 : a52Var.W.e, (b0aVar.o3() || this.R || !a52Var.e2) ? 0 : cn.M(62.0f)) + this.T;
        if (b0aVar.getPaddingTop() != currentActionBarHeight || b0aVar.getPaddingBottom() != w) {
            this.m0 = true;
            b0aVar.y1(0, currentActionBarHeight, 0, w);
            this.m0 = false;
        }
        y0();
    }

    @Override // o42
    public final void S() {
        this.b0 = -1;
    }

    @Override // o42
    public final void T(o42 o42Var) {
        this.d.j2.setTitle("");
        this.N.j3.O(false);
        r0(false);
        post(new gb2(this, (byte) 5));
    }

    @Override // o42
    public final void V() {
        this.N.E0(0);
    }

    @Override // o42
    public final boolean W(boolean z, int i, int i2, long j, boolean z2) {
        fi7 fi7Var;
        nx1 nx1Var;
        pna pnaVar;
        long j2;
        fi7 fi7Var2;
        lu1 lu1Var;
        a22 a22Var;
        lu1 lu1Var2;
        int i3 = this.M;
        boolean I4 = pq7.v1(i3).I4();
        byte b = 0;
        b0a b0aVar = this.N;
        if (!I4 && !hwc.h(i3).p() && g1a.d(b0aVar.w3, b0aVar.x3)) {
            ly9.z0(this.c, getContext(), new ib2(b0aVar, b), new gb2(this, (byte) 2));
            return false;
        }
        if (b0aVar.o3() && !b0aVar.q3()) {
            if (b0aVar.Q3()) {
                boolean I42 = pq7.v1(i3).I4();
                a52 a52Var = this.d;
                if (I42) {
                    ArrayList d3 = b0aVar.d3();
                    if (!d3.isEmpty()) {
                        ArrayList F2 = b0aVar.F2();
                        ArrayList C2 = b0aVar.C2();
                        ArrayList a = f1a.a(i3, d3);
                        e eVar = a52Var.n1;
                        if (eVar instanceof yx1) {
                            yx1 yx1Var = (yx1) eVar;
                            fi7 fi7Var3 = yx1Var.J5;
                            fi7 fi7Var4 = yx1Var.q4;
                            nx1 nx1Var2 = yx1Var.H5;
                            long q7 = yx1Var.q7();
                            pnaVar = yx1Var.e7();
                            fi7Var = fi7Var4;
                            nx1Var = nx1Var2;
                            j2 = q7;
                            fi7Var2 = fi7Var3;
                        } else {
                            fi7Var = null;
                            nx1Var = null;
                            pnaVar = null;
                            j2 = 0;
                            fi7Var2 = null;
                        }
                        eqa.Q(k5.a(a52Var.Q2), d3, F2, C2, a, a52Var.j0(), fi7Var2, fi7Var, nx1Var, z, i, i2, pnaVar, j, j2, 0L);
                        e eVar2 = a52Var.n1;
                        if ((eVar2 instanceof yx1) && (lu1Var = ((yx1) eVar2).e0) != null && (a22Var = lu1Var.R3) != null) {
                            a22Var.p(null, z, i, i2, 0L);
                        }
                        a52Var.V(true);
                        return true;
                    }
                } else {
                    e eVar3 = a52Var.n1;
                    if ((eVar3 instanceof yx1) && (lu1Var2 = ((yx1) eVar3).e0) != null) {
                        lu1Var2.J1(g1a.g(b0aVar.w3), z, i, i2);
                        a52Var.V(true);
                        return true;
                    }
                }
            } else {
                g0a g0aVar = this.O;
                if (g0aVar != null) {
                    g0aVar.setSendEnabled(b0aVar.Q3());
                    return false;
                }
            }
        }
        return false;
    }

    @Override // o42
    public final boolean X() {
        return !this.N.o3();
    }

    @Override // o42
    public final boolean a0() {
        return false;
    }

    @Override // o42
    public final boolean b() {
        return true;
    }

    public final void d0(g76 g76Var, nn0 nn0Var, TL_iv.PageBlock pageBlock, int i, String str, int i2, g76 g76Var2) {
        g76Var.i(nn0Var != null && nn0Var.b.getClass() == pageBlock.getClass(), i, null, str, new dr1(this, nn0Var, pageBlock, g76Var2, (byte) 7));
        g76Var.B().a.setTypeface(cn.r1("fonts/mw_bold.ttf"));
        g76Var.B().a.setTextSize(1, i2);
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.o5) {
            w0();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        b0a b0aVar = this.N;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if ((this.d.n1 instanceof yx1) && b0aVar.u2() && l0()) {
                ax2.v(null, 2131745561, new d61(this.O, this.c), R.raw.contact_check, 36);
                return true;
            }
        } else if (!b0aVar.l3(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        p94 p94Var;
        b0a b0aVar = this.N;
        pz9 pz9Var = b0aVar.y3;
        x6c x6cVar = b0aVar.z3;
        if (pz9Var.w() && x6cVar.onTouchEvent(motionEvent)) {
            return true;
        }
        int height = (((!this.S || (p94Var = this.Q) == null) ? getHeight() - this.T : (int) p94Var.getY()) - cn.M(60.0f)) - this.j0;
        if (motionEvent.getAction() == 0 && this.R && motionEvent.getY() < height) {
            h0(false);
        }
        if ((motionEvent.getAction() != 0 || (motionEvent.getY() > cn.M(60.0f) && motionEvent.getY() < height)) && x6cVar.b(motionEvent)) {
            motionEvent.setAction(3);
        }
        if (motionEvent.getY() >= height || !b0aVar.m3(motionEvent)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    public final void e0(float f) {
        if (this.f0 != null) {
            return;
        }
        if (!this.e0) {
            f = 1.0f - f;
        }
        setListTopProgress(f);
    }

    public final boolean f0() {
        final byte b = 1;
        b0a b0aVar = this.N;
        if (b0aVar == null || !b0aVar.o3()) {
            return true;
        }
        final byte b2 = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
        String M0 = xo6.M0(2131753946, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = xo6.M0(2131753947, null);
        alertDialog$Builder.g(xo6.M0(2131751521, null), new we(this) { // from class: cb2
            public final /* synthetic */ qb2 b;

            {
                this.b = this;
            }

            @Override // we
            public final void y(ef efVar2, int i) {
                byte b3 = b;
                qb2 qb2Var = this.b;
                switch (b3) {
                    case 0:
                        qb2Var.l0();
                        qb2Var.d.dismiss();
                        break;
                    default:
                        qb2Var.d.dismiss();
                        break;
                }
            }
        });
        alertDialog$Builder.j(xo6.M0(2131745505, null), new we(this) { // from class: cb2
            public final /* synthetic */ qb2 b;

            {
                this.b = this;
            }

            @Override // we
            public final void y(ef efVar2, int i) {
                byte b3 = b2;
                qb2 qb2Var = this.b;
                switch (b3) {
                    case 0:
                        qb2Var.l0();
                        qb2Var.d.dismiss();
                        break;
                    default:
                        qb2Var.d.dismiss();
                        break;
                }
            }
        });
        alertDialog$Builder.c(-2);
        alertDialog$Builder.o();
        return false;
    }

    public final int g0() {
        b0a b0aVar = this.N;
        if (b0aVar.getChildCount() <= 0) {
            return b0aVar.getPaddingTop();
        }
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < b0aVar.getChildCount(); i2++) {
            View childAt = b0aVar.getChildAt(i2);
            if (RecyclerView.U(childAt) >= 0 && childAt.getTop() < i) {
                i = childAt.getTop();
            }
        }
        return i == Integer.MAX_VALUE ? b0aVar.getPaddingTop() : i;
    }

    @Override // o42
    public int getCurrentItemTop() {
        b0a b0aVar = this.N;
        if (b0aVar.getChildCount() <= 0) {
            int paddingTop = b0aVar.getPaddingTop();
            this.a0 = paddingTop;
            b0aVar.setTopGlowOffset(paddingTop);
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        boolean z = false;
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < b0aVar.getChildCount(); i2++) {
            View childAt = b0aVar.getChildAt(i2);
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
        a52 a52Var = this.d;
        if (!z2 && b0aVar.getTranslationY() == 0.0f && !a52Var.k() && !a52Var.y3) {
            this.b0 = i;
        }
        int translationY = i + ((int) b0aVar.getTranslationY());
        b0aVar.setTopGlowOffset(Math.max(0, translationY));
        int i3 = translationY - a52Var.W.c;
        int M = cn.M(7.0f);
        if (i3 < cn.M(7.0f) || !z) {
            i3 = M;
        }
        this.a0 = i3;
        return i3;
    }

    @Override // o42
    public int getFirstOffset() {
        return cn.M(56.0f) + getListTopPadding();
    }

    @Override // o42
    public int getImeMode() {
        return 1;
    }

    @Override // o42
    public int getListTopPadding() {
        int paddingTop = this.N.getPaddingTop();
        a52 a52Var = this.d;
        int i = paddingTop - a52Var.W.c;
        a52Var.getClass();
        return i - a.getCurrentActionBarHeight();
    }

    public m6c getTextSelectionHelper() {
        return this.N.getTextSelectionHelper();
    }

    public final void h0(boolean z) {
        if (this.S) {
            this.S = false;
            p94 p94Var = this.Q;
            if (p94Var != null) {
                p94Var.r(false);
                if (!z) {
                    this.Q.z();
                }
            }
        }
        this.U = null;
        p94 p94Var2 = this.Q;
        if (p94Var2 != null) {
            p94Var2.setTranslationY(0.0f);
            this.Q.setVisibility(8);
        }
        this.R = false;
        this.T = 0;
        g0a g0aVar = this.O;
        if (g0aVar != null) {
            g0aVar.setEmojiOpened(false);
        }
        r0(false);
        requestLayout();
    }

    public final /* synthetic */ void i0(ValueAnimator valueAnimator) {
        if (this.f0 == valueAnimator) {
            setListTopProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    @Override // o42
    public final void j(ArrayList arrayList) {
        b0a b0aVar = this.N;
        arrayList.add(b0aVar);
        arrayList.add(b0aVar.getOverlayView());
    }

    public final void j0() {
        float f;
        float f2;
        int M = this.S ? cn.M(245.0f) : this.T;
        p94 p94Var = this.Q;
        if (p94Var != null) {
            if (this.R) {
                f2 = (this.T - M) + (this.S ? this.n0 : 0.0f);
            } else {
                f2 = 0.0f;
            }
            p94Var.setTranslationY(f2);
        }
        g0a g0aVar = this.O;
        if (g0aVar != null) {
            boolean z = this.R;
            if (z) {
                f = M;
            } else {
                f = (this.k0 || this.T > 0) ? 0 : this.d.W.e;
            }
            if (!z || this.S) {
                f -= this.n0;
            }
            g0aVar.getBottomContainer().animate().cancel();
            g0aVar.getBottomContainer().setTranslationY(-f);
            boolean z2 = this.R;
            float f3 = z2 ? M : 0.0f;
            if (!z2 || this.S) {
                f3 -= this.n0;
            }
            g0aVar.setBottomGradientTranslationY(-f3);
            if (this.l0 != this.j0) {
                ViewPropertyAnimator animate = g0aVar.getBottomInnerContainer().animate();
                this.l0 = this.j0;
                animate.translationY(-r1).setDuration(320L).setInterpolator(m93.h).start();
            }
        }
    }

    @Override // o42
    public final boolean k() {
        return true;
    }

    public final void k0(int i, int i2) {
        a52 a52Var = this.d;
        if (a52Var.n1 == null) {
            return;
        }
        a52 a52Var2 = new a52(getContext(), a52Var.n1, false, false, true, this.c);
        a52Var2.g3 = new nb2(this, a52Var2);
        a52Var2.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        a52Var2.X0(1, true);
        a52Var2.Z(i);
        a52Var2.y4 = new hb2(this, a52Var2);
        a52Var2.c1 = new hb2(this, a52Var2);
        a52Var2.b1 = new ob2(this, a52Var2);
        a52Var2.u0();
        if (i2 != 0) {
            a52Var2.I0(i2);
        }
        a52Var2.u(true, false);
        a52Var2.show();
    }

    public final boolean l0() {
        e eVar = this.d.n1;
        if (!(eVar instanceof yx1)) {
            return false;
        }
        yx1 yx1Var = (yx1) eVar;
        b0a b0aVar = this.N;
        if (!b0aVar.u2()) {
            return false;
        }
        TL_iv.RichMessage m2 = b0aVar.m2();
        x57.e0(k5.a(this.M).a).V1(yx1Var.a(), yx1Var.T5(yx1Var.J5), "", null, null, null, null, 0L, false, false, m2);
        lu1 lu1Var = yx1Var.e0;
        if (lu1Var == null) {
            return true;
        }
        lu1Var.setRichDraftPreview(m2);
        return true;
    }

    public final px9 m0() {
        b0a b0aVar = this.N;
        px9 focusedEditTextOrNull = b0aVar.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull == null) {
            px9 px9Var = this.U;
            return px9Var != null ? px9Var : b0aVar.T2();
        }
        this.U = focusedEditTextOrNull;
        this.V = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        return focusedEditTextOrNull;
    }

    public final int n0(px9 px9Var) {
        return (px9Var != this.U || this.N.getFocusedEditTextOrNull() == px9Var) ? Math.max(0, px9Var.getSelectionEnd()) : Math.min(this.V, px9Var.length());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        j38.f(this.M).b(this, j38.o5);
        w0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j38.f(this.M).n(this, j38.o5);
    }

    public final void p0() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new cv1(this, (byte) 8));
        ofFloat.addListener(new q01(this, (byte) 24));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(m93.h);
        this.f0 = ofFloat;
        ofFloat.start();
    }

    public final void q0() {
        boolean z = this.R;
        a52 a52Var = this.d;
        b0a b0aVar = this.N;
        if (z) {
            px9 T2 = b0aVar.T2();
            if (T2 != null) {
                T2.P();
                a52Var.v(T2);
            }
            h0(true);
            return;
        }
        if (this.Q == null) {
            p94 p94Var = new p94(a52Var.n1, true, false, false, getContext(), true, null, a52Var.B2, true, this.c, false, false);
            this.Q = p94Var;
            p94Var.setVisibility(8);
            p94 p94Var2 = this.Q;
            p94Var2.z2 = false;
            p94Var2.setBottomInset(a52Var.W.e);
            View view = this.Q.w;
            if (view != null) {
                view.setVisibility(8);
            }
            this.Q.setDelegate(new pb2(this));
            addView(this.Q, mgf.e(-1, getEmojiPanelHeight(), 87));
        }
        int emojiPanelHeight = getEmojiPanelHeight();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Q.getLayoutParams();
        layoutParams.height = emojiPanelHeight;
        this.Q.setLayoutParams(layoutParams);
        this.Q.setTranslationY(0.0f);
        this.Q.setVisibility(0);
        this.R = true;
        this.T = emojiPanelHeight;
        px9 T22 = b0aVar.T2();
        if (T22 != null) {
            a52Var.j(T22);
        }
        g0a g0aVar = this.O;
        if (g0aVar != null) {
            g0aVar.setEmojiOpened(true);
        }
        r0(false);
        requestLayout();
    }

    @Override // o42
    public final int r() {
        return 0;
    }

    public final void r0(boolean z) {
        int i = 0;
        boolean z2 = this.N.o3() || this.R;
        a52 a52Var = this.d;
        u32 u32Var = a52Var.E2;
        if (a52Var.z4 != z2) {
            a52Var.z4 = z2;
            if (a52Var.e2) {
                u32Var.animate().cancel();
                if (!z2) {
                    u32Var.setVisibility(0);
                }
                if (z) {
                    u32Var.animate().alpha(z2 ? 0.0f : 1.0f).translationY(z2 ? cn.M(48.0f) : 0.0f).setDuration(180L).withEndAction(new k32(a52Var, z2, (byte) 2)).start();
                } else {
                    u32Var.setAlpha(z2 ? 0.0f : 1.0f);
                    u32Var.setTranslationY(z2 ? cn.M(48.0f) : 0.0f);
                    u32Var.setVisibility(z2 ? 4 : 0);
                }
            }
        }
        if (!z2 && !a52Var.V0 && a52Var.e2) {
            i = cn.M(62.0f);
        }
        this.j0 = i;
        j0();
        if (this.i0 == z2) {
            this.i0 = !z2;
            requestLayout();
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.m0) {
            return;
        }
        super.requestLayout();
    }

    @Override // o42
    public final boolean s() {
        boolean z = this.S;
        if (z) {
            if (z) {
                this.S = false;
                p94 p94Var = this.Q;
                if (p94Var != null) {
                    p94Var.r(false);
                    this.Q.z();
                }
                j0();
                return false;
            }
        } else {
            if (this.R) {
                h0(false);
                return false;
            }
            if (!this.N.J2() && !f0()) {
                return true;
            }
        }
        return false;
    }

    public final void s0() {
        int i = 0;
        if (!(this.N.o3() || this.R)) {
            a52 a52Var = this.d;
            if (!a52Var.V0 && a52Var.e2) {
                i = cn.M(62.0f);
            }
        }
        if (this.j0 != i) {
            this.j0 = i;
            j0();
        }
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01b9 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t0() {
        int i;
        boolean z;
        boolean z2;
        int max;
        int max2;
        int i2;
        b0a b0aVar = this.N;
        m6c textSelectionHelper = b0aVar.getTextSelectionHelper();
        g0a g0aVar = this.O;
        if (g0aVar == null || textSelectionHelper == null || !textSelectionHelper.w()) {
            return;
        }
        int[] L4 = b0aVar.L4();
        g0aVar.setQuoteState(L4 != null && b0aVar.L3(L4[0], L4[1]));
        boolean P3 = b0aVar.P3();
        int[] iArr = q0;
        if (P3) {
            m6c textSelectionHelper2 = b0aVar.getTextSelectionHelper();
            int i3 = textSelectionHelper2.p0;
            int i4 = textSelectionHelper2.q0;
            int i5 = textSelectionHelper2.t0;
            int i6 = textSelectionHelper2.r0;
            int i7 = textSelectionHelper2.u0;
            int i8 = 0;
            for (int i9 = 0; i9 < 8; i9++) {
                int i10 = iArr[i9];
                if (this.N.O3(i10, i3, i4, i6, i5, i7)) {
                    i8 |= i10;
                }
            }
            boolean z3 = i4 == i5;
            px9 Y4 = z3 ? b0aVar.Y4(i3, i4) : null;
            int max3 = Math.max(0, Math.min(i6, i7));
            int max4 = Y4 == null ? 0 : Math.max(0, Math.min(Math.max(i6, i7), Y4.length()));
            this.O.c(i8, Y4 != null && max3 < max4 && y3a.h(Y4.getText(), max3, max4), Y4 != null && max3 < max4 && y3a.g(Y4.getText(), max3, max4), z3, b0aVar.o2(), true);
            return;
        }
        if (b0aVar.A3()) {
            m6c textSelectionHelper3 = b0aVar.getTextSelectionHelper();
            px9 w2 = b0aVar.w2(textSelectionHelper3.p0);
            int i11 = textSelectionHelper3.r0;
            int i12 = textSelectionHelper3.u0;
            if (w2 == null) {
                max2 = 0;
                max = 0;
            } else {
                max = Math.max(0, Math.min(Math.min(i11, i12), w2.length()));
                max2 = Math.max(0, Math.min(Math.max(i11, i12), w2.length()));
            }
            if (w2 == null || max >= max2) {
                i2 = 0;
            } else {
                int i13 = 0;
                for (int i14 = 0; i14 < 8; i14++) {
                    int i15 = iArr[i14];
                    if ((w2.c(max, max2) & i15) != 0) {
                        i13 |= i15;
                    }
                }
                i2 = i13;
            }
            this.O.c(i2, w2 != null && max < max2 && y3a.h(w2.getText(), max, max2), w2 != null && max < max2 && y3a.g(w2.getText(), max, max2), true, b0aVar.o2(), true);
            return;
        }
        int i16 = textSelectionHelper.p0;
        int i17 = textSelectionHelper.s0;
        int i18 = textSelectionHelper.r0;
        int i19 = textSelectionHelper.u0;
        boolean z4 = i16 >= 0 && i17 >= 0 && i17 >= i16 && i17 < b0aVar.A4.size();
        if (z4) {
            int i20 = 0;
            int i21 = 0;
            while (i20 < 8) {
                int i22 = iArr[i20];
                int i23 = i19;
                if (this.N.N3(i22, i16, i18, i17, i23)) {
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
            Editable R4 = b0aVar.R4(i16, i18, i17, i24);
            if (R4 == null ? false : y3a.h(R4, Math.max(0, Math.min(i18, i24)), Math.max(i18, i24))) {
                z = true;
                if (z4) {
                    Editable R42 = b0aVar.R4(i16, i18, i17, i24);
                    if (R42 == null ? false : y3a.g(R42, Math.max(0, Math.min(i18, i24)), Math.max(i18, i24))) {
                        z2 = true;
                        this.O.c(i, z, z2, !z4 && i16 == i17, b0aVar.o2(), !b0aVar.M3());
                    }
                }
                z2 = false;
                if (z4) {
                }
                this.O.c(i, z, z2, !z4 && i16 == i17, b0aVar.o2(), !b0aVar.M3());
            }
        }
        z = false;
        if (z4) {
        }
        z2 = false;
        if (z4) {
        }
        this.O.c(i, z, z2, !z4 && i16 == i17, b0aVar.o2(), !b0aVar.M3());
    }

    public final void u0() {
        g0a g0aVar = this.O;
        if (g0aVar != null) {
            b0a b0aVar = this.N;
            boolean u2 = b0aVar.u2();
            py9 py9Var = b0aVar.U3;
            boolean z = (py9Var == null || py9Var.c.isEmpty()) ? false : true;
            ImageView imageView = g0aVar.r;
            ImageView imageView2 = g0aVar.n;
            imageView2.setEnabled(u2);
            imageView2.setAlpha(u2 ? 1.0f : 0.35f);
            imageView.setEnabled(z);
            imageView.setAlpha(z ? 1.0f : 0.35f);
        }
    }

    public final void w0() {
        g0a g0aVar = this.O;
        if (g0aVar != null) {
            int i = this.M;
            boolean z = false;
            boolean z2 = (pq7.v1(i).I4() || hwc.h(i).p()) ? false : true;
            g22 sendButton = g0aVar.getSendButton();
            if (z2) {
                b0a b0aVar = this.N;
                if (g1a.d(b0aVar.w3, b0aVar.x3)) {
                    z = true;
                }
            }
            sendButton.setLocked(z);
            g0aVar.setPremiumLocked(z2);
        }
    }

    @Override // o42
    public final void x() {
        fk7 fk7Var = this.o0;
        if (fk7Var != null) {
            fk7Var.g();
            this.o0 = null;
        }
        oic oicVar = this.P;
        if (oicVar != null) {
            oicVar.b();
        }
        b0a b0aVar = this.N;
        if (b0aVar != null) {
            b0aVar.z2();
        }
        p94 p94Var = this.Q;
        if (p94Var != null) {
            p94Var.A();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0068, code lost:
    
        if ((r7 instanceof org.telegram.tgnet.tl.TL_iv.pageBlockPullquote) == false) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x0() {
        nn0 U2;
        g0a g0aVar = this.O;
        if (g0aVar == null) {
            return;
        }
        b0a b0aVar = this.N;
        m6c textSelectionHelper = b0aVar.getTextSelectionHelper();
        if (textSelectionHelper == null || !textSelectionHelper.w()) {
            U2 = b0aVar.U2();
        } else {
            int i = textSelectionHelper.p0;
            U2 = i == textSelectionHelper.s0 ? b0aVar.I4(i) : null;
        }
        int i2 = 4;
        int i3 = 0;
        if (b0aVar.V2() == null) {
            if (U2 != null) {
                if (!U2.a() && !U2.b() && !U2.c()) {
                    TL_iv.PageBlock pageBlock = U2.b;
                    if (!(pageBlock instanceof TL_iv.pageBlockDetails)) {
                        if (!(pageBlock instanceof TL_iv.pageBlockTable)) {
                            if (pageBlock instanceof TL_iv.pageBlockMath) {
                                i2 = 7;
                            } else {
                                if (!b0a.G3(pageBlock)) {
                                    TL_iv.PageBlock pageBlock2 = U2.b;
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
        if (U2 != null) {
            if (i2 == 1) {
                TL_iv.PageBlock pageBlock3 = U2.b;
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
                if (U2.a()) {
                    i3 = R.drawable.iv_todo;
                } else if (U2.c()) {
                    i3 = R.drawable.iv_ordered_list;
                }
            }
        }
        g0aVar.d(i2, i3);
    }

    @Override // o42
    public final boolean y() {
        b0a b0aVar = this.N;
        if (b0aVar == null) {
            return false;
        }
        b0aVar.z2();
        return false;
    }

    public final void y0() {
        g0a g0aVar = this.O;
        if (g0aVar == null) {
            return;
        }
        a52 a52Var = this.d;
        int i = a52Var.W.c;
        a52Var.getClass();
        g0aVar.setTopButtonsOffset((((a.getCurrentActionBarHeight() - cn.M(44.0f)) / 2) + i) - cn.M(8.0f));
        g0aVar.setTopButtonsTranslationY(Math.max(0, (g0() + ((int) this.N.getTranslationY())) - r1));
    }
}
