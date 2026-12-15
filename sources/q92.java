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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class q92 extends p22 implements kv7 {
    public static final int[] n0 = {1, 2, 16, 8, 256, 4, TLObject.FLAG_14, 32768};
    public final int J;
    public final gr9 K;
    public final lr9 L;
    public q7c M;
    public m54 N;
    public boolean O;
    public boolean P;
    public int Q;
    public vo9 R;
    public int S;
    public q06 T;
    public int U;
    public int V;
    public float W;
    public boolean a0;
    public boolean b0;
    public ValueAnimator c0;
    public int d0;
    public final g92 e0;
    public boolean f0;
    public int g0;
    public boolean h0;
    public int i0;
    public boolean j0;
    public float k0;
    public yc7 l0;
    public final g92 m0;

    public q92(int i, b32 b32Var, rxb rxbVar, Context context) {
        super(b32Var, rxbVar, context);
        m92 m92Var = new m92(this);
        this.V = -1;
        this.e0 = new g92(this, (byte) 3);
        this.f0 = true;
        this.m0 = new g92(this, (byte) 4);
        this.J = i;
        this.r = true;
        this.n = true;
        gr9 gr9Var = new gr9(context, i, rxbVar, new r37(this, rxbVar, (byte) 13));
        this.K = gr9Var;
        byte b = 0;
        gr9Var.setAdaptiveLinkDialogs(false);
        gr9Var.setAllowTapAboveContent(false);
        addView(gr9Var, x2f.e(-1, -1, ov7.D1));
        addView(gr9Var.getOverlayView(), x2f.e(-1, -1, ov7.D1));
        a(gr9Var);
        gr9Var.I4();
        tp9 tp9Var = gr9Var.S3;
        if (tp9Var != null) {
            tp9Var.j();
        }
        setFocusable(true);
        setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            setDefaultFocusHighlightEnabled(false);
        }
        setBackground(null);
        setForeground(null);
        lr9 lr9Var = new lr9(context, m92Var);
        this.L = lr9Var;
        lr9Var.setBackVisible(false);
        lr9Var.setTopGradientVisible(false);
        w0();
        addView(lr9Var, x2f.e(-1, -1, ov7.D1));
        lr9Var.setClipChildren(false);
        setClipChildren(false);
        v0();
        x0();
        s0(false);
        getViewTreeObserver().addOnGlobalFocusChangeListener(new k92(this, b));
    }

    private int getEmojiPanelHeight() {
        b32 b32Var = this.d;
        int J = b32Var.y2.J();
        if (J <= 0) {
            J = ij7.d1().getInt(b32Var.o() ? "kbd_height_land3" : "kbd_height", bm.M(200.0f));
        }
        if (J <= 0) {
            J = bm.M(200.0f);
        }
        return J + b32Var.T.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void p0(Context context, final String str, final qmc qmcVar, rxb rxbVar) {
        vy0 g = ms9.g(1, rxbVar, context, true);
        LinearLayout i = ms9.i(context, 1);
        final String[] strArr = {str == null ? "" : str};
        ImageView imageView = new ImageView(context);
        imageView.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        int M = bm.M(8.0f);
        int i2 = vxb.A6;
        ShapeDrawable Y = vxb.Y(M, vxb.p1(0.05f, vxb.u0(i2, rxbVar)));
        tyb K = xyb.K(0.05f, i2);
        imageView.setBackground(Y);
        xyb.j(imageView, Y, K, null, rxbVar);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(imageView, new FrameLayout.LayoutParams(-2, -2, 17));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.setFillViewport(true);
        horizontalScrollView.setVisibility(8);
        horizontalScrollView.addView(frameLayout, new FrameLayout.LayoutParams(-2, -2));
        i.addView(horizontalScrollView, x2f.t(-1, -2, 49, 12, 2, 12, 0));
        o61 i3 = c4c.i(24, rxbVar, context, true);
        final boolean[] zArr = {false};
        final boolean[] zArr2 = {false};
        wo0 wo0Var = new wo0((Object) strArr, (Object) horizontalScrollView, (Object) i3, (Object) zArr2, (Object) new c(strArr, (byte) 29), (Object) imageView, (Object) rxbVar, (Object) new int[]{6}, (byte) 2);
        final xw3 xw3Var = new xw3(context, fi6.M0(2131753993, null), true, false, -1, rxbVar);
        ww3 ww3Var = xw3Var.d;
        ww3Var.setImeOptions(6);
        ww3Var.setMaxLines(5);
        int M2 = bm.M(24.0f);
        int i4 = vxb.X5;
        ShapeDrawable Y2 = vxb.Y(M2, vxb.u0(i4, rxbVar));
        tyb M3 = xyb.M(i4);
        xw3Var.setBackground(Y2);
        xyb.j(xw3Var, Y2, M3, null, rxbVar);
        xw3Var.setText(strArr[0]);
        ww3Var.addTextChangedListener(new b00(strArr, wo0Var, false, (byte) 3));
        i.addView(xw3Var, x2f.t(-1, -2, 55, 12, 8, 12, 0));
        i3.setText(fi6.M0(2131751313, null));
        i.addView(i3, x2f.t(-1, 48, 55, 12, 12, 12, 12));
        wo0Var.run();
        g.N = i;
        g.G0 = new DialogInterface.OnDismissListener() { // from class: d92
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                ww3 ww3Var2 = xw3.this.d;
                ww3Var2.clearFocus();
                bm.w1(ww3Var2);
                boolean[] zArr3 = zArr;
                if (zArr3[0] || zArr2[0]) {
                    return;
                }
                String[] strArr2 = strArr;
                if (TextUtils.equals(str, strArr2[0])) {
                    return;
                }
                zArr3[0] = true;
                qmcVar.a(strArr2[0]);
            }
        };
        g.show();
        int i5 = vxb.U6;
        g.p0(i5);
        g.I(i5);
        i3.setOnClickListener(new hi(i3, zArr, qmcVar, strArr, g, (byte) 6));
        bm.g3(new e92(xw3Var, 0 == true ? 1 : 0), 200L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setListTopProgress(float f) {
        float f2 = 0.0f;
        if (this.a0) {
            f2 = (1.0f - Utilities.i(f, 1.0f, 0.0f)) * this.W;
        }
        gr9 gr9Var = this.K;
        if (gr9Var.getTranslationY() != f2) {
            gr9Var.setTranslationY(f2);
            this.d.q1(this, 0);
            y0();
        }
    }

    @Override // p22
    public final boolean A() {
        return g0();
    }

    @Override // p22
    public final void C() {
        this.K.removeCallbacks(this.e0);
        ValueAnimator valueAnimator = this.c0;
        if (valueAnimator != null) {
            this.c0 = null;
            valueAnimator.cancel();
        }
        this.a0 = false;
        setListTopProgress(1.0f);
        this.V = -1;
    }

    @Override // p22
    public final void D() {
        this.V = -1;
        q7c q7cVar = this.M;
        if (q7cVar != null) {
            q7cVar.a();
        }
        if (this.O) {
            i0(false);
        }
    }

    @Override // p22
    public final void G() {
        this.K.removeCallbacks(this.e0);
        ValueAnimator valueAnimator = this.c0;
        if (valueAnimator != null) {
            this.c0 = null;
            valueAnimator.cancel();
        }
        this.a0 = false;
        setListTopProgress(1.0f);
        this.V = -1;
    }

    @Override // p22
    public final void H(float f, float f2) {
        this.k0 = f2;
        this.d0++;
        f0(f);
        k0();
    }

    @Override // p22
    public final void I() {
        this.k0 = 0.0f;
        this.K.removeCallbacks(this.e0);
        if (this.c0 == null) {
            if (this.a0 && this.d0 == 0) {
                q0();
            } else {
                this.a0 = false;
                f0(1.0f);
            }
        }
        this.h0 = this.d.x0();
        k0();
        y0();
    }

    @Override // p22
    public final void J(boolean z) {
        this.h0 = z;
        b32 b32Var = this.d;
        int i = b32Var.b0;
        if (i < 0) {
            i = b32Var.T.g;
        }
        this.k0 = Math.max(0, i - b32Var.T.e) - b32Var.o3.a;
        int h0 = h0();
        int i2 = this.V;
        gr9 gr9Var = this.K;
        float translationY = gr9Var.getChildCount() > 0 ? ((i2 < 0 || this.a0) ? h0 + gr9Var.getTranslationY() : i2) - h0 : 0.0f;
        this.W = translationY;
        this.b0 = z;
        this.a0 = translationY != 0.0f;
        ValueAnimator valueAnimator = this.c0;
        if (valueAnimator != null) {
            this.c0 = null;
            valueAnimator.cancel();
        }
        f0(z ? 0.0f : 1.0f);
        this.d0 = 0;
        if (this.a0) {
            g92 g92Var = this.e0;
            gr9Var.removeCallbacks(g92Var);
            gr9Var.postOnAnimation(g92Var);
        }
        k0();
        if (z && this.O && !this.P) {
            i0(false);
        }
        y0();
    }

    @Override // p22
    public final void O(int i, int i2) {
        int M;
        q06 q06Var;
        boolean z = this.h0;
        b32 b32Var = this.d;
        boolean x0 = b32Var.x0();
        this.h0 = x0;
        if (!x0 && z && (q06Var = this.T) != null) {
            q06Var.v();
            this.T = null;
        }
        if (this.h0 || this.Q > bm.M(20.0f)) {
            M = bm.M(52.0f);
            b32Var.J = false;
        } else {
            M = (b32Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - bm.M(52.0f);
            if (M < 0) {
                M = 0;
            }
            b32Var.J = true;
        }
        int currentActionBarHeight = a.getCurrentActionBarHeight() + b32Var.T.c + M;
        gr9 gr9Var = this.K;
        int v = ms9.v(110.0f, (this.h0 || this.Q > 0) ? 0 : b32Var.T.e, (gr9Var.n3() || this.O || !b32Var.b2) ? 0 : bm.M(62.0f)) + this.Q;
        if (gr9Var.getPaddingTop() != currentActionBarHeight || gr9Var.getPaddingBottom() != v) {
            this.j0 = true;
            gr9Var.x1(0, currentActionBarHeight, 0, v);
            this.j0 = false;
        }
        y0();
    }

    @Override // p22
    public final void T() {
        this.V = -1;
    }

    @Override // p22
    public final void U(p22 p22Var) {
        this.d.g2.setTitle("");
        this.K.h3.O(false);
        s0(false);
        post(new g92(this, (byte) 5));
    }

    @Override // p22
    public final void W() {
        this.K.D0(0);
    }

    @Override // p22
    public final boolean X(boolean z, int i, int i2, long j, boolean z2) {
        xa7 xa7Var;
        vv1 vv1Var;
        xda xdaVar;
        long j2;
        xa7 xa7Var2;
        ws1 ws1Var;
        e02 e02Var;
        ws1 ws1Var2;
        int i3 = this.J;
        boolean E4 = ij7.s1(i3).E4();
        byte b = 0;
        gr9 gr9Var = this.K;
        if (!E4 && !wkc.h(i3).p() && ls9.d(gr9Var.u3, gr9Var.v3)) {
            pp9.s0(this.c, getContext(), new i92(gr9Var, b), new g92(this, (byte) 2));
            return false;
        }
        if (gr9Var.n3() && !gr9Var.p3()) {
            if (gr9Var.P3()) {
                boolean E42 = ij7.s1(i3).E4();
                b32 b32Var = this.d;
                if (E42) {
                    ArrayList c3 = gr9Var.c3();
                    if (!c3.isEmpty()) {
                        ArrayList E2 = gr9Var.E2();
                        ArrayList B2 = gr9Var.B2();
                        ArrayList a = ks9.a(i3, c3);
                        e eVar = b32Var.k1;
                        if (eVar instanceof gw1) {
                            gw1 gw1Var = (gw1) eVar;
                            xa7 xa7Var3 = gw1Var.F5;
                            xa7 xa7Var4 = gw1Var.m4;
                            vv1 vv1Var2 = gw1Var.D5;
                            long i7 = gw1Var.i7();
                            xdaVar = gw1Var.W6();
                            xa7Var = xa7Var4;
                            vv1Var = vv1Var2;
                            j2 = i7;
                            xa7Var2 = xa7Var3;
                        } else {
                            xa7Var = null;
                            vv1Var = null;
                            xdaVar = null;
                            j2 = 0;
                            xa7Var2 = null;
                        }
                        nga.Q(k5.a(b32Var.N2), c3, E2, B2, a, b32Var.k0(), xa7Var2, xa7Var, vv1Var, z, i, i2, xdaVar, j, j2, 0L);
                        e eVar2 = b32Var.k1;
                        if ((eVar2 instanceof gw1) && (ws1Var = ((gw1) eVar2).a0) != null && (e02Var = ws1Var.O3) != null) {
                            e02Var.p(null, z, i, i2, 0L);
                        }
                        b32Var.W(true);
                        return true;
                    }
                } else {
                    e eVar3 = b32Var.k1;
                    if ((eVar3 instanceof gw1) && (ws1Var2 = ((gw1) eVar3).a0) != null) {
                        ws1Var2.C1(ls9.g(gr9Var.u3), z, i, i2);
                        b32Var.W(true);
                        return true;
                    }
                }
            } else {
                lr9 lr9Var = this.L;
                if (lr9Var != null) {
                    lr9Var.setSendEnabled(gr9Var.P3());
                    return false;
                }
            }
        }
        return false;
    }

    @Override // p22
    public final boolean Y() {
        return !this.K.n3();
    }

    @Override // p22
    public final boolean b() {
        return true;
    }

    @Override // p22
    public final boolean b0() {
        return false;
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.k5) {
            w0();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        gr9 gr9Var = this.K;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if ((this.d.k1 instanceof gw1) && gr9Var.t2() && m0()) {
                zu2.u(null, 2131745642, new m41(this.L, this.c), R.raw.contact_check, 36);
                return true;
            }
        } else if (!gr9Var.k3(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        m54 m54Var;
        gr9 gr9Var = this.K;
        uq9 uq9Var = gr9Var.w3;
        jwb jwbVar = gr9Var.x3;
        if (uq9Var.w() && jwbVar.onTouchEvent(motionEvent)) {
            return true;
        }
        int height = (((!this.P || (m54Var = this.N) == null) ? getHeight() - this.Q : (int) m54Var.getY()) - bm.M(60.0f)) - this.g0;
        if (motionEvent.getAction() == 0 && this.O && motionEvent.getY() < height) {
            i0(false);
        }
        if ((motionEvent.getAction() != 0 || (motionEvent.getY() > bm.M(60.0f) && motionEvent.getY() < height)) && jwbVar.b(motionEvent)) {
            motionEvent.setAction(3);
        }
        if (motionEvent.getY() >= height || !gr9Var.l3(motionEvent)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    public final void e0(q06 q06Var, wl0 wl0Var, TL_iv.PageBlock pageBlock, int i, String str, int i2, q06 q06Var2) {
        q06Var.i(wl0Var != null && wl0Var.b.getClass() == pageBlock.getClass(), i, null, str, new kp1(this, wl0Var, pageBlock, q06Var2, (byte) 7));
        q06Var.B().a.setTypeface(bm.q1("fonts/mw_bold.ttf"));
        q06Var.B().a.setTextSize(1, i2);
    }

    public final void f0(float f) {
        if (this.c0 != null) {
            return;
        }
        if (!this.b0) {
            f = 1.0f - f;
        }
        setListTopProgress(f);
    }

    public final boolean g0() {
        final byte b = 1;
        gr9 gr9Var = this.K;
        if (gr9Var == null || !gr9Var.n3()) {
            return true;
        }
        final byte b2 = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
        String M0 = fi6.M0(2131753978, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = fi6.M0(2131753979, null);
        alertDialog$Builder.g(fi6.M0(2131751557, null), new vd(this) { // from class: c92
            public final /* synthetic */ q92 b;

            {
                this.b = this;
            }

            @Override // vd
            public final void o(de deVar2, int i) {
                byte b3 = b;
                q92 q92Var = this.b;
                switch (b3) {
                    case 0:
                        q92Var.m0();
                        q92Var.d.dismiss();
                        break;
                    default:
                        q92Var.d.dismiss();
                        break;
                }
            }
        });
        alertDialog$Builder.j(fi6.M0(2131745586, null), new vd(this) { // from class: c92
            public final /* synthetic */ q92 b;

            {
                this.b = this;
            }

            @Override // vd
            public final void o(de deVar2, int i) {
                byte b3 = b2;
                q92 q92Var = this.b;
                switch (b3) {
                    case 0:
                        q92Var.m0();
                        q92Var.d.dismiss();
                        break;
                    default:
                        q92Var.d.dismiss();
                        break;
                }
            }
        });
        alertDialog$Builder.c(-2);
        alertDialog$Builder.o();
        return false;
    }

    @Override // p22
    public int getCurrentItemTop() {
        gr9 gr9Var = this.K;
        if (gr9Var.getChildCount() <= 0) {
            int paddingTop = gr9Var.getPaddingTop();
            this.U = paddingTop;
            gr9Var.setTopGlowOffset(paddingTop);
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        boolean z = false;
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < gr9Var.getChildCount(); i2++) {
            View childAt = gr9Var.getChildAt(i2);
            int T = RecyclerView.T(childAt);
            if (T == 0) {
                z = true;
            }
            if (T >= 0 && childAt.getTop() < i) {
                i = childAt.getTop();
            }
        }
        if (i == Integer.MAX_VALUE) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        boolean z2 = this.a0;
        b32 b32Var = this.d;
        if (!z2 && gr9Var.getTranslationY() == 0.0f && !b32Var.k() && !b32Var.v3) {
            this.V = i;
        }
        int translationY = i + ((int) gr9Var.getTranslationY());
        gr9Var.setTopGlowOffset(Math.max(0, translationY));
        int i3 = translationY - b32Var.T.c;
        int M = bm.M(7.0f);
        if (i3 < bm.M(7.0f) || !z) {
            i3 = M;
        }
        this.U = i3;
        return i3;
    }

    @Override // p22
    public int getFirstOffset() {
        return bm.M(56.0f) + getListTopPadding();
    }

    @Override // p22
    public int getImeMode() {
        return 1;
    }

    @Override // p22
    public int getListTopPadding() {
        int paddingTop = this.K.getPaddingTop();
        b32 b32Var = this.d;
        int i = paddingTop - b32Var.T.c;
        b32Var.getClass();
        return i - a.getCurrentActionBarHeight();
    }

    public yvb getTextSelectionHelper() {
        return this.K.getTextSelectionHelper();
    }

    public final int h0() {
        gr9 gr9Var = this.K;
        if (gr9Var.getChildCount() <= 0) {
            return gr9Var.getPaddingTop();
        }
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < gr9Var.getChildCount(); i2++) {
            View childAt = gr9Var.getChildAt(i2);
            if (RecyclerView.T(childAt) >= 0 && childAt.getTop() < i) {
                i = childAt.getTop();
            }
        }
        return i == Integer.MAX_VALUE ? gr9Var.getPaddingTop() : i;
    }

    public final void i0(boolean z) {
        if (this.P) {
            this.P = false;
            m54 m54Var = this.N;
            if (m54Var != null) {
                m54Var.r(false);
                if (!z) {
                    this.N.z();
                }
            }
        }
        this.R = null;
        m54 m54Var2 = this.N;
        if (m54Var2 != null) {
            m54Var2.setTranslationY(0.0f);
            this.N.setVisibility(8);
        }
        this.O = false;
        this.Q = 0;
        lr9 lr9Var = this.L;
        if (lr9Var != null) {
            lr9Var.setEmojiOpened(false);
        }
        s0(false);
        requestLayout();
    }

    @Override // p22
    public final void j(ArrayList arrayList) {
        gr9 gr9Var = this.K;
        arrayList.add(gr9Var);
        arrayList.add(gr9Var.getOverlayView());
    }

    public final /* synthetic */ void j0(ValueAnimator valueAnimator) {
        if (this.c0 == valueAnimator) {
            setListTopProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    @Override // p22
    public final boolean k() {
        return true;
    }

    public final void k0() {
        float f;
        float f2;
        int M = this.P ? bm.M(245.0f) : this.Q;
        m54 m54Var = this.N;
        if (m54Var != null) {
            if (this.O) {
                f2 = (this.Q - M) + (this.P ? this.k0 : 0.0f);
            } else {
                f2 = 0.0f;
            }
            m54Var.setTranslationY(f2);
        }
        lr9 lr9Var = this.L;
        if (lr9Var != null) {
            boolean z = this.O;
            if (z) {
                f = M;
            } else {
                f = (this.h0 || this.Q > 0) ? 0 : this.d.T.e;
            }
            if (!z || this.P) {
                f -= this.k0;
            }
            lr9Var.getBottomContainer().animate().cancel();
            lr9Var.getBottomContainer().setTranslationY(-f);
            boolean z2 = this.O;
            float f3 = z2 ? M : 0.0f;
            if (!z2 || this.P) {
                f3 -= this.k0;
            }
            lr9Var.setBottomGradientTranslationY(-f3);
            if (this.i0 != this.g0) {
                ViewPropertyAnimator animate = lr9Var.getBottomInnerContainer().animate();
                this.i0 = this.g0;
                animate.translationY(-r1).setDuration(320L).setInterpolator(f73.h).start();
            }
        }
    }

    public final void l0(int i, int i2) {
        b32 b32Var = this.d;
        if (b32Var.k1 == null) {
            return;
        }
        b32 b32Var2 = new b32(getContext(), b32Var.k1, false, false, true, this.c);
        b32Var2.d3 = new n92(this, b32Var2);
        b32Var2.p1.getClass();
        ChatAttachAlertPhotoLayout.E0();
        b32Var2.X0(1, true);
        b32Var2.a0(i);
        b32Var2.v4 = new h92(this, b32Var2);
        b32Var2.Z0 = new h92(this, b32Var2);
        b32Var2.Y0 = new o92(this, b32Var2);
        b32Var2.v0();
        if (i2 != 0) {
            b32Var2.I0(i2);
        }
        b32Var2.u(true, false);
        b32Var2.show();
    }

    public final boolean m0() {
        e eVar = this.d.k1;
        if (!(eVar instanceof gw1)) {
            return false;
        }
        gw1 gw1Var = (gw1) eVar;
        gr9 gr9Var = this.K;
        if (!gr9Var.t2()) {
            return false;
        }
        TL_iv.RichMessage l2 = gr9Var.l2();
        my6.d0(k5.a(this.J).a).U1(gw1Var.a(), gw1Var.M5(gw1Var.F5), "", null, null, null, null, 0L, false, false, l2);
        ws1 ws1Var = gw1Var.a0;
        if (ws1Var == null) {
            return true;
        }
        ws1Var.setRichDraftPreview(l2);
        return true;
    }

    public final vo9 n0() {
        gr9 gr9Var = this.K;
        vo9 focusedEditTextOrNull = gr9Var.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull == null) {
            vo9 vo9Var = this.R;
            return vo9Var != null ? vo9Var : gr9Var.S2();
        }
        this.R = focusedEditTextOrNull;
        this.S = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        return focusedEditTextOrNull;
    }

    public final int o0(vo9 vo9Var) {
        return (vo9Var != this.R || this.K.getFocusedEditTextOrNull() == vo9Var) ? Math.max(0, vo9Var.getSelectionEnd()) : Math.min(this.S, vo9Var.length());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ov7.f(this.J).b(this, ov7.k5);
        w0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ov7.f(this.J).n(this, ov7.k5);
    }

    public final void q0() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new h02(this, (byte) 6));
        ofFloat.addListener(new o91((Object) this, (byte) 21));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(f73.h);
        this.c0 = ofFloat;
        ofFloat.start();
    }

    @Override // p22
    public final int r() {
        return 0;
    }

    public final void r0() {
        boolean z = this.O;
        b32 b32Var = this.d;
        gr9 gr9Var = this.K;
        if (z) {
            vo9 S2 = gr9Var.S2();
            if (S2 != null) {
                S2.P();
                b32Var.v(S2);
            }
            i0(true);
            return;
        }
        if (this.N == null) {
            m54 m54Var = new m54(b32Var.k1, true, false, false, getContext(), true, null, b32Var.y2, true, this.c, false, false);
            this.N = m54Var;
            m54Var.setVisibility(8);
            m54 m54Var2 = this.N;
            m54Var2.x2 = false;
            m54Var2.setBottomInset(b32Var.T.e);
            View view = this.N.w;
            if (view != null) {
                view.setVisibility(8);
            }
            this.N.setDelegate(new p92(this));
            addView(this.N, x2f.e(-1, getEmojiPanelHeight(), 87));
        }
        int emojiPanelHeight = getEmojiPanelHeight();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.N.getLayoutParams();
        layoutParams.height = emojiPanelHeight;
        this.N.setLayoutParams(layoutParams);
        this.N.setTranslationY(0.0f);
        this.N.setVisibility(0);
        this.O = true;
        this.Q = emojiPanelHeight;
        vo9 S22 = gr9Var.S2();
        if (S22 != null) {
            b32Var.j(S22);
        }
        lr9 lr9Var = this.L;
        if (lr9Var != null) {
            lr9Var.setEmojiOpened(true);
        }
        s0(false);
        requestLayout();
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.j0) {
            return;
        }
        super.requestLayout();
    }

    @Override // p22
    public final boolean s() {
        boolean z = this.P;
        if (z) {
            if (z) {
                this.P = false;
                m54 m54Var = this.N;
                if (m54Var != null) {
                    m54Var.r(false);
                    this.N.z();
                }
                k0();
                return false;
            }
        } else {
            if (this.O) {
                i0(false);
                return false;
            }
            if (!this.K.I2() && !g0()) {
                return true;
            }
        }
        return false;
    }

    public final void s0(boolean z) {
        int i = 0;
        boolean z2 = this.K.n3() || this.O;
        b32 b32Var = this.d;
        v12 v12Var = b32Var.B2;
        if (b32Var.w4 != z2) {
            b32Var.w4 = z2;
            if (b32Var.b2) {
                v12Var.animate().cancel();
                if (!z2) {
                    v12Var.setVisibility(0);
                }
                if (z) {
                    v12Var.animate().alpha(z2 ? 0.0f : 1.0f).translationY(z2 ? bm.M(48.0f) : 0.0f).setDuration(180L).withEndAction(new l12(b32Var, z2, (byte) 2)).start();
                } else {
                    v12Var.setAlpha(z2 ? 0.0f : 1.0f);
                    v12Var.setTranslationY(z2 ? bm.M(48.0f) : 0.0f);
                    v12Var.setVisibility(z2 ? 4 : 0);
                }
            }
        }
        if (!z2 && !b32Var.S0 && b32Var.b2) {
            i = bm.M(62.0f);
        }
        this.g0 = i;
        k0();
        if (this.f0 == z2) {
            this.f0 = !z2;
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
        if (!(this.K.n3() || this.O)) {
            b32 b32Var = this.d;
            if (!b32Var.S0 && b32Var.b2) {
                i = bm.M(62.0f);
            }
        }
        if (this.g0 != i) {
            this.g0 = i;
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
        gr9 gr9Var = this.K;
        yvb textSelectionHelper = gr9Var.getTextSelectionHelper();
        lr9 lr9Var = this.L;
        if (lr9Var == null || textSelectionHelper == null || !textSelectionHelper.w()) {
            return;
        }
        int[] K4 = gr9Var.K4();
        lr9Var.setQuoteState(K4 != null && gr9Var.K3(K4[0], K4[1]));
        boolean O3 = gr9Var.O3();
        int[] iArr = n0;
        if (O3) {
            yvb textSelectionHelper2 = gr9Var.getTextSelectionHelper();
            int i3 = textSelectionHelper2.p0;
            int i4 = textSelectionHelper2.q0;
            int i5 = textSelectionHelper2.t0;
            int i6 = textSelectionHelper2.r0;
            int i7 = textSelectionHelper2.u0;
            int i8 = 0;
            for (int i9 = 0; i9 < 8; i9++) {
                int i10 = iArr[i9];
                if (this.K.N3(i10, i3, i4, i6, i5, i7)) {
                    i8 |= i10;
                }
            }
            boolean z3 = i4 == i5;
            vo9 X4 = z3 ? gr9Var.X4(i3, i4) : null;
            int max3 = Math.max(0, Math.min(i6, i7));
            int max4 = X4 == null ? 0 : Math.max(0, Math.min(Math.max(i6, i7), X4.length()));
            this.L.c(i8, X4 != null && max3 < max4 && ev9.h(X4.getText(), max3, max4), X4 != null && max3 < max4 && ev9.g(X4.getText(), max3, max4), z3, gr9Var.n2(), true);
            return;
        }
        if (gr9Var.z3()) {
            yvb textSelectionHelper3 = gr9Var.getTextSelectionHelper();
            vo9 v2 = gr9Var.v2(textSelectionHelper3.p0);
            int i11 = textSelectionHelper3.r0;
            int i12 = textSelectionHelper3.u0;
            if (v2 == null) {
                max2 = 0;
                max = 0;
            } else {
                max = Math.max(0, Math.min(Math.min(i11, i12), v2.length()));
                max2 = Math.max(0, Math.min(Math.max(i11, i12), v2.length()));
            }
            if (v2 == null || max >= max2) {
                i2 = 0;
            } else {
                int i13 = 0;
                for (int i14 = 0; i14 < 8; i14++) {
                    int i15 = iArr[i14];
                    if ((v2.c(max, max2) & i15) != 0) {
                        i13 |= i15;
                    }
                }
                i2 = i13;
            }
            this.L.c(i2, v2 != null && max < max2 && ev9.h(v2.getText(), max, max2), v2 != null && max < max2 && ev9.g(v2.getText(), max, max2), true, gr9Var.n2(), true);
            return;
        }
        int i16 = textSelectionHelper.p0;
        int i17 = textSelectionHelper.s0;
        int i18 = textSelectionHelper.r0;
        int i19 = textSelectionHelper.u0;
        boolean z4 = i16 >= 0 && i17 >= 0 && i17 >= i16 && i17 < gr9Var.y4.size();
        if (z4) {
            int i20 = 0;
            int i21 = 0;
            while (i20 < 8) {
                int i22 = iArr[i20];
                int i23 = i19;
                if (this.K.M3(i22, i16, i18, i17, i23)) {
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
            Editable Q4 = gr9Var.Q4(i16, i18, i17, i24);
            if (Q4 == null ? false : ev9.h(Q4, Math.max(0, Math.min(i18, i24)), Math.max(i18, i24))) {
                z = true;
                if (z4) {
                    Editable Q42 = gr9Var.Q4(i16, i18, i17, i24);
                    if (Q42 == null ? false : ev9.g(Q42, Math.max(0, Math.min(i18, i24)), Math.max(i18, i24))) {
                        z2 = true;
                        this.L.c(i, z, z2, !z4 && i16 == i17, gr9Var.n2(), !gr9Var.L3());
                    }
                }
                z2 = false;
                if (z4) {
                }
                this.L.c(i, z, z2, !z4 && i16 == i17, gr9Var.n2(), !gr9Var.L3());
            }
        }
        z = false;
        if (z4) {
        }
        z2 = false;
        if (z4) {
        }
        this.L.c(i, z, z2, !z4 && i16 == i17, gr9Var.n2(), !gr9Var.L3());
    }

    public final void v0() {
        lr9 lr9Var = this.L;
        if (lr9Var != null) {
            gr9 gr9Var = this.K;
            boolean t2 = gr9Var.t2();
            tp9 tp9Var = gr9Var.S3;
            boolean z = (tp9Var == null || tp9Var.c.isEmpty()) ? false : true;
            ImageView imageView = lr9Var.r;
            ImageView imageView2 = lr9Var.n;
            imageView2.setEnabled(t2);
            imageView2.setAlpha(t2 ? 1.0f : 0.35f);
            imageView.setEnabled(z);
            imageView.setAlpha(z ? 1.0f : 0.35f);
        }
    }

    public final void w0() {
        lr9 lr9Var = this.L;
        if (lr9Var != null) {
            int i = this.J;
            boolean z = false;
            boolean z2 = (ij7.s1(i).E4() || wkc.h(i).p()) ? false : true;
            i02 sendButton = lr9Var.getSendButton();
            if (z2) {
                gr9 gr9Var = this.K;
                if (ls9.d(gr9Var.u3, gr9Var.v3)) {
                    z = true;
                }
            }
            sendButton.setLocked(z);
            lr9Var.setPremiumLocked(z2);
        }
    }

    @Override // p22
    public final void x() {
        yc7 yc7Var = this.l0;
        if (yc7Var != null) {
            yc7Var.g();
            this.l0 = null;
        }
        q7c q7cVar = this.M;
        if (q7cVar != null) {
            q7cVar.a();
        }
        gr9 gr9Var = this.K;
        if (gr9Var != null) {
            gr9Var.y2();
        }
        m54 m54Var = this.N;
        if (m54Var != null) {
            m54Var.A();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0068, code lost:
    
        if ((r7 instanceof org.telegram.tgnet.tl.TL_iv.pageBlockPullquote) == false) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x0() {
        wl0 T2;
        lr9 lr9Var = this.L;
        if (lr9Var == null) {
            return;
        }
        gr9 gr9Var = this.K;
        yvb textSelectionHelper = gr9Var.getTextSelectionHelper();
        if (textSelectionHelper == null || !textSelectionHelper.w()) {
            T2 = gr9Var.T2();
        } else {
            int i = textSelectionHelper.p0;
            T2 = i == textSelectionHelper.s0 ? gr9Var.H4(i) : null;
        }
        int i2 = 4;
        int i3 = 0;
        if (gr9Var.U2() == null) {
            if (T2 != null) {
                if (!T2.a() && !T2.b() && !T2.c()) {
                    TL_iv.PageBlock pageBlock = T2.b;
                    if (!(pageBlock instanceof TL_iv.pageBlockDetails)) {
                        if (!(pageBlock instanceof TL_iv.pageBlockTable)) {
                            if (pageBlock instanceof TL_iv.pageBlockMath) {
                                i2 = 7;
                            } else {
                                if (!gr9.F3(pageBlock)) {
                                    TL_iv.PageBlock pageBlock2 = T2.b;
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
        if (T2 != null) {
            if (i2 == 1) {
                TL_iv.PageBlock pageBlock3 = T2.b;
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
                if (T2.a()) {
                    i3 = R.drawable.iv_todo;
                } else if (T2.c()) {
                    i3 = R.drawable.iv_ordered_list;
                }
            }
        }
        lr9Var.d(i2, i3);
    }

    @Override // p22
    public final boolean y() {
        gr9 gr9Var = this.K;
        if (gr9Var == null) {
            return false;
        }
        gr9Var.y2();
        return false;
    }

    public final void y0() {
        lr9 lr9Var = this.L;
        if (lr9Var == null) {
            return;
        }
        b32 b32Var = this.d;
        int i = b32Var.T.c;
        b32Var.getClass();
        lr9Var.setTopButtonsOffset((((a.getCurrentActionBarHeight() - bm.M(44.0f)) / 2) + i) - bm.M(8.0f));
        lr9Var.setTopButtonsTranslationY(Math.max(0, (h0() + ((int) this.K.getTranslationY())) - r1));
    }
}
