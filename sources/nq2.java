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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class nq2 extends ky0 implements as7, ta4, ih3 {
    public static final /* synthetic */ int L1 = 0;
    public final x45 A1;
    public final View B1;
    public final vq2 C1;
    public final boolean D1;
    public final g71 E1;
    public final Paint F1;
    public ArrayList G1;
    public String H1;
    public String I1;
    public fu5 J1;
    public fu5 K1;
    public final cn0 h1;
    public final cn0 i1;
    public final is1 j1;
    public final long k1;
    public TLRPC.Chat l1;
    public boolean m1;
    public a61 n1;
    public a61 o1;
    public final e p1;
    public final iq2 q1;
    public final hq2 r1;
    public final hq2 s1;
    public final jt4 t1;
    public final jt4 u1;
    public final uj4 v1;
    public final qfc w1;
    public final tb x1;
    public final tb y1;
    public final x45 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public nq2(e eVar, long j, ArrayList arrayList, g71 g71Var) {
        super(eVar.getResourceProvider(), eVar.getContext(), true, true);
        byte b = 1;
        j63 j63Var = j63.h;
        this.h1 = new cn0(1, this, j63Var, 350L, false);
        this.i1 = new cn0(2, this, j63Var, 350L, false);
        this.z1 = new x45(2);
        this.A1 = new x45(8);
        Paint paint = new Paint(1);
        this.F1 = paint;
        fu5 fu5Var = fu5.e;
        this.J1 = fu5Var;
        this.K1 = fu5Var;
        ol.T(getWindow());
        this.p1 = eVar;
        byte b2 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        this.D1 = arrayList != null;
        this.G1 = arrayList;
        this.E1 = g71Var;
        Context context = eVar.getContext();
        es7.f(this.a).b(this, es7.T);
        es7.f(this.a).b(this, 2);
        int i = xtb.a7;
        paint.setColor(xtb.v0(i, this.H0));
        I(i);
        this.b = new jq2(this, context);
        is1 is1Var = new is1(b, context, this);
        this.j1 = is1Var;
        int i2 = this.s0;
        is1Var.setPadding(i2, 0, i2, 0);
        this.b.addView(this.j1, tye.e(-1, -1, es7.D1));
        byte b3 = 9;
        this.x1 = new tb(b3, context, this);
        this.y1 = new tb(b3, context, this);
        jt4 jt4Var = new jt4(context, this.H0);
        this.t1 = jt4Var;
        jt4Var.setCloseButtonVisible(true);
        jt4Var.y = true;
        jt4Var.updateColors();
        String M0 = pf6.M0(2131745551, null);
        l7 l7Var = jt4Var.r;
        l7Var.setHint(M0);
        l7Var.addTextChangedListener(new fq2(this, b2));
        jt4Var.setVisibility(8);
        jt4 jt4Var2 = new jt4(context, this.H0);
        this.u1 = jt4Var2;
        jt4Var2.setCloseButtonVisible(true);
        jt4Var2.y = true;
        jt4Var2.updateColors();
        String M02 = pf6.M0(2131745551, null);
        l7 l7Var2 = jt4Var2.r;
        l7Var2.setHint(M02);
        l7Var2.addTextChangedListener(new fq2(this, b));
        jt4Var2.setVisibility(8);
        qfc qfcVar = new qfc(context, this.a, 0, false, new bq2(this, objArr5 == true ? 1 : 0), new cq2(this, objArr4 == true ? 1 : 0), null, this.H0);
        this.w1 = qfcVar;
        qfcVar.j(new gq2(this, objArr3 == true ? 1 : 0));
        qfcVar.setClipToPadding(false);
        qfcVar.setVisibility(8);
        qfcVar.y1();
        qfcVar.g3.r = false;
        qfcVar.setPadding(0, ol.M(52.0f) + ol.m, 0, ol.n);
        uj4 uj4Var = new uj4(eVar);
        this.v1 = uj4Var;
        uj4Var.setVisibility(8);
        uj4Var.setBackground(null);
        uj4Var.setChatPreviewDelegate(new rdf((byte) 15));
        uj4Var.setUiCallback(new sfd(this));
        uj4Var.b.setClipToPadding(false);
        this.B1 = new View(getContext());
        Context context2 = getContext();
        stb stbVar = this.H0;
        vq2 vq2Var = new vq2(context2, stbVar, new b41((FrameLayout) this.b, stbVar), this.a, j);
        this.C1 = vq2Var;
        vq2Var.h = new aj2(this, eVar, objArr2 == true ? 1 : 0, (byte) 17);
        this.k1 = j;
        this.l1 = zg7.s1(this.a).M0(Long.valueOf(j));
        zg7.s1(this.a).N0(j);
        TLRPC.Chat chat = this.l1;
        this.m1 = chat != null && chat.collapsed_in_dialogs;
        kk4 kk4Var = new kk4(R.drawable.search_users_filled, 4, uh3.t(chat));
        kk4Var.f = this.l1;
        kk4Var.h = false;
        ArrayList arrayList2 = jt4Var.H;
        arrayList2.add(kk4Var);
        jt4Var.K = arrayList2.size() - 1;
        jt4Var.f();
        o0(xtb.v0(i, this.H0));
        this.r1 = new hq2(this, context, (byte) 1);
        this.q1 = new iq2(this, context);
        this.s1 = new hq2(this, context, (byte) 0);
        this.j1.setAdapter(new do2(this, b));
        jt4Var.setCloseButtonOnClickListener(new dq2(this, objArr == true ? 1 : 0));
        jt4Var2.setCloseButtonOnClickListener(new dq2(this, b));
        vq2Var.d();
        zg7.s1(this.a).d3(0, j, true);
        t31.a((FrameLayout) this.b, new nz((byte) 7));
        ViewGroup viewGroup = this.b;
        cq2 cq2Var = new cq2(this, b);
        WeakHashMap weakHashMap = knc.a;
        cnc.i(viewGroup, cq2Var);
    }

    public final void A0(TLRPC.Chat chat, long j, boolean z) {
        long j2 = -chat.id;
        boolean V = ne2.V(chat);
        if (ne2.T(chat)) {
            zg7.s1(this.a).Y2(j2, j, false, z, new eq2(this, V, (byte) 0));
            return;
        }
        pd pdVar = new pd(3, null, getContext());
        pdVar.q(250L);
        zg7.s1(this.a).R(getContext(), -j2, null, new dp2(this, pdVar, j, z, (byte) 1), null);
    }

    public final void B0(cec cecVar) {
        Object obj = cecVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            if (!this.D1) {
                new zo2(getContext(), this.l1, -chat.id, new ty1((Object) this, (Object) chat, (byte) 10)).show();
            } else {
                this.E1.a(chat);
                dismiss();
            }
        }
    }

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        if (i == 1) {
            float a = vre.a(f);
            float S1 = ol.S1(0.9f, 1.0f, a);
            iq2 iq2Var = this.q1;
            iq2Var.a.setAlpha(a);
            iq2Var.a.setScaleX(S1);
            iq2Var.a.setScaleY(S1);
            iq2Var.a.setVisibility(a > 0.0f ? 0 : 8);
            float S12 = ol.S1(0.9f, 1.0f, f);
            jt4 jt4Var = this.t1;
            jt4Var.setAlpha(f);
            jt4Var.setScaleX(S12);
            jt4Var.setScaleY(S12);
            jt4Var.setVisibility(f > 0.0f ? 0 : 8);
            iq2Var.d.setAlpha(a);
            iq2Var.d.setVisibility(a > 0.0f ? 0 : 8);
            this.n1.setAlpha(a);
            this.n1.setScaleX(ol.S1(0.95f, 1.0f, a));
            this.n1.setScaleY(ol.S1(0.95f, 1.0f, a));
            this.n1.setVisibility(a > 0.0f ? 0 : 8);
            uj4 uj4Var = this.v1;
            uj4Var.setAlpha(f);
            uj4Var.setVisibility(f > 0.0f ? 0 : 8);
            this.b.invalidate();
            this.x1.invalidate();
        }
        if (i == 2) {
            float a2 = vre.a(f);
            float S13 = ol.S1(0.9f, 1.0f, a2);
            hq2 hq2Var = this.s1;
            hq2Var.a.setAlpha(a2);
            hq2Var.a.setScaleX(S13);
            hq2Var.a.setScaleY(S13);
            hq2Var.a.setVisibility(a2 > 0.0f ? 0 : 8);
            float S14 = ol.S1(0.9f, 1.0f, f);
            jt4 jt4Var2 = this.u1;
            jt4Var2.setAlpha(f);
            jt4Var2.setScaleX(S14);
            jt4Var2.setScaleY(S14);
            jt4Var2.setVisibility(f > 0.0f ? 0 : 8);
            hq2Var.d.setAlpha(a2);
            hq2Var.d.setVisibility(a2 > 0.0f ? 0 : 8);
            if (!this.D1) {
                this.o1.setAlpha(a2);
                this.o1.setScaleX(ol.S1(0.95f, 1.0f, a2));
                this.o1.setScaleY(ol.S1(0.95f, 1.0f, a2));
                this.o1.setVisibility(a2 > 0.0f ? 0 : 8);
            }
            qfc qfcVar = this.w1;
            qfcVar.setAlpha(f);
            qfcVar.setVisibility(f > 0.0f ? 0 : 8);
            this.b.invalidate();
            this.y1.invalidate();
        }
    }

    @Override // ky0
    public final void E() {
        es7.f(this.a).n(this, es7.T);
        es7.f(this.a).n(this, 2);
        super.E();
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = es7.T;
        long j = this.k1;
        iq2 iq2Var = this.q1;
        if (i == i3) {
            if (((TLRPC.ChatFull) objArr[0]).id == j) {
                iq2Var.d.g3.O(true);
            }
        } else if (i == 2) {
            Integer num = (Integer) objArr[0];
            int intValue = num.intValue();
            int i4 = zg7.s5;
            if ((intValue & TLObject.FLAG_13) == 0 && (num.intValue() & 2) == 0 && (num.intValue() & 8) == 0 && (num.intValue() & 16) == 0) {
                return;
            }
            TLRPC.Chat M0 = zg7.s1(this.a).M0(Long.valueOf(j));
            this.l1 = M0;
            iq2Var.a.setTitle(uh3.l(M0));
            iq2Var.h.g(this.l1, iq2Var.n);
        }
    }

    @Override // ih3
    public final void k(mh3 mh3Var) {
        if (zg7.s1(this.a).O1().J(mh3Var.getDialogId())) {
            e eVar = this.p1;
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), mh3Var.getDialogId(), fcb.a((mc9) mh3Var.getParent()));
        }
    }

    @Override // ih3
    public final boolean l() {
        return true;
    }

    @Override // ky0
    public final void l0() {
        Paint paint = this.F1;
        try {
            super.l0();
            int v0 = xtb.v0(xtb.a7, this.H0);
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

    @Override // ih3
    public final void o(mh3 mh3Var) {
        TLRPC.TL_forumTopic f;
        if (mh3Var.getMessage() == null || (f = zg7.s1(this.a).h4.f(-mh3Var.getDialogId(), t87.b2(this.a, mh3Var.getMessage().k, true, false))) == null) {
            return;
        }
        kr4.n(this.p1, -mh3Var.getDialogId(), f, 0);
    }

    @Override // ky0, android.app.Dialog
    public final void onBackPressed() {
        is1 is1Var = this.j1;
        if (is1Var.getCurrentPosition() <= 0) {
            super.onBackPressed();
            return;
        }
        if (is1Var.getCurrentPosition() == 2) {
            cn0 cn0Var = this.i1;
            if (cn0Var.f) {
                this.s1.d.f3.g1(1, this.K1.b);
                cn0Var.a(false, true);
                this.p0 = true;
                jt4 jt4Var = this.u1;
                ol.u1(jt4Var.r);
                jt4Var.r.clearFocus();
                return;
            }
        }
        is1Var.D(0);
    }

    public final boolean y0(cec cecVar) {
        Object obj = cecVar.H;
        if (!(obj instanceof tp2)) {
            return false;
        }
        tp2 tp2Var = (tp2) obj;
        long j = tp2Var.a;
        TLRPC.Chat M0 = zg7.s1(this.a).M0(Long.valueOf(-j));
        TLRPC.User X1 = zg7.s1(this.a).X1(Long.valueOf(j));
        e eVar = this.p1;
        if (X1 != null) {
            eVar.presentFragment(bw1.ga(X1.id));
            return true;
        }
        if (ne2.t0(M0) || ne2.j0(M0)) {
            eVar.presentFragment(bw1.ga(-M0.id));
            return true;
        }
        new op2(getContext(), M0, new xb2(this, tp2Var, (byte) 21)).show();
        return true;
    }

    @Override // ky0
    public final boolean z() {
        if (this.h1.f || this.i1.f) {
            return false;
        }
        View currentView = this.j1.getCurrentView();
        if (currentView instanceof lq2) {
            return ((lq2) currentView).e;
        }
        return true;
    }

    public final void z0(ArrayList arrayList, boolean z) {
        String str;
        int i = 0;
        if (!z) {
            arrayList.add(cec.F(99, (int) (ol.q.y * 0.35f)));
            arrayList.add(cec.F(0, ol.M(56.0f)));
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

    @Override // ih3
    public final void r() {
    }

    @Override // ih3
    public final void u(mh3 mh3Var) {
    }

    @Override // ih3
    public final void v(mh3 mh3Var) {
    }

    @Override // ta4
    public final void G(float f, int i) {
    }

    public nq2(e eVar, long j) {
        this(eVar, j, null, null);
    }
}
