// default package

import android.content.Context;
import android.graphics.Paint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class oq2 extends ly0 implements as7, ta4, jh3 {
    public static final /* synthetic */ int L1 = 0;
    public final y45 A1;
    public final View B1;
    public final wq2 C1;
    public final boolean D1;
    public final h71 E1;
    public final Paint F1;
    public ArrayList G1;
    public String H1;
    public String I1;
    public gu5 J1;
    public gu5 K1;
    public final dn0 h1;
    public final dn0 i1;
    public final js1 j1;
    public final long k1;
    public TLRPC.Chat l1;
    public boolean m1;
    public b61 n1;
    public b61 o1;
    public final e p1;
    public final jq2 q1;
    public final iq2 r1;
    public final iq2 s1;
    public final kt4 t1;
    public final kt4 u1;
    public final uj4 v1;
    public final qfc w1;
    public final tb x1;
    public final tb y1;
    public final y45 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public oq2(e eVar, long j, ArrayList arrayList, h71 h71Var) {
        super(eVar.getResourceProvider(), eVar.getContext(), true, true);
        byte b = 1;
        k63 k63Var = k63.h;
        this.h1 = new dn0(1, this, k63Var, 350L, false);
        this.i1 = new dn0(2, this, k63Var, 350L, false);
        this.z1 = new y45(2);
        this.A1 = new y45(8);
        Paint paint = new Paint(1);
        this.F1 = paint;
        gu5 gu5Var = gu5.e;
        this.J1 = gu5Var;
        this.K1 = gu5Var;
        pl.T(getWindow());
        this.p1 = eVar;
        byte b2 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        this.D1 = arrayList != null;
        this.G1 = arrayList;
        this.E1 = h71Var;
        Context context = eVar.getContext();
        es7.f(this.a).b(this, es7.T);
        es7.f(this.a).b(this, 2);
        int i = wtb.a7;
        paint.setColor(wtb.v0(i, this.H0));
        I(i);
        this.b = new kq2(this, context);
        js1 js1Var = new js1(b, context, this);
        this.j1 = js1Var;
        int i2 = this.s0;
        js1Var.setPadding(i2, 0, i2, 0);
        this.b.addView(this.j1, sye.e(-1, -1, es7.D1));
        byte b3 = 9;
        this.x1 = new tb(b3, context, this);
        this.y1 = new tb(b3, context, this);
        kt4 kt4Var = new kt4(context, this.H0);
        this.t1 = kt4Var;
        kt4Var.setCloseButtonVisible(true);
        kt4Var.y = true;
        kt4Var.updateColors();
        String M0 = qf6.M0(2131745548, null);
        l7 l7Var = kt4Var.r;
        l7Var.setHint(M0);
        l7Var.addTextChangedListener(new gq2(this, b2));
        kt4Var.setVisibility(8);
        kt4 kt4Var2 = new kt4(context, this.H0);
        this.u1 = kt4Var2;
        kt4Var2.setCloseButtonVisible(true);
        kt4Var2.y = true;
        kt4Var2.updateColors();
        String M02 = qf6.M0(2131745548, null);
        l7 l7Var2 = kt4Var2.r;
        l7Var2.setHint(M02);
        l7Var2.addTextChangedListener(new gq2(this, b));
        kt4Var2.setVisibility(8);
        qfc qfcVar = new qfc(context, this.a, 0, false, new cq2(this, objArr5 == true ? 1 : 0), new dq2(this, objArr4 == true ? 1 : 0), null, this.H0);
        this.w1 = qfcVar;
        qfcVar.j(new hq2(this, objArr3 == true ? 1 : 0));
        qfcVar.setClipToPadding(false);
        qfcVar.setVisibility(8);
        qfcVar.y1();
        qfcVar.g3.r = false;
        qfcVar.setPadding(0, pl.M(52.0f) + pl.m, 0, pl.n);
        uj4 uj4Var = new uj4(eVar);
        this.v1 = uj4Var;
        uj4Var.setVisibility(8);
        uj4Var.setBackground(null);
        uj4Var.setChatPreviewDelegate(new qdf((byte) 15));
        uj4Var.setUiCallback(new rfd(this));
        uj4Var.b.setClipToPadding(false);
        this.B1 = new View(getContext());
        Context context2 = getContext();
        stb stbVar = this.H0;
        wq2 wq2Var = new wq2(context2, stbVar, new c41((FrameLayout) this.b, stbVar), this.a, j);
        this.C1 = wq2Var;
        wq2Var.h = new bj2(this, eVar, objArr2 == true ? 1 : 0, (byte) 17);
        this.k1 = j;
        this.l1 = ah7.s1(this.a).M0(Long.valueOf(j));
        ah7.s1(this.a).N0(j);
        TLRPC.Chat chat = this.l1;
        this.m1 = chat != null && chat.collapsed_in_dialogs;
        kk4 kk4Var = new kk4(R.drawable.search_users_filled, 4, vh3.t(chat));
        kk4Var.f = this.l1;
        kk4Var.h = false;
        ArrayList arrayList2 = kt4Var.H;
        arrayList2.add(kk4Var);
        kt4Var.K = arrayList2.size() - 1;
        kt4Var.f();
        o0(wtb.v0(i, this.H0));
        this.r1 = new iq2(this, context, (byte) 1);
        this.q1 = new jq2(this, context);
        this.s1 = new iq2(this, context, (byte) 0);
        this.j1.setAdapter(new eo2(this, b));
        kt4Var.setCloseButtonOnClickListener(new eq2(this, objArr == true ? 1 : 0));
        kt4Var2.setCloseButtonOnClickListener(new eq2(this, b));
        wq2Var.d();
        ah7.s1(this.a).e3(0, j, true);
        u31.a((FrameLayout) this.b, new oz((byte) 7));
        ViewGroup viewGroup = this.b;
        dq2 dq2Var = new dq2(this, b);
        WeakHashMap weakHashMap = knc.a;
        cnc.i(viewGroup, dq2Var);
    }

    public final void A0(TLRPC.Chat chat, long j, boolean z) {
        long j2 = -chat.id;
        boolean V = oe2.V(chat);
        if (oe2.T(chat)) {
            ah7.s1(this.a).Z2(j2, j, false, z, new fq2(this, V, (byte) 0));
            return;
        }
        qd qdVar = new qd(3, null, getContext());
        qdVar.q(250L);
        ah7.s1(this.a).R(getContext(), -j2, null, new ep2(this, qdVar, j, z, (byte) 1), null);
    }

    public final void B0(cec cecVar) {
        Object obj = cecVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            if (!this.D1) {
                new ap2(getContext(), this.l1, -chat.id, new uy1((Object) this, (Object) chat, (byte) 10)).show();
            } else {
                this.E1.a(chat);
                dismiss();
            }
        }
    }

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        if (i == 1) {
            float a = ure.a(f);
            float T1 = pl.T1(0.9f, 1.0f, a);
            jq2 jq2Var = this.q1;
            jq2Var.a.setAlpha(a);
            jq2Var.a.setScaleX(T1);
            jq2Var.a.setScaleY(T1);
            jq2Var.a.setVisibility(a > 0.0f ? 0 : 8);
            float T12 = pl.T1(0.9f, 1.0f, f);
            kt4 kt4Var = this.t1;
            kt4Var.setAlpha(f);
            kt4Var.setScaleX(T12);
            kt4Var.setScaleY(T12);
            kt4Var.setVisibility(f > 0.0f ? 0 : 8);
            jq2Var.d.setAlpha(a);
            jq2Var.d.setVisibility(a > 0.0f ? 0 : 8);
            this.n1.setAlpha(a);
            this.n1.setScaleX(pl.T1(0.95f, 1.0f, a));
            this.n1.setScaleY(pl.T1(0.95f, 1.0f, a));
            this.n1.setVisibility(a > 0.0f ? 0 : 8);
            uj4 uj4Var = this.v1;
            uj4Var.setAlpha(f);
            uj4Var.setVisibility(f > 0.0f ? 0 : 8);
            this.b.invalidate();
            this.x1.invalidate();
        }
        if (i == 2) {
            float a2 = ure.a(f);
            float T13 = pl.T1(0.9f, 1.0f, a2);
            iq2 iq2Var = this.s1;
            iq2Var.a.setAlpha(a2);
            iq2Var.a.setScaleX(T13);
            iq2Var.a.setScaleY(T13);
            iq2Var.a.setVisibility(a2 > 0.0f ? 0 : 8);
            float T14 = pl.T1(0.9f, 1.0f, f);
            kt4 kt4Var2 = this.u1;
            kt4Var2.setAlpha(f);
            kt4Var2.setScaleX(T14);
            kt4Var2.setScaleY(T14);
            kt4Var2.setVisibility(f > 0.0f ? 0 : 8);
            iq2Var.d.setAlpha(a2);
            iq2Var.d.setVisibility(a2 > 0.0f ? 0 : 8);
            if (!this.D1) {
                this.o1.setAlpha(a2);
                this.o1.setScaleX(pl.T1(0.95f, 1.0f, a2));
                this.o1.setScaleY(pl.T1(0.95f, 1.0f, a2));
                this.o1.setVisibility(a2 > 0.0f ? 0 : 8);
            }
            qfc qfcVar = this.w1;
            qfcVar.setAlpha(f);
            qfcVar.setVisibility(f > 0.0f ? 0 : 8);
            this.b.invalidate();
            this.y1.invalidate();
        }
    }

    @Override // ly0
    public final void E() {
        es7.f(this.a).n(this, es7.T);
        es7.f(this.a).n(this, 2);
        super.E();
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = es7.T;
        long j = this.k1;
        jq2 jq2Var = this.q1;
        if (i == i3) {
            if (((TLRPC.ChatFull) objArr[0]).id == j) {
                jq2Var.d.g3.O(true);
            }
        } else if (i == 2) {
            Integer num = (Integer) objArr[0];
            int intValue = num.intValue();
            int i4 = ah7.u5;
            if ((intValue & TLObject.FLAG_13) == 0 && (num.intValue() & 2) == 0 && (num.intValue() & 8) == 0 && (num.intValue() & 16) == 0) {
                return;
            }
            TLRPC.Chat M0 = ah7.s1(this.a).M0(Long.valueOf(j));
            this.l1 = M0;
            jq2Var.a.setTitle(vh3.l(M0));
            jq2Var.h.g(this.l1, jq2Var.n);
        }
    }

    @Override // jh3
    public final void k(nh3 nh3Var) {
        if (ah7.s1(this.a).O1().J(nh3Var.getDialogId())) {
            e eVar = this.p1;
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), nh3Var.getDialogId(), fcb.a((mc9) nh3Var.getParent()));
        }
    }

    @Override // jh3
    public final boolean l() {
        return true;
    }

    @Override // ly0
    public final void l0() {
        Paint paint = this.F1;
        try {
            super.l0();
            int v0 = wtb.v0(wtb.a7, this.H0);
            if (paint.getColor() != v0) {
                o0(v0);
                paint.setColor(v0);
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // jh3
    public final void o(nh3 nh3Var) {
        TLRPC.TL_forumTopic f;
        if (nh3Var.getMessage() == null || (f = ah7.s1(this.a).j4.f(-nh3Var.getDialogId(), u87.c2(this.a, nh3Var.getMessage().k, true, false))) == null) {
            return;
        }
        lr4.n(this.p1, -nh3Var.getDialogId(), f, 0);
    }

    @Override // ly0, android.app.Dialog
    public final void onBackPressed() {
        js1 js1Var = this.j1;
        if (js1Var.getCurrentPosition() <= 0) {
            super.onBackPressed();
            return;
        }
        if (js1Var.getCurrentPosition() == 2) {
            dn0 dn0Var = this.i1;
            if (dn0Var.f) {
                this.s1.d.f3.g1(1, this.K1.b);
                dn0Var.a(false, true);
                this.p0 = true;
                kt4 kt4Var = this.u1;
                pl.v1(kt4Var.r);
                kt4Var.r.clearFocus();
                return;
            }
        }
        js1Var.D(0);
    }

    public final boolean y0(cec cecVar) {
        Object obj = cecVar.H;
        if (!(obj instanceof up2)) {
            return false;
        }
        up2 up2Var = (up2) obj;
        long j = up2Var.a;
        TLRPC.Chat M0 = ah7.s1(this.a).M0(Long.valueOf(-j));
        TLRPC.User X1 = ah7.s1(this.a).X1(Long.valueOf(j));
        e eVar = this.p1;
        if (X1 != null) {
            eVar.presentFragment(cw1.ga(X1.id));
            return true;
        }
        if (oe2.t0(M0) || oe2.j0(M0)) {
            eVar.presentFragment(cw1.ga(-M0.id));
            return true;
        }
        new pp2(getContext(), M0, new yb2(this, up2Var, (byte) 21)).show();
        return true;
    }

    @Override // ly0
    public final boolean z() {
        if (this.h1.f || this.i1.f) {
            return false;
        }
        View currentView = this.j1.getCurrentView();
        if (currentView instanceof mq2) {
            return ((mq2) currentView).e;
        }
        return true;
    }

    public final void z0(ArrayList arrayList, boolean z) {
        String str;
        int i = 0;
        if (!z) {
            arrayList.add(cec.F(99, (int) (pl.q.y * 0.35f)));
            arrayList.add(cec.F(0, pl.M(56.0f)));
        }
        if (this.G1 != null) {
            String lowerCase = (!z || (str = this.I1) == null) ? null : str.toLowerCase();
            ArrayList arrayList2 = this.G1;
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (!z || TextUtils.isEmpty(lowerCase)) {
                    arrayList.add(cec.x(chat));
                } else {
                    String str2 = chat.title;
                    if (str2 != null && str2.toLowerCase().contains(lowerCase)) {
                        arrayList.add(cec.x(chat));
                    }
                }
            }
        }
    }

    @Override // jh3
    public final void r() {
    }

    @Override // jh3
    public final void u(nh3 nh3Var) {
    }

    @Override // jh3
    public final void v(nh3 nh3Var) {
    }

    @Override // ta4
    public final void G(float f, int i) {
    }

    public oq2(e eVar, long j) {
        this(eVar, j, null, null);
    }
}
