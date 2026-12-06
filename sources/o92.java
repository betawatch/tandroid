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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class o92 extends p22 implements ut7 {
    public static final int[] n0 = {1, 2, 16, 8, 256, 4, TLObject.FLAG_14, 32768};
    public final int J;
    public final op9 K;
    public final tp9 L;
    public j5c M;
    public w44 N;
    public boolean O;
    public boolean P;
    public int Q;
    public en9 R;
    public int S;
    public sy5 T;
    public int U;
    public int V;
    public float W;
    public boolean a0;
    public boolean b0;
    public ValueAnimator c0;
    public int d0;
    public final e92 e0;
    public boolean f0;
    public int g0;
    public boolean h0;
    public int i0;
    public boolean j0;
    public float k0;
    public kb7 l0;
    public final e92 m0;

    public o92(int i, b32 b32Var, nvb nvbVar, Context context) {
        super(b32Var, nvbVar, context);
        k92 k92Var = new k92(this);
        this.V = -1;
        this.e0 = new e92(this, (byte) 3);
        this.f0 = true;
        this.m0 = new e92(this, (byte) 4);
        this.J = i;
        this.r = true;
        this.n = true;
        op9 op9Var = new op9(context, i, nvbVar, new e27(this, nvbVar, (byte) 13));
        this.K = op9Var;
        byte b = 0;
        op9Var.setAdaptiveLinkDialogs(false);
        op9Var.setAllowTapAboveContent(false);
        addView(op9Var, n0f.e(-1, -1, yt7.D1));
        addView(op9Var.getOverlayView(), n0f.e(-1, -1, yt7.D1));
        a(op9Var);
        op9Var.I4();
        co9 co9Var = op9Var.S3;
        if (co9Var != null) {
            co9Var.j();
        }
        setFocusable(true);
        setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            setDefaultFocusHighlightEnabled(false);
        }
        setBackground(null);
        setForeground(null);
        tp9 tp9Var = new tp9(context, k92Var);
        this.L = tp9Var;
        tp9Var.setBackVisible(false);
        tp9Var.setTopGradientVisible(false);
        v0();
        addView(tp9Var, n0f.e(-1, -1, yt7.D1));
        tp9Var.setClipChildren(false);
        setClipChildren(false);
        u0();
        w0();
        r0(false);
        getViewTreeObserver().addOnGlobalFocusChangeListener(new i92(this, b));
    }

    private int getEmojiPanelHeight() {
        b32 b32Var = this.d;
        int J = b32Var.y2.J();
        if (J <= 0) {
            J = qh7.d1().getInt(b32Var.o() ? "kbd_height_land3" : "kbd_height", ul.M(200.0f));
        }
        if (J <= 0) {
            J = ul.M(200.0f);
        }
        return J + b32Var.T.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void o0(Context context, final String str, final mkc mkcVar, nvb nvbVar) {
        qy0 h = to9.h(1, nvbVar, context, true);
        LinearLayout j = to9.j(context, 1);
        final String[] strArr = {str == null ? "" : str};
        ImageView imageView = new ImageView(context);
        imageView.setPadding(ul.M(4.0f), ul.M(4.0f), ul.M(4.0f), ul.M(4.0f));
        int M = ul.M(8.0f);
        int i = svb.G6;
        ShapeDrawable b0 = svb.b0(M, svb.r1(0.05f, svb.w0(i, nvbVar)));
        mwb K = qwb.K(0.05f, i);
        imageView.setBackground(b0);
        qwb.j(imageView, b0, K, null, nvbVar);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(imageView, new FrameLayout.LayoutParams(-2, -2, 17));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.setFillViewport(true);
        horizontalScrollView.setVisibility(8);
        horizontalScrollView.addView(frameLayout, new FrameLayout.LayoutParams(-2, -2));
        j.addView(horizontalScrollView, n0f.t(-1, -2, 49, 12, 2, 12, 0));
        g61 i2 = pvb.i(24, nvbVar, context, true);
        final boolean[] zArr = {false};
        final boolean[] zArr2 = {false};
        qo0 qo0Var = new qo0((Object) strArr, (Object) horizontalScrollView, (Object) i2, (Object) zArr2, (Object) new c(strArr, (byte) 29), (Object) imageView, (Object) nvbVar, (Object) new int[]{6}, (byte) 2);
        final hw3 hw3Var = new hw3(context, fg6.M0(2131753993, null), true, false, -1, nvbVar);
        gw3 gw3Var = hw3Var.d;
        gw3Var.setImeOptions(6);
        gw3Var.setMaxLines(5);
        int M2 = ul.M(24.0f);
        int i3 = svb.d6;
        ShapeDrawable b02 = svb.b0(M2, svb.w0(i3, nvbVar));
        mwb M3 = qwb.M(i3);
        hw3Var.setBackground(b02);
        qwb.j(hw3Var, b02, M3, null, nvbVar);
        hw3Var.setText(strArr[0]);
        gw3Var.addTextChangedListener(new vz(strArr, qo0Var, false, (byte) 3));
        j.addView(hw3Var, n0f.t(-1, -2, 55, 12, 8, 12, 0));
        i2.setText(fg6.M0(2131751312, null));
        j.addView(i2, n0f.t(-1, 48, 55, 12, 12, 12, 12));
        qo0Var.run();
        h.N = j;
        h.G0 = new DialogInterface.OnDismissListener() { // from class: b92
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                gw3 gw3Var2 = hw3.this.d;
                gw3Var2.clearFocus();
                ul.v1(gw3Var2);
                boolean[] zArr3 = zArr;
                if (zArr3[0] || zArr2[0]) {
                    return;
                }
                String[] strArr2 = strArr;
                if (TextUtils.equals(str, strArr2[0])) {
                    return;
                }
                zArr3[0] = true;
                mkcVar.a(strArr2[0]);
            }
        };
        h.show();
        int i4 = svb.a7;
        h.p0(i4);
        h.H(i4);
        i2.setOnClickListener(new bi(i2, zArr, mkcVar, strArr, h, (byte) 6));
        ul.f3(new c92(hw3Var, 0 == true ? 1 : 0), 200L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setListTopProgress(float f) {
        float f2 = 0.0f;
        if (this.a0) {
            f2 = (1.0f - Utilities.i(f, 1.0f, 0.0f)) * this.W;
        }
        op9 op9Var = this.K;
        if (op9Var.getTranslationY() != f2) {
            op9Var.setTranslationY(f2);
            this.d.q1(this, 0);
            x0();
        }
    }

    @Override // p22
    public final void B() {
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
    public final void C() {
        this.V = -1;
        j5c j5cVar = this.M;
        if (j5cVar != null) {
            j5cVar.a();
        }
        if (this.O) {
            h0(false);
        }
    }

    @Override // p22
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

    @Override // p22
    public final void F(float f, float f2) {
        this.k0 = f2;
        this.d0++;
        e0(f);
        j0();
    }

    @Override // p22
    public final void G() {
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

    @Override // p22
    public final void H(boolean z) {
        this.h0 = z;
        b32 b32Var = this.d;
        int i = b32Var.b0;
        if (i < 0) {
            i = b32Var.T.g;
        }
        this.k0 = Math.max(0, i - b32Var.T.e) - b32Var.o3.a;
        int g0 = g0();
        int i2 = this.V;
        op9 op9Var = this.K;
        float translationY = op9Var.getChildCount() > 0 ? ((i2 < 0 || this.a0) ? g0 + op9Var.getTranslationY() : i2) - g0 : 0.0f;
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
            e92 e92Var = this.e0;
            op9Var.removeCallbacks(e92Var);
            op9Var.postOnAnimation(e92Var);
        }
        j0();
        if (z && this.O && !this.P) {
            h0(false);
        }
        x0();
    }

    @Override // p22
    public final void N(int i, int i2) {
        int M;
        sy5 sy5Var;
        boolean z = this.h0;
        b32 b32Var = this.d;
        boolean x0 = b32Var.x0();
        this.h0 = x0;
        if (!x0 && z && (sy5Var = this.T) != null) {
            sy5Var.v();
            this.T = null;
        }
        if (this.h0 || this.Q > ul.M(20.0f)) {
            M = ul.M(52.0f);
            b32Var.J = false;
        } else {
            M = (b32Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - ul.M(52.0f);
            if (M < 0) {
                M = 0;
            }
            b32Var.J = true;
        }
        int currentActionBarHeight = a.getCurrentActionBarHeight() + b32Var.T.c + M;
        op9 op9Var = this.K;
        int w = to9.w(110.0f, (this.h0 || this.Q > 0) ? 0 : b32Var.T.e, (op9Var.n3() || this.O || !b32Var.b2) ? 0 : ul.M(62.0f)) + this.Q;
        if (op9Var.getPaddingTop() != currentActionBarHeight || op9Var.getPaddingBottom() != w) {
            this.j0 = true;
            op9Var.x1(0, currentActionBarHeight, 0, w);
            this.j0 = false;
        }
        x0();
    }

    @Override // p22
    public final void S() {
        this.V = -1;
    }

    @Override // p22
    public final void T(p22 p22Var) {
        this.d.g2.setTitle("");
        this.K.h3.O(false);
        r0(false);
        post(new e92(this, (byte) 5));
    }

    @Override // p22
    public final void V() {
        this.K.C0(0);
    }

    @Override // p22
    public final boolean W(boolean z, int i, int i2, long j, boolean z2) {
        k97 k97Var;
        vv1 vv1Var;
        gca gcaVar;
        long j2;
        k97 k97Var2;
        ts1 ts1Var;
        e02 e02Var;
        ts1 ts1Var2;
        int i3 = this.J;
        boolean E4 = qh7.s1(i3).E4();
        byte b = 0;
        op9 op9Var = this.K;
        if (!E4 && !uic.h(i3).p() && tq9.d(op9Var.u3, op9Var.v3)) {
            yn9.r0(this.c, getContext(), new g92(op9Var, b), new e92(this, (byte) 2));
            return false;
        }
        if (op9Var.n3() && !op9Var.p3()) {
            if (op9Var.P3()) {
                boolean E42 = qh7.s1(i3).E4();
                b32 b32Var = this.d;
                if (E42) {
                    ArrayList c3 = op9Var.c3();
                    if (!c3.isEmpty()) {
                        ArrayList E2 = op9Var.E2();
                        ArrayList B2 = op9Var.B2();
                        ArrayList a = sq9.a(i3, c3);
                        e eVar = b32Var.k1;
                        if (eVar instanceof gw1) {
                            gw1 gw1Var = (gw1) eVar;
                            k97 k97Var3 = gw1Var.F5;
                            k97 k97Var4 = gw1Var.m4;
                            vv1 vv1Var2 = gw1Var.D5;
                            long j7 = gw1Var.j7();
                            gcaVar = gw1Var.X6();
                            k97Var = k97Var4;
                            vv1Var = vv1Var2;
                            j2 = j7;
                            k97Var2 = k97Var3;
                        } else {
                            k97Var = null;
                            vv1Var = null;
                            gcaVar = null;
                            j2 = 0;
                            k97Var2 = null;
                        }
                        vea.Q(k5.a(b32Var.N2), c3, E2, B2, a, b32Var.k0(), k97Var2, k97Var, vv1Var, z, i, i2, gcaVar, j, j2, 0L);
                        e eVar2 = b32Var.k1;
                        if ((eVar2 instanceof gw1) && (ts1Var = ((gw1) eVar2).a0) != null && (e02Var = ts1Var.O3) != null) {
                            e02Var.v(null, z, i, i2, 0L);
                        }
                        b32Var.W(true);
                        return true;
                    }
                } else {
                    e eVar3 = b32Var.k1;
                    if ((eVar3 instanceof gw1) && (ts1Var2 = ((gw1) eVar3).a0) != null) {
                        ts1Var2.C1(tq9.g(op9Var.u3), z, i, i2);
                        b32Var.W(true);
                        return true;
                    }
                }
            } else {
                tp9 tp9Var = this.L;
                if (tp9Var != null) {
                    tp9Var.setSendEnabled(op9Var.P3());
                    return false;
                }
            }
        }
        return false;
    }

    @Override // p22
    public final boolean X() {
        return !this.K.n3();
    }

    @Override // p22
    public final boolean a0() {
        return false;
    }

    @Override // p22
    public final boolean b() {
        return true;
    }

    public final void d0(sy5 sy5Var, ql0 ql0Var, TL_iv.PageBlock pageBlock, int i, String str, int i2, sy5 sy5Var2) {
        sy5Var.i(ql0Var != null && ql0Var.b.getClass() == pageBlock.getClass(), i, null, str, new jp1(this, ql0Var, pageBlock, sy5Var2, (byte) 7));
        sy5Var.B().a.setTypeface(ul.p1("fonts/mw_bold.ttf"));
        sy5Var.B().a.setTextSize(1, i2);
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.k5) {
            v0();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        op9 op9Var = this.K;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if ((this.d.k1 instanceof gw1) && op9Var.t2() && l0()) {
                gu2.u(null, 2131745675, new h41(this.L, this.c), R.raw.contact_check, 36);
                return true;
            }
        } else if (!op9Var.k3(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        w44 w44Var;
        op9 op9Var = this.K;
        cp9 cp9Var = op9Var.w3;
        eub eubVar = op9Var.x3;
        if (cp9Var.w() && eubVar.onTouchEvent(motionEvent)) {
            return true;
        }
        int height = (((!this.P || (w44Var = this.N) == null) ? getHeight() - this.Q : (int) w44Var.getY()) - ul.M(60.0f)) - this.g0;
        if (motionEvent.getAction() == 0 && this.O && motionEvent.getY() < height) {
            h0(false);
        }
        if ((motionEvent.getAction() != 0 || (motionEvent.getY() > ul.M(60.0f) && motionEvent.getY() < height)) && eubVar.b(motionEvent)) {
            motionEvent.setAction(3);
        }
        if (motionEvent.getY() >= height || !op9Var.l3(motionEvent)) {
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
        op9 op9Var = this.K;
        if (op9Var == null || !op9Var.n3()) {
            return true;
        }
        final byte b2 = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
        String M0 = fg6.M0(2131753978, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        wdVar.U = fg6.M0(2131753979, null);
        alertDialog$Builder.g(fg6.M0(2131751556, null), new td(this) { // from class: a92
            public final /* synthetic */ o92 b;

            {
                this.b = this;
            }

            @Override // td
            public final void r(wd wdVar2, int i) {
                byte b3 = b;
                o92 o92Var = this.b;
                switch (b3) {
                    case 0:
                        o92Var.l0();
                        o92Var.d.dismiss();
                        break;
                    default:
                        o92Var.d.dismiss();
                        break;
                }
            }
        });
        alertDialog$Builder.j(fg6.M0(2131745619, null), new td(this) { // from class: a92
            public final /* synthetic */ o92 b;

            {
                this.b = this;
            }

            @Override // td
            public final void r(wd wdVar2, int i) {
                byte b3 = b2;
                o92 o92Var = this.b;
                switch (b3) {
                    case 0:
                        o92Var.l0();
                        o92Var.d.dismiss();
                        break;
                    default:
                        o92Var.d.dismiss();
                        break;
                }
            }
        });
        alertDialog$Builder.c(-2);
        alertDialog$Builder.o();
        return false;
    }

    public final int g0() {
        op9 op9Var = this.K;
        if (op9Var.getChildCount() <= 0) {
            return op9Var.getPaddingTop();
        }
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < op9Var.getChildCount(); i2++) {
            View childAt = op9Var.getChildAt(i2);
            if (RecyclerView.S(childAt) >= 0 && childAt.getTop() < i) {
                i = childAt.getTop();
            }
        }
        return i == Integer.MAX_VALUE ? op9Var.getPaddingTop() : i;
    }

    @Override // p22
    public int getCurrentItemTop() {
        op9 op9Var = this.K;
        if (op9Var.getChildCount() <= 0) {
            int paddingTop = op9Var.getPaddingTop();
            this.U = paddingTop;
            op9Var.setTopGlowOffset(paddingTop);
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        boolean z = false;
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < op9Var.getChildCount(); i2++) {
            View childAt = op9Var.getChildAt(i2);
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
        b32 b32Var = this.d;
        if (!z2 && op9Var.getTranslationY() == 0.0f && !b32Var.k() && !b32Var.v3) {
            this.V = i;
        }
        int translationY = i + ((int) op9Var.getTranslationY());
        op9Var.setTopGlowOffset(Math.max(0, translationY));
        int i3 = translationY - b32Var.T.c;
        int M = ul.M(7.0f);
        if (i3 < ul.M(7.0f) || !z) {
            i3 = M;
        }
        this.U = i3;
        return i3;
    }

    @Override // p22
    public int getFirstOffset() {
        return ul.M(56.0f) + getListTopPadding();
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

    public ttb getTextSelectionHelper() {
        return this.K.getTextSelectionHelper();
    }

    public final void h0(boolean z) {
        if (this.P) {
            this.P = false;
            w44 w44Var = this.N;
            if (w44Var != null) {
                w44Var.s(false);
                if (!z) {
                    this.N.z();
                }
            }
        }
        this.R = null;
        w44 w44Var2 = this.N;
        if (w44Var2 != null) {
            w44Var2.setTranslationY(0.0f);
            this.N.setVisibility(8);
        }
        this.O = false;
        this.Q = 0;
        tp9 tp9Var = this.L;
        if (tp9Var != null) {
            tp9Var.setEmojiOpened(false);
        }
        r0(false);
        requestLayout();
    }

    public final /* synthetic */ void i0(ValueAnimator valueAnimator) {
        if (this.c0 == valueAnimator) {
            setListTopProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    @Override // p22
    public final void j(ArrayList arrayList) {
        op9 op9Var = this.K;
        arrayList.add(op9Var);
        arrayList.add(op9Var.getOverlayView());
    }

    public final void j0() {
        float f;
        float f2;
        int M = this.P ? ul.M(245.0f) : this.Q;
        w44 w44Var = this.N;
        if (w44Var != null) {
            if (this.O) {
                f2 = (this.Q - M) + (this.P ? this.k0 : 0.0f);
            } else {
                f2 = 0.0f;
            }
            w44Var.setTranslationY(f2);
        }
        tp9 tp9Var = this.L;
        if (tp9Var != null) {
            boolean z = this.O;
            if (z) {
                f = M;
            } else {
                f = (this.h0 || this.Q > 0) ? 0 : this.d.T.e;
            }
            if (!z || this.P) {
                f -= this.k0;
            }
            tp9Var.getBottomContainer().animate().cancel();
            tp9Var.getBottomContainer().setTranslationY(-f);
            boolean z2 = this.O;
            float f3 = z2 ? M : 0.0f;
            if (!z2 || this.P) {
                f3 -= this.k0;
            }
            tp9Var.setBottomGradientTranslationY(-f3);
            if (this.i0 != this.g0) {
                ViewPropertyAnimator animate = tp9Var.getBottomInnerContainer().animate();
                this.i0 = this.g0;
                animate.translationY(-r1).setDuration(320L).setInterpolator(n63.h).start();
            }
        }
    }

    @Override // p22
    public final boolean k() {
        return true;
    }

    public final void k0(int i, int i2) {
        b32 b32Var = this.d;
        if (b32Var.k1 == null) {
            return;
        }
        b32 b32Var2 = new b32(getContext(), b32Var.k1, false, false, true, this.c);
        b32Var2.d3 = new l92(this, b32Var2);
        b32Var2.p1.getClass();
        ChatAttachAlertPhotoLayout.x0();
        b32Var2.X0(1, true);
        b32Var2.a0(i);
        b32Var2.v4 = new f92(this, b32Var2);
        b32Var2.Z0 = new f92(this, b32Var2);
        b32Var2.Y0 = new m92(this, b32Var2);
        b32Var2.v0();
        if (i2 != 0) {
            b32Var2.I0(i2);
        }
        b32Var2.v(true, false);
        b32Var2.show();
    }

    public final boolean l0() {
        e eVar = this.d.k1;
        if (!(eVar instanceof gw1)) {
            return false;
        }
        gw1 gw1Var = (gw1) eVar;
        op9 op9Var = this.K;
        if (!op9Var.t2()) {
            return false;
        }
        TL_iv.RichMessage l2 = op9Var.l2();
        yw6.d0(k5.a(this.J).a).U1(gw1Var.a(), gw1Var.N5(gw1Var.F5), "", null, null, null, null, 0L, false, false, l2);
        ts1 ts1Var = gw1Var.a0;
        if (ts1Var == null) {
            return true;
        }
        ts1Var.setRichDraftPreview(l2);
        return true;
    }

    public final en9 m0() {
        op9 op9Var = this.K;
        en9 focusedEditTextOrNull = op9Var.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull == null) {
            en9 en9Var = this.R;
            return en9Var != null ? en9Var : op9Var.S2();
        }
        this.R = focusedEditTextOrNull;
        this.S = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        return focusedEditTextOrNull;
    }

    public final int n0(en9 en9Var) {
        return (en9Var != this.R || this.K.getFocusedEditTextOrNull() == en9Var) ? Math.max(0, en9Var.getSelectionEnd()) : Math.min(this.S, en9Var.length());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yt7.f(this.J).b(this, yt7.k5);
        v0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7.f(this.J).n(this, yt7.k5);
    }

    public final void p0() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new lt1(this, (byte) 7));
        ofFloat.addListener(new f91((Object) this, (byte) 21));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(n63.h);
        this.c0 = ofFloat;
        ofFloat.start();
    }

    public final void q0() {
        boolean z = this.O;
        b32 b32Var = this.d;
        op9 op9Var = this.K;
        if (z) {
            en9 S2 = op9Var.S2();
            if (S2 != null) {
                S2.P();
                b32Var.w(S2);
            }
            h0(true);
            return;
        }
        if (this.N == null) {
            w44 w44Var = new w44(b32Var.k1, true, false, false, getContext(), true, null, b32Var.y2, true, this.c, false, false);
            this.N = w44Var;
            w44Var.setVisibility(8);
            w44 w44Var2 = this.N;
            w44Var2.x2 = false;
            w44Var2.setBottomInset(b32Var.T.e);
            View view = this.N.w;
            if (view != null) {
                view.setVisibility(8);
            }
            this.N.setDelegate(new n92(this));
            addView(this.N, n0f.e(-1, getEmojiPanelHeight(), 87));
        }
        int emojiPanelHeight = getEmojiPanelHeight();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.N.getLayoutParams();
        layoutParams.height = emojiPanelHeight;
        this.N.setLayoutParams(layoutParams);
        this.N.setTranslationY(0.0f);
        this.N.setVisibility(0);
        this.O = true;
        this.Q = emojiPanelHeight;
        en9 S22 = op9Var.S2();
        if (S22 != null) {
            b32Var.j(S22);
        }
        tp9 tp9Var = this.L;
        if (tp9Var != null) {
            tp9Var.setEmojiOpened(true);
        }
        r0(false);
        requestLayout();
    }

    @Override // p22
    public final int r() {
        return 0;
    }

    public final void r0(boolean z) {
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
                    v12Var.animate().alpha(z2 ? 0.0f : 1.0f).translationY(z2 ? ul.M(48.0f) : 0.0f).setDuration(180L).withEndAction(new l12(b32Var, z2, (byte) 2)).start();
                } else {
                    v12Var.setAlpha(z2 ? 0.0f : 1.0f);
                    v12Var.setTranslationY(z2 ? ul.M(48.0f) : 0.0f);
                    v12Var.setVisibility(z2 ? 4 : 0);
                }
            }
        }
        if (!z2 && !b32Var.S0 && b32Var.b2) {
            i = ul.M(62.0f);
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

    @Override // p22
    public final boolean s() {
        boolean z = this.P;
        if (z) {
            if (z) {
                this.P = false;
                w44 w44Var = this.N;
                if (w44Var != null) {
                    w44Var.s(false);
                    this.N.z();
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

    public final void s0() {
        int i = 0;
        if (!(this.K.n3() || this.O)) {
            b32 b32Var = this.d;
            if (!b32Var.S0 && b32Var.b2) {
                i = ul.M(62.0f);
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
        op9 op9Var = this.K;
        ttb textSelectionHelper = op9Var.getTextSelectionHelper();
        tp9 tp9Var = this.L;
        if (tp9Var == null || textSelectionHelper == null || !textSelectionHelper.w()) {
            return;
        }
        int[] K4 = op9Var.K4();
        tp9Var.setQuoteState(K4 != null && op9Var.K3(K4[0], K4[1]));
        boolean O3 = op9Var.O3();
        int[] iArr = n0;
        if (O3) {
            ttb textSelectionHelper2 = op9Var.getTextSelectionHelper();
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
            en9 X4 = z3 ? op9Var.X4(i3, i4) : null;
            int max3 = Math.max(0, Math.min(i6, i7));
            int max4 = X4 == null ? 0 : Math.max(0, Math.min(Math.max(i6, i7), X4.length()));
            this.L.c(i8, X4 != null && max3 < max4 && mt9.h(X4.getText(), max3, max4), X4 != null && max3 < max4 && mt9.g(X4.getText(), max3, max4), z3, op9Var.n2(), true);
            return;
        }
        if (op9Var.z3()) {
            ttb textSelectionHelper3 = op9Var.getTextSelectionHelper();
            en9 v2 = op9Var.v2(textSelectionHelper3.p0);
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
            this.L.c(i2, v2 != null && max < max2 && mt9.h(v2.getText(), max, max2), v2 != null && max < max2 && mt9.g(v2.getText(), max, max2), true, op9Var.n2(), true);
            return;
        }
        int i16 = textSelectionHelper.p0;
        int i17 = textSelectionHelper.s0;
        int i18 = textSelectionHelper.r0;
        int i19 = textSelectionHelper.u0;
        boolean z4 = i16 >= 0 && i17 >= 0 && i17 >= i16 && i17 < op9Var.y4.size();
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
            Editable Q4 = op9Var.Q4(i16, i18, i17, i24);
            if (Q4 == null ? false : mt9.h(Q4, Math.max(0, Math.min(i18, i24)), Math.max(i18, i24))) {
                z = true;
                if (z4) {
                    Editable Q42 = op9Var.Q4(i16, i18, i17, i24);
                    if (Q42 == null ? false : mt9.g(Q42, Math.max(0, Math.min(i18, i24)), Math.max(i18, i24))) {
                        z2 = true;
                        this.L.c(i, z, z2, !z4 && i16 == i17, op9Var.n2(), !op9Var.L3());
                    }
                }
                z2 = false;
                if (z4) {
                }
                this.L.c(i, z, z2, !z4 && i16 == i17, op9Var.n2(), !op9Var.L3());
            }
        }
        z = false;
        if (z4) {
        }
        z2 = false;
        if (z4) {
        }
        this.L.c(i, z, z2, !z4 && i16 == i17, op9Var.n2(), !op9Var.L3());
    }

    public final void u0() {
        tp9 tp9Var = this.L;
        if (tp9Var != null) {
            op9 op9Var = this.K;
            boolean t2 = op9Var.t2();
            co9 co9Var = op9Var.S3;
            boolean z = (co9Var == null || co9Var.c.isEmpty()) ? false : true;
            ImageView imageView = tp9Var.r;
            ImageView imageView2 = tp9Var.n;
            imageView2.setEnabled(t2);
            imageView2.setAlpha(t2 ? 1.0f : 0.35f);
            imageView.setEnabled(z);
            imageView.setAlpha(z ? 1.0f : 0.35f);
        }
    }

    public final void v0() {
        tp9 tp9Var = this.L;
        if (tp9Var != null) {
            int i = this.J;
            boolean z = false;
            boolean z2 = (qh7.s1(i).E4() || uic.h(i).p()) ? false : true;
            h02 sendButton = tp9Var.getSendButton();
            if (z2) {
                op9 op9Var = this.K;
                if (tq9.d(op9Var.u3, op9Var.v3)) {
                    z = true;
                }
            }
            sendButton.setLocked(z);
            tp9Var.setPremiumLocked(z2);
        }
    }

    @Override // p22
    public final void w() {
        kb7 kb7Var = this.l0;
        if (kb7Var != null) {
            kb7Var.g();
            this.l0 = null;
        }
        j5c j5cVar = this.M;
        if (j5cVar != null) {
            j5cVar.a();
        }
        op9 op9Var = this.K;
        if (op9Var != null) {
            op9Var.y2();
        }
        w44 w44Var = this.N;
        if (w44Var != null) {
            w44Var.A();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0068, code lost:
    
        if ((r7 instanceof org.telegram.tgnet.tl.TL_iv.pageBlockPullquote) == false) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w0() {
        ql0 T2;
        tp9 tp9Var = this.L;
        if (tp9Var == null) {
            return;
        }
        op9 op9Var = this.K;
        ttb textSelectionHelper = op9Var.getTextSelectionHelper();
        if (textSelectionHelper == null || !textSelectionHelper.w()) {
            T2 = op9Var.T2();
        } else {
            int i = textSelectionHelper.p0;
            T2 = i == textSelectionHelper.s0 ? op9Var.H4(i) : null;
        }
        int i2 = 4;
        int i3 = 0;
        if (op9Var.U2() == null) {
            if (T2 != null) {
                if (!T2.a() && !T2.b() && !T2.c()) {
                    TL_iv.PageBlock pageBlock = T2.b;
                    if (!(pageBlock instanceof TL_iv.pageBlockDetails)) {
                        if (!(pageBlock instanceof TL_iv.pageBlockTable)) {
                            if (pageBlock instanceof TL_iv.pageBlockMath) {
                                i2 = 7;
                            } else {
                                if (!op9.F3(pageBlock)) {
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
        tp9Var.d(i2, i3);
    }

    @Override // p22
    public final boolean x() {
        op9 op9Var = this.K;
        if (op9Var == null) {
            return false;
        }
        op9Var.y2();
        return false;
    }

    public final void x0() {
        tp9 tp9Var = this.L;
        if (tp9Var == null) {
            return;
        }
        b32 b32Var = this.d;
        int i = b32Var.T.c;
        b32Var.getClass();
        tp9Var.setTopButtonsOffset((((a.getCurrentActionBarHeight() - ul.M(44.0f)) / 2) + i) - ul.M(8.0f));
        tp9Var.setTopButtonsTranslationY(Math.max(0, (g0() + ((int) this.K.getTranslationY())) - r1));
    }

    @Override // p22
    public final boolean z() {
        return f0();
    }
}
