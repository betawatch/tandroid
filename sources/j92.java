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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class j92 extends k22 implements as7 {
    public static final int[] n0 = {1, 2, 16, 8, 256, 4, TLObject.FLAG_14, 32768};
    public final int J;
    public final yn9 K;
    public final do9 L;
    public o3c M;
    public r44 N;
    public boolean O;
    public boolean P;
    public int Q;
    public nl9 R;
    public int S;
    public cy5 T;
    public int U;
    public int V;
    public float W;
    public boolean a0;
    public boolean b0;
    public ValueAnimator c0;
    public int d0;
    public final z82 e0;
    public boolean f0;
    public int g0;
    public boolean h0;
    public int i0;
    public boolean j0;
    public float k0;
    public ta7 l0;
    public final z82 m0;

    public j92(int i, w22 w22Var, stb stbVar, Context context) {
        super(w22Var, stbVar, context);
        f92 f92Var = new f92(this);
        this.V = -1;
        this.e0 = new z82(this, (byte) 3);
        this.f0 = true;
        this.m0 = new z82(this, (byte) 4);
        this.J = i;
        this.r = true;
        this.n = true;
        yn9 yn9Var = new yn9(context, i, stbVar, new n17(this, stbVar, (byte) 14));
        this.K = yn9Var;
        byte b = 0;
        yn9Var.setAdaptiveLinkDialogs(false);
        yn9Var.setAllowTapAboveContent(false);
        addView(yn9Var, tye.e(-1, -1, es7.D1));
        addView(yn9Var.getOverlayView(), tye.e(-1, -1, es7.D1));
        a(yn9Var);
        yn9Var.I4();
        lm9 lm9Var = yn9Var.R3;
        if (lm9Var != null) {
            lm9Var.j();
        }
        setFocusable(true);
        setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            setDefaultFocusHighlightEnabled(false);
        }
        setBackground(null);
        setForeground(null);
        do9 do9Var = new do9(context, f92Var);
        this.L = do9Var;
        do9Var.setBackVisible(false);
        do9Var.setTopGradientVisible(false);
        v0();
        addView(do9Var, tye.e(-1, -1, es7.D1));
        do9Var.setClipChildren(false);
        setClipChildren(false);
        u0();
        w0();
        r0(false);
        getViewTreeObserver().addOnGlobalFocusChangeListener(new d92(this, b));
    }

    private int getEmojiPanelHeight() {
        w22 w22Var = this.d;
        int R = w22Var.y2.R();
        if (R <= 0) {
            R = zg7.d1().getInt(w22Var.o() ? "kbd_height_land3" : "kbd_height", ol.M(200.0f));
        }
        if (R <= 0) {
            R = ol.M(200.0f);
        }
        return R + w22Var.T.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void o0(Context context, final String str, final qic qicVar, stb stbVar) {
        ky0 h = dn9.h(1, stbVar, context, true);
        LinearLayout j = dn9.j(context, 1);
        final String[] strArr = {str == null ? "" : str};
        ImageView imageView = new ImageView(context);
        imageView.setPadding(ol.M(4.0f), ol.M(4.0f), ol.M(4.0f), ol.M(4.0f));
        int M = ol.M(8.0f);
        int i = xtb.G6;
        ShapeDrawable b0 = xtb.b0(M, xtb.p1(0.05f, xtb.v0(i, stbVar)));
        rub K = vub.K(0.05f, i);
        imageView.setBackground(b0);
        vub.j(imageView, b0, K, null, stbVar);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(imageView, new FrameLayout.LayoutParams(-2, -2, 17));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.setFillViewport(true);
        horizontalScrollView.setVisibility(8);
        horizontalScrollView.addView(frameLayout, new FrameLayout.LayoutParams(-2, -2));
        j.addView(horizontalScrollView, tye.t(-1, -2, 49, 12, 2, 12, 0));
        a61 i2 = utb.i(24, stbVar, context, true);
        final boolean[] zArr = {false};
        final boolean[] zArr2 = {false};
        ko0 ko0Var = new ko0((Object) strArr, (Object) horizontalScrollView, (Object) i2, (Object) zArr2, (Object) new c(strArr, (byte) 29), (Object) imageView, (Object) stbVar, (Object) new int[]{6}, (byte) 2);
        final bw3 bw3Var = new bw3(context, pf6.M0(2131753993, null), true, false, -1, stbVar);
        aw3 aw3Var = bw3Var.d;
        aw3Var.setImeOptions(6);
        aw3Var.setMaxLines(5);
        int M2 = ol.M(24.0f);
        int i3 = xtb.d6;
        ShapeDrawable b02 = xtb.b0(M2, xtb.v0(i3, stbVar));
        rub M3 = vub.M(i3);
        bw3Var.setBackground(b02);
        vub.j(bw3Var, b02, M3, null, stbVar);
        bw3Var.setText(strArr[0]);
        aw3Var.addTextChangedListener(new pz(strArr, ko0Var, false, (byte) 3));
        j.addView(bw3Var, tye.t(-1, -2, 55, 12, 8, 12, 0));
        i2.setText(pf6.M0(2131751311, null));
        j.addView(i2, tye.t(-1, 48, 55, 12, 12, 12, 12));
        ko0Var.run();
        h.N = j;
        h.G0 = new DialogInterface.OnDismissListener() { // from class: w82
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                aw3 aw3Var2 = bw3.this.d;
                aw3Var2.clearFocus();
                ol.u1(aw3Var2);
                boolean[] zArr3 = zArr;
                if (zArr3[0] || zArr2[0]) {
                    return;
                }
                String[] strArr2 = strArr;
                if (TextUtils.equals(str, strArr2[0])) {
                    return;
                }
                zArr3[0] = true;
                qicVar.a(strArr2[0]);
            }
        };
        h.show();
        int i4 = xtb.a7;
        h.p0(i4);
        h.I(i4);
        i2.setOnClickListener(new uh(i2, zArr, qicVar, strArr, h, (byte) 6));
        ol.e3(new x82(bw3Var, 0 == true ? 1 : 0), 200L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setListTopProgress(float f) {
        float f2 = 0.0f;
        if (this.a0) {
            f2 = (1.0f - Utilities.i(f, 1.0f, 0.0f)) * this.W;
        }
        yn9 yn9Var = this.K;
        if (yn9Var.getTranslationY() != f2) {
            yn9Var.setTranslationY(f2);
            this.d.q1(this, 0);
            x0();
        }
    }

    @Override // k22
    public final void A() {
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

    @Override // k22
    public final void B() {
        this.V = -1;
        o3c o3cVar = this.M;
        if (o3cVar != null) {
            o3cVar.a();
        }
        if (this.O) {
            h0(false);
        }
    }

    @Override // k22
    public final void E() {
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

    @Override // k22
    public final void F(float f, float f2) {
        this.k0 = f2;
        this.d0++;
        e0(f);
        j0();
    }

    @Override // k22
    public final void H() {
        this.k0 = 0.0f;
        this.K.removeCallbacks(this.e0);
        if (this.c0 == null) {
            if (this.a0 && this.d0 == 0) {
                p0();
            } else {
                this.a0 = false;
                e0(1.0f);
            }
        }
        this.h0 = this.d.x0();
        j0();
        x0();
    }

    @Override // k22
    public final void I(boolean z) {
        this.h0 = z;
        w22 w22Var = this.d;
        int i = w22Var.b0;
        if (i < 0) {
            i = w22Var.T.g;
        }
        this.k0 = Math.max(0, i - w22Var.T.e) - w22Var.o3.a;
        int g0 = g0();
        int i2 = this.V;
        yn9 yn9Var = this.K;
        float translationY = yn9Var.getChildCount() > 0 ? ((i2 < 0 || this.a0) ? g0 + yn9Var.getTranslationY() : i2) - g0 : 0.0f;
        this.W = translationY;
        this.b0 = z;
        this.a0 = translationY != 0.0f;
        ValueAnimator valueAnimator = this.c0;
        if (valueAnimator != null) {
            this.c0 = null;
            valueAnimator.cancel();
        }
        e0(z ? 0.0f : 1.0f);
        this.d0 = 0;
        if (this.a0) {
            z82 z82Var = this.e0;
            yn9Var.removeCallbacks(z82Var);
            yn9Var.postOnAnimation(z82Var);
        }
        j0();
        if (z && this.O && !this.P) {
            h0(false);
        }
        x0();
    }

    @Override // k22
    public final void N(int i, int i2) {
        int M;
        cy5 cy5Var;
        boolean z = this.h0;
        w22 w22Var = this.d;
        boolean x0 = w22Var.x0();
        this.h0 = x0;
        if (!x0 && z && (cy5Var = this.T) != null) {
            cy5Var.v();
            this.T = null;
        }
        if (this.h0 || this.Q > ol.M(20.0f)) {
            M = ol.M(52.0f);
            w22Var.J = false;
        } else {
            M = (w22Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - ol.M(52.0f);
            if (M < 0) {
                M = 0;
            }
            w22Var.J = true;
        }
        int currentActionBarHeight = a.getCurrentActionBarHeight() + w22Var.T.c + M;
        yn9 yn9Var = this.K;
        int w = dn9.w(110.0f, (this.h0 || this.Q > 0) ? 0 : w22Var.T.e, (yn9Var.n3() || this.O || !w22Var.b2) ? 0 : ol.M(62.0f)) + this.Q;
        if (yn9Var.getPaddingTop() != currentActionBarHeight || yn9Var.getPaddingBottom() != w) {
            this.j0 = true;
            yn9Var.x1(0, currentActionBarHeight, 0, w);
            this.j0 = false;
        }
        x0();
    }

    @Override // k22
    public final void S() {
        this.V = -1;
    }

    @Override // k22
    public final void T(k22 k22Var) {
        this.d.g2.setTitle("");
        this.K.g3.O(false);
        r0(false);
        post(new z82(this, (byte) 5));
    }

    @Override // k22
    public final void V() {
        this.K.C0(0);
    }

    @Override // k22
    public final boolean W(boolean z, int i, int i2, long j, boolean z2) {
        t87 t87Var;
        qv1 qv1Var;
        naa naaVar;
        long j2;
        t87 t87Var2;
        ns1 ns1Var;
        zz1 zz1Var;
        ns1 ns1Var2;
        int i3 = this.J;
        boolean C4 = zg7.s1(i3).C4();
        byte b = 0;
        yn9 yn9Var = this.K;
        if (!C4 && !ygc.h(i3).p() && ep9.d(yn9Var.t3, yn9Var.u3)) {
            hm9.r0(this.c, getContext(), new b92(yn9Var, b), new z82(this, (byte) 2));
            return false;
        }
        if (yn9Var.n3() && !yn9Var.p3()) {
            if (yn9Var.P3()) {
                boolean C42 = zg7.s1(i3).C4();
                w22 w22Var = this.d;
                if (C42) {
                    ArrayList c3 = yn9Var.c3();
                    if (!c3.isEmpty()) {
                        ArrayList E2 = yn9Var.E2();
                        ArrayList B2 = yn9Var.B2();
                        ArrayList a = dp9.a(i3, c3);
                        e eVar = w22Var.k1;
                        if (eVar instanceof bw1) {
                            bw1 bw1Var = (bw1) eVar;
                            t87 t87Var3 = bw1Var.F5;
                            t87 t87Var4 = bw1Var.m4;
                            qv1 qv1Var2 = bw1Var.D5;
                            long j7 = bw1Var.j7();
                            naaVar = bw1Var.X6();
                            t87Var = t87Var4;
                            qv1Var = qv1Var2;
                            j2 = j7;
                            t87Var2 = t87Var3;
                        } else {
                            t87Var = null;
                            qv1Var = null;
                            naaVar = null;
                            j2 = 0;
                            t87Var2 = null;
                        }
                        dda.Q(k5.a(w22Var.N2), c3, E2, B2, a, w22Var.k0(), t87Var2, t87Var, qv1Var, z, i, i2, naaVar, j, j2, 0L);
                        e eVar2 = w22Var.k1;
                        if ((eVar2 instanceof bw1) && (ns1Var = ((bw1) eVar2).a0) != null && (zz1Var = ns1Var.O3) != null) {
                            zz1Var.w(null, z, i, i2, 0L);
                        }
                        w22Var.W(true);
                        return true;
                    }
                } else {
                    e eVar3 = w22Var.k1;
                    if ((eVar3 instanceof bw1) && (ns1Var2 = ((bw1) eVar3).a0) != null) {
                        ns1Var2.D1(ep9.g(yn9Var.t3), z, i, i2);
                        w22Var.W(true);
                        return true;
                    }
                }
            } else {
                do9 do9Var = this.L;
                if (do9Var != null) {
                    do9Var.setSendEnabled(yn9Var.P3());
                    return false;
                }
            }
        }
        return false;
    }

    @Override // k22
    public final boolean X() {
        return !this.K.n3();
    }

    @Override // k22
    public final boolean a0() {
        return false;
    }

    @Override // k22
    public final boolean b() {
        return true;
    }

    public final void d0(cy5 cy5Var, jl0 jl0Var, TL_iv.PageBlock pageBlock, int i, String str, int i2, cy5 cy5Var2) {
        cy5Var.i(jl0Var != null && jl0Var.b.getClass() == pageBlock.getClass(), i, null, str, new cp1(this, jl0Var, pageBlock, cy5Var2, (byte) 7));
        cy5Var.B().a.setTypeface(ol.o1("fonts/mw_bold.ttf"));
        cy5Var.B().a.setTextSize(1, i2);
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.i5) {
            v0();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        yn9 yn9Var = this.K;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if ((this.d.k1 instanceof bw1) && yn9Var.t2() && l0()) {
                wt2.v(null, 2131745717, new b41(this.L, this.c), R.raw.contact_check, 36);
                return true;
            }
        } else if (!yn9Var.k3(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        r44 r44Var;
        yn9 yn9Var = this.K;
        mn9 mn9Var = yn9Var.v3;
        ksb ksbVar = yn9Var.w3;
        if (mn9Var.w() && ksbVar.onTouchEvent(motionEvent)) {
            return true;
        }
        int height = (((!this.P || (r44Var = this.N) == null) ? getHeight() - this.Q : (int) r44Var.getY()) - ol.M(60.0f)) - this.g0;
        if (motionEvent.getAction() == 0 && this.O && motionEvent.getY() < height) {
            h0(false);
        }
        if ((motionEvent.getAction() != 0 || (motionEvent.getY() > ol.M(60.0f) && motionEvent.getY() < height)) && ksbVar.b(motionEvent)) {
            motionEvent.setAction(3);
        }
        if (motionEvent.getY() >= height || !yn9Var.l3(motionEvent)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    public final void e0(float f) {
        if (this.c0 != null) {
            return;
        }
        if (!this.b0) {
            f = 1.0f - f;
        }
        setListTopProgress(f);
    }

    public final boolean f0() {
        final byte b = 1;
        yn9 yn9Var = this.K;
        if (yn9Var == null || !yn9Var.n3()) {
            return true;
        }
        final byte b2 = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
        String M0 = pf6.M0(2131753978, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = pf6.M0(2131753979, null);
        alertDialog$Builder.g(pf6.M0(2131751555, null), new md(this) { // from class: v82
            public final /* synthetic */ j92 b;

            {
                this.b = this;
            }

            @Override // md
            public final void n(pd pdVar2, int i) {
                byte b3 = b;
                j92 j92Var = this.b;
                switch (b3) {
                    case 0:
                        j92Var.l0();
                        j92Var.d.dismiss();
                        break;
                    default:
                        j92Var.d.dismiss();
                        break;
                }
            }
        });
        alertDialog$Builder.j(pf6.M0(2131745661, null), new md(this) { // from class: v82
            public final /* synthetic */ j92 b;

            {
                this.b = this;
            }

            @Override // md
            public final void n(pd pdVar2, int i) {
                byte b3 = b2;
                j92 j92Var = this.b;
                switch (b3) {
                    case 0:
                        j92Var.l0();
                        j92Var.d.dismiss();
                        break;
                    default:
                        j92Var.d.dismiss();
                        break;
                }
            }
        });
        alertDialog$Builder.c(-2);
        alertDialog$Builder.o();
        return false;
    }

    public final int g0() {
        yn9 yn9Var = this.K;
        if (yn9Var.getChildCount() <= 0) {
            return yn9Var.getPaddingTop();
        }
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < yn9Var.getChildCount(); i2++) {
            View childAt = yn9Var.getChildAt(i2);
            if (RecyclerView.S(childAt) >= 0 && childAt.getTop() < i) {
                i = childAt.getTop();
            }
        }
        return i == Integer.MAX_VALUE ? yn9Var.getPaddingTop() : i;
    }

    @Override // k22
    public int getCurrentItemTop() {
        yn9 yn9Var = this.K;
        if (yn9Var.getChildCount() <= 0) {
            int paddingTop = yn9Var.getPaddingTop();
            this.U = paddingTop;
            yn9Var.setTopGlowOffset(paddingTop);
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        boolean z = false;
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < yn9Var.getChildCount(); i2++) {
            View childAt = yn9Var.getChildAt(i2);
            int S = RecyclerView.S(childAt);
            if (S == 0) {
                z = true;
            }
            if (S >= 0 && childAt.getTop() < i) {
                i = childAt.getTop();
            }
        }
        if (i == Integer.MAX_VALUE) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        boolean z2 = this.a0;
        w22 w22Var = this.d;
        if (!z2 && yn9Var.getTranslationY() == 0.0f && !w22Var.k() && !w22Var.v3) {
            this.V = i;
        }
        int translationY = i + ((int) yn9Var.getTranslationY());
        yn9Var.setTopGlowOffset(Math.max(0, translationY));
        int i3 = translationY - w22Var.T.c;
        int M = ol.M(7.0f);
        if (i3 < ol.M(7.0f) || !z) {
            i3 = M;
        }
        this.U = i3;
        return i3;
    }

    @Override // k22
    public int getFirstOffset() {
        return ol.M(56.0f) + getListTopPadding();
    }

    @Override // k22
    public int getImeMode() {
        return 1;
    }

    @Override // k22
    public int getListTopPadding() {
        int paddingTop = this.K.getPaddingTop();
        w22 w22Var = this.d;
        int i = paddingTop - w22Var.T.c;
        w22Var.getClass();
        return i - a.getCurrentActionBarHeight();
    }

    public zrb getTextSelectionHelper() {
        return this.K.getTextSelectionHelper();
    }

    public final void h0(boolean z) {
        if (this.P) {
            this.P = false;
            r44 r44Var = this.N;
            if (r44Var != null) {
                r44Var.r(false);
                if (!z) {
                    this.N.y();
                }
            }
        }
        this.R = null;
        r44 r44Var2 = this.N;
        if (r44Var2 != null) {
            r44Var2.setTranslationY(0.0f);
            this.N.setVisibility(8);
        }
        this.O = false;
        this.Q = 0;
        do9 do9Var = this.L;
        if (do9Var != null) {
            do9Var.setEmojiOpened(false);
        }
        r0(false);
        requestLayout();
    }

    public final /* synthetic */ void i0(ValueAnimator valueAnimator) {
        if (this.c0 == valueAnimator) {
            setListTopProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    @Override // k22
    public final void j(ArrayList arrayList) {
        yn9 yn9Var = this.K;
        arrayList.add(yn9Var);
        arrayList.add(yn9Var.getOverlayView());
    }

    public final void j0() {
        float f;
        float f2;
        int M = this.P ? ol.M(245.0f) : this.Q;
        r44 r44Var = this.N;
        if (r44Var != null) {
            if (this.O) {
                f2 = (this.Q - M) + (this.P ? this.k0 : 0.0f);
            } else {
                f2 = 0.0f;
            }
            r44Var.setTranslationY(f2);
        }
        do9 do9Var = this.L;
        if (do9Var != null) {
            boolean z = this.O;
            if (z) {
                f = M;
            } else {
                f = (this.h0 || this.Q > 0) ? 0 : this.d.T.e;
            }
            if (!z || this.P) {
                f -= this.k0;
            }
            do9Var.getBottomContainer().animate().cancel();
            do9Var.getBottomContainer().setTranslationY(-f);
            boolean z2 = this.O;
            float f3 = z2 ? M : 0.0f;
            if (!z2 || this.P) {
                f3 -= this.k0;
            }
            do9Var.setBottomGradientTranslationY(-f3);
            if (this.i0 != this.g0) {
                ViewPropertyAnimator animate = do9Var.getBottomInnerContainer().animate();
                this.i0 = this.g0;
                animate.translationY(-r1).setDuration(320L).setInterpolator(j63.h).start();
            }
        }
    }

    @Override // k22
    public final boolean k() {
        return true;
    }

    public final void k0(int i, int i2) {
        w22 w22Var = this.d;
        if (w22Var.k1 == null) {
            return;
        }
        w22 w22Var2 = new w22(getContext(), w22Var.k1, false, false, true, this.c);
        w22Var2.d3 = new g92(this, w22Var2);
        w22Var2.p1.getClass();
        ChatAttachAlertPhotoLayout.x0();
        w22Var2.X0(1, true);
        w22Var2.a0(i);
        w22Var2.v4 = new a92(this, w22Var2);
        w22Var2.Z0 = new a92(this, w22Var2);
        w22Var2.Y0 = new h92(this, w22Var2);
        w22Var2.v0();
        if (i2 != 0) {
            w22Var2.I0(i2);
        }
        w22Var2.u(true, false);
        w22Var2.show();
    }

    public final boolean l0() {
        e eVar = this.d.k1;
        if (!(eVar instanceof bw1)) {
            return false;
        }
        bw1 bw1Var = (bw1) eVar;
        yn9 yn9Var = this.K;
        if (!yn9Var.t2()) {
            return false;
        }
        TL_iv.RichMessage l2 = yn9Var.l2();
        hw6.d0(k5.a(this.J).a).U1(bw1Var.a(), bw1Var.N5(bw1Var.F5), "", null, null, null, null, 0L, false, false, l2);
        ns1 ns1Var = bw1Var.a0;
        if (ns1Var == null) {
            return true;
        }
        ns1Var.setRichDraftPreview(l2);
        return true;
    }

    public final nl9 m0() {
        yn9 yn9Var = this.K;
        nl9 focusedEditTextOrNull = yn9Var.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull == null) {
            nl9 nl9Var = this.R;
            return nl9Var != null ? nl9Var : yn9Var.S2();
        }
        this.R = focusedEditTextOrNull;
        this.S = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        return focusedEditTextOrNull;
    }

    public final int n0(nl9 nl9Var) {
        return (nl9Var != this.R || this.K.getFocusedEditTextOrNull() == nl9Var) ? Math.max(0, nl9Var.getSelectionEnd()) : Math.min(this.S, nl9Var.length());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        es7.f(this.J).b(this, es7.i5);
        v0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.f(this.J).n(this, es7.i5);
    }

    public final void p0() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new gt1(this, (byte) 7));
        ofFloat.addListener(new z81((Object) this, (byte) 21));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(j63.h);
        this.c0 = ofFloat;
        ofFloat.start();
    }

    @Override // k22
    public final int q() {
        return 0;
    }

    public final void q0() {
        boolean z = this.O;
        w22 w22Var = this.d;
        yn9 yn9Var = this.K;
        if (z) {
            nl9 S2 = yn9Var.S2();
            if (S2 != null) {
                S2.P();
                w22Var.v(S2);
            }
            h0(true);
            return;
        }
        if (this.N == null) {
            r44 r44Var = new r44(w22Var.k1, true, false, false, getContext(), true, null, w22Var.y2, true, this.c, false, false);
            this.N = r44Var;
            r44Var.setVisibility(8);
            r44 r44Var2 = this.N;
            r44Var2.x2 = false;
            r44Var2.setBottomInset(w22Var.T.e);
            View view = this.N.w;
            if (view != null) {
                view.setVisibility(8);
            }
            this.N.setDelegate(new i92(this));
            addView(this.N, tye.e(-1, getEmojiPanelHeight(), 87));
        }
        int emojiPanelHeight = getEmojiPanelHeight();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.N.getLayoutParams();
        layoutParams.height = emojiPanelHeight;
        this.N.setLayoutParams(layoutParams);
        this.N.setTranslationY(0.0f);
        this.N.setVisibility(0);
        this.O = true;
        this.Q = emojiPanelHeight;
        nl9 S22 = yn9Var.S2();
        if (S22 != null) {
            w22Var.j(S22);
        }
        do9 do9Var = this.L;
        if (do9Var != null) {
            do9Var.setEmojiOpened(true);
        }
        r0(false);
        requestLayout();
    }

    @Override // k22
    public final boolean r() {
        boolean z = this.P;
        if (z) {
            if (z) {
                this.P = false;
                r44 r44Var = this.N;
                if (r44Var != null) {
                    r44Var.r(false);
                    this.N.y();
                }
                j0();
                return false;
            }
        } else {
            if (this.O) {
                h0(false);
                return false;
            }
            if (!this.K.I2() && !f0()) {
                return true;
            }
        }
        return false;
    }

    public final void r0(boolean z) {
        int i = 0;
        boolean z2 = this.K.n3() || this.O;
        w22 w22Var = this.d;
        q12 q12Var = w22Var.B2;
        if (w22Var.w4 != z2) {
            w22Var.w4 = z2;
            if (w22Var.b2) {
                q12Var.animate().cancel();
                if (!z2) {
                    q12Var.setVisibility(0);
                }
                if (z) {
                    q12Var.animate().alpha(z2 ? 0.0f : 1.0f).translationY(z2 ? ol.M(48.0f) : 0.0f).setDuration(180L).withEndAction(new g12(w22Var, z2, (byte) 2)).start();
                } else {
                    q12Var.setAlpha(z2 ? 0.0f : 1.0f);
                    q12Var.setTranslationY(z2 ? ol.M(48.0f) : 0.0f);
                    q12Var.setVisibility(z2 ? 4 : 0);
                }
            }
        }
        if (!z2 && !w22Var.S0 && w22Var.b2) {
            i = ol.M(62.0f);
        }
        this.g0 = i;
        j0();
        if (this.f0 == z2) {
            this.f0 = !z2;
            requestLayout();
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.j0) {
            return;
        }
        super.requestLayout();
    }

    public final void s0() {
        int i = 0;
        if (!(this.K.n3() || this.O)) {
            w22 w22Var = this.d;
            if (!w22Var.S0 && w22Var.b2) {
                i = ol.M(62.0f);
            }
        }
        if (this.g0 != i) {
            this.g0 = i;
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
        yn9 yn9Var = this.K;
        zrb textSelectionHelper = yn9Var.getTextSelectionHelper();
        do9 do9Var = this.L;
        if (do9Var == null || textSelectionHelper == null || !textSelectionHelper.w()) {
            return;
        }
        int[] K4 = yn9Var.K4();
        do9Var.setQuoteState(K4 != null && yn9Var.K3(K4[0], K4[1]));
        boolean O3 = yn9Var.O3();
        int[] iArr = n0;
        if (O3) {
            zrb textSelectionHelper2 = yn9Var.getTextSelectionHelper();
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
            nl9 X4 = z3 ? yn9Var.X4(i3, i4) : null;
            int max3 = Math.max(0, Math.min(i6, i7));
            int max4 = X4 == null ? 0 : Math.max(0, Math.min(Math.max(i6, i7), X4.length()));
            this.L.c(i8, X4 != null && max3 < max4 && wr9.h(X4.getText(), max3, max4), X4 != null && max3 < max4 && wr9.g(X4.getText(), max3, max4), z3, yn9Var.n2(), true);
            return;
        }
        if (yn9Var.z3()) {
            zrb textSelectionHelper3 = yn9Var.getTextSelectionHelper();
            nl9 v2 = yn9Var.v2(textSelectionHelper3.p0);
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
            this.L.c(i2, v2 != null && max < max2 && wr9.h(v2.getText(), max, max2), v2 != null && max < max2 && wr9.g(v2.getText(), max, max2), true, yn9Var.n2(), true);
            return;
        }
        int i16 = textSelectionHelper.p0;
        int i17 = textSelectionHelper.s0;
        int i18 = textSelectionHelper.r0;
        int i19 = textSelectionHelper.u0;
        boolean z4 = i16 >= 0 && i17 >= 0 && i17 >= i16 && i17 < yn9Var.x4.size();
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
            Editable Q4 = yn9Var.Q4(i16, i18, i17, i24);
            if (Q4 == null ? false : wr9.h(Q4, Math.max(0, Math.min(i18, i24)), Math.max(i18, i24))) {
                z = true;
                if (z4) {
                    Editable Q42 = yn9Var.Q4(i16, i18, i17, i24);
                    if (Q42 == null ? false : wr9.g(Q42, Math.max(0, Math.min(i18, i24)), Math.max(i18, i24))) {
                        z2 = true;
                        this.L.c(i, z, z2, !z4 && i16 == i17, yn9Var.n2(), !yn9Var.L3());
                    }
                }
                z2 = false;
                if (z4) {
                }
                this.L.c(i, z, z2, !z4 && i16 == i17, yn9Var.n2(), !yn9Var.L3());
            }
        }
        z = false;
        if (z4) {
        }
        z2 = false;
        if (z4) {
        }
        this.L.c(i, z, z2, !z4 && i16 == i17, yn9Var.n2(), !yn9Var.L3());
    }

    public final void u0() {
        do9 do9Var = this.L;
        if (do9Var != null) {
            yn9 yn9Var = this.K;
            boolean t2 = yn9Var.t2();
            lm9 lm9Var = yn9Var.R3;
            boolean z = (lm9Var == null || lm9Var.c.isEmpty()) ? false : true;
            ImageView imageView = do9Var.r;
            ImageView imageView2 = do9Var.n;
            imageView2.setEnabled(t2);
            imageView2.setAlpha(t2 ? 1.0f : 0.35f);
            imageView.setEnabled(z);
            imageView.setAlpha(z ? 1.0f : 0.35f);
        }
    }

    @Override // k22
    public final void v() {
        ta7 ta7Var = this.l0;
        if (ta7Var != null) {
            ta7Var.g();
            this.l0 = null;
        }
        o3c o3cVar = this.M;
        if (o3cVar != null) {
            o3cVar.a();
        }
        yn9 yn9Var = this.K;
        if (yn9Var != null) {
            yn9Var.y2();
        }
        r44 r44Var = this.N;
        if (r44Var != null) {
            r44Var.z();
        }
    }

    public final void v0() {
        do9 do9Var = this.L;
        if (do9Var != null) {
            int i = this.J;
            boolean z = false;
            boolean z2 = (zg7.s1(i).C4() || ygc.h(i).p()) ? false : true;
            c02 sendButton = do9Var.getSendButton();
            if (z2) {
                yn9 yn9Var = this.K;
                if (ep9.d(yn9Var.t3, yn9Var.u3)) {
                    z = true;
                }
            }
            sendButton.setLocked(z);
            do9Var.setPremiumLocked(z2);
        }
    }

    @Override // k22
    public final boolean w() {
        yn9 yn9Var = this.K;
        if (yn9Var == null) {
            return false;
        }
        yn9Var.y2();
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0068, code lost:
    
        if ((r7 instanceof org.telegram.tgnet.tl.TL_iv.pageBlockPullquote) == false) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w0() {
        jl0 T2;
        do9 do9Var = this.L;
        if (do9Var == null) {
            return;
        }
        yn9 yn9Var = this.K;
        zrb textSelectionHelper = yn9Var.getTextSelectionHelper();
        if (textSelectionHelper == null || !textSelectionHelper.w()) {
            T2 = yn9Var.T2();
        } else {
            int i = textSelectionHelper.p0;
            T2 = i == textSelectionHelper.s0 ? yn9Var.H4(i) : null;
        }
        int i2 = 4;
        int i3 = 0;
        if (yn9Var.U2() == null) {
            if (T2 != null) {
                if (!T2.a() && !T2.b() && !T2.c()) {
                    TL_iv.PageBlock pageBlock = T2.b;
                    if (!(pageBlock instanceof TL_iv.pageBlockDetails)) {
                        if (!(pageBlock instanceof TL_iv.pageBlockTable)) {
                            if (pageBlock instanceof TL_iv.pageBlockMath) {
                                i2 = 7;
                            } else {
                                if (!yn9.F3(pageBlock)) {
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
        do9Var.d(i2, i3);
    }

    public final void x0() {
        do9 do9Var = this.L;
        if (do9Var == null) {
            return;
        }
        w22 w22Var = this.d;
        int i = w22Var.T.c;
        w22Var.getClass();
        do9Var.setTopButtonsOffset((((a.getCurrentActionBarHeight() - ol.M(44.0f)) / 2) + i) - ol.M(8.0f));
        do9Var.setTopButtonsTranslationY(Math.max(0, (g0() + ((int) this.K.getTranslationY())) - r1));
    }

    @Override // k22
    public final boolean y() {
        return f0();
    }
}
