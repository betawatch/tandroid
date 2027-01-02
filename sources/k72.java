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
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class k72 extends t02 implements fq7 {
    public static final int[] q0 = {1, 2, 16, 8, 256, 4, TLObject.FLAG_14, 32768};
    public final int M;
    public final ni9 N;
    public final si9 O;
    public s4f P;
    public d24 Q;
    public boolean R;
    public boolean S;
    public int T;
    public kg9 U;
    public int V;
    public uv5 W;
    public int a0;
    public int b0;
    public float c0;
    public boolean d0;
    public boolean e0;
    public ValueAnimator f0;
    public int g0;
    public final d72 h0;
    public boolean i0;
    public int j0;
    public boolean k0;
    public int l0;
    public boolean m0;
    public float n0;
    public h77 o0;
    public final d72 p0;

    /* JADX WARN: Multi-variable type inference failed */
    public k72(int i, f12 f12Var, ave aveVar, Context context) {
        super(f12Var, aveVar, context);
        t25 t25Var = new t25(this);
        this.b0 = -1;
        this.h0 = new d72(this, (byte) 3);
        this.i0 = true;
        this.p0 = new d72(this, (byte) 4);
        this.M = i;
        this.r = true;
        this.n = true;
        Object[] objArr = 0;
        ni9 ni9Var = new ni9(context, i, aveVar, new xy6(this, aveVar, false, (byte) 16));
        this.N = ni9Var;
        ni9Var.setAdaptiveLinkDialogs(false);
        ni9Var.setAllowTapAboveContent(false);
        addView(ni9Var, f2i.e(-1, -1, jq7.D1));
        addView(ni9Var.getOverlayView(), f2i.e(-1, -1, jq7.D1));
        a(ni9Var);
        ni9Var.K4();
        gh9 gh9Var = ni9Var.U3;
        if (gh9Var != null) {
            gh9Var.j();
        }
        setFocusable(true);
        setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            setDefaultFocusHighlightEnabled(false);
        }
        setBackground(null);
        setForeground(null);
        si9 si9Var = new si9(context, t25Var);
        this.O = si9Var;
        si9Var.setBackVisible(false);
        si9Var.setTopGradientVisible(false);
        w0();
        addView(si9Var, f2i.e(-1, -1, jq7.D1));
        si9Var.setClipChildren(false);
        setClipChildren(false);
        v0();
        x0();
        s0(false);
        getViewTreeObserver().addOnGlobalFocusChangeListener(new h72(this, objArr == true ? 1 : 0));
    }

    private int getEmojiPanelHeight() {
        f12 f12Var = this.d;
        int J = f12Var.B2.J();
        if (J <= 0) {
            J = rd7.f1().getInt(f12Var.o() ? "kbd_height_land3" : "kbd_height", pm.M(200.0f));
        }
        if (J <= 0) {
            J = pm.M(200.0f);
        }
        return J + f12Var.W.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void p0(Context context, final String str, final xjf xjfVar, ave aveVar) {
        ny0 g = s98.g(1, aveVar, context, true);
        LinearLayout j = s98.j(context, 1);
        final String[] strArr = {str == null ? "" : str};
        ImageView imageView = new ImageView(context);
        imageView.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
        int M = pm.M(8.0f);
        int i = eve.A6;
        ShapeDrawable Z = eve.Z(M, eve.q1(0.05f, eve.u0(i, aveVar)));
        bwe K = fwe.K(0.05f, i);
        imageView.setBackground(Z);
        fwe.j(imageView, Z, K, null, aveVar);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(imageView, new FrameLayout.LayoutParams(-2, -2, 17));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.setFillViewport(true);
        horizontalScrollView.setVisibility(8);
        horizontalScrollView.addView(frameLayout, new FrameLayout.LayoutParams(-2, -2));
        j.addView(horizontalScrollView, f2i.t(-1, -2, 49, 12, 2, 12, 0));
        e61 g2 = dja.g(24, aveVar, context, true);
        final boolean[] zArr = {false};
        final boolean[] zArr2 = {false};
        bp0 bp0Var = new bp0((Object) strArr, (Object) horizontalScrollView, (Object) g2, (Serializable) zArr2, (Object) new d(strArr, (byte) 29), (Object) imageView, (Object) aveVar, (Object) new int[]{6}, (byte) 2);
        final qu3 qu3Var = new qu3(context, md6.M0(2131753961, null), true, false, -1, aveVar);
        pu3 pu3Var = qu3Var.d;
        pu3Var.setImeOptions(6);
        pu3Var.setMaxLines(5);
        int M2 = pm.M(24.0f);
        int i2 = eve.X5;
        ShapeDrawable Z2 = eve.Z(M2, eve.u0(i2, aveVar));
        bwe M3 = fwe.M(i2);
        qu3Var.setBackground(Z2);
        fwe.j(qu3Var, Z2, M3, null, aveVar);
        qu3Var.setText(strArr[0]);
        pu3Var.addTextChangedListener(new l00(strArr, bp0Var, false, (byte) 3));
        j.addView(qu3Var, f2i.t(-1, -2, 55, 12, 8, 12, 0));
        g2.setText(md6.M0(2131751277, null));
        j.addView(g2, f2i.t(-1, 48, 55, 12, 12, 12, 12));
        bp0Var.run();
        g.Q = j;
        g.J0 = new DialogInterface.OnDismissListener() { // from class: a72
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                pu3 pu3Var2 = qu3.this.d;
                pu3Var2.clearFocus();
                pm.x1(pu3Var2);
                boolean[] zArr3 = zArr;
                if (zArr3[0] || zArr2[0]) {
                    return;
                }
                String[] strArr2 = strArr;
                if (TextUtils.equals(str, strArr2[0])) {
                    return;
                }
                zArr3[0] = true;
                xjfVar.a(strArr2[0]);
            }
        };
        g.show();
        int i3 = eve.U6;
        g.q0(i3);
        g.G(i3);
        g2.setOnClickListener(new aj(g2, zArr, xjfVar, strArr, g, (byte) 6));
        pm.i3(new b72(qu3Var, 0 == true ? 1 : 0), 200L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setListTopProgress(float f) {
        float f2 = 0.0f;
        if (this.d0) {
            f2 = (1.0f - Utilities.i(f, 1.0f, 0.0f)) * this.c0;
        }
        ni9 ni9Var = this.N;
        if (ni9Var.getTranslationY() != f2) {
            ni9Var.setTranslationY(f2);
            this.d.q1(this, 0);
            y0();
        }
    }

    @Override // t02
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

    @Override // t02
    public final void C() {
        this.b0 = -1;
        s4f s4fVar = this.P;
        if (s4fVar != null) {
            s4fVar.b();
        }
        if (this.R) {
            i0(false);
        }
    }

    @Override // t02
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

    @Override // t02
    public final void F(float f, float f2) {
        this.n0 = f2;
        this.g0++;
        e0(f);
        k0();
    }

    @Override // t02
    public final void G() {
        this.n0 = 0.0f;
        this.N.removeCallbacks(this.h0);
        if (this.f0 == null) {
            if (this.d0 && this.g0 == 0) {
                q0();
            } else {
                this.d0 = false;
                e0(1.0f);
            }
        }
        this.k0 = this.d.x0();
        k0();
        y0();
    }

    @Override // t02
    public final void H(boolean z) {
        this.k0 = z;
        f12 f12Var = this.d;
        int i = f12Var.e0;
        if (i < 0) {
            i = f12Var.W.g;
        }
        this.n0 = Math.max(0, i - f12Var.W.e) - f12Var.r3.a;
        int h0 = h0();
        int i2 = this.b0;
        ni9 ni9Var = this.N;
        float translationY = ni9Var.getChildCount() > 0 ? ((i2 < 0 || this.d0) ? h0 + ni9Var.getTranslationY() : i2) - h0 : 0.0f;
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
            d72 d72Var = this.h0;
            ni9Var.removeCallbacks(d72Var);
            ni9Var.postOnAnimation(d72Var);
        }
        k0();
        if (z && this.R && !this.S) {
            i0(false);
        }
        y0();
    }

    @Override // t02
    public final void M(int i, int i2) {
        int M;
        uv5 uv5Var;
        boolean z = this.k0;
        f12 f12Var = this.d;
        boolean x0 = f12Var.x0();
        this.k0 = x0;
        if (!x0 && z && (uv5Var = this.W) != null) {
            uv5Var.v();
            this.W = null;
        }
        if (this.k0 || this.T > pm.M(20.0f)) {
            M = pm.M(52.0f);
            f12Var.M = false;
        } else {
            M = (f12Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - pm.M(52.0f);
            if (M < 0) {
                M = 0;
            }
            f12Var.M = true;
        }
        int currentActionBarHeight = a.getCurrentActionBarHeight() + f12Var.W.c + M;
        ni9 ni9Var = this.N;
        int u = s98.u(110.0f, (this.k0 || this.T > 0) ? 0 : f12Var.W.e, (ni9Var.p3() || this.R || !f12Var.e2) ? 0 : pm.M(62.0f)) + this.T;
        if (ni9Var.getPaddingTop() != currentActionBarHeight || ni9Var.getPaddingBottom() != u) {
            this.m0 = true;
            ni9Var.y1(0, currentActionBarHeight, 0, u);
            this.m0 = false;
        }
        y0();
    }

    @Override // t02
    public final void S() {
        this.b0 = -1;
    }

    @Override // t02
    public final void T(t02 t02Var) {
        this.d.j2.setTitle("");
        this.N.j3.O(false);
        s0(false);
        post(new d72(this, (byte) 5));
    }

    @Override // t02
    public final void V() {
        this.N.E0(0);
    }

    @Override // t02
    public final boolean W(boolean z, int i, int i2, long j, boolean z2) {
        n57 n57Var;
        bu1 bu1Var;
        j4a j4aVar;
        long j2;
        n57 n57Var2;
        pr1 pr1Var;
        iy1 iy1Var;
        pr1 pr1Var2;
        int i3 = this.M;
        boolean I4 = rd7.w1(i3).I4();
        byte b = 0;
        ni9 ni9Var = this.N;
        if (!I4 && !yhf.h(i3).p() && n8i.d(ni9Var.w3, ni9Var.x3)) {
            ch9.z0(this.c, getContext(), new f72(ni9Var, b), new d72(this, (byte) 2));
            return false;
        }
        if (ni9Var.p3() && !ni9Var.r3()) {
            if (ni9Var.R3()) {
                boolean I42 = rd7.w1(i3).I4();
                f12 f12Var = this.d;
                if (I42) {
                    ArrayList e3 = ni9Var.e3();
                    if (!e3.isEmpty()) {
                        ArrayList G2 = ni9Var.G2();
                        ArrayList D2 = ni9Var.D2();
                        ArrayList a = l8i.a(i3, e3);
                        e eVar = f12Var.n1;
                        if (eVar instanceof ku1) {
                            ku1 ku1Var = (ku1) eVar;
                            n57 n57Var3 = ku1Var.K5;
                            n57 n57Var4 = ku1Var.q4;
                            bu1 bu1Var2 = ku1Var.I5;
                            long t7 = ku1Var.t7();
                            j4aVar = ku1Var.h7();
                            n57Var = n57Var4;
                            bu1Var = bu1Var2;
                            j2 = t7;
                            n57Var2 = n57Var3;
                        } else {
                            n57Var = null;
                            bu1Var = null;
                            j4aVar = null;
                            j2 = 0;
                            n57Var2 = null;
                        }
                        u6a.Q(l5.a(f12Var.Q2), e3, G2, D2, a, f12Var.k0(), n57Var2, n57Var, bu1Var, z, i, i2, j4aVar, j, j2, 0L);
                        e eVar2 = f12Var.n1;
                        if ((eVar2 instanceof ku1) && (pr1Var = ((ku1) eVar2).e0) != null && (iy1Var = pr1Var.R3) != null) {
                            iy1Var.P(null, z, i, i2, 0L);
                        }
                        f12Var.V(true);
                        return true;
                    }
                } else {
                    e eVar3 = f12Var.n1;
                    if ((eVar3 instanceof ku1) && (pr1Var2 = ((ku1) eVar3).e0) != null) {
                        pr1Var2.K1(n8i.g(ni9Var.w3), z, i, i2);
                        f12Var.V(true);
                        return true;
                    }
                }
            } else {
                si9 si9Var = this.O;
                if (si9Var != null) {
                    si9Var.setSendEnabled(ni9Var.R3());
                    return false;
                }
            }
        }
        return false;
    }

    @Override // t02
    public final boolean X() {
        return !this.N.p3();
    }

    @Override // t02
    public final boolean a0() {
        return false;
    }

    @Override // t02
    public final boolean b() {
        return true;
    }

    public final void d0(uv5 uv5Var, em0 em0Var, oic oicVar, int i, String str, int i2, uv5 uv5Var2) {
        uv5Var.i(em0Var != null && em0Var.b.getClass() == oicVar.getClass(), i, null, str, new po1(this, em0Var, oicVar, uv5Var2, (byte) 7));
        uv5Var.B().a.setTypeface(pm.r1("fonts/mw_bold.ttf"));
        uv5Var.B().a.setTextSize(1, i2);
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.o5) {
            w0();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        ni9 ni9Var = this.N;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if ((this.d.n1 instanceof ku1) && ni9Var.v2() && m0()) {
                sr2.u(null, 2131745531, new d41(this.O, this.c), R.raw.contact_check, 36);
                return true;
            }
        } else if (!ni9Var.m3(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        d24 d24Var;
        ni9 ni9Var = this.N;
        di9 di9Var = ni9Var.y3;
        pte pteVar = ni9Var.z3;
        if (di9Var.w() && pteVar.onTouchEvent(motionEvent)) {
            return true;
        }
        int height = (((!this.S || (d24Var = this.Q) == null) ? getHeight() - this.T : (int) d24Var.getY()) - pm.M(60.0f)) - this.j0;
        if (motionEvent.getAction() == 0 && this.R && motionEvent.getY() < height) {
            i0(false);
        }
        if ((motionEvent.getAction() != 0 || (motionEvent.getY() > pm.M(60.0f) && motionEvent.getY() < height)) && pteVar.b(motionEvent)) {
            motionEvent.setAction(3);
        }
        if (motionEvent.getY() >= height || !ni9Var.n3(motionEvent)) {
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

    public final boolean g0() {
        final byte b = 1;
        ni9 ni9Var = this.N;
        if (ni9Var == null || !ni9Var.p3()) {
            return true;
        }
        final byte b2 = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
        String M0 = md6.M0(2131753946, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = md6.M0(2131753947, null);
        alertDialog$Builder.g(md6.M0(2131751521, null), new te(this) { // from class: z62
            public final /* synthetic */ k72 b;

            {
                this.b = this;
            }

            @Override // te
            public final void r(bf bfVar2, int i) {
                byte b3 = b;
                k72 k72Var = this.b;
                switch (b3) {
                    case 0:
                        k72Var.m0();
                        k72Var.d.dismiss();
                        break;
                    default:
                        k72Var.d.dismiss();
                        break;
                }
            }
        });
        alertDialog$Builder.j(md6.M0(2131745475, null), new te(this) { // from class: z62
            public final /* synthetic */ k72 b;

            {
                this.b = this;
            }

            @Override // te
            public final void r(bf bfVar2, int i) {
                byte b3 = b2;
                k72 k72Var = this.b;
                switch (b3) {
                    case 0:
                        k72Var.m0();
                        k72Var.d.dismiss();
                        break;
                    default:
                        k72Var.d.dismiss();
                        break;
                }
            }
        });
        alertDialog$Builder.c(-2);
        alertDialog$Builder.o();
        return false;
    }

    @Override // t02
    public int getCurrentItemTop() {
        ni9 ni9Var = this.N;
        if (ni9Var.getChildCount() <= 0) {
            int paddingTop = ni9Var.getPaddingTop();
            this.a0 = paddingTop;
            ni9Var.setTopGlowOffset(paddingTop);
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        boolean z = false;
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < ni9Var.getChildCount(); i2++) {
            View childAt = ni9Var.getChildAt(i2);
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
        f12 f12Var = this.d;
        if (!z2 && ni9Var.getTranslationY() == 0.0f && !f12Var.k() && !f12Var.y3) {
            this.b0 = i;
        }
        int translationY = i + ((int) ni9Var.getTranslationY());
        ni9Var.setTopGlowOffset(Math.max(0, translationY));
        int i3 = translationY - f12Var.W.c;
        int M = pm.M(7.0f);
        if (i3 < pm.M(7.0f) || !z) {
            i3 = M;
        }
        this.a0 = i3;
        return i3;
    }

    @Override // t02
    public int getFirstOffset() {
        return pm.M(56.0f) + getListTopPadding();
    }

    @Override // t02
    public int getImeMode() {
        return 1;
    }

    @Override // t02
    public int getListTopPadding() {
        int paddingTop = this.N.getPaddingTop();
        f12 f12Var = this.d;
        int i = paddingTop - f12Var.W.c;
        f12Var.getClass();
        return i - a.getCurrentActionBarHeight();
    }

    public fte getTextSelectionHelper() {
        return this.N.getTextSelectionHelper();
    }

    public final int h0() {
        ni9 ni9Var = this.N;
        if (ni9Var.getChildCount() <= 0) {
            return ni9Var.getPaddingTop();
        }
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < ni9Var.getChildCount(); i2++) {
            View childAt = ni9Var.getChildAt(i2);
            if (RecyclerView.U(childAt) >= 0 && childAt.getTop() < i) {
                i = childAt.getTop();
            }
        }
        return i == Integer.MAX_VALUE ? ni9Var.getPaddingTop() : i;
    }

    public final void i0(boolean z) {
        if (this.S) {
            this.S = false;
            d24 d24Var = this.Q;
            if (d24Var != null) {
                d24Var.r(false);
                if (!z) {
                    this.Q.y();
                }
            }
        }
        this.U = null;
        d24 d24Var2 = this.Q;
        if (d24Var2 != null) {
            d24Var2.setTranslationY(0.0f);
            this.Q.setVisibility(8);
        }
        this.R = false;
        this.T = 0;
        si9 si9Var = this.O;
        if (si9Var != null) {
            si9Var.setEmojiOpened(false);
        }
        s0(false);
        requestLayout();
    }

    @Override // t02
    public final void j(ArrayList arrayList) {
        ni9 ni9Var = this.N;
        arrayList.add(ni9Var);
        arrayList.add(ni9Var.getOverlayView());
    }

    public final /* synthetic */ void j0(ValueAnimator valueAnimator) {
        if (this.f0 == valueAnimator) {
            setListTopProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    @Override // t02
    public final boolean k() {
        return true;
    }

    public final void k0() {
        float f;
        float f2;
        int M = this.S ? pm.M(245.0f) : this.T;
        d24 d24Var = this.Q;
        if (d24Var != null) {
            if (this.R) {
                f2 = (this.T - M) + (this.S ? this.n0 : 0.0f);
            } else {
                f2 = 0.0f;
            }
            d24Var.setTranslationY(f2);
        }
        si9 si9Var = this.O;
        if (si9Var != null) {
            boolean z = this.R;
            if (z) {
                f = M;
            } else {
                f = (this.k0 || this.T > 0) ? 0 : this.d.W.e;
            }
            if (!z || this.S) {
                f -= this.n0;
            }
            si9Var.getBottomContainer().animate().cancel();
            si9Var.getBottomContainer().setTranslationY(-f);
            boolean z2 = this.R;
            float f3 = z2 ? M : 0.0f;
            if (!z2 || this.S) {
                f3 -= this.n0;
            }
            si9Var.setBottomGradientTranslationY(-f3);
            if (this.l0 != this.j0) {
                ViewPropertyAnimator animate = si9Var.getBottomInnerContainer().animate();
                this.l0 = this.j0;
                animate.translationY(-r1).setDuration(320L).setInterpolator(q33.h).start();
            }
        }
    }

    public final void l0(int i, int i2) {
        f12 f12Var = this.d;
        if (f12Var.n1 == null) {
            return;
        }
        f12 f12Var2 = new f12(getContext(), f12Var.n1, false, false, true, this.c);
        f12Var2.g3 = new yg2(this, f12Var2, (byte) 17);
        f12Var2.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        f12Var2.X0(1, true);
        f12Var2.Z(i);
        f12Var2.y4 = new e72(this, f12Var2);
        f12Var2.c1 = new e72(this, f12Var2);
        f12Var2.b1 = new j72(this, f12Var2, (byte) 0);
        f12Var2.v0();
        if (i2 != 0) {
            f12Var2.I0(i2);
        }
        f12Var2.u(true, false);
        f12Var2.show();
    }

    public final boolean m0() {
        e eVar = this.d.n1;
        if (!(eVar instanceof ku1)) {
            return false;
        }
        ku1 ku1Var = (ku1) eVar;
        ni9 ni9Var = this.N;
        if (!ni9Var.v2()) {
            return false;
        }
        prc n2 = ni9Var.n2();
        ut6.e0(l5.a(this.M).a).W1(ku1Var.a(), ku1Var.U5(ku1Var.K5), "", null, null, null, null, 0L, false, false, n2);
        pr1 pr1Var = ku1Var.e0;
        if (pr1Var == null) {
            return true;
        }
        pr1Var.setRichDraftPreview(n2);
        return true;
    }

    public final kg9 n0() {
        ni9 ni9Var = this.N;
        kg9 focusedEditTextOrNull = ni9Var.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull == null) {
            kg9 kg9Var = this.U;
            return kg9Var != null ? kg9Var : ni9Var.U2();
        }
        this.U = focusedEditTextOrNull;
        this.V = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        return focusedEditTextOrNull;
    }

    public final int o0(kg9 kg9Var) {
        return (kg9Var != this.U || this.N.getFocusedEditTextOrNull() == kg9Var) ? Math.max(0, kg9Var.getSelectionEnd()) : Math.min(this.V, kg9Var.length());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        jq7.f(this.M).b(this, jq7.o5);
        w0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jq7.f(this.M).n(this, jq7.o5);
    }

    public final void q0() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ds1(this, (byte) 8));
        ofFloat.addListener(new cz0(this, (byte) 23));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(q33.h);
        this.f0 = ofFloat;
        ofFloat.start();
    }

    @Override // t02
    public final int r() {
        return 0;
    }

    public final void r0() {
        boolean z = this.R;
        f12 f12Var = this.d;
        ni9 ni9Var = this.N;
        if (z) {
            kg9 U2 = ni9Var.U2();
            if (U2 != null) {
                U2.P();
                f12Var.v(U2);
            }
            i0(true);
            return;
        }
        if (this.Q == null) {
            d24 d24Var = new d24(f12Var.n1, true, false, false, getContext(), true, null, f12Var.B2, true, this.c, false, false);
            this.Q = d24Var;
            d24Var.setVisibility(8);
            d24 d24Var2 = this.Q;
            d24Var2.z2 = false;
            d24Var2.setBottomInset(f12Var.W.e);
            View view = this.Q.w;
            if (view != null) {
                view.setVisibility(8);
            }
            this.Q.setDelegate(new yhg(this, (byte) 19));
            addView(this.Q, f2i.e(-1, getEmojiPanelHeight(), 87));
        }
        int emojiPanelHeight = getEmojiPanelHeight();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Q.getLayoutParams();
        layoutParams.height = emojiPanelHeight;
        this.Q.setLayoutParams(layoutParams);
        this.Q.setTranslationY(0.0f);
        this.Q.setVisibility(0);
        this.R = true;
        this.T = emojiPanelHeight;
        kg9 U22 = ni9Var.U2();
        if (U22 != null) {
            f12Var.j(U22);
        }
        si9 si9Var = this.O;
        if (si9Var != null) {
            si9Var.setEmojiOpened(true);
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

    @Override // t02
    public final boolean s() {
        boolean z = this.S;
        if (z) {
            if (z) {
                this.S = false;
                d24 d24Var = this.Q;
                if (d24Var != null) {
                    d24Var.r(false);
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
        f12 f12Var = this.d;
        c02 c02Var = f12Var.E2;
        if (f12Var.z4 != z2) {
            f12Var.z4 = z2;
            if (f12Var.e2) {
                c02Var.animate().cancel();
                if (!z2) {
                    c02Var.setVisibility(0);
                }
                if (z) {
                    c02Var.animate().alpha(z2 ? 0.0f : 1.0f).translationY(z2 ? pm.M(48.0f) : 0.0f).setDuration(180L).withEndAction(new sz1(f12Var, z2, (byte) 2)).start();
                } else {
                    c02Var.setAlpha(z2 ? 0.0f : 1.0f);
                    c02Var.setTranslationY(z2 ? pm.M(48.0f) : 0.0f);
                    c02Var.setVisibility(z2 ? 4 : 0);
                }
            }
        }
        if (!z2 && !f12Var.V0 && f12Var.e2) {
            i = pm.M(62.0f);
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
            f12 f12Var = this.d;
            if (!f12Var.V0 && f12Var.e2) {
                i = pm.M(62.0f);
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
        ni9 ni9Var = this.N;
        fte textSelectionHelper = ni9Var.getTextSelectionHelper();
        si9 si9Var = this.O;
        if (si9Var == null || textSelectionHelper == null || !textSelectionHelper.w()) {
            return;
        }
        int[] M4 = ni9Var.M4();
        si9Var.setQuoteState(M4 != null && ni9Var.M3(M4[0], M4[1]));
        boolean Q3 = ni9Var.Q3();
        int[] iArr = q0;
        if (Q3) {
            fte textSelectionHelper2 = ni9Var.getTextSelectionHelper();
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
            kg9 Z4 = z3 ? ni9Var.Z4(i3, i4) : null;
            int max3 = Math.max(0, Math.min(i6, i7));
            int max4 = Z4 == null ? 0 : Math.max(0, Math.min(Math.max(i6, i7), Z4.length()));
            this.O.c(i8, Z4 != null && max3 < max4 && gqg.h(Z4.getText(), max3, max4), Z4 != null && max3 < max4 && gqg.g(Z4.getText(), max3, max4), z3, ni9Var.p2(), true);
            return;
        }
        if (ni9Var.B3()) {
            fte textSelectionHelper3 = ni9Var.getTextSelectionHelper();
            kg9 x2 = ni9Var.x2(textSelectionHelper3.p0);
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
            this.O.c(i2, x2 != null && max < max2 && gqg.h(x2.getText(), max, max2), x2 != null && max < max2 && gqg.g(x2.getText(), max, max2), true, ni9Var.p2(), true);
            return;
        }
        int i16 = textSelectionHelper.p0;
        int i17 = textSelectionHelper.s0;
        int i18 = textSelectionHelper.r0;
        int i19 = textSelectionHelper.u0;
        boolean z4 = i16 >= 0 && i17 >= 0 && i17 >= i16 && i17 < ni9Var.A4.size();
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
            Editable S4 = ni9Var.S4(i16, i18, i17, i24);
            if (S4 == null ? false : gqg.h(S4, Math.max(0, Math.min(i18, i24)), Math.max(i18, i24))) {
                z = true;
                if (z4) {
                    Editable S42 = ni9Var.S4(i16, i18, i17, i24);
                    if (S42 == null ? false : gqg.g(S42, Math.max(0, Math.min(i18, i24)), Math.max(i18, i24))) {
                        z2 = true;
                        this.O.c(i, z, z2, !z4 && i16 == i17, ni9Var.p2(), !ni9Var.N3());
                    }
                }
                z2 = false;
                if (z4) {
                }
                this.O.c(i, z, z2, !z4 && i16 == i17, ni9Var.p2(), !ni9Var.N3());
            }
        }
        z = false;
        if (z4) {
        }
        z2 = false;
        if (z4) {
        }
        this.O.c(i, z, z2, !z4 && i16 == i17, ni9Var.p2(), !ni9Var.N3());
    }

    public final void v0() {
        si9 si9Var = this.O;
        if (si9Var != null) {
            ni9 ni9Var = this.N;
            boolean v2 = ni9Var.v2();
            gh9 gh9Var = ni9Var.U3;
            boolean z = (gh9Var == null || gh9Var.c.isEmpty()) ? false : true;
            ImageView imageView = si9Var.r;
            ImageView imageView2 = si9Var.n;
            imageView2.setEnabled(v2);
            imageView2.setAlpha(v2 ? 1.0f : 0.35f);
            imageView.setEnabled(z);
            imageView.setAlpha(z ? 1.0f : 0.35f);
        }
    }

    @Override // t02
    public final void w() {
        h77 h77Var = this.o0;
        if (h77Var != null) {
            h77Var.g();
            this.o0 = null;
        }
        s4f s4fVar = this.P;
        if (s4fVar != null) {
            s4fVar.b();
        }
        ni9 ni9Var = this.N;
        if (ni9Var != null) {
            ni9Var.A2();
        }
        d24 d24Var = this.Q;
        if (d24Var != null) {
            d24Var.z();
        }
    }

    public final void w0() {
        si9 si9Var = this.O;
        if (si9Var != null) {
            int i = this.M;
            boolean z = false;
            boolean z2 = (rd7.w1(i).I4() || yhf.h(i).p()) ? false : true;
            oy1 sendButton = si9Var.getSendButton();
            if (z2) {
                ni9 ni9Var = this.N;
                if (n8i.d(ni9Var.w3, ni9Var.x3)) {
                    z = true;
                }
            }
            sendButton.setLocked(z);
            si9Var.setPremiumLocked(z2);
        }
    }

    @Override // t02
    public final boolean x() {
        ni9 ni9Var = this.N;
        if (ni9Var == null) {
            return false;
        }
        ni9Var.A2();
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0068, code lost:
    
        if ((r7 instanceof ekc) == false) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x0() {
        em0 V2;
        si9 si9Var = this.O;
        if (si9Var == null) {
            return;
        }
        ni9 ni9Var = this.N;
        fte textSelectionHelper = ni9Var.getTextSelectionHelper();
        if (textSelectionHelper == null || !textSelectionHelper.w()) {
            V2 = ni9Var.V2();
        } else {
            int i = textSelectionHelper.p0;
            V2 = i == textSelectionHelper.s0 ? ni9Var.J4(i) : null;
        }
        int i2 = 4;
        int i3 = 0;
        if (ni9Var.W2() == null) {
            if (V2 != null) {
                if (!V2.a() && !V2.b() && !V2.c()) {
                    oic oicVar = V2.b;
                    if (!(oicVar instanceof ejc)) {
                        if (!(oicVar instanceof kkc)) {
                            if (oicVar instanceof xjc) {
                                i2 = 7;
                            } else {
                                if (!ni9.H3(oicVar)) {
                                    oic oicVar2 = V2.b;
                                    if (!(oicVar2 instanceof akc)) {
                                        if (!(oicVar2 instanceof dkc)) {
                                            if (!(oicVar2 instanceof vic)) {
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
                oic oicVar3 = V2.b;
                if (oicVar3 instanceof ojc) {
                    i3 = R.drawable.iv_h1;
                } else if (oicVar3 instanceof pjc) {
                    i3 = R.drawable.iv_h2;
                } else if (oicVar3 instanceof qjc) {
                    i3 = R.drawable.iv_h3;
                } else if (oicVar3 instanceof rjc) {
                    i3 = R.drawable.iv_h4;
                } else if (oicVar3 instanceof sjc) {
                    i3 = R.drawable.iv_h5;
                } else if (oicVar3 instanceof tjc) {
                    i3 = R.drawable.iv_h6;
                } else if (oicVar3 instanceof dkc) {
                    i3 = R.drawable.iv_code;
                } else if (oicVar3 instanceof vic) {
                    i3 = R.drawable.iv_quote;
                } else if (oicVar3 instanceof ekc) {
                    i3 = R.drawable.iv_pullquote;
                } else if (oicVar3 instanceof ljc) {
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
        si9Var.d(i2, i3);
    }

    public final void y0() {
        si9 si9Var = this.O;
        if (si9Var == null) {
            return;
        }
        f12 f12Var = this.d;
        int i = f12Var.W.c;
        f12Var.getClass();
        si9Var.setTopButtonsOffset((((a.getCurrentActionBarHeight() - pm.M(44.0f)) / 2) + i) - pm.M(8.0f));
        si9Var.setTopButtonsTranslationY(Math.max(0, (h0() + ((int) this.N.getTranslationY())) - r1));
    }

    @Override // t02
    public final boolean z() {
        return g0();
    }
}
