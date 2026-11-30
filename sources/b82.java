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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class b82 extends k12 implements ap7 {
    public static final int[] R = {1, 2, 16, 8, 256, 4, TLObject.FLAG_14, 32768};
    public boolean E;
    public int F;
    public mi9 G;
    public int H;
    public gv5 I;
    public int J;
    public boolean K;
    public int L;
    public boolean M;
    public int N;
    public boolean O;
    public x77 P;
    public final q72 Q;
    public final int n;
    public final xk9 r;
    public final cl9 s;
    public gr2 w;
    public x24 x;
    public boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public b82(int i, s12 s12Var, kqb kqbVar, Context context) {
        super(s12Var, kqbVar, context);
        x72 x72Var = new x72(this);
        this.K = true;
        this.Q = new q72(this, (byte) 3);
        this.n = i;
        this.h = true;
        this.f = true;
        Object[] objArr = 0;
        xk9 xk9Var = new xk9(context, i, kqbVar, new th2(this, kqbVar, false, (byte) 15));
        this.r = xk9Var;
        xk9Var.setAdaptiveLinkDialogs(false);
        xk9Var.setAllowTapAboveContent(false);
        addView(xk9Var, que.e(-1, -1, ep7.D1));
        addView(xk9Var.getOverlayView(), que.e(-1, -1, ep7.D1));
        xk9Var.E4();
        kj9 kj9Var = xk9Var.R3;
        if (kj9Var != null) {
            kj9Var.j();
        }
        setFocusable(true);
        setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            setDefaultFocusHighlightEnabled(false);
        }
        setBackground(null);
        setForeground(null);
        cl9 cl9Var = new cl9(context, x72Var);
        this.s = cl9Var;
        cl9Var.setBackVisible(false);
        cl9Var.setTopGradientVisible(false);
        c0();
        addView(cl9Var, que.e(-1, -1, ep7.D1));
        b0();
        d0();
        Y(false);
        getViewTreeObserver().addOnGlobalFocusChangeListener(new u72(this, objArr == true ? 1 : 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void W(Context context, final String str, final gfc gfcVar, kqb kqbVar) {
        nx0 h = ck9.h(1, kqbVar, context, true);
        LinearLayout j = ck9.j(context, 1);
        final String[] strArr = {str == null ? "" : str};
        ImageView imageView = new ImageView(context);
        imageView.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
        int M = gl.M(8.0f);
        int i = pqb.G6;
        ShapeDrawable b0 = pqb.b0(M, pqb.p1(0.05f, pqb.v0(i, kqbVar)));
        jrb K = nrb.K(0.05f, i);
        imageView.setBackground(b0);
        nrb.j(imageView, b0, K, null, kqbVar);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(imageView, new FrameLayout.LayoutParams(-2, -2, 17));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.setFillViewport(true);
        horizontalScrollView.setVisibility(8);
        horizontalScrollView.addView(frameLayout, new FrameLayout.LayoutParams(-2, -2));
        j.addView(horizontalScrollView, que.t(-1, -2, 49, 12, 2, 12, 0));
        d51 i2 = mqb.i(24, kqbVar, context, true);
        final boolean[] zArr = {false};
        final boolean[] zArr2 = {false};
        nn0 nn0Var = new nn0((Object) strArr, (Object) horizontalScrollView, (Object) i2, (Object) zArr2, (Object) new c(strArr, (byte) 29), (Object) imageView, (Object) kqbVar, (Object) new int[]{6}, (byte) 2);
        final ju3 ju3Var = new ju3(context, sc6.M0(2131753993, null), true, false, -1, kqbVar);
        iu3 iu3Var = ju3Var.d;
        iu3Var.setImeOptions(6);
        iu3Var.setMaxLines(5);
        int M2 = gl.M(24.0f);
        int i3 = pqb.d6;
        ShapeDrawable b02 = pqb.b0(M2, pqb.v0(i3, kqbVar));
        jrb M3 = nrb.M(i3);
        ju3Var.setBackground(b02);
        nrb.j(ju3Var, b02, M3, null, kqbVar);
        ju3Var.setText(strArr[0]);
        iu3Var.addTextChangedListener(new qy(strArr, nn0Var, false, (byte) 3));
        j.addView(ju3Var, que.t(-1, -2, 55, 12, 8, 12, 0));
        i2.setText(sc6.M0(2131751311, null));
        j.addView(i2, que.t(-1, 48, 55, 12, 12, 12, 12));
        nn0Var.run();
        h.O = j;
        h.I0 = new DialogInterface.OnDismissListener() { // from class: n72
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                iu3 iu3Var2 = ju3.this.d;
                iu3Var2.clearFocus();
                gl.u1(iu3Var2);
                boolean[] zArr3 = zArr;
                if (zArr3[0] || zArr2[0]) {
                    return;
                }
                String[] strArr2 = strArr;
                if (TextUtils.equals(str, strArr2[0])) {
                    return;
                }
                zArr3[0] = true;
                gfcVar.a(strArr2[0]);
            }
        };
        h.show();
        int i4 = pqb.a7;
        h.t0(i4);
        h.L(i4);
        i2.setOnClickListener(new mh(i2, zArr, gfcVar, strArr, h, (byte) 6));
        gl.e3(new o72(ju3Var, 0 == true ? 1 : 0), 200L);
    }

    private int getEmojiPanelHeight() {
        int Q = this.b.o3.Q();
        if (Q <= 0) {
            SharedPreferences d1 = ce7.d1();
            Point point = gl.q;
            Q = d1.getInt(point.x > point.y ? "kbd_height_land3" : "kbd_height", gl.M(200.0f));
        }
        if (Q <= 0) {
            Q = gl.M(200.0f);
        }
        return Q + gl.n;
    }

    @Override // k12
    public final void A(int i, boolean z) {
        this.M = z;
        R();
        if (z && this.y && !this.E) {
            Q(false);
        }
        e0();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0054  */
    @Override // k12
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(int i, int i2) {
        int M;
        int i3;
        gv5 gv5Var;
        boolean z = this.M;
        s12 s12Var = this.b;
        boolean z2 = s12Var.o3.Q() > gl.M(20.0f);
        this.M = z2;
        if (!z2 && z && (gv5Var = this.I) != null) {
            gv5Var.v();
            this.I = null;
        }
        if (this.M || this.F > gl.M(20.0f)) {
            M = gl.M(52.0f);
            s12Var.r0 = false;
        } else {
            if (!gl.P1()) {
                Point point = gl.q;
                if (point.x > point.y) {
                    i3 = (int) (i2 / 3.5f);
                    M = i3 - gl.M(52.0f);
                    if (M < 0) {
                        M = 0;
                    }
                    s12Var.r0 = true;
                }
            }
            i3 = (i2 / 5) << 1;
            M = i3 - gl.M(52.0f);
            if (M < 0) {
            }
            s12Var.r0 = true;
        }
        int currentActionBarHeight = a.getCurrentActionBarHeight() + gl.m + M;
        xk9 xk9Var = this.r;
        int w = ck9.w(110.0f, (this.M || this.F > 0) ? 0 : gl.n, (xk9Var.j3() || this.y || !s12Var.P2) ? 0 : gl.M(62.0f)) + this.F;
        if (xk9Var.getPaddingTop() != currentActionBarHeight || xk9Var.getPaddingBottom() != w) {
            this.O = true;
            xk9Var.t1(0, currentActionBarHeight, 0, w);
            this.O = false;
        }
        e0();
    }

    @Override // k12
    public final void H(k12 k12Var) {
        this.b.U2.setTitle("");
        this.r.g3.O(false);
        Y(false);
        post(new q72(this, (byte) 4));
    }

    @Override // k12
    public final void J() {
        this.r.B0(0);
    }

    @Override // k12
    public final boolean L(boolean z, int i, int i2, long j, boolean z2) {
        y57 y57Var;
        ru1 ru1Var;
        n7a n7aVar;
        long j2;
        y57 y57Var2;
        pr1 pr1Var;
        az1 az1Var;
        pr1 pr1Var2;
        int i3 = this.n;
        boolean D4 = ce7.s1(i3).D4();
        byte b = 0;
        xk9 xk9Var = this.r;
        if (!D4 && !pdc.h(i3).p() && cm9.d(xk9Var.t3, xk9Var.u3)) {
            gj9.p0(this.a, getContext(), new s72(xk9Var, b), new q72(this, (byte) 2));
            return false;
        }
        if (xk9Var.j3() && !xk9Var.l3()) {
            if (xk9Var.L3()) {
                boolean D42 = ce7.s1(i3).D4();
                s12 s12Var = this.b;
                if (D42) {
                    ArrayList Y2 = xk9Var.Y2();
                    if (!Y2.isEmpty()) {
                        ArrayList A2 = xk9Var.A2();
                        ArrayList x2 = xk9Var.x2();
                        ArrayList a = bm9.a(i3, Y2);
                        e eVar = s12Var.Z1;
                        if (eVar instanceof cv1) {
                            cv1 cv1Var = (cv1) eVar;
                            y57 y57Var3 = cv1Var.F5;
                            y57 y57Var4 = cv1Var.m4;
                            ru1 ru1Var2 = cv1Var.D5;
                            long j7 = cv1Var.j7();
                            n7aVar = cv1Var.W6();
                            y57Var = y57Var4;
                            ru1Var = ru1Var2;
                            j2 = j7;
                            y57Var2 = y57Var3;
                        } else {
                            y57Var = null;
                            ru1Var = null;
                            n7aVar = null;
                            j2 = 0;
                            y57Var2 = null;
                        }
                        eaa.Q(k5.a(s12Var.G3), Y2, A2, x2, a, s12Var.W0(), y57Var2, y57Var, ru1Var, z, i, i2, n7aVar, j, j2, 0L);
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
                        pr1Var2.D1(cm9.g(xk9Var.t3), z, i, i2);
                        s12Var.a(true);
                        return true;
                    }
                }
            } else {
                cl9 cl9Var = this.s;
                if (cl9Var != null) {
                    cl9Var.setSendEnabled(xk9Var.L3());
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

    public final void O(gv5 gv5Var, mk0 mk0Var, TL_iv.PageBlock pageBlock, int i, String str, int i2, gv5 gv5Var2) {
        gv5Var.i(mk0Var != null && mk0Var.b.getClass() == pageBlock.getClass(), i, null, str, new co1(this, mk0Var, pageBlock, gv5Var2, (byte) 7));
        gv5Var.B().a.setTypeface(gl.o1("fonts/mw_bold.ttf"));
        gv5Var.B().a.setTextSize(1, i2);
    }

    public final boolean P() {
        final byte b = 1;
        xk9 xk9Var = this.r;
        if (xk9Var == null || !xk9Var.j3()) {
            return true;
        }
        final byte b2 = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, getContext());
        String M0 = sc6.M0(2131753978, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = sc6.M0(2131753979, null);
        alertDialog$Builder.g(sc6.M0(2131751555, null), new ed(this) { // from class: v72
            public final /* synthetic */ b82 b;

            {
                this.b = this;
            }

            @Override // ed
            public final void w(hd hdVar2, int i) {
                byte b3 = b2;
                b82 b82Var = this.b;
                switch (b3) {
                    case 0:
                        b82Var.b.dismiss();
                        break;
                    default:
                        b82Var.T();
                        b82Var.b.dismiss();
                        break;
                }
            }
        });
        alertDialog$Builder.j(sc6.M0(2131745666, null), new ed(this) { // from class: v72
            public final /* synthetic */ b82 b;

            {
                this.b = this;
            }

            @Override // ed
            public final void w(hd hdVar2, int i) {
                byte b3 = b;
                b82 b82Var = this.b;
                switch (b3) {
                    case 0:
                        b82Var.b.dismiss();
                        break;
                    default:
                        b82Var.T();
                        b82Var.b.dismiss();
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
            x24 x24Var = this.x;
            if (x24Var != null) {
                x24Var.r(false);
                if (!z) {
                    this.x.z();
                }
            }
        }
        this.G = null;
        x24 x24Var2 = this.x;
        if (x24Var2 != null) {
            x24Var2.setTranslationY(0.0f);
            this.x.setVisibility(8);
        }
        this.y = false;
        this.F = 0;
        cl9 cl9Var = this.s;
        if (cl9Var != null) {
            cl9Var.setEmojiOpened(false);
        }
        Y(false);
        requestLayout();
    }

    public final void R() {
        float f;
        float f2;
        int M = this.E ? gl.M(245.0f) : this.F;
        x24 x24Var = this.x;
        s12 s12Var = this.b;
        if (x24Var != null) {
            if (this.y) {
                f2 = (this.F - M) + (this.E ? -s12Var.i4 : 0.0f);
            } else {
                f2 = 0.0f;
            }
            x24Var.setTranslationY(f2);
        }
        cl9 cl9Var = this.s;
        if (cl9Var != null) {
            boolean z = this.y;
            if (z) {
                f = M;
            } else {
                f = (this.M || this.F > 0) ? 0 : gl.n;
            }
            if (!z || this.E) {
                f += s12Var.i4;
            }
            cl9Var.getBottomContainer().animate().cancel();
            cl9Var.getBottomContainer().setTranslationY(-f);
            boolean z2 = this.y;
            float f3 = z2 ? M : 0.0f;
            if (!z2 || this.E) {
                f3 += s12Var.i4;
            }
            cl9Var.setBottomGradientTranslationY(-f3);
            if (this.N != this.L) {
                ViewPropertyAnimator animate = cl9Var.getBottomInnerContainer().animate();
                this.N = this.L;
                animate.translationY(-r1).setDuration(320L).setInterpolator(t43.h).start();
            }
        }
    }

    public final void S(int i, int i2) {
        s12 s12Var = this.b;
        if (s12Var.Z1 == null) {
            return;
        }
        s12 s12Var2 = new s12(getContext(), s12Var.Z1, false, false, true, this.a);
        s12Var2.W3 = new y72(this, s12Var2);
        s12Var2.d2.g0();
        s12Var2.u1(1, true);
        s12Var2.Q0(i);
        s12Var2.t4 = new r72(this, s12Var2);
        s12Var2.S1 = new r72(this, s12Var2);
        s12Var2.R1 = new z72(this, s12Var2);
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
        xk9 xk9Var = this.r;
        if (!xk9Var.p2()) {
            return false;
        }
        TL_iv.RichMessage h2 = xk9Var.h2();
        ot6.d0(k5.a(this.n).a).U1(cv1Var.a(), cv1Var.M5(cv1Var.F5), "", null, null, null, null, 0L, false, false, h2);
        pr1 pr1Var = cv1Var.a0;
        if (pr1Var == null) {
            return true;
        }
        pr1Var.setRichDraftPreview(h2);
        return true;
    }

    public final mi9 U() {
        xk9 xk9Var = this.r;
        mi9 focusedEditTextOrNull = xk9Var.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull == null) {
            mi9 mi9Var = this.G;
            return mi9Var != null ? mi9Var : xk9Var.O2();
        }
        this.G = focusedEditTextOrNull;
        this.H = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        return focusedEditTextOrNull;
    }

    public final int V(mi9 mi9Var) {
        return (mi9Var != this.G || this.r.getFocusedEditTextOrNull() == mi9Var) ? Math.max(0, mi9Var.getSelectionEnd()) : Math.min(this.H, mi9Var.length());
    }

    public final void X() {
        boolean z = this.y;
        xk9 xk9Var = this.r;
        if (z) {
            mi9 O2 = xk9Var.O2();
            if (O2 != null) {
                O2.O();
                gl.F3(O2);
            }
            Q(true);
            return;
        }
        if (this.x == null) {
            s12 s12Var = this.b;
            x24 x24Var = new x24(s12Var.Z1, true, false, false, getContext(), true, null, s12Var.o3, true, this.a, false, false);
            this.x = x24Var;
            x24Var.setVisibility(8);
            x24 x24Var2 = this.x;
            x24Var2.x2 = false;
            x24Var2.setBottomInset(gl.n);
            View view = this.x.w;
            if (view != null) {
                view.setVisibility(8);
            }
            this.x.setDelegate(new a82(this));
            addView(this.x, que.e(-1, getEmojiPanelHeight(), 87));
        }
        int emojiPanelHeight = getEmojiPanelHeight();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.x.getLayoutParams();
        layoutParams.height = emojiPanelHeight;
        this.x.setLayoutParams(layoutParams);
        this.x.setTranslationY(0.0f);
        this.x.setVisibility(0);
        this.y = true;
        this.F = emojiPanelHeight;
        mi9 O22 = xk9Var.O2();
        if (O22 != null) {
            gl.u1(O22);
        }
        cl9 cl9Var = this.s;
        if (cl9Var != null) {
            cl9Var.setEmojiOpened(true);
        }
        Y(false);
        requestLayout();
    }

    public final void Y(boolean z) {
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
                    p02Var.animate().alpha(z2 ? 0.0f : 1.0f).translationY(z2 ? gl.M(48.0f) : 0.0f).setDuration(180L).withEndAction(new k02(s12Var, z2, (byte) 3)).start();
                } else {
                    p02Var.setAlpha(z2 ? 0.0f : 1.0f);
                    p02Var.setTranslationY(z2 ? gl.M(48.0f) : 0.0f);
                    p02Var.setVisibility(z2 ? 4 : 0);
                }
            }
        }
        if (!z2 && !s12Var.L1 && s12Var.P2) {
            i = gl.M(62.0f);
        }
        this.L = i;
        R();
        if (this.K == z2) {
            this.K = !z2;
            requestLayout();
        }
    }

    public final void Z() {
        int i = 0;
        if (!(this.r.j3() || this.y)) {
            s12 s12Var = this.b;
            if (!s12Var.L1 && s12Var.P2) {
                i = gl.M(62.0f);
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
    public final void a0() {
        int i;
        boolean z;
        boolean z2;
        int max;
        int max2;
        int i2;
        xk9 xk9Var = this.r;
        qob textSelectionHelper = xk9Var.getTextSelectionHelper();
        cl9 cl9Var = this.s;
        if (cl9Var == null || textSelectionHelper == null || !textSelectionHelper.w()) {
            return;
        }
        int[] G4 = xk9Var.G4();
        cl9Var.setQuoteState(G4 != null && xk9Var.G3(G4[0], G4[1]));
        boolean K3 = xk9Var.K3();
        int[] iArr = R;
        if (K3) {
            qob textSelectionHelper2 = xk9Var.getTextSelectionHelper();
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
            mi9 T4 = z3 ? xk9Var.T4(i3, i4) : null;
            int max3 = Math.max(0, Math.min(i6, i7));
            int max4 = T4 == null ? 0 : Math.max(0, Math.min(Math.max(i6, i7), T4.length()));
            this.s.c(i8, T4 != null && max3 < max4 && uo9.h(T4.getText(), max3, max4), T4 != null && max3 < max4 && uo9.g(T4.getText(), max3, max4), z3, xk9Var.j2(), true);
            return;
        }
        if (xk9Var.v3()) {
            qob textSelectionHelper3 = xk9Var.getTextSelectionHelper();
            mi9 r2 = xk9Var.r2(textSelectionHelper3.p0);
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
            this.s.c(i2, r2 != null && max < max2 && uo9.h(r2.getText(), max, max2), r2 != null && max < max2 && uo9.g(r2.getText(), max, max2), true, xk9Var.j2(), true);
            return;
        }
        int i16 = textSelectionHelper.p0;
        int i17 = textSelectionHelper.s0;
        int i18 = textSelectionHelper.r0;
        int i19 = textSelectionHelper.u0;
        boolean z4 = i16 >= 0 && i17 >= 0 && i17 >= i16 && i17 < xk9Var.x4.size();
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
            Editable M4 = xk9Var.M4(i16, i18, i17, i24);
            if (M4 == null ? false : uo9.h(M4, Math.max(0, Math.min(i18, i24)), Math.max(i18, i24))) {
                z = true;
                if (z4) {
                    Editable M42 = xk9Var.M4(i16, i18, i17, i24);
                    if (M42 == null ? false : uo9.g(M42, Math.max(0, Math.min(i18, i24)), Math.max(i18, i24))) {
                        z2 = true;
                        this.s.c(i, z, z2, !z4 && i16 == i17, xk9Var.j2(), !xk9Var.H3());
                    }
                }
                z2 = false;
                if (z4) {
                }
                this.s.c(i, z, z2, !z4 && i16 == i17, xk9Var.j2(), !xk9Var.H3());
            }
        }
        z = false;
        if (z4) {
        }
        z2 = false;
        if (z4) {
        }
        this.s.c(i, z, z2, !z4 && i16 == i17, xk9Var.j2(), !xk9Var.H3());
    }

    public final void b0() {
        cl9 cl9Var = this.s;
        if (cl9Var != null) {
            xk9 xk9Var = this.r;
            boolean p2 = xk9Var.p2();
            kj9 kj9Var = xk9Var.R3;
            boolean z = (kj9Var == null || kj9Var.c.isEmpty()) ? false : true;
            ImageView imageView = cl9Var.r;
            ImageView imageView2 = cl9Var.n;
            imageView2.setEnabled(p2);
            imageView2.setAlpha(p2 ? 1.0f : 0.35f);
            imageView.setEnabled(z);
            imageView.setAlpha(z ? 1.0f : 0.35f);
        }
    }

    public final void c0() {
        cl9 cl9Var = this.s;
        if (cl9Var != null) {
            int i = this.n;
            boolean z = false;
            boolean z2 = (ce7.s1(i).D4() || pdc.h(i).p()) ? false : true;
            ez1 sendButton = cl9Var.getSendButton();
            if (z2) {
                xk9 xk9Var = this.r;
                if (cm9.d(xk9Var.t3, xk9Var.u3)) {
                    z = true;
                }
            }
            sendButton.setLocked(z);
            cl9Var.setPremiumLocked(z2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0068, code lost:
    
        if ((r7 instanceof org.telegram.tgnet.tl.TL_iv.pageBlockPullquote) == false) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d0() {
        mk0 P2;
        cl9 cl9Var = this.s;
        if (cl9Var == null) {
            return;
        }
        xk9 xk9Var = this.r;
        qob textSelectionHelper = xk9Var.getTextSelectionHelper();
        if (textSelectionHelper == null || !textSelectionHelper.w()) {
            P2 = xk9Var.P2();
        } else {
            int i = textSelectionHelper.p0;
            P2 = i == textSelectionHelper.s0 ? xk9Var.D4(i) : null;
        }
        int i2 = 4;
        int i3 = 0;
        if (xk9Var.Q2() == null) {
            if (P2 != null) {
                if (!P2.a() && !P2.b() && !P2.c()) {
                    TL_iv.PageBlock pageBlock = P2.b;
                    if (!(pageBlock instanceof TL_iv.pageBlockDetails)) {
                        if (!(pageBlock instanceof TL_iv.pageBlockTable)) {
                            if (pageBlock instanceof TL_iv.pageBlockMath) {
                                i2 = 7;
                            } else {
                                if (!xk9.B3(pageBlock)) {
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
        cl9Var.d(i2, i3);
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.i5) {
            c0();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        xk9 xk9Var = this.r;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if ((this.b.Z1 instanceof cv1) && xk9Var.p2() && T()) {
                ks2.v(null, 2131745722, new e31(this.s, this.a), R.raw.contact_check, 36);
                return true;
            }
        } else if (!xk9Var.g3(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        x24 x24Var;
        xk9 xk9Var = this.r;
        lk9 lk9Var = xk9Var.v3;
        bpb bpbVar = xk9Var.w3;
        if (lk9Var.w() && bpbVar.onTouchEvent(motionEvent)) {
            return true;
        }
        int height = (((!this.E || (x24Var = this.x) == null) ? getHeight() - this.F : (int) x24Var.getY()) - gl.M(60.0f)) - this.L;
        if (motionEvent.getAction() == 0 && this.y && motionEvent.getY() < height) {
            Q(false);
        }
        if ((motionEvent.getAction() != 0 || (motionEvent.getY() > gl.M(60.0f) && motionEvent.getY() < height)) && bpbVar.b(motionEvent)) {
            motionEvent.setAction(3);
        }
        if (motionEvent.getY() >= height || !xk9Var.h3(motionEvent)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // k12
    public final boolean e() {
        return true;
    }

    public final void e0() {
        int paddingTop;
        cl9 cl9Var = this.s;
        if (cl9Var == null) {
            return;
        }
        int currentActionBarHeight = (((a.getCurrentActionBarHeight() - gl.M(44.0f)) / 2) + gl.m) - gl.M(8.0f);
        xk9 xk9Var = this.r;
        if (xk9Var.getChildCount() <= 0) {
            paddingTop = xk9Var.getPaddingTop();
        } else {
            int i = Integer.MAX_VALUE;
            for (int i2 = 0; i2 < xk9Var.getChildCount(); i2++) {
                View childAt = xk9Var.getChildAt(i2);
                if (RecyclerView.S(childAt) >= 0 && childAt.getTop() < i) {
                    i = childAt.getTop();
                }
            }
            paddingTop = i == Integer.MAX_VALUE ? xk9Var.getPaddingTop() : i;
        }
        cl9Var.setTopButtonsOffset(Math.max(currentActionBarHeight, paddingTop));
    }

    @Override // k12
    public int getCurrentItemTop() {
        xk9 xk9Var = this.r;
        if (xk9Var.getChildCount() <= 0) {
            int paddingTop = xk9Var.getPaddingTop();
            this.J = paddingTop;
            xk9Var.setTopGlowOffset(paddingTop);
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        boolean z = false;
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < xk9Var.getChildCount(); i2++) {
            View childAt = xk9Var.getChildAt(i2);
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
        xk9Var.setTopGlowOffset(Math.max(0, i));
        int i3 = i - gl.m;
        int M = gl.M(7.0f);
        if (i3 < gl.M(7.0f) || !z) {
            i3 = M;
        }
        this.J = i3;
        return i3;
    }

    @Override // k12
    public int getFirstOffset() {
        return gl.M(56.0f) + getListTopPadding();
    }

    @Override // k12
    public int getListTopPadding() {
        return (this.r.getPaddingTop() - gl.m) - a.getCurrentActionBarHeight();
    }

    public qob getTextSelectionHelper() {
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
                x24 x24Var = this.x;
                if (x24Var != null) {
                    x24Var.r(false);
                    this.x.z();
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
        ep7.f(this.n).b(this, ep7.i5);
        c0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ep7.f(this.n).n(this, ep7.i5);
    }

    @Override // k12
    public final void p() {
        x77 x77Var = this.P;
        if (x77Var != null) {
            x77Var.g();
            this.P = null;
        }
        gr2 gr2Var = this.w;
        if (gr2Var != null) {
            gr2Var.n();
        }
        xk9 xk9Var = this.r;
        if (xk9Var != null) {
            xk9Var.u2();
        }
        x24 x24Var = this.x;
        if (x24Var != null) {
            x24Var.A();
        }
    }

    @Override // k12
    public final boolean q() {
        xk9 xk9Var = this.r;
        if (xk9Var == null) {
            return false;
        }
        xk9Var.u2();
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
    public final void v() {
        gr2 gr2Var = this.w;
        if (gr2Var != null) {
            gr2Var.n();
        }
        if (this.y) {
            Q(false);
        }
    }

    @Override // k12
    public final void z() {
        this.M = this.b.o3.Q() > gl.M(20.0f);
        R();
        e0();
    }

    @Override // k12
    public final void u() {
    }
}
