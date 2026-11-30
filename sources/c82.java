// default package

import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.graphics.Point;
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
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class c82 extends k12 implements hq7 {
    public static final int[] R = {1, 2, 16, 8, 256, 4, TLObject.FLAG_14, 32768};
    public boolean E;
    public int F;
    public tj9 G;
    public int H;
    public jw5 I;
    public int J;
    public boolean K;
    public int L;
    public boolean M;
    public int N;
    public boolean O;
    public z87 P;
    public final r72 Q;
    public final int n;
    public final em9 r;
    public final jm9 s;
    public m1c w;
    public a34 x;
    public boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public c82(int i, s12 s12Var, trb trbVar, Context context) {
        super(s12Var, trbVar, context);
        y72 y72Var = new y72(this);
        this.K = true;
        this.Q = new r72(this, (byte) 3);
        this.n = i;
        this.h = true;
        this.f = true;
        Object[] objArr = 0;
        em9 em9Var = new em9(context, i, trbVar, new uh2(this, trbVar, false, (byte) 15));
        this.r = em9Var;
        em9Var.setAdaptiveLinkDialogs(false);
        em9Var.setAllowTapAboveContent(false);
        addView(em9Var, rwe.e(-1, -1, lq7.D1));
        addView(em9Var.getOverlayView(), rwe.e(-1, -1, lq7.D1));
        em9Var.E4();
        rk9 rk9Var = em9Var.R3;
        if (rk9Var != null) {
            rk9Var.j();
        }
        setFocusable(true);
        setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            setDefaultFocusHighlightEnabled(false);
        }
        setBackground(null);
        setForeground(null);
        jm9 jm9Var = new jm9(context, y72Var);
        this.s = jm9Var;
        jm9Var.setBackVisible(false);
        jm9Var.setTopGradientVisible(false);
        d0();
        addView(jm9Var, rwe.e(-1, -1, lq7.D1));
        c0();
        e0();
        Z(false);
        getViewTreeObserver().addOnGlobalFocusChangeListener(new v72(this, objArr == true ? 1 : 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void W(Context context, final String str, final ngc ngcVar, trb trbVar) {
        nx0 h = jl9.h(1, trbVar, context, true);
        LinearLayout i = jl9.i(context, 1);
        final String[] strArr = {str == null ? "" : str};
        ImageView imageView = new ImageView(context);
        imageView.setPadding(hl.M(4.0f), hl.M(4.0f), hl.M(4.0f), hl.M(4.0f));
        int M = hl.M(8.0f);
        int i2 = xrb.G6;
        ShapeDrawable b0 = xrb.b0(M, xrb.p1(0.05f, xrb.v0(i2, trbVar)));
        rsb K = vsb.K(0.05f, i2);
        imageView.setBackground(b0);
        vsb.j(imageView, b0, K, null, trbVar);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(imageView, new FrameLayout.LayoutParams(-2, -2, 17));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.setFillViewport(true);
        horizontalScrollView.setVisibility(8);
        horizontalScrollView.addView(frameLayout, new FrameLayout.LayoutParams(-2, -2));
        i.addView(horizontalScrollView, rwe.t(-1, -2, 49, 12, 2, 12, 0));
        d51 i3 = irb.i(24, trbVar, context, true);
        final boolean[] zArr = {false};
        final boolean[] zArr2 = {false};
        nn0 nn0Var = new nn0((Object) strArr, (Object) horizontalScrollView, (Object) i3, (Object) zArr2, (Object) new c(strArr, (byte) 29), (Object) imageView, (Object) trbVar, (Object) new int[]{6}, (byte) 2);
        final nu3 nu3Var = new nu3(context, xd6.M0(2131753993, null), true, false, -1, trbVar);
        mu3 mu3Var = nu3Var.d;
        mu3Var.setImeOptions(6);
        mu3Var.setMaxLines(5);
        int M2 = hl.M(24.0f);
        int i4 = xrb.d6;
        ShapeDrawable b02 = xrb.b0(M2, xrb.v0(i4, trbVar));
        rsb M3 = vsb.M(i4);
        nu3Var.setBackground(b02);
        vsb.j(nu3Var, b02, M3, null, trbVar);
        nu3Var.setText(strArr[0]);
        mu3Var.addTextChangedListener(new qy(strArr, nn0Var, false, (byte) 3));
        i.addView(nu3Var, rwe.t(-1, -2, 55, 12, 8, 12, 0));
        i3.setText(xd6.M0(2131751311, null));
        i.addView(i3, rwe.t(-1, 48, 55, 12, 12, 12, 12));
        nn0Var.run();
        h.O = i;
        h.I0 = new DialogInterface.OnDismissListener() { // from class: o72
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                mu3 mu3Var2 = nu3.this.d;
                mu3Var2.clearFocus();
                hl.u1(mu3Var2);
                boolean[] zArr3 = zArr;
                if (zArr3[0] || zArr2[0]) {
                    return;
                }
                String[] strArr2 = strArr;
                if (TextUtils.equals(str, strArr2[0])) {
                    return;
                }
                zArr3[0] = true;
                ngcVar.a(strArr2[0]);
            }
        };
        h.show();
        int i5 = xrb.a7;
        h.u0(i5);
        h.L(i5);
        i3.setOnClickListener(new nh(i3, zArr, ngcVar, strArr, h, (byte) 6));
        hl.e3(new p72(nu3Var, 0 == true ? 1 : 0), 200L);
    }

    private int getEmojiPanelHeight() {
        int Q = this.b.o3.Q();
        if (Q <= 0) {
            SharedPreferences d1 = ef7.d1();
            Point point = hl.q;
            Q = d1.getInt(point.x > point.y ? "kbd_height_land3" : "kbd_height", hl.M(200.0f));
        }
        if (Q <= 0) {
            Q = hl.M(200.0f);
        }
        return Q + hl.n;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0054  */
    @Override // k12
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(int i, int i2) {
        int M;
        int i3;
        jw5 jw5Var;
        boolean z = this.M;
        s12 s12Var = this.b;
        boolean z2 = s12Var.o3.Q() > hl.M(20.0f);
        this.M = z2;
        if (!z2 && z && (jw5Var = this.I) != null) {
            jw5Var.v();
            this.I = null;
        }
        if (this.M || this.F > hl.M(20.0f)) {
            M = hl.M(52.0f);
            s12Var.r0 = false;
        } else {
            if (!hl.P1()) {
                Point point = hl.q;
                if (point.x > point.y) {
                    i3 = (int) (i2 / 3.5f);
                    M = i3 - hl.M(52.0f);
                    if (M < 0) {
                        M = 0;
                    }
                    s12Var.r0 = true;
                }
            }
            i3 = (i2 / 5) << 1;
            M = i3 - hl.M(52.0f);
            if (M < 0) {
            }
            s12Var.r0 = true;
        }
        int currentActionBarHeight = a.getCurrentActionBarHeight() + hl.m + M;
        em9 em9Var = this.r;
        int v = jl9.v(110.0f, (this.M || this.F > 0) ? 0 : hl.n, (em9Var.j3() || this.y || !s12Var.P2) ? 0 : hl.M(62.0f)) + this.F;
        if (em9Var.getPaddingTop() != currentActionBarHeight || em9Var.getPaddingBottom() != v) {
            this.O = true;
            em9Var.t1(0, currentActionBarHeight, 0, v);
            this.O = false;
        }
        f0();
    }

    @Override // k12
    public final void H(k12 k12Var) {
        this.b.U2.setTitle("");
        this.r.g3.O(false);
        Z(false);
        post(new r72(this, (byte) 4));
    }

    @Override // k12
    public final void J() {
        this.r.B0(0);
    }

    @Override // k12
    public final boolean L(boolean z, int i, int i2, long j, boolean z2) {
        a77 a77Var;
        ru1 ru1Var;
        u8a u8aVar;
        long j2;
        a77 a77Var2;
        pr1 pr1Var;
        az1 az1Var;
        pr1 pr1Var2;
        int i3 = this.n;
        boolean D4 = ef7.s1(i3).D4();
        byte b = 0;
        em9 em9Var = this.r;
        if (!D4 && !wec.h(i3).p() && jn9.d(em9Var.t3, em9Var.u3)) {
            nk9.q0(this.a, getContext(), new t72(em9Var, b), new r72(this, (byte) 2));
            return false;
        }
        if (em9Var.j3() && !em9Var.l3()) {
            if (em9Var.L3()) {
                boolean D42 = ef7.s1(i3).D4();
                s12 s12Var = this.b;
                if (D42) {
                    ArrayList Y2 = em9Var.Y2();
                    if (!Y2.isEmpty()) {
                        ArrayList A2 = em9Var.A2();
                        ArrayList x2 = em9Var.x2();
                        ArrayList a = in9.a(i3, Y2);
                        e eVar = s12Var.Z1;
                        if (eVar instanceof cv1) {
                            cv1 cv1Var = (cv1) eVar;
                            a77 a77Var3 = cv1Var.F5;
                            a77 a77Var4 = cv1Var.m4;
                            ru1 ru1Var2 = cv1Var.D5;
                            long i7 = cv1Var.i7();
                            u8aVar = cv1Var.W6();
                            a77Var = a77Var4;
                            ru1Var = ru1Var2;
                            j2 = i7;
                            a77Var2 = a77Var3;
                        } else {
                            a77Var = null;
                            ru1Var = null;
                            u8aVar = null;
                            j2 = 0;
                            a77Var2 = null;
                        }
                        kba.Q(k5.a(s12Var.G3), Y2, A2, x2, a, s12Var.W0(), a77Var2, a77Var, ru1Var, z, i, i2, u8aVar, j, j2, 0L);
                        e eVar2 = s12Var.Z1;
                        if ((eVar2 instanceof cv1) && (pr1Var = ((cv1) eVar2).a0) != null && (az1Var = pr1Var.O3) != null) {
                            az1Var.x(null, z, i, i2, 0L);
                        }
                        s12Var.a(true);
                        return true;
                    }
                } else {
                    e eVar3 = s12Var.Z1;
                    if ((eVar3 instanceof cv1) && (pr1Var2 = ((cv1) eVar3).a0) != null) {
                        pr1Var2.D1(jn9.g(em9Var.t3), z, i, i2);
                        s12Var.a(true);
                        return true;
                    }
                }
            } else {
                jm9 jm9Var = this.s;
                if (jm9Var != null) {
                    jm9Var.setSendEnabled(em9Var.L3());
                    return false;
                }
            }
        }
        return false;
    }

    @Override // k12
    public final boolean M() {
        return !this.r.j3();
    }

    public final void O(jw5 jw5Var, mk0 mk0Var, TL_iv.PageBlock pageBlock, int i, String str, int i2, jw5 jw5Var2) {
        jw5Var.i(mk0Var != null && mk0Var.b.getClass() == pageBlock.getClass(), i, null, str, new co1(this, mk0Var, pageBlock, jw5Var2, (byte) 7));
        jw5Var.B().a.setTypeface(hl.o1("fonts/mw_bold.ttf"));
        jw5Var.B().a.setTextSize(1, i2);
    }

    public final boolean P() {
        final byte b = 1;
        em9 em9Var = this.r;
        if (em9Var == null || !em9Var.j3()) {
            return true;
        }
        final byte b2 = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, getContext());
        String M0 = xd6.M0(2131753978, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        idVar.U = xd6.M0(2131753979, null);
        alertDialog$Builder.g(xd6.M0(2131751555, null), new fd(this) { // from class: w72
            public final /* synthetic */ c82 b;

            {
                this.b = this;
            }

            @Override // fd
            public final void u(id idVar2, int i) {
                byte b3 = b2;
                c82 c82Var = this.b;
                switch (b3) {
                    case 0:
                        c82Var.b.dismiss();
                        break;
                    default:
                        c82Var.T();
                        c82Var.b.dismiss();
                        break;
                }
            }
        });
        alertDialog$Builder.j(xd6.M0(2131745666, null), new fd(this) { // from class: w72
            public final /* synthetic */ c82 b;

            {
                this.b = this;
            }

            @Override // fd
            public final void u(id idVar2, int i) {
                byte b3 = b;
                c82 c82Var = this.b;
                switch (b3) {
                    case 0:
                        c82Var.b.dismiss();
                        break;
                    default:
                        c82Var.T();
                        c82Var.b.dismiss();
                        break;
                }
            }
        });
        alertDialog$Builder.c(-2);
        alertDialog$Builder.o();
        return false;
    }

    public final void Q(boolean z) {
        if (this.E) {
            this.E = false;
            a34 a34Var = this.x;
            if (a34Var != null) {
                a34Var.r(false);
                if (!z) {
                    this.x.y();
                }
            }
        }
        this.G = null;
        a34 a34Var2 = this.x;
        if (a34Var2 != null) {
            a34Var2.setTranslationY(0.0f);
            this.x.setVisibility(8);
        }
        this.y = false;
        this.F = 0;
        jm9 jm9Var = this.s;
        if (jm9Var != null) {
            jm9Var.setEmojiOpened(false);
        }
        Z(false);
        requestLayout();
    }

    public final void R() {
        float f;
        float f2;
        int M = this.E ? hl.M(245.0f) : this.F;
        a34 a34Var = this.x;
        s12 s12Var = this.b;
        if (a34Var != null) {
            if (this.y) {
                f2 = (this.F - M) + (this.E ? -s12Var.i4 : 0.0f);
            } else {
                f2 = 0.0f;
            }
            a34Var.setTranslationY(f2);
        }
        jm9 jm9Var = this.s;
        if (jm9Var != null) {
            boolean z = this.y;
            if (z) {
                f = M;
            } else {
                f = (this.M || this.F > 0) ? 0 : hl.n;
            }
            if (!z || this.E) {
                f += s12Var.i4;
            }
            jm9Var.getBottomContainer().animate().cancel();
            jm9Var.getBottomContainer().setTranslationY(-f);
            boolean z2 = this.y;
            float f3 = z2 ? M : 0.0f;
            if (!z2 || this.E) {
                f3 += s12Var.i4;
            }
            jm9Var.setBottomGradientTranslationY(-f3);
            if (this.N != this.L) {
                ViewPropertyAnimator animate = jm9Var.getBottomInnerContainer().animate();
                this.N = this.L;
                animate.translationY(-r1).setDuration(320L).setInterpolator(v43.h).start();
            }
        }
    }

    public final void S(int i, int i2) {
        s12 s12Var = this.b;
        if (s12Var.Z1 == null) {
            return;
        }
        s12 s12Var2 = new s12(getContext(), s12Var.Z1, false, false, true, this.a);
        s12Var2.W3 = new z72(this, s12Var2);
        s12Var2.d2.getClass();
        ChatAttachAlertPhotoLayout.i0();
        s12Var2.u1(1, true);
        s12Var2.Q0(i);
        s12Var2.t4 = new s72(this, s12Var2);
        s12Var2.S1 = new s72(this, s12Var2);
        s12Var2.R1 = new a82(this, s12Var2);
        s12Var2.a1();
        if (i2 != 0) {
            s12Var2.k1(i2);
        }
        s12Var2.w0(true);
        s12Var2.show();
    }

    public final boolean T() {
        e eVar = this.b.Z1;
        if (!(eVar instanceof cv1)) {
            return false;
        }
        cv1 cv1Var = (cv1) eVar;
        em9 em9Var = this.r;
        if (!em9Var.p2()) {
            return false;
        }
        TL_iv.RichMessage h2 = em9Var.h2();
        qu6.d0(k5.a(this.n).a).U1(cv1Var.a(), cv1Var.M5(cv1Var.F5), "", null, null, null, null, 0L, false, false, h2);
        pr1 pr1Var = cv1Var.a0;
        if (pr1Var == null) {
            return true;
        }
        pr1Var.setRichDraftPreview(h2);
        return true;
    }

    public final tj9 U() {
        em9 em9Var = this.r;
        tj9 focusedEditTextOrNull = em9Var.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull == null) {
            tj9 tj9Var = this.G;
            return tj9Var != null ? tj9Var : em9Var.O2();
        }
        this.G = focusedEditTextOrNull;
        this.H = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        return focusedEditTextOrNull;
    }

    public final int V(tj9 tj9Var) {
        return (tj9Var != this.G || this.r.getFocusedEditTextOrNull() == tj9Var) ? Math.max(0, tj9Var.getSelectionEnd()) : Math.min(this.H, tj9Var.length());
    }

    public final void Y() {
        boolean z = this.y;
        em9 em9Var = this.r;
        if (z) {
            tj9 O2 = em9Var.O2();
            if (O2 != null) {
                O2.O();
                hl.F3(O2);
            }
            Q(true);
            return;
        }
        if (this.x == null) {
            s12 s12Var = this.b;
            a34 a34Var = new a34(s12Var.Z1, true, false, false, getContext(), true, null, s12Var.o3, true, this.a, false, false);
            this.x = a34Var;
            a34Var.setVisibility(8);
            a34 a34Var2 = this.x;
            a34Var2.x2 = false;
            a34Var2.setBottomInset(hl.n);
            View view = this.x.w;
            if (view != null) {
                view.setVisibility(8);
            }
            this.x.setDelegate(new b82(this));
            addView(this.x, rwe.e(-1, getEmojiPanelHeight(), 87));
        }
        int emojiPanelHeight = getEmojiPanelHeight();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.x.getLayoutParams();
        layoutParams.height = emojiPanelHeight;
        this.x.setLayoutParams(layoutParams);
        this.x.setTranslationY(0.0f);
        this.x.setVisibility(0);
        this.y = true;
        this.F = emojiPanelHeight;
        tj9 O22 = em9Var.O2();
        if (O22 != null) {
            hl.u1(O22);
        }
        jm9 jm9Var = this.s;
        if (jm9Var != null) {
            jm9Var.setEmojiOpened(true);
        }
        Z(false);
        requestLayout();
    }

    public final void Z(boolean z) {
        int i = 0;
        boolean z2 = this.r.j3() || this.y;
        s12 s12Var = this.b;
        p02 p02Var = s12Var.u3;
        if (s12Var.u4 != z2) {
            s12Var.u4 = z2;
            if (s12Var.P2) {
                p02Var.animate().cancel();
                if (!z2) {
                    p02Var.setVisibility(0);
                }
                if (z) {
                    p02Var.animate().alpha(z2 ? 0.0f : 1.0f).translationY(z2 ? hl.M(48.0f) : 0.0f).setDuration(180L).withEndAction(new k02(s12Var, z2, (byte) 3)).start();
                } else {
                    p02Var.setAlpha(z2 ? 0.0f : 1.0f);
                    p02Var.setTranslationY(z2 ? hl.M(48.0f) : 0.0f);
                    p02Var.setVisibility(z2 ? 4 : 0);
                }
            }
        }
        if (!z2 && !s12Var.L1 && s12Var.P2) {
            i = hl.M(62.0f);
        }
        this.L = i;
        R();
        if (this.K == z2) {
            this.K = !z2;
            requestLayout();
        }
    }

    public final void a0() {
        int i = 0;
        if (!(this.r.j3() || this.y)) {
            s12 s12Var = this.b;
            if (!s12Var.L1 && s12Var.P2) {
                i = hl.M(62.0f);
            }
        }
        if (this.L != i) {
            this.L = i;
            R();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01b9 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b0() {
        int i;
        boolean z;
        boolean z2;
        int max;
        int max2;
        int i2;
        em9 em9Var = this.r;
        ypb textSelectionHelper = em9Var.getTextSelectionHelper();
        jm9 jm9Var = this.s;
        if (jm9Var == null || textSelectionHelper == null || !textSelectionHelper.w()) {
            return;
        }
        int[] G4 = em9Var.G4();
        jm9Var.setQuoteState(G4 != null && em9Var.G3(G4[0], G4[1]));
        boolean K3 = em9Var.K3();
        int[] iArr = R;
        if (K3) {
            ypb textSelectionHelper2 = em9Var.getTextSelectionHelper();
            int i3 = textSelectionHelper2.p0;
            int i4 = textSelectionHelper2.q0;
            int i5 = textSelectionHelper2.t0;
            int i6 = textSelectionHelper2.r0;
            int i7 = textSelectionHelper2.u0;
            int i8 = 0;
            for (int i9 = 0; i9 < 8; i9++) {
                int i10 = iArr[i9];
                if (this.r.J3(i10, i3, i4, i6, i5, i7)) {
                    i8 |= i10;
                }
            }
            boolean z3 = i4 == i5;
            tj9 T4 = z3 ? em9Var.T4(i3, i4) : null;
            int max3 = Math.max(0, Math.min(i6, i7));
            int max4 = T4 == null ? 0 : Math.max(0, Math.min(Math.max(i6, i7), T4.length()));
            this.s.c(i8, T4 != null && max3 < max4 && cq9.h(T4.getText(), max3, max4), T4 != null && max3 < max4 && cq9.g(T4.getText(), max3, max4), z3, em9Var.j2(), true);
            return;
        }
        if (em9Var.v3()) {
            ypb textSelectionHelper3 = em9Var.getTextSelectionHelper();
            tj9 r2 = em9Var.r2(textSelectionHelper3.p0);
            int i11 = textSelectionHelper3.r0;
            int i12 = textSelectionHelper3.u0;
            if (r2 == null) {
                max2 = 0;
                max = 0;
            } else {
                max = Math.max(0, Math.min(Math.min(i11, i12), r2.length()));
                max2 = Math.max(0, Math.min(Math.max(i11, i12), r2.length()));
            }
            if (r2 == null || max >= max2) {
                i2 = 0;
            } else {
                int i13 = 0;
                for (int i14 = 0; i14 < 8; i14++) {
                    int i15 = iArr[i14];
                    if ((r2.c(max, max2) & i15) != 0) {
                        i13 |= i15;
                    }
                }
                i2 = i13;
            }
            this.s.c(i2, r2 != null && max < max2 && cq9.h(r2.getText(), max, max2), r2 != null && max < max2 && cq9.g(r2.getText(), max, max2), true, em9Var.j2(), true);
            return;
        }
        int i16 = textSelectionHelper.p0;
        int i17 = textSelectionHelper.s0;
        int i18 = textSelectionHelper.r0;
        int i19 = textSelectionHelper.u0;
        boolean z4 = i16 >= 0 && i17 >= 0 && i17 >= i16 && i17 < em9Var.x4.size();
        if (z4) {
            int i20 = 0;
            int i21 = 0;
            while (i20 < 8) {
                int i22 = iArr[i20];
                int i23 = i19;
                if (this.r.I3(i22, i16, i18, i17, i23)) {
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
            Editable M4 = em9Var.M4(i16, i18, i17, i24);
            if (M4 == null ? false : cq9.h(M4, Math.max(0, Math.min(i18, i24)), Math.max(i18, i24))) {
                z = true;
                if (z4) {
                    Editable M42 = em9Var.M4(i16, i18, i17, i24);
                    if (M42 == null ? false : cq9.g(M42, Math.max(0, Math.min(i18, i24)), Math.max(i18, i24))) {
                        z2 = true;
                        this.s.c(i, z, z2, !z4 && i16 == i17, em9Var.j2(), !em9Var.H3());
                    }
                }
                z2 = false;
                if (z4) {
                }
                this.s.c(i, z, z2, !z4 && i16 == i17, em9Var.j2(), !em9Var.H3());
            }
        }
        z = false;
        if (z4) {
        }
        z2 = false;
        if (z4) {
        }
        this.s.c(i, z, z2, !z4 && i16 == i17, em9Var.j2(), !em9Var.H3());
    }

    public final void c0() {
        jm9 jm9Var = this.s;
        if (jm9Var != null) {
            em9 em9Var = this.r;
            boolean p2 = em9Var.p2();
            rk9 rk9Var = em9Var.R3;
            boolean z = (rk9Var == null || rk9Var.c.isEmpty()) ? false : true;
            ImageView imageView = jm9Var.r;
            ImageView imageView2 = jm9Var.n;
            imageView2.setEnabled(p2);
            imageView2.setAlpha(p2 ? 1.0f : 0.35f);
            imageView.setEnabled(z);
            imageView.setAlpha(z ? 1.0f : 0.35f);
        }
    }

    public final void d0() {
        jm9 jm9Var = this.s;
        if (jm9Var != null) {
            int i = this.n;
            boolean z = false;
            boolean z2 = (ef7.s1(i).D4() || wec.h(i).p()) ? false : true;
            ez1 sendButton = jm9Var.getSendButton();
            if (z2) {
                em9 em9Var = this.r;
                if (jn9.d(em9Var.t3, em9Var.u3)) {
                    z = true;
                }
            }
            sendButton.setLocked(z);
            jm9Var.setPremiumLocked(z2);
        }
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.i5) {
            d0();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        em9 em9Var = this.r;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if ((this.b.Z1 instanceof cv1) && em9Var.p2() && T()) {
                ls2.u(null, 2131745722, new e31(this.s, this.a), R.raw.contact_check, 36);
                return true;
            }
        } else if (!em9Var.g3(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a34 a34Var;
        em9 em9Var = this.r;
        sl9 sl9Var = em9Var.v3;
        jqb jqbVar = em9Var.w3;
        if (sl9Var.w() && jqbVar.onTouchEvent(motionEvent)) {
            return true;
        }
        int height = (((!this.E || (a34Var = this.x) == null) ? getHeight() - this.F : (int) a34Var.getY()) - hl.M(60.0f)) - this.L;
        if (motionEvent.getAction() == 0 && this.y && motionEvent.getY() < height) {
            Q(false);
        }
        if ((motionEvent.getAction() != 0 || (motionEvent.getY() > hl.M(60.0f) && motionEvent.getY() < height)) && jqbVar.b(motionEvent)) {
            motionEvent.setAction(3);
        }
        if (motionEvent.getY() >= height || !em9Var.h3(motionEvent)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // k12
    public final boolean e() {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0068, code lost:
    
        if ((r7 instanceof org.telegram.tgnet.tl.TL_iv.pageBlockPullquote) == false) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e0() {
        mk0 P2;
        jm9 jm9Var = this.s;
        if (jm9Var == null) {
            return;
        }
        em9 em9Var = this.r;
        ypb textSelectionHelper = em9Var.getTextSelectionHelper();
        if (textSelectionHelper == null || !textSelectionHelper.w()) {
            P2 = em9Var.P2();
        } else {
            int i = textSelectionHelper.p0;
            P2 = i == textSelectionHelper.s0 ? em9Var.D4(i) : null;
        }
        int i2 = 4;
        int i3 = 0;
        if (em9Var.Q2() == null) {
            if (P2 != null) {
                if (!P2.a() && !P2.b() && !P2.c()) {
                    TL_iv.PageBlock pageBlock = P2.b;
                    if (!(pageBlock instanceof TL_iv.pageBlockDetails)) {
                        if (!(pageBlock instanceof TL_iv.pageBlockTable)) {
                            if (pageBlock instanceof TL_iv.pageBlockMath) {
                                i2 = 7;
                            } else {
                                if (!em9.B3(pageBlock)) {
                                    TL_iv.PageBlock pageBlock2 = P2.b;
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
        if (P2 != null) {
            if (i2 == 1) {
                TL_iv.PageBlock pageBlock3 = P2.b;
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
                if (P2.a()) {
                    i3 = R.drawable.iv_todo;
                } else if (P2.c()) {
                    i3 = R.drawable.iv_ordered_list;
                }
            }
        }
        jm9Var.d(i2, i3);
    }

    public final void f0() {
        int paddingTop;
        jm9 jm9Var = this.s;
        if (jm9Var == null) {
            return;
        }
        int currentActionBarHeight = (((a.getCurrentActionBarHeight() - hl.M(44.0f)) / 2) + hl.m) - hl.M(8.0f);
        em9 em9Var = this.r;
        if (em9Var.getChildCount() <= 0) {
            paddingTop = em9Var.getPaddingTop();
        } else {
            int i = Integer.MAX_VALUE;
            for (int i2 = 0; i2 < em9Var.getChildCount(); i2++) {
                View childAt = em9Var.getChildAt(i2);
                if (RecyclerView.S(childAt) >= 0 && childAt.getTop() < i) {
                    i = childAt.getTop();
                }
            }
            paddingTop = i == Integer.MAX_VALUE ? em9Var.getPaddingTop() : i;
        }
        jm9Var.setTopButtonsOffset(Math.max(currentActionBarHeight, paddingTop));
    }

    @Override // k12
    public int getCurrentItemTop() {
        em9 em9Var = this.r;
        if (em9Var.getChildCount() <= 0) {
            int paddingTop = em9Var.getPaddingTop();
            this.J = paddingTop;
            em9Var.setTopGlowOffset(paddingTop);
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        boolean z = false;
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < em9Var.getChildCount(); i2++) {
            View childAt = em9Var.getChildAt(i2);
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
        em9Var.setTopGlowOffset(Math.max(0, i));
        int i3 = i - hl.m;
        int M = hl.M(7.0f);
        if (i3 < hl.M(7.0f) || !z) {
            i3 = M;
        }
        this.J = i3;
        return i3;
    }

    @Override // k12
    public int getFirstOffset() {
        return hl.M(56.0f) + getListTopPadding();
    }

    @Override // k12
    public int getListTopPadding() {
        return (this.r.getPaddingTop() - hl.m) - a.getCurrentActionBarHeight();
    }

    public ypb getTextSelectionHelper() {
        return this.r.getTextSelectionHelper();
    }

    @Override // k12
    public final int j() {
        return 0;
    }

    @Override // k12
    public final boolean k() {
        boolean z = this.E;
        if (z) {
            if (z) {
                this.E = false;
                a34 a34Var = this.x;
                if (a34Var != null) {
                    a34Var.r(false);
                    this.x.y();
                }
                R();
                return false;
            }
        } else {
            if (this.y) {
                Q(false);
                return false;
            }
            if (!this.r.E2() && !P()) {
                return true;
            }
        }
        return false;
    }

    @Override // k12
    public final void m(float f) {
        R();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lq7.f(this.n).b(this, lq7.i5);
        d0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq7.f(this.n).n(this, lq7.i5);
    }

    @Override // k12
    public final void p() {
        z87 z87Var = this.P;
        if (z87Var != null) {
            z87Var.g();
            this.P = null;
        }
        m1c m1cVar = this.w;
        if (m1cVar != null) {
            m1cVar.a();
        }
        em9 em9Var = this.r;
        if (em9Var != null) {
            em9Var.u2();
        }
        a34 a34Var = this.x;
        if (a34Var != null) {
            a34Var.z();
        }
    }

    @Override // k12
    public final boolean q() {
        em9 em9Var = this.r;
        if (em9Var == null) {
            return false;
        }
        em9Var.u2();
        return false;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.O) {
            return;
        }
        super.requestLayout();
    }

    @Override // k12
    public final boolean s() {
        return P();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.b.b.invalidate();
        invalidate();
    }

    @Override // k12
    public final void u() {
        m1c m1cVar = this.w;
        if (m1cVar != null) {
            m1cVar.a();
        }
        if (this.y) {
            Q(false);
        }
    }

    @Override // k12
    public final void y() {
        this.M = this.b.o3.Q() > hl.M(20.0f);
        R();
        f0();
    }

    @Override // k12
    public final void z(int i, boolean z) {
        this.M = z;
        R();
        if (z && this.y && !this.E) {
            Q(false);
        }
        f0();
    }

    @Override // k12
    public final void t() {
    }
}
