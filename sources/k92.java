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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class k92 extends l22 implements as7 {
    public static final int[] n0 = {1, 2, 16, 8, 256, 4, TLObject.FLAG_14, 32768};
    public final int J;
    public final xn9 K;
    public final co9 L;
    public o3c M;
    public s44 N;
    public boolean O;
    public boolean P;
    public int Q;
    public nl9 R;
    public int S;
    public dy5 T;
    public int U;
    public int V;
    public float W;
    public boolean a0;
    public boolean b0;
    public ValueAnimator c0;
    public int d0;
    public final a92 e0;
    public boolean f0;
    public int g0;
    public boolean h0;
    public int i0;
    public boolean j0;
    public float k0;
    public ua7 l0;
    public final a92 m0;

    public k92(int i, x22 x22Var, stb stbVar, Context context) {
        super(x22Var, stbVar, context);
        g92 g92Var = new g92(this);
        this.V = -1;
        this.e0 = new a92(this, (byte) 3);
        this.f0 = true;
        this.m0 = new a92(this, (byte) 4);
        this.J = i;
        this.r = true;
        this.n = true;
        xn9 xn9Var = new xn9(context, i, stbVar, new o17(this, stbVar, (byte) 14));
        this.K = xn9Var;
        byte b = 0;
        xn9Var.setAdaptiveLinkDialogs(false);
        xn9Var.setAllowTapAboveContent(false);
        addView(xn9Var, sye.e(-1, -1, es7.D1));
        addView(xn9Var.getOverlayView(), sye.e(-1, -1, es7.D1));
        a(xn9Var);
        xn9Var.I4();
        lm9 lm9Var = xn9Var.R3;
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
        co9 co9Var = new co9(context, g92Var);
        this.L = co9Var;
        co9Var.setBackVisible(false);
        co9Var.setTopGradientVisible(false);
        v0();
        addView(co9Var, sye.e(-1, -1, es7.D1));
        co9Var.setClipChildren(false);
        setClipChildren(false);
        u0();
        w0();
        r0(false);
        getViewTreeObserver().addOnGlobalFocusChangeListener(new e92(this, b));
    }

    private int getEmojiPanelHeight() {
        x22 x22Var = this.d;
        int R = x22Var.y2.R();
        if (R <= 0) {
            R = ah7.d1().getInt(x22Var.o() ? "kbd_height_land3" : "kbd_height", pl.M(200.0f));
        }
        if (R <= 0) {
            R = pl.M(200.0f);
        }
        return R + x22Var.T.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void o0(Context context, final String str, final qic qicVar, stb stbVar) {
        ly0 g = ep9.g(1, stbVar, context, true);
        LinearLayout i = ep9.i(context, 1);
        final String[] strArr = {str == null ? "" : str};
        ImageView imageView = new ImageView(context);
        imageView.setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(4.0f), pl.M(4.0f));
        int M = pl.M(8.0f);
        int i2 = wtb.G6;
        ShapeDrawable b0 = wtb.b0(M, wtb.p1(0.05f, wtb.v0(i2, stbVar)));
        qub K = uub.K(0.05f, i2);
        imageView.setBackground(b0);
        uub.j(imageView, b0, K, null, stbVar);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(imageView, new FrameLayout.LayoutParams(-2, -2, 17));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.setFillViewport(true);
        horizontalScrollView.setVisibility(8);
        horizontalScrollView.addView(frameLayout, new FrameLayout.LayoutParams(-2, -2));
        i.addView(horizontalScrollView, sye.t(-1, -2, 49, 12, 2, 12, 0));
        b61 i3 = zzb.i(24, stbVar, context, true);
        final boolean[] zArr = {false};
        final boolean[] zArr2 = {false};
        lo0 lo0Var = new lo0((Object) strArr, (Object) horizontalScrollView, (Object) i3, (Object) zArr2, (Object) new c(strArr, (byte) 29), (Object) imageView, (Object) stbVar, (Object) new int[]{6}, (byte) 2);
        final cw3 cw3Var = new cw3(context, qf6.M0(2131753993, null), true, false, -1, stbVar);
        bw3 bw3Var = cw3Var.d;
        bw3Var.setImeOptions(6);
        bw3Var.setMaxLines(5);
        int M2 = pl.M(24.0f);
        int i4 = wtb.d6;
        ShapeDrawable b02 = wtb.b0(M2, wtb.v0(i4, stbVar));
        qub M3 = uub.M(i4);
        cw3Var.setBackground(b02);
        uub.j(cw3Var, b02, M3, null, stbVar);
        cw3Var.setText(strArr[0]);
        bw3Var.addTextChangedListener(new qz(strArr, lo0Var, false, (byte) 3));
        i.addView(cw3Var, sye.t(-1, -2, 55, 12, 8, 12, 0));
        i3.setText(qf6.M0(2131751311, null));
        i.addView(i3, sye.t(-1, 48, 55, 12, 12, 12, 12));
        lo0Var.run();
        g.N = i;
        g.G0 = new DialogInterface.OnDismissListener() { // from class: x82
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                bw3 bw3Var2 = cw3.this.d;
                bw3Var2.clearFocus();
                pl.v1(bw3Var2);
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
        g.show();
        int i5 = wtb.a7;
        g.p0(i5);
        g.I(i5);
        i3.setOnClickListener(new vh(i3, zArr, qicVar, strArr, g, (byte) 6));
        pl.f3(new y82(cw3Var, 0 == true ? 1 : 0), 200L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setListTopProgress(float f) {
        float f2 = 0.0f;
        if (this.a0) {
            f2 = (1.0f - Utilities.i(f, 1.0f, 0.0f)) * this.W;
        }
        xn9 xn9Var = this.K;
        if (xn9Var.getTranslationY() != f2) {
            xn9Var.setTranslationY(f2);
            this.d.q1(this, 0);
            x0();
        }
    }

    @Override // l22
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

    @Override // l22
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

    @Override // l22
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

    @Override // l22
    public final void F(float f, float f2) {
        this.k0 = f2;
        this.d0++;
        e0(f);
        j0();
    }

    @Override // l22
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

    @Override // l22
    public final void I(boolean z) {
        this.h0 = z;
        x22 x22Var = this.d;
        int i = x22Var.b0;
        if (i < 0) {
            i = x22Var.T.g;
        }
        this.k0 = Math.max(0, i - x22Var.T.e) - x22Var.o3.a;
        int g0 = g0();
        int i2 = this.V;
        xn9 xn9Var = this.K;
        float translationY = xn9Var.getChildCount() > 0 ? ((i2 < 0 || this.a0) ? g0 + xn9Var.getTranslationY() : i2) - g0 : 0.0f;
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
            a92 a92Var = this.e0;
            xn9Var.removeCallbacks(a92Var);
            xn9Var.postOnAnimation(a92Var);
        }
        j0();
        if (z && this.O && !this.P) {
            h0(false);
        }
        x0();
    }

    @Override // l22
    public final void N(int i, int i2) {
        int M;
        dy5 dy5Var;
        boolean z = this.h0;
        x22 x22Var = this.d;
        boolean x0 = x22Var.x0();
        this.h0 = x0;
        if (!x0 && z && (dy5Var = this.T) != null) {
            dy5Var.v();
            this.T = null;
        }
        if (this.h0 || this.Q > pl.M(20.0f)) {
            M = pl.M(52.0f);
            x22Var.J = false;
        } else {
            M = (x22Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - pl.M(52.0f);
            if (M < 0) {
                M = 0;
            }
            x22Var.J = true;
        }
        int currentActionBarHeight = a.getCurrentActionBarHeight() + x22Var.T.c + M;
        xn9 xn9Var = this.K;
        int v = ep9.v(110.0f, (this.h0 || this.Q > 0) ? 0 : x22Var.T.e, (xn9Var.n3() || this.O || !x22Var.b2) ? 0 : pl.M(62.0f)) + this.Q;
        if (xn9Var.getPaddingTop() != currentActionBarHeight || xn9Var.getPaddingBottom() != v) {
            this.j0 = true;
            xn9Var.x1(0, currentActionBarHeight, 0, v);
            this.j0 = false;
        }
        x0();
    }

    @Override // l22
    public final void S() {
        this.V = -1;
    }

    @Override // l22
    public final void T(l22 l22Var) {
        this.d.g2.setTitle("");
        this.K.g3.O(false);
        r0(false);
        post(new a92(this, (byte) 5));
    }

    @Override // l22
    public final void V() {
        this.K.C0(0);
    }

    @Override // l22
    public final boolean W(boolean z, int i, int i2, long j, boolean z2) {
        u87 u87Var;
        rv1 rv1Var;
        naa naaVar;
        long j2;
        u87 u87Var2;
        os1 os1Var;
        a02 a02Var;
        os1 os1Var2;
        int i3 = this.J;
        boolean E4 = ah7.s1(i3).E4();
        byte b = 0;
        xn9 xn9Var = this.K;
        if (!E4 && !ygc.h(i3).p() && dp9.d(xn9Var.t3, xn9Var.u3)) {
            hm9.r0(this.c, getContext(), new c92(xn9Var, b), new a92(this, (byte) 2));
            return false;
        }
        if (xn9Var.n3() && !xn9Var.p3()) {
            if (xn9Var.P3()) {
                boolean E42 = ah7.s1(i3).E4();
                x22 x22Var = this.d;
                if (E42) {
                    ArrayList c3 = xn9Var.c3();
                    if (!c3.isEmpty()) {
                        ArrayList E2 = xn9Var.E2();
                        ArrayList B2 = xn9Var.B2();
                        ArrayList a = cp9.a(i3, c3);
                        e eVar = x22Var.k1;
                        if (eVar instanceof cw1) {
                            cw1 cw1Var = (cw1) eVar;
                            u87 u87Var3 = cw1Var.F5;
                            u87 u87Var4 = cw1Var.m4;
                            rv1 rv1Var2 = cw1Var.D5;
                            long j7 = cw1Var.j7();
                            naaVar = cw1Var.X6();
                            u87Var = u87Var4;
                            rv1Var = rv1Var2;
                            j2 = j7;
                            u87Var2 = u87Var3;
                        } else {
                            u87Var = null;
                            rv1Var = null;
                            naaVar = null;
                            j2 = 0;
                            u87Var2 = null;
                        }
                        dda.Q(k5.a(x22Var.N2), c3, E2, B2, a, x22Var.k0(), u87Var2, u87Var, rv1Var, z, i, i2, naaVar, j, j2, 0L);
                        e eVar2 = x22Var.k1;
                        if ((eVar2 instanceof cw1) && (os1Var = ((cw1) eVar2).a0) != null && (a02Var = os1Var.O3) != null) {
                            a02Var.w(null, z, i, i2, 0L);
                        }
                        x22Var.W(true);
                        return true;
                    }
                } else {
                    e eVar3 = x22Var.k1;
                    if ((eVar3 instanceof cw1) && (os1Var2 = ((cw1) eVar3).a0) != null) {
                        os1Var2.C1(dp9.g(xn9Var.t3), z, i, i2);
                        x22Var.W(true);
                        return true;
                    }
                }
            } else {
                co9 co9Var = this.L;
                if (co9Var != null) {
                    co9Var.setSendEnabled(xn9Var.P3());
                    return false;
                }
            }
        }
        return false;
    }

    @Override // l22
    public final boolean X() {
        return !this.K.n3();
    }

    @Override // l22
    public final boolean a0() {
        return false;
    }

    @Override // l22
    public final boolean b() {
        return true;
    }

    public final void d0(dy5 dy5Var, kl0 kl0Var, TL_iv.PageBlock pageBlock, int i, String str, int i2, dy5 dy5Var2) {
        dy5Var.i(kl0Var != null && kl0Var.b.getClass() == pageBlock.getClass(), i, null, str, new ep1(this, kl0Var, pageBlock, dy5Var2, (byte) 7));
        dy5Var.B().a.setTypeface(pl.p1("fonts/mw_bold.ttf"));
        dy5Var.B().a.setTextSize(1, i2);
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
        xn9 xn9Var = this.K;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if ((this.d.k1 instanceof cw1) && xn9Var.t2() && l0()) {
                zt2.v(null, 2131745715, new c41(this.L, this.c), R.raw.contact_check, 36);
                return true;
            }
        } else if (!xn9Var.k3(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        s44 s44Var;
        xn9 xn9Var = this.K;
        ln9 ln9Var = xn9Var.v3;
        ksb ksbVar = xn9Var.w3;
        if (ln9Var.w() && ksbVar.onTouchEvent(motionEvent)) {
            return true;
        }
        int height = (((!this.P || (s44Var = this.N) == null) ? getHeight() - this.Q : (int) s44Var.getY()) - pl.M(60.0f)) - this.g0;
        if (motionEvent.getAction() == 0 && this.O && motionEvent.getY() < height) {
            h0(false);
        }
        if ((motionEvent.getAction() != 0 || (motionEvent.getY() > pl.M(60.0f) && motionEvent.getY() < height)) && ksbVar.b(motionEvent)) {
            motionEvent.setAction(3);
        }
        if (motionEvent.getY() >= height || !xn9Var.l3(motionEvent)) {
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
        xn9 xn9Var = this.K;
        if (xn9Var == null || !xn9Var.n3()) {
            return true;
        }
        final byte b2 = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
        String M0 = qf6.M0(2131753978, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = qf6.M0(2131753979, null);
        alertDialog$Builder.g(qf6.M0(2131751555, null), new nd(this) { // from class: w82
            public final /* synthetic */ k92 b;

            {
                this.b = this;
            }

            @Override // nd
            public final void n(qd qdVar2, int i) {
                byte b3 = b;
                k92 k92Var = this.b;
                switch (b3) {
                    case 0:
                        k92Var.l0();
                        k92Var.d.dismiss();
                        break;
                    default:
                        k92Var.d.dismiss();
                        break;
                }
            }
        });
        alertDialog$Builder.j(qf6.M0(2131745659, null), new nd(this) { // from class: w82
            public final /* synthetic */ k92 b;

            {
                this.b = this;
            }

            @Override // nd
            public final void n(qd qdVar2, int i) {
                byte b3 = b2;
                k92 k92Var = this.b;
                switch (b3) {
                    case 0:
                        k92Var.l0();
                        k92Var.d.dismiss();
                        break;
                    default:
                        k92Var.d.dismiss();
                        break;
                }
            }
        });
        alertDialog$Builder.c(-2);
        alertDialog$Builder.o();
        return false;
    }

    public final int g0() {
        xn9 xn9Var = this.K;
        if (xn9Var.getChildCount() <= 0) {
            return xn9Var.getPaddingTop();
        }
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < xn9Var.getChildCount(); i2++) {
            View childAt = xn9Var.getChildAt(i2);
            if (RecyclerView.S(childAt) >= 0 && childAt.getTop() < i) {
                i = childAt.getTop();
            }
        }
        return i == Integer.MAX_VALUE ? xn9Var.getPaddingTop() : i;
    }

    @Override // l22
    public int getCurrentItemTop() {
        xn9 xn9Var = this.K;
        if (xn9Var.getChildCount() <= 0) {
            int paddingTop = xn9Var.getPaddingTop();
            this.U = paddingTop;
            xn9Var.setTopGlowOffset(paddingTop);
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        boolean z = false;
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < xn9Var.getChildCount(); i2++) {
            View childAt = xn9Var.getChildAt(i2);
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
        x22 x22Var = this.d;
        if (!z2 && xn9Var.getTranslationY() == 0.0f && !x22Var.k() && !x22Var.v3) {
            this.V = i;
        }
        int translationY = i + ((int) xn9Var.getTranslationY());
        xn9Var.setTopGlowOffset(Math.max(0, translationY));
        int i3 = translationY - x22Var.T.c;
        int M = pl.M(7.0f);
        if (i3 < pl.M(7.0f) || !z) {
            i3 = M;
        }
        this.U = i3;
        return i3;
    }

    @Override // l22
    public int getFirstOffset() {
        return pl.M(56.0f) + getListTopPadding();
    }

    @Override // l22
    public int getImeMode() {
        return 1;
    }

    @Override // l22
    public int getListTopPadding() {
        int paddingTop = this.K.getPaddingTop();
        x22 x22Var = this.d;
        int i = paddingTop - x22Var.T.c;
        x22Var.getClass();
        return i - a.getCurrentActionBarHeight();
    }

    public zrb getTextSelectionHelper() {
        return this.K.getTextSelectionHelper();
    }

    public final void h0(boolean z) {
        if (this.P) {
            this.P = false;
            s44 s44Var = this.N;
            if (s44Var != null) {
                s44Var.r(false);
                if (!z) {
                    this.N.y();
                }
            }
        }
        this.R = null;
        s44 s44Var2 = this.N;
        if (s44Var2 != null) {
            s44Var2.setTranslationY(0.0f);
            this.N.setVisibility(8);
        }
        this.O = false;
        this.Q = 0;
        co9 co9Var = this.L;
        if (co9Var != null) {
            co9Var.setEmojiOpened(false);
        }
        r0(false);
        requestLayout();
    }

    public final /* synthetic */ void i0(ValueAnimator valueAnimator) {
        if (this.c0 == valueAnimator) {
            setListTopProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    @Override // l22
    public final void j(ArrayList arrayList) {
        xn9 xn9Var = this.K;
        arrayList.add(xn9Var);
        arrayList.add(xn9Var.getOverlayView());
    }

    public final void j0() {
        float f;
        float f2;
        int M = this.P ? pl.M(245.0f) : this.Q;
        s44 s44Var = this.N;
        if (s44Var != null) {
            if (this.O) {
                f2 = (this.Q - M) + (this.P ? this.k0 : 0.0f);
            } else {
                f2 = 0.0f;
            }
            s44Var.setTranslationY(f2);
        }
        co9 co9Var = this.L;
        if (co9Var != null) {
            boolean z = this.O;
            if (z) {
                f = M;
            } else {
                f = (this.h0 || this.Q > 0) ? 0 : this.d.T.e;
            }
            if (!z || this.P) {
                f -= this.k0;
            }
            co9Var.getBottomContainer().animate().cancel();
            co9Var.getBottomContainer().setTranslationY(-f);
            boolean z2 = this.O;
            float f3 = z2 ? M : 0.0f;
            if (!z2 || this.P) {
                f3 -= this.k0;
            }
            co9Var.setBottomGradientTranslationY(-f3);
            if (this.i0 != this.g0) {
                ViewPropertyAnimator animate = co9Var.getBottomInnerContainer().animate();
                this.i0 = this.g0;
                animate.translationY(-r1).setDuration(320L).setInterpolator(k63.h).start();
            }
        }
    }

    @Override // l22
    public final boolean k() {
        return true;
    }

    public final void k0(int i, int i2) {
        x22 x22Var = this.d;
        if (x22Var.k1 == null) {
            return;
        }
        x22 x22Var2 = new x22(getContext(), x22Var.k1, false, false, true, this.c);
        x22Var2.d3 = new h92(this, x22Var2);
        x22Var2.p1.getClass();
        ChatAttachAlertPhotoLayout.x0();
        x22Var2.X0(1, true);
        x22Var2.a0(i);
        x22Var2.v4 = new b92(this, x22Var2);
        x22Var2.Z0 = new b92(this, x22Var2);
        x22Var2.Y0 = new i92(this, x22Var2);
        x22Var2.v0();
        if (i2 != 0) {
            x22Var2.I0(i2);
        }
        x22Var2.u(true, false);
        x22Var2.show();
    }

    public final boolean l0() {
        e eVar = this.d.k1;
        if (!(eVar instanceof cw1)) {
            return false;
        }
        cw1 cw1Var = (cw1) eVar;
        xn9 xn9Var = this.K;
        if (!xn9Var.t2()) {
            return false;
        }
        TL_iv.RichMessage l2 = xn9Var.l2();
        iw6.d0(k5.a(this.J).a).U1(cw1Var.a(), cw1Var.N5(cw1Var.F5), "", null, null, null, null, 0L, false, false, l2);
        os1 os1Var = cw1Var.a0;
        if (os1Var == null) {
            return true;
        }
        os1Var.setRichDraftPreview(l2);
        return true;
    }

    public final nl9 m0() {
        xn9 xn9Var = this.K;
        nl9 focusedEditTextOrNull = xn9Var.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull == null) {
            nl9 nl9Var = this.R;
            return nl9Var != null ? nl9Var : xn9Var.S2();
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
        ofFloat.addUpdateListener(new ht1(this, (byte) 7));
        ofFloat.addListener(new a91((Object) this, (byte) 21));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(k63.h);
        this.c0 = ofFloat;
        ofFloat.start();
    }

    @Override // l22
    public final int q() {
        return 0;
    }

    public final void q0() {
        boolean z = this.O;
        x22 x22Var = this.d;
        xn9 xn9Var = this.K;
        if (z) {
            nl9 S2 = xn9Var.S2();
            if (S2 != null) {
                S2.P();
                x22Var.v(S2);
            }
            h0(true);
            return;
        }
        if (this.N == null) {
            s44 s44Var = new s44(x22Var.k1, true, false, false, getContext(), true, null, x22Var.y2, true, this.c, false, false);
            this.N = s44Var;
            s44Var.setVisibility(8);
            s44 s44Var2 = this.N;
            s44Var2.x2 = false;
            s44Var2.setBottomInset(x22Var.T.e);
            View view = this.N.w;
            if (view != null) {
                view.setVisibility(8);
            }
            this.N.setDelegate(new j92(this));
            addView(this.N, sye.e(-1, getEmojiPanelHeight(), 87));
        }
        int emojiPanelHeight = getEmojiPanelHeight();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.N.getLayoutParams();
        layoutParams.height = emojiPanelHeight;
        this.N.setLayoutParams(layoutParams);
        this.N.setTranslationY(0.0f);
        this.N.setVisibility(0);
        this.O = true;
        this.Q = emojiPanelHeight;
        nl9 S22 = xn9Var.S2();
        if (S22 != null) {
            x22Var.j(S22);
        }
        co9 co9Var = this.L;
        if (co9Var != null) {
            co9Var.setEmojiOpened(true);
        }
        r0(false);
        requestLayout();
    }

    @Override // l22
    public final boolean r() {
        boolean z = this.P;
        if (z) {
            if (z) {
                this.P = false;
                s44 s44Var = this.N;
                if (s44Var != null) {
                    s44Var.r(false);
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
        x22 x22Var = this.d;
        r12 r12Var = x22Var.B2;
        if (x22Var.w4 != z2) {
            x22Var.w4 = z2;
            if (x22Var.b2) {
                r12Var.animate().cancel();
                if (!z2) {
                    r12Var.setVisibility(0);
                }
                if (z) {
                    r12Var.animate().alpha(z2 ? 0.0f : 1.0f).translationY(z2 ? pl.M(48.0f) : 0.0f).setDuration(180L).withEndAction(new h12(x22Var, z2, (byte) 2)).start();
                } else {
                    r12Var.setAlpha(z2 ? 0.0f : 1.0f);
                    r12Var.setTranslationY(z2 ? pl.M(48.0f) : 0.0f);
                    r12Var.setVisibility(z2 ? 4 : 0);
                }
            }
        }
        if (!z2 && !x22Var.S0 && x22Var.b2) {
            i = pl.M(62.0f);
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
            x22 x22Var = this.d;
            if (!x22Var.S0 && x22Var.b2) {
                i = pl.M(62.0f);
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
        xn9 xn9Var = this.K;
        zrb textSelectionHelper = xn9Var.getTextSelectionHelper();
        co9 co9Var = this.L;
        if (co9Var == null || textSelectionHelper == null || !textSelectionHelper.w()) {
            return;
        }
        int[] K4 = xn9Var.K4();
        co9Var.setQuoteState(K4 != null && xn9Var.K3(K4[0], K4[1]));
        boolean O3 = xn9Var.O3();
        int[] iArr = n0;
        if (O3) {
            zrb textSelectionHelper2 = xn9Var.getTextSelectionHelper();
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
            nl9 X4 = z3 ? xn9Var.X4(i3, i4) : null;
            int max3 = Math.max(0, Math.min(i6, i7));
            int max4 = X4 == null ? 0 : Math.max(0, Math.min(Math.max(i6, i7), X4.length()));
            this.L.c(i8, X4 != null && max3 < max4 && wr9.h(X4.getText(), max3, max4), X4 != null && max3 < max4 && wr9.g(X4.getText(), max3, max4), z3, xn9Var.n2(), true);
            return;
        }
        if (xn9Var.z3()) {
            zrb textSelectionHelper3 = xn9Var.getTextSelectionHelper();
            nl9 v2 = xn9Var.v2(textSelectionHelper3.p0);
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
            this.L.c(i2, v2 != null && max < max2 && wr9.h(v2.getText(), max, max2), v2 != null && max < max2 && wr9.g(v2.getText(), max, max2), true, xn9Var.n2(), true);
            return;
        }
        int i16 = textSelectionHelper.p0;
        int i17 = textSelectionHelper.s0;
        int i18 = textSelectionHelper.r0;
        int i19 = textSelectionHelper.u0;
        boolean z4 = i16 >= 0 && i17 >= 0 && i17 >= i16 && i17 < xn9Var.x4.size();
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
            Editable Q4 = xn9Var.Q4(i16, i18, i17, i24);
            if (Q4 == null ? false : wr9.h(Q4, Math.max(0, Math.min(i18, i24)), Math.max(i18, i24))) {
                z = true;
                if (z4) {
                    Editable Q42 = xn9Var.Q4(i16, i18, i17, i24);
                    if (Q42 == null ? false : wr9.g(Q42, Math.max(0, Math.min(i18, i24)), Math.max(i18, i24))) {
                        z2 = true;
                        this.L.c(i, z, z2, !z4 && i16 == i17, xn9Var.n2(), !xn9Var.L3());
                    }
                }
                z2 = false;
                if (z4) {
                }
                this.L.c(i, z, z2, !z4 && i16 == i17, xn9Var.n2(), !xn9Var.L3());
            }
        }
        z = false;
        if (z4) {
        }
        z2 = false;
        if (z4) {
        }
        this.L.c(i, z, z2, !z4 && i16 == i17, xn9Var.n2(), !xn9Var.L3());
    }

    public final void u0() {
        co9 co9Var = this.L;
        if (co9Var != null) {
            xn9 xn9Var = this.K;
            boolean t2 = xn9Var.t2();
            lm9 lm9Var = xn9Var.R3;
            boolean z = (lm9Var == null || lm9Var.c.isEmpty()) ? false : true;
            ImageView imageView = co9Var.r;
            ImageView imageView2 = co9Var.n;
            imageView2.setEnabled(t2);
            imageView2.setAlpha(t2 ? 1.0f : 0.35f);
            imageView.setEnabled(z);
            imageView.setAlpha(z ? 1.0f : 0.35f);
        }
    }

    @Override // l22
    public final void v() {
        ua7 ua7Var = this.l0;
        if (ua7Var != null) {
            ua7Var.g();
            this.l0 = null;
        }
        o3c o3cVar = this.M;
        if (o3cVar != null) {
            o3cVar.a();
        }
        xn9 xn9Var = this.K;
        if (xn9Var != null) {
            xn9Var.y2();
        }
        s44 s44Var = this.N;
        if (s44Var != null) {
            s44Var.z();
        }
    }

    public final void v0() {
        co9 co9Var = this.L;
        if (co9Var != null) {
            int i = this.J;
            boolean z = false;
            boolean z2 = (ah7.s1(i).E4() || ygc.h(i).p()) ? false : true;
            d02 sendButton = co9Var.getSendButton();
            if (z2) {
                xn9 xn9Var = this.K;
                if (dp9.d(xn9Var.t3, xn9Var.u3)) {
                    z = true;
                }
            }
            sendButton.setLocked(z);
            co9Var.setPremiumLocked(z2);
        }
    }

    @Override // l22
    public final boolean w() {
        xn9 xn9Var = this.K;
        if (xn9Var == null) {
            return false;
        }
        xn9Var.y2();
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0068, code lost:
    
        if ((r7 instanceof org.telegram.tgnet.tl.TL_iv.pageBlockPullquote) == false) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w0() {
        kl0 T2;
        co9 co9Var = this.L;
        if (co9Var == null) {
            return;
        }
        xn9 xn9Var = this.K;
        zrb textSelectionHelper = xn9Var.getTextSelectionHelper();
        if (textSelectionHelper == null || !textSelectionHelper.w()) {
            T2 = xn9Var.T2();
        } else {
            int i = textSelectionHelper.p0;
            T2 = i == textSelectionHelper.s0 ? xn9Var.H4(i) : null;
        }
        int i2 = 4;
        int i3 = 0;
        if (xn9Var.U2() == null) {
            if (T2 != null) {
                if (!T2.a() && !T2.b() && !T2.c()) {
                    TL_iv.PageBlock pageBlock = T2.b;
                    if (!(pageBlock instanceof TL_iv.pageBlockDetails)) {
                        if (!(pageBlock instanceof TL_iv.pageBlockTable)) {
                            if (pageBlock instanceof TL_iv.pageBlockMath) {
                                i2 = 7;
                            } else {
                                if (!xn9.F3(pageBlock)) {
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
        co9Var.d(i2, i3);
    }

    public final void x0() {
        co9 co9Var = this.L;
        if (co9Var == null) {
            return;
        }
        x22 x22Var = this.d;
        int i = x22Var.T.c;
        x22Var.getClass();
        co9Var.setTopButtonsOffset((((a.getCurrentActionBarHeight() - pl.M(44.0f)) / 2) + i) - pl.M(8.0f));
        co9Var.setTopButtonsTranslationY(Math.max(0, (g0() + ((int) this.K.getTranslationY())) - r1));
    }

    @Override // l22
    public final boolean y() {
        return f0();
    }
}
