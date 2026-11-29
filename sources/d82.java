// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class d82 extends g22 implements tqb, qpa, kp7 {
    public int A0;
    public int B0;
    public int C0;
    public int D0;
    public final fi5 E;
    public int E0;
    public t34 F;
    public int F0;
    public final nz5 G;
    public int G0;
    public boolean H;
    public int H0;
    public boolean I;
    public int I0;
    public final boolean J;
    public int J0;
    public final int K;
    public int K0;
    public final CharSequence[] L;
    public int L0;
    public final boolean[] M;
    public int M0;
    public int N;
    public final egc N0;
    public Editable O;
    public final egc O0;
    public Editable P;
    public final egc[] P0;
    public Editable Q;
    public final ArrayList Q0;
    public final f1d R;
    public int R0;
    public boolean S;
    public int S0;
    public boolean T;
    public final int T0;
    public boolean U;
    public final int[] U0;
    public int V;
    public final p1 V0;
    public int W;
    public boolean W0;
    public int X0;
    public boolean Y0;
    public int Z0;
    public boolean a0;
    public boolean a1;
    public boolean b0;
    public boolean b1;
    public boolean c0;
    public int c1;
    public boolean d0;
    public int d1;
    public boolean e0;
    public int e1;
    public final boolean f0;
    public boolean f1;
    public boolean g0;
    public boolean g1;
    public boolean h0;
    public lk8 h1;
    public boolean i0;
    public boolean i1;
    public boolean j0;
    public boolean j1;
    public c82 k0;
    public final Paint k1;
    public int l0;
    public f51 l1;
    public boolean m0;
    public int m1;
    public final boolean n;
    public int n0;
    public final uj8 n1;
    public int o0;
    public Drawable o1;
    public int p0;
    public Drawable p1;
    public int q0;
    public int q1;
    public final s30 r;
    public int r0;
    public int r1;
    public final srb s;
    public int s0;
    public int t0;
    public int u0;
    public int v0;
    public final t72 w;
    public int w0;
    public final r32 x;
    public int x0;
    public final v72 y;
    public int y0;
    public int z0;

    public d82(o22 o22Var, Context context, boolean z, wqb wqbVar, Boolean bool) {
        super(o22Var, wqbVar, context);
        byte b = 1;
        this.N = 1;
        this.S = true;
        this.T = true;
        this.U = true;
        this.c0 = true;
        this.g0 = true;
        this.h0 = true;
        this.l0 = -1;
        egc egcVar = new egc(this);
        this.N0 = egcVar;
        egc egcVar2 = new egc(this);
        this.O0 = egcVar2;
        this.P0 = new egc[]{egcVar, egcVar2};
        ArrayList arrayList = new ArrayList();
        this.Q0 = arrayList;
        this.U0 = new int[]{3600, 10800, 28800, 86400, 259200};
        this.V0 = new p1(this, (byte) 17);
        this.W0 = false;
        this.X0 = -1;
        this.i1 = false;
        this.j1 = false;
        Paint paint = new Paint(1);
        this.k1 = paint;
        this.n1 = new uj8();
        this.n = z;
        int answersMaxCount = getAnswersMaxCount();
        this.K = answersMaxCount;
        this.L = new CharSequence[answersMaxCount];
        this.M = new boolean[answersMaxCount];
        boolean p = aec.h(k5.a(this.b.G3).a).p();
        this.J = p;
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            this.d0 = booleanValue;
            this.f0 = booleanValue;
            boolean z2 = !booleanValue;
            this.U = z2;
            this.S = z2;
        }
        n0();
        paint.setColor(brb.v0(brb.Yl, this.a));
        this.b.o3.setDelegate(this);
        s30 s30Var = new s30(this, context, b);
        this.r = s30Var;
        byte b2 = 3;
        srb srbVar = new srb(context, null, b2);
        this.s = srbVar;
        setBlur3Capture(srbVar);
        this.d = srbVar;
        this.h = true;
        this.f = true;
        t72 t72Var = new t72(this);
        this.w = t72Var;
        srbVar.setItemAnimator(t72Var);
        arrayList.clear();
        t72Var.m = false;
        t72Var.C = false;
        t72Var.o(r53.h);
        t72Var.n(350L);
        srbVar.setClipToPadding(false);
        srbVar.setVerticalScrollBarEnabled(false);
        srbVar.setSections(true);
        r32 r32Var = new r32(this, hm.L(65.0f) + hm.m, srbVar, b2);
        this.x = r32Var;
        srbVar.setLayoutManager(r32Var);
        r32Var.O = true;
        new hw5(new r20(this, b2)).h(srbVar);
        addView(srbVar, dve.e(-1, -1, 51));
        srbVar.setPreserveFocusAfterLayout(true);
        srbVar.setAdapter(s30Var);
        srbVar.setOnItemClickListener(new k72(this, wqbVar, o22Var, context));
        srbVar.setOnScrollListener(new y(this, (byte) 22));
        fi5 fi5Var = new fi5(context, 4);
        this.E = fi5Var;
        fi5Var.setAlpha(0.0f);
        fi5Var.setVisibility(4);
        addView(fi5Var, dve.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
        this.T0 = ye7.t1(this.b.G3).m4.U.f();
        this.R = new f1d(this.b.G3);
        op7.f(this.b.G3).b(this, op7.w0);
        if (p) {
            op7.e().b(this, op7.l4);
            v72 v72Var = new v72(context, this.b.G3, null, wqbVar);
            this.y = v72Var;
            v72Var.E = true;
            v72Var.F = true;
            v72Var.setHorizontalPadding(hm.L(24.0f));
            addView(v72Var, dve.e(-2, op7.p2, 51));
        }
        this.G = new nz5(this.b.o3, false, null);
        S();
    }

    public static CharSequence Y(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            return charSequence;
        }
        CharSequence m1 = hm.m1(charSequence);
        while (TextUtils.indexOf(m1, "\n\n\n") >= 0) {
            m1 = TextUtils.replace(m1, new String[]{"\n\n\n"}, new CharSequence[]{"\n\n"});
        }
        while (TextUtils.indexOf(m1, "\n\n\n") == 0) {
            m1 = TextUtils.replace(m1, new String[]{"\n\n\n"}, new CharSequence[]{"\n\n"});
        }
        return m1;
    }

    public static f51 g0(e eVar, int i, rfc rfcVar, zo1 zo1Var) {
        if (eVar == null) {
            return null;
        }
        f51 f51Var = new f51(eVar.getContext(), eVar, eVar.getResourceProvider(), zo1Var);
        f51Var.W3 = new q72(f51Var, rfcVar, eVar);
        f51Var.X3 = new r72(rfcVar, f51Var);
        f51Var.d2.getClass();
        ChatAttachAlertPhotoLayout.i0();
        f51Var.u1(1, true);
        f51Var.Q0(i);
        f51Var.t4 = new i72(rfcVar, (byte) 0);
        f51Var.R1 = new s72(f51Var, rfcVar, eVar);
        f51Var.S1 = new h11((Object) rfcVar, (Object) f51Var, (byte) 29);
        f51Var.a1();
        f51Var.w0(true);
        f51Var.show();
        return f51Var;
    }

    private int getAnswersMaxCount() {
        return this.n ? getMessagesController().m4.F3.f() : getMessagesController().m4.R.f();
    }

    private int getCurrentAccount() {
        o22 o22Var = this.b;
        return o22Var != null ? o22Var.G3 : aec.t0;
    }

    private ye7 getMessagesController() {
        return ye7.t1(getCurrentAccount());
    }

    @Override // g22
    public final void A() {
        s30 s30Var = this.r;
        if (s30Var != null) {
            s30Var.f();
        }
        if (this.J) {
            Z(false);
            v72 v72Var = this.y;
            if (v72Var != null) {
                v72Var.f();
            }
            lk8 lk8Var = this.h1;
            if (lk8Var != null) {
                lk8Var.setEmojiButtonVisibility(false);
                this.h1.getTextView().clearFocus();
                hm.t1(this.h1.getEditField());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    @Override // g22
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(int i, int i2) {
        int L;
        int i3;
        o22 o22Var = this.b;
        if (o22Var.o3.Q() > hm.L(20.0f) || this.b1 || this.g1 || this.i1) {
            L = hm.L(52.0f);
            o22Var.r0 = false;
        } else {
            if (!hm.O1()) {
                Point point = hm.q;
                if (point.x > point.y) {
                    i3 = (int) (i2 / 3.5f);
                    L = i3 - hm.L(13.0f);
                    if (L < 0) {
                        L = 0;
                    }
                    o22Var.r0 = this.i0;
                }
            }
            i3 = (i2 / 5) << 1;
            L = i3 - hm.L(13.0f);
            if (L < 0) {
            }
            o22Var.r0 = this.i0;
        }
        int i4 = L + hm.m;
        this.j0 = true;
        int i5 = this.S0;
        srb srbVar = this.s;
        if (i5 != i4 || srbVar.getPaddingBottom() != this.e) {
            this.S0 = i4;
            srbVar.s1(0, 0, 0, this.e);
            srbVar.setItemAnimator(null);
            this.r.g(0);
        }
        this.j0 = false;
    }

    @Override // g22
    public final void H(g22 g22Var) {
        o22 o22Var = this.b;
        try {
            o22Var.U2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        if (this.n) {
            o22Var.U2.setTitle(nd6.M0(2131743675, null));
        } else if (this.f0) {
            o22Var.U2.setTitle(nd6.M0(2131747986, null));
        } else {
            o22Var.U2.setTitle(nd6.M0(2131747987, null));
        }
        o22Var.H1();
        this.x.g1(0, 0);
    }

    @Override // g22
    public final void J() {
        this.s.A0(1);
    }

    @Override // qpa
    public final void L(int i, boolean z) {
        boolean z2;
        boolean z3;
        if (this.J) {
            if (i > hm.L(50.0f) && this.f1 && !hm.E && !hm.O1()) {
                if (z) {
                    this.e1 = i;
                    ye7.e1().edit().putInt("kbd_height_land3", this.e1).commit();
                } else {
                    this.d1 = i;
                    ye7.e1().edit().putInt("kbd_height", this.d1).commit();
                }
            }
            boolean z4 = this.b1;
            o22 o22Var = this.b;
            nz5 nz5Var = this.G;
            if (z4) {
                int i2 = z ? this.e1 : this.d1;
                if (this.i1) {
                    i2 += hm.L(120.0f);
                }
                int i3 = i2 + hm.n;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.F.getLayoutParams();
                int i4 = layoutParams.width;
                int i5 = hm.q.x;
                if (i4 != i5 || layoutParams.height != i3 || this.j1 != this.i1) {
                    layoutParams.width = i5;
                    layoutParams.height = i3;
                    this.F.setLayoutParams(layoutParams);
                    this.c1 = layoutParams.height;
                    nz5Var.a();
                    o22Var.o3.requestLayout();
                    boolean z5 = this.j1;
                    if (z5 != this.i1) {
                        P(z5 ? -hm.L(120.0f) : hm.L(120.0f));
                    }
                    this.j1 = this.i1;
                }
            }
            if (this.Z0 == i && this.a1 == z) {
                return;
            }
            this.Z0 = i;
            this.a1 = z;
            boolean z6 = this.f1;
            lk8 lk8Var = this.h1;
            if (lk8Var != null) {
                z2 = lk8Var.getEditField().isFocused() && nz5Var.c() && i > 0;
                this.f1 = z2;
            } else {
                this.f1 = false;
                z2 = false;
            }
            if (z2 && this.b1) {
                j0(0);
            }
            if (this.c1 != 0 && !(z3 = this.f1) && z3 != z6 && !this.b1) {
                this.c1 = 0;
                nz5Var.a();
                o22Var.o3.requestLayout();
            }
            if (this.f1 && this.H) {
                this.H = false;
                hm.r(this.V0);
            }
        }
    }

    public final void O() {
        v72 v72Var = this.y;
        if (v72Var != null) {
            v72Var.setDelegate(null);
            v72Var.f();
        }
        this.s.setItemAnimator(this.w);
        int i = this.N;
        this.M[i] = false;
        int i2 = i + 1;
        this.N = i2;
        int length = this.L.length;
        s30 s30Var = this.r;
        if (i2 == length) {
            s30Var.s(this.v0);
        }
        s30Var.i(this.v0);
        n0();
        this.l0 = (this.u0 + this.N) - 1;
        s30Var.g(this.w0);
        s30Var.g(this.B0);
    }

    public final void P(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new qn1(this, f, (byte) 3));
        ofFloat.addListener(new m72(this, (byte) 0));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(hb.w);
        ofFloat.start();
    }

    public final void Q() {
        boolean z = (this.d0 || this.b0) ? false : true;
        if (!z) {
            this.U = false;
        }
        int i = this.D0;
        if (i < 0) {
            return;
        }
        xa9 L = this.s.L(i);
        if (L == null) {
            this.r.g(this.D0);
            return;
        }
        jk8 jk8Var = (jk8) L.a;
        if (!z) {
            jk8Var.setChecked(false);
        }
        jk8Var.getCheckBox().a.a(!z, true);
    }

    public final boolean R() {
        boolean z = TextUtils.isEmpty(Y(this.O)) && TextUtils.isEmpty(Y(this.P)) && TextUtils.isEmpty(Y(this.Q)) && this.n1.a.size() == 0;
        if (z) {
            for (int i = 0; i < this.N && (z = TextUtils.isEmpty(Y(this.L[i]))); i++) {
            }
        }
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.b.Z1.getParentActivity());
            boolean z2 = this.n;
            String M0 = nd6.M0(z2 ? 2131752516 : 2131752522, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            ieVar.U = nd6.M0(z2 ? 2131752517 : 2131752523, null);
            alertDialog$Builder.j(nd6.M0(2131747275, null), new yc1((Object) this, (byte) 21));
            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
            alertDialog$Builder.o();
        }
        return z;
    }

    public final void S() {
        int i;
        int i2;
        int i3;
        boolean z = this.d0;
        CharSequence[] charSequenceArr = this.L;
        boolean z2 = false;
        if (z) {
            int i4 = 0;
            i = 0;
            while (true) {
                boolean[] zArr = this.M;
                if (i4 >= zArr.length) {
                    break;
                }
                if (!TextUtils.isEmpty(Y(charSequenceArr[i4])) && zArr[i4]) {
                    i++;
                }
                i4++;
            }
        } else {
            i = 0;
        }
        if (this.n) {
            i2 = getMessagesController().m4.P2.f();
            i3 = getMessagesController().m4.Q2.f();
        } else {
            i2 = op7.d4;
            i3 = 100;
        }
        boolean z3 = (TextUtils.isEmpty(Y(this.P)) || this.P.length() <= this.T0) && (TextUtils.isEmpty(Y(this.Q)) || this.Q.length() <= 200) && !TextUtils.isEmpty(Y(this.O)) && this.O.length() <= i2;
        int i5 = 0;
        int i6 = 0;
        boolean z4 = false;
        while (true) {
            if (i5 >= charSequenceArr.length) {
                break;
            }
            if (!TextUtils.isEmpty(Y(charSequenceArr[i5]))) {
                if (charSequenceArr[i5].length() > i3) {
                    i6 = 0;
                    z4 = true;
                    break;
                } else {
                    i6++;
                    z4 = true;
                }
            }
            i5++;
        }
        if (i6 < 1 || (this.d0 && i < 1)) {
            z3 = false;
        }
        if (TextUtils.isEmpty(this.Q) && TextUtils.isEmpty(this.O) && TextUtils.isEmpty(this.P) && !z4 && this.n1.a.size() <= 0) {
            this.i0 = true;
            z2 = true;
        } else {
            this.i0 = false;
        }
        o22 o22Var = this.b;
        o22Var.r0 = z2;
        this.Y0 = z3;
        o22Var.H1();
    }

    public final void T(tnb tnbVar, boolean z) {
        if (this.W != 0) {
            tnbVar.q(nd6.M0(2131746825, null), nd6.Q(this.W), z, false);
        } else if (this.V != 0) {
            tnbVar.q(nd6.M0(2131746827, null), nd6.G(this.V / 3600, "Hours", new Object[0]), z, false);
        } else {
            tnbVar.q(nd6.M0(2131746825, null), null, z, false);
        }
    }

    public final void U(qj8 qj8Var, boolean z) {
        TLRPC.Photo photo;
        String str = qj8Var.b;
        f1d f1dVar = this.R;
        boolean containsKey = f1dVar.c.containsKey(str);
        TLRPC.WebPage webPage = (TLRPC.WebPage) f1dVar.b.get(qj8Var.b);
        fn0 fn0Var = qj8Var.s;
        ImageReceiver imageReceiver = qj8Var.a;
        qj8Var.r.a(containsKey || (webPage instanceof TLRPC.TL_webPagePending), z);
        qj8Var.n = webPage;
        if (webPage == null || (photo = webPage.photo) == null) {
            fn0Var.a(false, z);
            imageReceiver.f();
        } else {
            TLRPC.PhotoSize w = ad4.w(photo.sizes, 40, false, null, false);
            imageReceiver.Z(ep5.f(ad4.w(webPage.photo.sizes, hm.L(36.0f), false, w, true), webPage.photo), "48_48", ep5.f(w, webPage.photo), "48_48_b", null, 0L, null, webPage, 1);
            fn0Var.a(true, z);
        }
    }

    public final void V() {
        if (this.i1) {
            this.F.r(false);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.F.getLayoutParams();
            layoutParams.height -= hm.L(120.0f);
            this.F.setLayoutParams(layoutParams);
            this.c1 = layoutParams.height;
            this.j1 = this.i1;
            this.i1 = false;
            P(-hm.L(120.0f));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0110  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W(View view, lk8 lk8Var, boolean z) {
        int b;
        v72 v72Var;
        e eVar;
        if (view.getTag() == null) {
            view.setTag(1);
            srb srbVar = this.s;
            xa9 H = srbVar.H(lk8Var);
            if (H == null || (b = H.b()) == -1) {
                return;
            }
            int i = b - this.u0;
            uj8 uj8Var = this.n1;
            boolean z2 = uj8Var.b(i) != null;
            if (z && z2 && (eVar = this.b.Z1) != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, eVar.getParentActivity());
                String M0 = nd6.M0(!this.d0 ? 2131751337 : 2131751335, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M0;
                ieVar.U = nd6.M0(!this.d0 ? 2131751336 : 2131751334, null);
                alertDialog$Builder.j(nd6.M0(2131751531, null), new jf((Object) this, (Object) view, (Object) lk8Var, (byte) 25));
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                ieVar.setOnCancelListener(new dt0(view, (byte) 4));
                ieVar.show();
                TextView textView = (TextView) ieVar.c(-1);
                if (textView != null) {
                    asb.X(textView, brb.q7, null);
                    return;
                }
                return;
            }
            uj8Var.h(i);
            srbVar.setItemAnimator(this.w);
            s30 s30Var = this.r;
            s30Var.s(b);
            int i2 = i + 1;
            CharSequence[] charSequenceArr = this.L;
            System.arraycopy(charSequenceArr, i2, charSequenceArr, i, (charSequenceArr.length - 1) - i);
            boolean[] zArr = this.M;
            System.arraycopy(zArr, i2, zArr, i, (zArr.length - 1) - i);
            charSequenceArr[charSequenceArr.length - 1] = null;
            zArr[zArr.length - 1] = false;
            int i3 = this.N - 1;
            this.N = i3;
            if (i3 == charSequenceArr.length - 1) {
                s30Var.i((this.u0 + charSequenceArr.length) - 1);
            }
            xa9 L = srbVar.L(b - 1);
            EditTextBoldCursor textView2 = lk8Var.getTextView();
            if (L != null) {
                View view2 = L.a;
                if (view2 instanceof lk8) {
                    ((lk8) view2).getTextView().requestFocus();
                    textView2.clearFocus();
                    S();
                    n0();
                    v72Var = this.y;
                    if (v72Var != null) {
                        v72Var.f();
                        v72Var.setDelegate(null);
                    }
                    s30Var.g(this.w0);
                    s30Var.g(this.B0);
                }
            }
            if (textView2.isFocused()) {
                hm.t1(textView2);
                Z(true);
            } else if (this.i1) {
                Z(true);
            }
            textView2.clearFocus();
            S();
            n0();
            v72Var = this.y;
            if (v72Var != null) {
            }
            s30Var.g(this.w0);
            s30Var.g(this.B0);
        }
    }

    public final void Z(boolean z) {
        if (this.J) {
            byte b = 0;
            if (this.b1) {
                t34 t34Var = this.F;
                t34Var.Q.E0();
                t34Var.J.scrollTo(0, 0);
                t34Var.D(1);
                t34Var.R.g1(0, 0);
                this.F.r(false);
                if (z) {
                    this.F.y();
                }
                this.i1 = false;
                j0(0);
            }
            if (z) {
                t34 t34Var2 = this.F;
                if (t34Var2 == null || t34Var2.getVisibility() != 0) {
                    a0();
                    return;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.F.getMeasuredHeight());
                ofFloat.addUpdateListener(new j72(this, b));
                this.g1 = true;
                ofFloat.addListener(new m72(this, (byte) 2));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(hb.w);
                ofFloat.start();
            }
        }
    }

    public final void a0() {
        t34 t34Var;
        h02 emojiButton;
        if (!this.b1 && (t34Var = this.F) != null && t34Var.getVisibility() != 8) {
            lk8 lk8Var = this.h1;
            if (lk8Var != null && (emojiButton = lk8Var.getEmojiButton()) != null) {
                emojiButton.j(f02.e, false);
            }
            this.F.setVisibility(8);
        }
        int i = this.c1;
        this.c1 = 0;
        if (i != 0) {
            this.G.a();
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.Zl));
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.i6));
        hashSet.add(Integer.valueOf(brb.z6));
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.Mi));
        hashSet.add(Integer.valueOf(brb.H6));
        hashSet.add(Integer.valueOf(brb.A6));
        hashSet.add(Integer.valueOf(brb.L6));
        hashSet.add(Integer.valueOf(brb.B6));
        hashSet.add(Integer.valueOf(brb.a7));
        hashSet.add(Integer.valueOf(brb.b7));
    }

    public final void b0(lk8 lk8Var, boolean z) {
        if (this.J && z) {
            if (this.h1 == lk8Var && this.b1 && this.i1) {
                V();
                this.b1 = false;
            }
            lk8 lk8Var2 = this.h1;
            this.h1 = lk8Var;
            lk8Var.setEmojiButtonVisibility(true);
            h02 emojiButton = lk8Var.getEmojiButton();
            f02 f02Var = f02.e;
            emojiButton.j(f02Var, false);
            srb srbVar = this.s;
            View G = srbVar.G(lk8Var);
            xa9 U = G == null ? null : srbVar.U(G);
            v72 v72Var = this.y;
            if (v72Var != null) {
                v72Var.f();
                if (U != null) {
                    View view = U.a;
                    if ((view instanceof lk8) && v72Var.getDelegate() != view) {
                        v72Var.setDelegate((lk8) view);
                    }
                }
            }
            if (lk8Var2 == null || lk8Var2 == lk8Var) {
                return;
            }
            if (this.b1) {
                V();
                Z(false);
                f0();
            }
            lk8Var2.setEmojiButtonVisibility(false);
            lk8Var2.getEmojiButton().j(f02Var, false);
        }
    }

    public final void c0(lk8 lk8Var) {
        this.h1 = lk8Var;
        if (!this.b1) {
            j0(1);
        } else {
            V();
            f0();
        }
    }

    public final void d0(int i) {
        this.m1 = i;
        e eVar = this.b.Z1;
        this.n1.b(i);
        this.l1 = g0(eVar, (i == -2 || i == -3) ? 74 : 41026, new g72(this, i, (byte) 0), new zo1(this, (byte) 27));
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.WebPage webPage;
        if (i != op7.w0) {
            if (i == op7.l4) {
                t34 t34Var = this.F;
                if (t34Var != null) {
                    t34Var.Q.j1();
                }
                lk8 lk8Var = this.h1;
                if (lk8Var != null) {
                    int currentTextColor = lk8Var.getEditField().getCurrentTextColor();
                    this.h1.getEditField().setTextColor(-1);
                    this.h1.getEditField().setTextColor(currentTextColor);
                    return;
                }
                return;
            }
            return;
        }
        zj6 zj6Var = (zj6) objArr[0];
        for (Map.Entry entry : this.R.b.entrySet()) {
            if (entry.getValue() != null && (webPage = (TLRPC.WebPage) zj6Var.f(((TLRPC.WebPage) entry.getValue()).id)) != null) {
                entry.setValue(webPage);
            }
        }
        uj8 uj8Var = this.n1;
        int size = uj8Var.a.size();
        for (int i3 = 0; i3 < size; i3++) {
            lj8 lj8Var = (lj8) uj8Var.a.get(i3);
            if (lj8Var instanceof qj8) {
                U((qj8) lj8Var, true);
            }
        }
    }

    public final void e0(int i) {
        o22 o22Var;
        e eVar;
        uj8 uj8Var = this.n1;
        if (uj8Var.b(i) == null) {
            d0(i);
            return;
        }
        lj8 b = uj8Var.b(i);
        if (b == null || (o22Var = this.b) == null || (eVar = o22Var.Z1) == null) {
            return;
        }
        Activity parentActivity = eVar.getParentActivity();
        byte b2 = 1;
        if (b instanceof pj8) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(((pj8) b).b);
            PhotoViewer.r0().T1(parentActivity, null, null);
            PhotoViewer.r0().o1(arrayList, 0, 14, false, new n72(this, i), null);
            return;
        }
        if (b instanceof vj8) {
            vj8 vj8Var = (vj8) b;
            xx2.e().m(parentActivity);
            xx2.e().l(new ee((Object) this, i, (byte) 4));
            xx2 e = xx2.e();
            TLRPC.Document document = vj8Var.b;
            e.j(document, null, "", null, null, s67.H2(document) ? 2 : 0, false, vj8Var.c, this.a, op7.d3);
            return;
        }
        if (b instanceof oj8) {
            oj8 oj8Var = (oj8) b;
            l0(i, new ep1(oj8Var.d, hm.i0(oj8Var.e, true, true) + " " + oj8Var.f, b2), hm.L(240.0f), hm.L(60.0f));
            return;
        }
        if (b instanceof tj8) {
            tj8 tj8Var = (tj8) b;
            TLRPC.Document F0 = tj8Var.b.F0();
            l0(i, new r(s67.x1(F0), s67.v1(F0) + " - " + nd6.R((int) s67.H0(F0)), tj8Var, b2), hm.L(240.0f), hm.L(60.0f));
            return;
        }
        if (b instanceof sj8) {
            l0(i, new q22((sj8) b, b2), hm.L(300.0f), (hm.L(300.0f) * 9) / 16);
        } else if (!(b instanceof qj8)) {
            d0(i);
        } else {
            qj8 qj8Var = (qj8) b;
            jk.d0(getContext(), this.a, qj8Var.b, qj8Var.n, new g72(this, i, (byte) 1), new h72(this, i, (byte) 0));
        }
    }

    public final void f0() {
        lk8 lk8Var = this.h1;
        if (lk8Var != null) {
            this.G.e = true;
            EditTextBoldCursor editField = lk8Var.getEditField();
            editField.requestFocus();
            hm.E3(editField);
        }
        j0(hm.D ? 0 : 2);
        if (hm.D || this.f1 || hm.E || hm.O1()) {
            return;
        }
        this.H = true;
        p1 p1Var = this.V0;
        hm.r(p1Var);
        hm.d3(p1Var, 100L);
    }

    @Override // g22
    public int getButtonsHideOffset() {
        return hm.L(70.0f);
    }

    @Override // g22
    public int getCurrentItemTop() {
        View childAt;
        srb srbVar = this.s;
        if (srbVar.getChildCount() <= 1 || (childAt = srbVar.getChildAt(1)) == null) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View G = srbVar.G(childAt);
        e99 e99Var = (e99) (G == null ? null : srbVar.U(G));
        int y = (((int) childAt.getY()) - hm.m) - hm.L(20.0f);
        int i = (y <= 0 || e99Var == null || e99Var.b() != 1) ? 0 : y;
        if (y < 0 || e99Var == null || e99Var.b() != 1) {
            y = i;
        }
        return hm.L(25.0f) + y;
    }

    public int getEmojiPadding() {
        return this.c1;
    }

    @Override // g22
    public int getFirstOffset() {
        return hm.L(17.0f) + getListTopPadding();
    }

    @Override // g22
    public int getListTopPadding() {
        return this.S0;
    }

    @Override // g22
    public ArrayList<csb> getThemeDescriptions() {
        ArrayList<csb> arrayList = new ArrayList<>();
        int i = brb.A5;
        srb srbVar = this.s;
        arrayList.add(new csb(srbVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(srbVar, 16, new Class[]{w72.class}, (Paint) null, (Drawable[]) null, (bsb) null, brb.a7));
        int i2 = brb.p7;
        arrayList.add(new csb(srbVar, 262144, new Class[]{fh5.class}, new String[]{"textView2"}, (Drawable[]) null, (bsb) null, i2));
        int i3 = brb.m6;
        arrayList.add(new csb(srbVar, TLObject.FLAG_23, new Class[]{lk8.class}, new String[]{"deleteImageView"}, (Drawable[]) null, (bsb) null, i3));
        arrayList.add(new csb(srbVar, TLObject.FLAG_23, new Class[]{lk8.class}, new String[]{"moveImageView"}, (Drawable[]) null, (bsb) null, i3));
        arrayList.add(new csb(srbVar, 262144, new Class[]{lk8.class}, new String[]{"textView2"}, (Drawable[]) null, (bsb) null, i2));
        arrayList.add(new csb(srbVar, 0, new Class[]{lk8.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, i3));
        int i4 = brb.k7;
        arrayList.add(new csb(srbVar, 0, new Class[]{lk8.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, i4));
        arrayList.add(new csb(srbVar, 0, new Class[]{xnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, brb.M6));
        int i5 = brb.N6;
        arrayList.add(new csb(srbVar, 0, new Class[]{xnb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, i5));
        arrayList.add(new csb(srbVar, 32, new Class[]{tnb.class}, new String[]{"imageView"}, (Drawable[]) null, (bsb) null, i5));
        arrayList.add(new csb(srbVar, 0, new Class[]{tnb.class}, new String[]{"imageView"}, (Drawable[]) null, (bsb) null, i4));
        return arrayList;
    }

    public final void h0(int i, lj8 lj8Var) {
        int i2;
        uj8 uj8Var = this.n1;
        if (lj8Var != null) {
            uj8Var.a.put(i, lj8Var);
        } else {
            uj8Var.a.remove(i);
        }
        if (i == -2) {
            i2 = this.o0;
        } else if (i == -3) {
            i2 = this.q0;
        } else {
            int i3 = this.u0;
            i2 = (i3 < 0 || i < 0 || i >= this.N) ? -1 : i + i3;
        }
        if (i2 >= 0) {
            xa9 L = this.s.L(i2);
            if (L != null) {
                View view = L.a;
                if (view instanceof lk8) {
                    ((lk8) view).e.a(lj8Var, true);
                }
            }
            this.r.g(i2);
        }
        if (lj8Var instanceof qj8) {
            qj8 qj8Var = (qj8) lj8Var;
            String str = qj8Var.b;
            wf2 wf2Var = new wf2((Object) this, (Object) lj8Var, (byte) 12);
            f1d f1dVar = this.R;
            HashMap hashMap = f1dVar.c;
            HashMap hashMap2 = f1dVar.b;
            byte b = 0;
            if (hashMap2.containsKey(str)) {
                wf2Var.a((TLRPC.WebPage) hashMap2.get(str), null);
            } else {
                boolean containsKey = hashMap.containsKey(str);
                ArrayList arrayList = (ArrayList) hashMap.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    hashMap.put(str, arrayList);
                }
                arrayList.add(wf2Var);
                if (!containsKey) {
                    TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                    getwebpagepreview.message = str;
                    ConnectionsManager.getInstance(f1dVar.a).sendRequestTyped(getwebpagepreview, new lc(b), new yb7(f1dVar, str, (byte) 22));
                }
            }
            U(qj8Var, false);
        }
        S();
    }

    @Override // g22
    public final boolean i() {
        return this.Y0;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i0(int i, View view) {
        int f;
        int length;
        int i2;
        float f2;
        if (!(view instanceof lk8)) {
            return;
        }
        lk8 lk8Var = (lk8) view;
        if (i == this.o0) {
            Editable editable = this.P;
            length = editable != null ? editable.length() : 0;
            f = this.T0;
        } else {
            int i3 = this.n0;
            boolean z = this.n;
            if (i == i3) {
                f = z ? getMessagesController().m4.P2.f() : op7.d4;
                Editable editable2 = this.O;
                if (editable2 != null) {
                    length = editable2.length();
                }
                length = 0;
            } else {
                if (i == this.q0) {
                    Editable editable3 = this.Q;
                    int length2 = editable3 != null ? editable3.length() : 0;
                    f = op7.d3;
                    i2 = 200 - length2;
                    f2 = f;
                    if (i2 <= f2 - (0.7f * f2)) {
                        lk8Var.setText2("");
                        return;
                    }
                    lk8Var.setText2(String.format("%d", Integer.valueOf(i2)));
                    yoa textView2 = lk8Var.getTextView2();
                    int i4 = i2 < 0 ? brb.p7 : brb.A6;
                    asb.W(textView2, i4, this.a);
                    textView2.setTag(Integer.valueOf(i4));
                    return;
                }
                int i5 = this.u0;
                if (i < i5 || i >= this.N + i5) {
                    return;
                }
                int i6 = i - i5;
                f = z ? getMessagesController().m4.Q2.f() : 100;
                CharSequence charSequence = this.L[i6];
                if (charSequence != null) {
                    length = charSequence.length();
                }
                length = 0;
            }
        }
        i2 = f - length;
        f2 = f;
        if (i2 <= f2 - (0.7f * f2)) {
        }
    }

    @Override // g22
    public final int j() {
        return 1;
    }

    public final void j0(int i) {
        h02 emojiButton;
        lk8 lk8Var;
        if (this.J) {
            nz5 nz5Var = this.G;
            o22 o22Var = this.b;
            byte b = 1;
            if (i != 1) {
                lk8 lk8Var2 = this.h1;
                emojiButton = lk8Var2 != null ? lk8Var2.getEmojiButton() : null;
                if (emojiButton != null) {
                    emojiButton.j(f02.e, true);
                }
                t34 t34Var = this.F;
                if (t34Var != null) {
                    this.b1 = false;
                    this.i1 = false;
                    if (hm.D || hm.E) {
                        t34Var.setVisibility(8);
                    }
                }
                if (i == 0) {
                    this.c1 = 0;
                }
                nz5Var.a();
                o22Var.o3.requestLayout();
                return;
            }
            t34 t34Var2 = this.F;
            boolean z = t34Var2 != null && t34Var2.getVisibility() == 0;
            t34 t34Var3 = this.F;
            if (t34Var3 != null && t34Var3.d1 != aec.t0) {
                o22Var.o3.removeView(t34Var3);
                this.F = null;
                t34Var3 = null;
            }
            if (t34Var3 == null) {
                t34 t34Var4 = new t34(null, true, false, false, getContext(), true, null, null, true, this.a, false, false);
                this.F = t34Var4;
                t34Var4.c = 3;
                t34Var4.x0 = false;
                t34Var4.x2 = false;
                t34Var4.setShouldDrawBackground(false);
                t34 t34Var5 = this.F;
                t34Var5.V0 = false;
                t34Var5.setVisibility(8);
                if (hm.O1()) {
                    this.F.setForseMultiwindowLayout(true);
                }
                this.F.setDelegate(new l72(this));
                o22Var.o3.addView(this.F);
                this.F.setBottomInset(hm.n);
            }
            this.F.setVisibility(0);
            this.b1 = true;
            t34 t34Var6 = this.F;
            if (this.d1 <= 0) {
                if (hm.O1()) {
                    this.d1 = hm.L(150.0f);
                } else {
                    this.d1 = ye7.e1().getInt("kbd_height", hm.L(200.0f));
                }
            }
            int i2 = this.e1;
            if (i2 <= 0) {
                if (hm.O1()) {
                    i2 = hm.L(150.0f);
                    this.e1 = i2;
                } else {
                    i2 = ye7.e1().getInt("kbd_height_land3", hm.L(200.0f));
                    this.e1 = i2;
                }
            }
            Point point = hm.q;
            if (point.x <= point.y) {
                i2 = this.d1;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) t34Var6.getLayoutParams();
            layoutParams.height = hm.n + i2;
            t34Var6.setLayoutParams(layoutParams);
            if (!hm.E && !hm.O1() && (lk8Var = this.h1) != null) {
                hm.t1(lk8Var.getEditField());
            }
            this.c1 = i2;
            nz5Var.a();
            o22Var.o3.requestLayout();
            lk8 lk8Var3 = this.h1;
            emojiButton = lk8Var3 != null ? lk8Var3.getEmojiButton() : null;
            if (emojiButton != null) {
                emojiButton.j(f02.d, true);
            }
            if (z || this.f1) {
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.c1, 0.0f);
            ofFloat.addUpdateListener(new j72(this, b));
            ofFloat.addListener(new m72(this, b));
            ofFloat.setDuration(250L);
            ofFloat.setInterpolator(hb.w);
            ofFloat.start();
        }
    }

    @Override // g22
    public final boolean k() {
        if (!this.b1) {
            return !R();
        }
        Z(true);
        return true;
    }

    public final void k0(int i) {
        xa9 L = this.s.L(this.u0 + i);
        if (L != null) {
            View view = L.a;
            if (view instanceof lk8) {
                lk8 lk8Var = (lk8) view;
                if (lk8Var.getTop() > hm.L(40.0f)) {
                    v72 v72Var = this.y;
                    if (v72Var != null) {
                        v72Var.f();
                    }
                    String M0 = nd6.M0(2131746877, null);
                    fi5 fi5Var = this.E;
                    fi5Var.setText(M0);
                    fi5Var.c(lk8Var.getCheckBox());
                    ImageView imageView = fi5Var.b;
                    imageView.setTranslationX(imageView.getTranslationX() + hm.L(48.0f));
                    fi5Var.setTranslationY(fi5Var.getTranslationY() + hm.L(10.0f));
                }
            }
        }
    }

    public final void l0(int i, sfc sfcVar, int i2, int i3) {
        bw5 G = bw5.G(this, null, new View(getContext()));
        G.s = (short) 0;
        G.t = false;
        G.b(R.drawable.msg_replace, nd6.M0(2131745966, null), new h72(this, i, (byte) 1), false);
        G.b(R.drawable.msg_delete, nd6.M0(2131751531, null), new h72(this, i, (byte) 2), true);
        ex9 ex9Var = new ex9(getContext(), this.a);
        G.p = new dn1(ex9Var, (byte) 1);
        G.Y = hm.L(185.0f);
        G.Z();
        ex9Var.e(G);
        Drawable drawable = (Drawable) sfcVar.a(ex9Var.s);
        jm0 c = ex9Var.n.c(null, null, false);
        c.q(swd.k(ex9Var.b));
        c.r(hm.L(8.0f));
        c.S.e = true;
        c.s(hm.L(16.0f));
        ex9Var.G = c;
        ex9Var.F = drawable;
        Point point = hm.q;
        int i4 = (point.x - i2) / 2;
        int i5 = (point.y - i3) / 2;
        int i6 = i2 + i4;
        int i7 = i3 + i5;
        c.setBounds(i4 - hm.L(8.0f), i5 - hm.L(8.0f), hm.L(8.0f) + i6, hm.L(8.0f) + i7);
        ex9Var.F.setBounds(i4, i5, i6, i7);
        ((FrameLayout.LayoutParams) ex9Var.y.getLayoutParams()).gravity = 1;
        ex9Var.M = true;
        ex9Var.show();
    }

    public final void m0() {
        wqb wqbVar = this.a;
        try {
            int v0 = brb.v0(brb.N6, wqbVar);
            int v02 = brb.v0(brb.k7, wqbVar);
            if (v0 == this.q1 && v02 == this.r1) {
                return;
            }
            this.q1 = v0;
            this.r1 = v02;
            Drawable drawable = this.o1;
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
            }
            Drawable drawable2 = this.p1;
            if (drawable2 != null) {
                drawable2.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.MULTIPLY));
            }
            srb srbVar = this.s;
            if (srbVar != null) {
                for (int i = 0; i < srbVar.getChildCount(); i++) {
                    View childAt = srbVar.getChildAt(i);
                    if (childAt instanceof tnb) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final void n0() {
        int i;
        this.p0 = -1;
        this.q0 = -1;
        this.r0 = -1;
        this.G0 = -1;
        this.C0 = -1;
        this.I0 = -1;
        this.J0 = -1;
        this.K0 = -1;
        this.L0 = -1;
        this.D0 = -1;
        this.F0 = -1;
        this.E0 = -1;
        this.H0 = -1;
        egc egcVar = this.N0;
        egcVar.b = -1;
        egc egcVar2 = this.O0;
        egcVar2.b = -1;
        this.M0 = -1;
        this.z0 = -1;
        this.A0 = -1;
        this.v0 = -1;
        this.u0 = -1;
        this.y0 = -1;
        this.o0 = -1;
        this.m0 = true;
        int i2 = 3;
        this.R0 = 3;
        this.n0 = 2;
        boolean z = this.n;
        if (!z) {
            this.R0 = 4;
            this.o0 = 3;
            i2 = 4;
        }
        int i3 = i2 + 1;
        this.s0 = i2;
        int i4 = i2 + 2;
        this.R0 = i4;
        this.t0 = i3;
        int i5 = this.N;
        if (i5 != 0) {
            this.u0 = i4;
            i4 += i5;
            this.R0 = i4;
        }
        if (i5 != this.L.length) {
            int i6 = i4 + 1;
            this.R0 = i6;
            this.v0 = i4;
            i4 = i6;
        }
        this.w0 = i4;
        int i7 = i4 + 2;
        this.R0 = i7;
        this.x0 = i4 + 1;
        if (z) {
            i = i4 + 3;
            this.R0 = i;
            this.A0 = i7;
            if (this.h0) {
                int i8 = i4 + 4;
                this.R0 = i8;
                this.z0 = i;
                i = i8;
            }
        } else {
            TLRPC.Chat chat = ((zv1) this.b.Z1).e;
            boolean z2 = de2.T(chat) && !chat.megagroup;
            if (z2) {
                this.b0 = true;
            } else {
                int i9 = this.R0;
                this.R0 = i9 + 1;
                this.C0 = i9;
            }
            int i10 = this.R0;
            int i11 = i10 + 1;
            this.R0 = i11;
            this.G0 = i10;
            if (z2) {
                this.U = false;
            } else {
                int i12 = i10 + 2;
                this.R0 = i12;
                this.D0 = i11;
                i11 = i12;
            }
            this.E0 = i11;
            this.F0 = i11 + 1;
            int i13 = i11 + 3;
            this.R0 = i13;
            this.H0 = i11 + 2;
            if (z2) {
                egcVar.b = i13;
                i13 = i11 + 5;
                this.R0 = i13;
                egcVar2.b = i11 + 4;
                if (egcVar2.a) {
                    int i14 = i11 + 6;
                    this.R0 = i14;
                    this.M0 = i13;
                    i13 = i14;
                }
            }
            int i15 = i13 + 1;
            this.R0 = i15;
            this.I0 = i13;
            if (this.V != 0 || this.W != 0) {
                this.J0 = i15;
                int i16 = i13 + 3;
                this.K0 = i13 + 2;
                int i17 = i13 + 4;
                this.R0 = i17;
                this.L0 = i16;
                i15 = i17;
            }
            i = i15 + 1;
            this.R0 = i;
            this.y0 = i15;
            if (this.d0) {
                this.p0 = i;
                int i18 = i15 + 3;
                this.q0 = i15 + 2;
                int i19 = i15 + 4;
                this.R0 = i19;
                this.r0 = i18;
                i = i19;
            }
        }
        this.R0 = i + 1;
        this.B0 = i;
    }

    @Override // g22
    public final void p() {
        this.I = true;
        o22 o22Var = this.b;
        op7.f(o22Var.G3).n(this, op7.w0);
        if (this.J) {
            op7.e().n(this, op7.l4);
            t34 t34Var = this.F;
            if (t34Var != null) {
                o22Var.o3.removeView(t34Var);
            }
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.j0) {
            return;
        }
        super.requestLayout();
    }

    @Override // g22
    public final boolean s() {
        return R();
    }

    public void setDelegate(c82 c82Var) {
        this.k0 = c82Var;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.b.b.invalidate();
    }

    @Override // g22
    public final void t() {
        this.b.H1();
    }

    @Override // tqb
    public final void updateColors() {
        try {
            this.k1.setColor(brb.v0(brb.Yl, this.a));
            m0();
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // g22
    public final void v(float f) {
        this.b.H1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v30 */
    @Override // g22
    public final void w(int i) {
        int i2;
        if (i != 40) {
            return;
        }
        boolean z = this.n;
        int i3 = 0;
        int i4 = 1;
        o22 o22Var = this.b;
        CharSequence[] charSequenceArr = this.L;
        if (z) {
            CharSequence[] charSequenceArr2 = {Y(this.O)};
            int i5 = o22Var.G3;
            ArrayList<TLRPC.MessageEntity> Y = iu6.d0(i5).Y(charSequenceArr2, true, true);
            CharSequence charSequence = charSequenceArr2[0];
            if (Y != null) {
                int size = Y.size();
                for (int i6 = 0; i6 < size; i6++) {
                    TLRPC.MessageEntity messageEntity = Y.get(i6);
                    if (messageEntity.offset + messageEntity.length > charSequence.length()) {
                        messageEntity.length = charSequence.length() - messageEntity.offset;
                    }
                }
            }
            TLRPC.TL_messageMediaToDo tL_messageMediaToDo = new TLRPC.TL_messageMediaToDo();
            TLRPC.TodoList todoList = new TLRPC.TodoList();
            tL_messageMediaToDo.todo = todoList;
            boolean z2 = this.h0;
            todoList.others_can_append = z2 && this.g0;
            todoList.others_can_complete = z2;
            todoList.title = new TLRPC.TL_textWithEntities();
            tL_messageMediaToDo.todo.title.text = charSequence.toString();
            tL_messageMediaToDo.todo.title.entities = Y;
            for (int i7 = 0; i7 < charSequenceArr.length; i7++) {
                if (!TextUtils.isEmpty(Y(charSequenceArr[i7]))) {
                    CharSequence[] charSequenceArr3 = {Y(charSequenceArr[i7])};
                    ArrayList<TLRPC.MessageEntity> Y2 = iu6.d0(i5).Y(charSequenceArr3, true, true);
                    CharSequence charSequence2 = charSequenceArr3[0];
                    if (Y2 != null) {
                        int size2 = Y2.size();
                        for (int i8 = 0; i8 < size2; i8++) {
                            TLRPC.MessageEntity messageEntity2 = Y2.get(i8);
                            if (messageEntity2.offset + messageEntity2.length > charSequence2.length()) {
                                messageEntity2.length = charSequence2.length() - messageEntity2.offset;
                            }
                        }
                    }
                    TLRPC.TodoItem todoItem = new TLRPC.TodoItem();
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    todoItem.title = tL_textWithEntities;
                    tL_textWithEntities.text = charSequence2.toString();
                    todoItem.title.entities = Y2;
                    todoItem.id = tL_messageMediaToDo.todo.list.size() + 1;
                    tL_messageMediaToDo.todo.list.add(todoItem);
                }
            }
            jk.X(i5, o22Var.W0(), o22Var.S0() + 1, new gu(this, (zv1) o22Var.Z1, tL_messageMediaToDo, (byte) 12));
            return;
        }
        boolean z3 = this.d0;
        srb srbVar = this.s;
        boolean[] zArr = this.M;
        if (z3 && !this.Y0) {
            int i9 = 0;
            while (i3 < zArr.length) {
                if (!TextUtils.isEmpty(Y(charSequenceArr[i3])) && zArr[i3]) {
                    i9++;
                }
                i3++;
            }
            if (i9 <= 0) {
                for (int i10 = this.u0; i10 < this.u0 + this.N; i10++) {
                    xa9 L = srbVar.L(i10);
                    if (L != null) {
                        View view = L.a;
                        if (view instanceof lk8) {
                            lk8 lk8Var = (lk8) view;
                            if (lk8Var.getTop() > hm.L(40.0f)) {
                                v72 v72Var = this.y;
                                if (v72Var != null) {
                                    v72Var.f();
                                }
                                String M0 = nd6.M0(2131746850, null);
                                fi5 fi5Var = this.E;
                                fi5Var.setText(M0);
                                fi5Var.c(lk8Var.getCheckBox());
                                return;
                            }
                        } else {
                            continue;
                        }
                    }
                }
                return;
            }
            return;
        }
        int i11 = 0;
        while (true) {
            int length = charSequenceArr.length;
            uj8 uj8Var = this.n1;
            if (i11 >= length) {
                CharSequence[] charSequenceArr4 = {Y(this.O)};
                int i12 = o22Var.G3;
                ArrayList<TLRPC.MessageEntity> Y3 = iu6.d0(i12).Y(charSequenceArr4, true, true);
                CharSequence charSequence3 = charSequenceArr4[0];
                if (Y3 != null) {
                    int size3 = Y3.size();
                    for (int i13 = 0; i13 < size3; i13++) {
                        TLRPC.MessageEntity messageEntity3 = Y3.get(i13);
                        if (messageEntity3.offset + messageEntity3.length > charSequence3.length()) {
                            messageEntity3.length = charSequence3.length() - messageEntity3.offset;
                        }
                    }
                }
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = new TLRPC.TL_messageMediaPoll();
                TLRPC.TL_poll tL_poll = new TLRPC.TL_poll();
                tL_messageMediaPoll.poll = tL_poll;
                tL_poll.multiple_choice = this.c0;
                tL_poll.quiz = this.d0;
                tL_poll.public_voters = !this.b0;
                tL_poll.open_answers = this.U;
                tL_poll.revoting_disabled = !this.S;
                tL_poll.shuffle_answers = this.T;
                tL_poll.subscribers_only = this.N0.a;
                if (this.O0.a) {
                    ArrayList arrayList = this.Q0;
                    if (!arrayList.isEmpty()) {
                        TLRPC.Poll poll = tL_messageMediaPoll.poll;
                        poll.flags |= TLObject.FLAG_12;
                        poll.countries_iso2.addAll(arrayList);
                    }
                }
                TLRPC.Poll poll2 = tL_messageMediaPoll.poll;
                poll2.creator = true;
                int i14 = this.V;
                if (i14 != 0) {
                    poll2.hide_results_until_close = this.a0;
                    poll2.close_period = i14;
                    poll2.flags |= 16;
                } else {
                    int i15 = this.W;
                    if (i15 != 0) {
                        poll2.hide_results_until_close = this.a0;
                        poll2.close_date = i15;
                        poll2.flags |= 32;
                    }
                }
                poll2.question = new TLRPC.TL_textWithEntities();
                tL_messageMediaPoll.poll.question.text = charSequence3.toString();
                tL_messageMediaPoll.poll.question.entities = Y3;
                ArrayList arrayList2 = new ArrayList(this.K);
                int i16 = 0;
                while (i16 < charSequenceArr.length) {
                    if (TextUtils.isEmpty(Y(charSequenceArr[i16]))) {
                        uj8Var.h(tL_messageMediaPoll.poll.answers.size());
                        i2 = i3;
                    } else {
                        CharSequence[] charSequenceArr5 = new CharSequence[i4];
                        charSequenceArr5[i3] = Y(charSequenceArr[i16]);
                        ArrayList<TLRPC.MessageEntity> Y4 = iu6.d0(i12).Y(charSequenceArr5, i4, i4);
                        CharSequence charSequence4 = charSequenceArr5[i3];
                        if (Y4 != null) {
                            int size4 = Y4.size();
                            int i17 = i3;
                            while (i17 < size4) {
                                TLRPC.MessageEntity messageEntity4 = Y4.get(i17);
                                int i18 = i3;
                                if (messageEntity4.offset + messageEntity4.length > charSequence4.length()) {
                                    messageEntity4.length = charSequence4.length() - messageEntity4.offset;
                                }
                                i17++;
                                i3 = i18;
                            }
                        }
                        i2 = i3;
                        TLRPC.TL_pollAnswer tL_pollAnswer = new TLRPC.TL_pollAnswer();
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                        tL_pollAnswer.text = tL_textWithEntities2;
                        tL_textWithEntities2.text = charSequence4.toString();
                        tL_pollAnswer.text.entities = Y4;
                        byte[] bArr = new byte[1];
                        tL_pollAnswer.option = bArr;
                        bArr[i2] = (byte) (tL_messageMediaPoll.poll.answers.size() + 48);
                        if ((this.c0 || this.d0) && zArr[i16]) {
                            arrayList2.add(Integer.valueOf(tL_messageMediaPoll.poll.answers.size()));
                        }
                        tL_messageMediaPoll.poll.answers.add(tL_pollAnswer);
                    }
                    i16++;
                    i3 = i2;
                    i4 = 1;
                }
                int i19 = i3;
                tL_messageMediaPoll.results = new TLRPC.TL_pollResults();
                CharSequence Y5 = Y(this.Q);
                if (Y5 != null) {
                    tL_messageMediaPoll.results.solution = Y5.toString();
                    CharSequence[] charSequenceArr6 = new CharSequence[1];
                    charSequenceArr6[i19] = Y5;
                    ArrayList<TLRPC.MessageEntity> Y6 = iu6.d0(i12).Y(charSequenceArr6, true, true);
                    if (Y6 != null && !Y6.isEmpty()) {
                        tL_messageMediaPoll.results.solution_entities = Y6;
                    }
                    if (!TextUtils.isEmpty(tL_messageMediaPoll.results.solution)) {
                        tL_messageMediaPoll.results.flags |= 16;
                    }
                }
                jk.X(i12, o22Var.W0(), o22Var.S0() + 1, new kv0((Object) this, o22Var.Z1, (Object) tL_messageMediaPoll, (Object) arrayList2, (byte) 6));
                return;
            }
            if (TextUtils.isEmpty(Y(charSequenceArr[i11])) && uj8Var.b(i11) != null) {
                this.W0 = true;
                this.X0 = i11;
                srbVar.A0(this.u0 + i11);
                return;
            }
            i11++;
        }
    }
}
