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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class oq2 extends ly0 implements nt7, sa4, ih3 {
    public static final /* synthetic */ int L1 = 0;
    public final g55 A1;
    public final View B1;
    public final wq2 C1;
    public final boolean D1;
    public final h71 E1;
    public final Paint F1;
    public ArrayList G1;
    public String H1;
    public String I1;
    public nu5 J1;
    public nu5 K1;
    public final dn0 h1;
    public final dn0 i1;
    public final is1 j1;
    public final long k1;
    public TLRPC.Chat l1;
    public boolean m1;
    public b61 n1;
    public b61 o1;
    public final e p1;
    public final jq2 q1;
    public final iq2 r1;
    public final iq2 s1;
    public final st4 t1;
    public final st4 u1;
    public final ek4 v1;
    public final fhc w1;
    public final tb x1;
    public final tb y1;
    public final g55 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public oq2(e eVar, long j, ArrayList arrayList, h71 h71Var) {
        super(eVar.getResourceProvider(), eVar.getContext(), true, true);
        byte b = 1;
        j63 j63Var = j63.h;
        this.h1 = new dn0(1, this, j63Var, 350L, false);
        this.i1 = new dn0(2, this, j63Var, 350L, false);
        this.z1 = new g55(2);
        this.A1 = new g55(8);
        Paint paint = new Paint(1);
        this.F1 = paint;
        nu5 nu5Var = nu5.e;
        this.J1 = nu5Var;
        this.K1 = nu5Var;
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
        rt7.f(this.a).b(this, rt7.V);
        rt7.f(this.a).b(this, 2);
        int i = lvb.a7;
        paint.setColor(lvb.v0(i, this.H0));
        H(i);
        this.b = new kq2(this, context);
        is1 is1Var = new is1(b, context, this);
        this.j1 = is1Var;
        int i2 = this.s0;
        is1Var.setPadding(i2, 0, i2, 0);
        this.b.addView(this.j1, j0f.e(-1, -1, rt7.D1));
        byte b3 = 9;
        this.x1 = new tb(b3, context, this);
        this.y1 = new tb(b3, context, this);
        st4 st4Var = new st4(context, this.H0);
        this.t1 = st4Var;
        st4Var.setCloseButtonVisible(true);
        st4Var.y = true;
        st4Var.updateColors();
        String M0 = ag6.M0(2131745508, null);
        m7 m7Var = st4Var.r;
        m7Var.setHint(M0);
        m7Var.addTextChangedListener(new gq2(this, b2));
        st4Var.setVisibility(8);
        st4 st4Var2 = new st4(context, this.H0);
        this.u1 = st4Var2;
        st4Var2.setCloseButtonVisible(true);
        st4Var2.y = true;
        st4Var2.updateColors();
        String M02 = ag6.M0(2131745508, null);
        m7 m7Var2 = st4Var2.r;
        m7Var2.setHint(M02);
        m7Var2.addTextChangedListener(new gq2(this, b));
        st4Var2.setVisibility(8);
        fhc fhcVar = new fhc(context, this.a, 0, false, new cq2(this, objArr5 == true ? 1 : 0), new dq2(this, objArr4 == true ? 1 : 0), null, this.H0);
        this.w1 = fhcVar;
        fhcVar.j(new hq2(this, objArr3 == true ? 1 : 0));
        fhcVar.setClipToPadding(false);
        fhcVar.setVisibility(8);
        fhcVar.x1();
        fhcVar.g3.r = false;
        fhcVar.setPadding(0, pl.M(52.0f) + pl.m, 0, pl.n);
        ek4 ek4Var = new ek4(eVar);
        this.v1 = ek4Var;
        ek4Var.setVisibility(8);
        ek4Var.setBackground(null);
        ek4Var.setChatPreviewDelegate(new fff((byte) 15));
        ek4Var.setUiCallback(new ghd(this));
        ek4Var.b.setClipToPadding(false);
        this.B1 = new View(getContext());
        Context context2 = getContext();
        hvb hvbVar = this.H0;
        wq2 wq2Var = new wq2(context2, hvbVar, new c41((FrameLayout) this.b, hvbVar), this.a, j);
        this.C1 = wq2Var;
        wq2Var.h = new aj2(this, eVar, objArr2 == true ? 1 : 0, (byte) 17);
        this.k1 = j;
        this.l1 = kh7.s1(this.a).M0(Long.valueOf(j));
        kh7.s1(this.a).N0(j);
        TLRPC.Chat chat = this.l1;
        this.m1 = chat != null && chat.collapsed_in_dialogs;
        vk4 vk4Var = new vk4(R.drawable.search_users_filled, 4, uh3.t(chat));
        vk4Var.f = this.l1;
        vk4Var.h = false;
        ArrayList arrayList2 = st4Var.H;
        arrayList2.add(vk4Var);
        st4Var.K = arrayList2.size() - 1;
        st4Var.f();
        o0(lvb.v0(i, this.H0));
        this.r1 = new iq2(this, context, (byte) 1);
        this.q1 = new jq2(this, context);
        this.s1 = new iq2(this, context, (byte) 0);
        this.j1.setAdapter(new do2(this, b));
        st4Var.setCloseButtonOnClickListener(new eq2(this, objArr == true ? 1 : 0));
        st4Var2.setCloseButtonOnClickListener(new eq2(this, b));
        wq2Var.d();
        kh7.s1(this.a).e3(0, j, true);
        u31.a((FrameLayout) this.b, new oz((byte) 7));
        ViewGroup viewGroup = this.b;
        dq2 dq2Var = new dq2(this, b);
        WeakHashMap weakHashMap = zoc.a;
        roc.i(viewGroup, dq2Var);
    }

    @Override // sa4
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        if (i == 1) {
            float a = kte.a(f);
            float T1 = pl.T1(0.9f, 1.0f, a);
            jq2 jq2Var = this.q1;
            jq2Var.a.setAlpha(a);
            jq2Var.a.setScaleX(T1);
            jq2Var.a.setScaleY(T1);
            jq2Var.a.setVisibility(a > 0.0f ? 0 : 8);
            float T12 = pl.T1(0.9f, 1.0f, f);
            st4 st4Var = this.t1;
            st4Var.setAlpha(f);
            st4Var.setScaleX(T12);
            st4Var.setScaleY(T12);
            st4Var.setVisibility(f > 0.0f ? 0 : 8);
            jq2Var.d.setAlpha(a);
            jq2Var.d.setVisibility(a > 0.0f ? 0 : 8);
            this.n1.setAlpha(a);
            this.n1.setScaleX(pl.T1(0.95f, 1.0f, a));
            this.n1.setScaleY(pl.T1(0.95f, 1.0f, a));
            this.n1.setVisibility(a > 0.0f ? 0 : 8);
            ek4 ek4Var = this.v1;
            ek4Var.setAlpha(f);
            ek4Var.setVisibility(f > 0.0f ? 0 : 8);
            this.b.invalidate();
            this.x1.invalidate();
        }
        if (i == 2) {
            float a2 = kte.a(f);
            float T13 = pl.T1(0.9f, 1.0f, a2);
            iq2 iq2Var = this.s1;
            iq2Var.a.setAlpha(a2);
            iq2Var.a.setScaleX(T13);
            iq2Var.a.setScaleY(T13);
            iq2Var.a.setVisibility(a2 > 0.0f ? 0 : 8);
            float T14 = pl.T1(0.9f, 1.0f, f);
            st4 st4Var2 = this.u1;
            st4Var2.setAlpha(f);
            st4Var2.setScaleX(T14);
            st4Var2.setScaleY(T14);
            st4Var2.setVisibility(f > 0.0f ? 0 : 8);
            iq2Var.d.setAlpha(a2);
            iq2Var.d.setVisibility(a2 > 0.0f ? 0 : 8);
            if (!this.D1) {
                this.o1.setAlpha(a2);
                this.o1.setScaleX(pl.T1(0.95f, 1.0f, a2));
                this.o1.setScaleY(pl.T1(0.95f, 1.0f, a2));
                this.o1.setVisibility(a2 > 0.0f ? 0 : 8);
            }
            fhc fhcVar = this.w1;
            fhcVar.setAlpha(f);
            fhcVar.setVisibility(f > 0.0f ? 0 : 8);
            this.b.invalidate();
            this.y1.invalidate();
        }
    }

    public final void A0(TLRPC.Chat chat, long j, boolean z) {
        long j2 = -chat.id;
        boolean V = ne2.V(chat);
        if (ne2.T(chat)) {
            kh7.s1(this.a).Z2(j2, j, false, z, new fq2(this, V, (byte) 0));
            return;
        }
        qd qdVar = new qd(3, null, getContext());
        qdVar.q(250L);
        kh7.s1(this.a).R(getContext(), -j2, null, new ep2(this, qdVar, j, z, (byte) 1), null);
    }

    public final void B0(rfc rfcVar) {
        Object obj = rfcVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            if (!this.D1) {
                new ap2(getContext(), this.l1, -chat.id, new ty1((Object) this, (Object) chat, (byte) 10)).show();
            } else {
                this.E1.a(chat);
                dismiss();
            }
        }
    }

    @Override // ly0
    public final void E() {
        rt7.f(this.a).n(this, rt7.V);
        rt7.f(this.a).n(this, 2);
        super.E();
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = rt7.V;
        long j = this.k1;
        jq2 jq2Var = this.q1;
        if (i == i3) {
            if (((TLRPC.ChatFull) objArr[0]).id == j) {
                jq2Var.d.g3.O(true);
            }
        } else if (i == 2) {
            Integer num = (Integer) objArr[0];
            int intValue = num.intValue();
            int i4 = kh7.u5;
            if ((intValue & TLObject.FLAG_13) == 0 && (num.intValue() & 2) == 0 && (num.intValue() & 8) == 0 && (num.intValue() & 16) == 0) {
                return;
            }
            TLRPC.Chat M0 = kh7.s1(this.a).M0(Long.valueOf(j));
            this.l1 = M0;
            jq2Var.a.setTitle(uh3.l(M0));
            jq2Var.h.g(this.l1, jq2Var.n);
        }
    }

    @Override // ih3
    public final void k(mh3 mh3Var) {
        if (kh7.s1(this.a).O1().J(mh3Var.getDialogId())) {
            e eVar = this.p1;
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), mh3Var.getDialogId(), udb.a((td9) mh3Var.getParent()));
        }
    }

    @Override // ih3
    public final boolean l() {
        return true;
    }

    @Override // ly0
    public final void l0() {
        Paint paint = this.F1;
        try {
            super.l0();
            int v0 = lvb.v0(lvb.a7, this.H0);
            if (paint.getColor() != v0) {
                o0(v0);
                paint.setColor(v0);
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // ih3
    public final void o(mh3 mh3Var) {
        TLRPC.TL_forumTopic f;
        if (mh3Var.getMessage() == null || (f = kh7.s1(this.a).j4.f(-mh3Var.getDialogId(), e97.c2(this.a, mh3Var.getMessage().k, true, false))) == null) {
            return;
        }
        tr4.n(this.p1, -mh3Var.getDialogId(), f, 0);
    }

    @Override // ly0, android.app.Dialog
    public final void onBackPressed() {
        is1 is1Var = this.j1;
        if (is1Var.getCurrentPosition() <= 0) {
            super.onBackPressed();
            return;
        }
        if (is1Var.getCurrentPosition() == 2) {
            dn0 dn0Var = this.i1;
            if (dn0Var.f) {
                this.s1.d.f3.g1(1, this.K1.b);
                dn0Var.a(false, true);
                this.p0 = true;
                st4 st4Var = this.u1;
                pl.v1(st4Var.r);
                st4Var.r.clearFocus();
                return;
            }
        }
        is1Var.D(0);
    }

    public final boolean y0(rfc rfcVar) {
        Object obj = rfcVar.H;
        if (!(obj instanceof up2)) {
            return false;
        }
        up2 up2Var = (up2) obj;
        long j = up2Var.a;
        TLRPC.Chat M0 = kh7.s1(this.a).M0(Long.valueOf(-j));
        TLRPC.User X1 = kh7.s1(this.a).X1(Long.valueOf(j));
        e eVar = this.p1;
        if (X1 != null) {
            eVar.presentFragment(bw1.ga(X1.id));
            return true;
        }
        if (ne2.t0(M0) || ne2.j0(M0)) {
            eVar.presentFragment(bw1.ga(-M0.id));
            return true;
        }
        new pp2(getContext(), M0, new xb2(this, up2Var, (byte) 21)).show();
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
            arrayList.add(rfc.F(99, (int) (pl.q.y * 0.35f)));
            arrayList.add(rfc.F(0, pl.M(56.0f)));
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
                    arrayList.add(rfc.x(chat));
                } else {
                    String str2 = chat.title;
                    if (str2 != null && str2.toLowerCase().contains(lowerCase)) {
                        arrayList.add(rfc.x(chat));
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

    @Override // sa4
    public final void J(float f, int i) {
    }

    public oq2(e eVar, long j) {
        this(eVar, j, null, null);
    }
}
