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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class tq2 extends dz0 implements uv7, kc4, ti3 {
    public static final /* synthetic */ int O1 = 0;
    public final ub A1;
    public final ub B1;
    public final z85 C1;
    public final z85 D1;
    public final View E1;
    public final br2 F1;
    public final boolean G1;
    public final a81 H1;
    public final Paint I1;
    public ArrayList J1;
    public String K1;
    public String L1;
    public dx5 M1;
    public dx5 N1;
    public final fo0 k1;
    public final fo0 l1;
    public final ms1 m1;
    public final long n1;
    public tub o1;
    public boolean p1;
    public v61 q1;
    public v61 r1;
    public final e s1;
    public final oq2 t1;
    public final nq2 u1;
    public final nq2 v1;
    public final iv4 w1;
    public final iv4 x1;
    public final ul4 y1;
    public final t4f z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public tq2(e eVar, long j, ArrayList arrayList, a81 a81Var) {
        super(eVar.getResourceProvider(), eVar.getContext(), true, true);
        byte b = 1;
        h63 h63Var = h63.h;
        this.k1 = new fo0(1, this, h63Var, 350L, false);
        this.l1 = new fo0(2, this, h63Var, 350L, false);
        this.C1 = new z85(2);
        this.D1 = new z85(8);
        Paint paint = new Paint(1);
        this.I1 = paint;
        dx5 dx5Var = dx5.e;
        this.M1 = dx5Var;
        this.N1 = dx5Var;
        nm.T(getWindow());
        this.s1 = eVar;
        byte b2 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        this.G1 = arrayList != null;
        this.J1 = arrayList;
        this.H1 = a81Var;
        Context context = eVar.getContext();
        yv7.f(this.a).b(this, yv7.V);
        yv7.f(this.a).b(this, 2);
        int i = aje.U6;
        paint.setColor(aje.u0(i, this.K0));
        F(i);
        this.b = new pq2(this, context);
        ms1 ms1Var = new ms1(b, context, this);
        this.m1 = ms1Var;
        int i2 = this.v0;
        ms1Var.setPadding(i2, 0, i2, 0);
        this.b.addView(this.m1, nqh.e(-1, -1, yv7.D1));
        byte b3 = 9;
        this.A1 = new ub(b3, context, this);
        this.B1 = new ub(b3, context, this);
        iv4 iv4Var = new iv4(context, this.K0);
        this.w1 = iv4Var;
        iv4Var.setCloseButtonVisible(true);
        iv4Var.y = true;
        iv4Var.updateColors();
        String M0 = ki6.M0(2131745398, null);
        l7 l7Var = iv4Var.r;
        l7Var.setHint(M0);
        l7Var.addTextChangedListener(new mq2(this, b2));
        iv4Var.setVisibility(8);
        iv4 iv4Var2 = new iv4(context, this.K0);
        this.x1 = iv4Var2;
        iv4Var2.setCloseButtonVisible(true);
        iv4Var2.y = true;
        iv4Var2.updateColors();
        String M02 = ki6.M0(2131745398, null);
        l7 l7Var2 = iv4Var2.r;
        l7Var2.setHint(M02);
        l7Var2.addTextChangedListener(new mq2(this, b));
        iv4Var2.setVisibility(8);
        t4f t4fVar = new t4f(context, this.a, 0, false, new iq2(this, objArr4 == true ? 1 : 0), new jq2(this, objArr3 == true ? 1 : 0), null, this.K0);
        this.z1 = t4fVar;
        t4fVar.l(new eq2(this, b));
        t4fVar.setClipToPadding(false);
        t4fVar.setVisibility(8);
        t4fVar.z1();
        t4fVar.j3.r = false;
        t4fVar.setPadding(0, nm.M(52.0f) + nm.m, 0, nm.n);
        ul4 ul4Var = new ul4(eVar);
        this.y1 = ul4Var;
        ul4Var.setVisibility(8);
        ul4Var.setBackground(null);
        ul4Var.setChatPreviewDelegate(new gn7());
        ul4Var.setUiCallback(new i75((Object) this, (byte) 25));
        ul4Var.b.setClipToPadding(false);
        this.E1 = new View(getContext());
        Context context2 = getContext();
        wie wieVar = this.K0;
        br2 br2Var = new br2(context2, wieVar, new u41((FrameLayout) this.b, wieVar), this.a, j);
        this.F1 = br2Var;
        br2Var.h = new v37(this, eVar, objArr2 == true ? 1 : 0, (byte) 18);
        this.n1 = j;
        this.o1 = gj7.w1(this.a).O0(Long.valueOf(j));
        gj7.w1(this.a).P0(j);
        tub tubVar = this.o1;
        this.p1 = tubVar != null && tubVar.collapsed_in_dialogs;
        km4 km4Var = new km4(R.drawable.search_users_filled, 4, fj3.t(tubVar));
        km4Var.f = this.o1;
        km4Var.h = false;
        ArrayList arrayList2 = iv4Var.K;
        arrayList2.add(km4Var);
        iv4Var.N = arrayList2.size() - 1;
        iv4Var.f();
        p0(aje.u0(i, this.K0));
        this.u1 = new nq2(this, context, (byte) 1);
        this.t1 = new oq2(this, context);
        this.v1 = new nq2(this, context, (byte) 0);
        this.m1.setAdapter(new io2(this, b));
        iv4Var.setCloseButtonOnClickListener(new kq2(this, objArr == true ? 1 : 0));
        iv4Var2.setCloseButtonOnClickListener(new kq2(this, b));
        br2Var.d();
        gj7.w1(this.a).j3(0, j, true);
        n41.a((FrameLayout) this.b, new o00((byte) 6));
        ViewGroup viewGroup = this.b;
        jq2 jq2Var = new jq2(this, b);
        WeakHashMap weakHashMap = fef.a;
        xdf.i(viewGroup, jq2Var);
    }

    public final void A0(ArrayList arrayList, boolean z) {
        String str;
        int i = 0;
        if (!z) {
            arrayList.add(d3f.G(99, (int) (nm.q.y * 0.35f)));
            arrayList.add(d3f.G(0, nm.M(56.0f)));
        }
        if (this.J1 != null) {
            String lowerCase = (!z || (str = this.L1) == null) ? null : str.toLowerCase();
            ArrayList arrayList2 = this.J1;
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                tub tubVar = (tub) obj;
                if (!z || TextUtils.isEmpty(lowerCase)) {
                    arrayList.add(d3f.x(tubVar));
                } else {
                    String str2 = tubVar.title;
                    if (str2 != null && str2.toLowerCase().contains(lowerCase)) {
                        arrayList.add(d3f.x(tubVar));
                    }
                }
            }
        }
    }

    public final void B0(tub tubVar, long j, boolean z) {
        long j2 = -tubVar.id;
        boolean V = pe2.V(tubVar);
        if (pe2.T(tubVar)) {
            gj7.w1(this.a).d3(j2, j, false, z, new lq2(this, V, (byte) 0));
            return;
        }
        ze zeVar = new ze(3, null, getContext());
        zeVar.r(250L);
        gj7.w1(this.a).R(getContext(), -j2, null, new kp2(this, zeVar, j, z, (byte) 1), null);
    }

    @Override // dz0
    public final void C() {
        yv7.f(this.a).n(this, yv7.V);
        yv7.f(this.a).n(this, 2);
        super.C();
    }

    public final void C0(d3f d3fVar) {
        Object obj = d3fVar.H;
        if (obj instanceof tub) {
            tub tubVar = (tub) obj;
            if (!this.G1) {
                new fp2(getContext(), this.o1, -tubVar.id, new av1(this, tubVar, (byte) 12)).show();
            } else {
                this.H1.a(tubVar);
                dismiss();
            }
        }
    }

    @Override // kc4
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        if (i == 1) {
            float a = qkh.a(f);
            float V1 = nm.V1(0.9f, 1.0f, a);
            oq2 oq2Var = this.t1;
            oq2Var.a.setAlpha(a);
            oq2Var.a.setScaleX(V1);
            oq2Var.a.setScaleY(V1);
            oq2Var.a.setVisibility(a > 0.0f ? 0 : 8);
            float V12 = nm.V1(0.9f, 1.0f, f);
            iv4 iv4Var = this.w1;
            iv4Var.setAlpha(f);
            iv4Var.setScaleX(V12);
            iv4Var.setScaleY(V12);
            iv4Var.setVisibility(f > 0.0f ? 0 : 8);
            oq2Var.d.setAlpha(a);
            oq2Var.d.setVisibility(a > 0.0f ? 0 : 8);
            this.q1.setAlpha(a);
            this.q1.setScaleX(nm.V1(0.95f, 1.0f, a));
            this.q1.setScaleY(nm.V1(0.95f, 1.0f, a));
            this.q1.setVisibility(a > 0.0f ? 0 : 8);
            ul4 ul4Var = this.y1;
            ul4Var.setAlpha(f);
            ul4Var.setVisibility(f > 0.0f ? 0 : 8);
            this.b.invalidate();
            this.A1.invalidate();
        }
        if (i == 2) {
            float a2 = qkh.a(f);
            float V13 = nm.V1(0.9f, 1.0f, a2);
            nq2 nq2Var = this.v1;
            nq2Var.a.setAlpha(a2);
            nq2Var.a.setScaleX(V13);
            nq2Var.a.setScaleY(V13);
            nq2Var.a.setVisibility(a2 > 0.0f ? 0 : 8);
            float V14 = nm.V1(0.9f, 1.0f, f);
            iv4 iv4Var2 = this.x1;
            iv4Var2.setAlpha(f);
            iv4Var2.setScaleX(V14);
            iv4Var2.setScaleY(V14);
            iv4Var2.setVisibility(f > 0.0f ? 0 : 8);
            nq2Var.d.setAlpha(a2);
            nq2Var.d.setVisibility(a2 > 0.0f ? 0 : 8);
            if (!this.G1) {
                this.r1.setAlpha(a2);
                this.r1.setScaleX(nm.V1(0.95f, 1.0f, a2));
                this.r1.setScaleY(nm.V1(0.95f, 1.0f, a2));
                this.r1.setVisibility(a2 > 0.0f ? 0 : 8);
            }
            t4f t4fVar = this.z1;
            t4fVar.setAlpha(f);
            t4fVar.setVisibility(f > 0.0f ? 0 : 8);
            this.b.invalidate();
            this.B1.invalidate();
        }
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yv7.V;
        long j = this.n1;
        oq2 oq2Var = this.t1;
        if (i == i3) {
            if (((vub) objArr[0]).id == j) {
                oq2Var.d.j3.O(true);
            }
        } else if (i == 2) {
            Integer num = (Integer) objArr[0];
            int intValue = num.intValue();
            int i4 = gj7.A5;
            if ((intValue & TLObject.FLAG_13) == 0 && (num.intValue() & 2) == 0 && (num.intValue() & 8) == 0 && (num.intValue() & 16) == 0) {
                return;
            }
            tub O0 = gj7.w1(this.a).O0(Long.valueOf(j));
            this.o1 = O0;
            oq2Var.a.setTitle(fj3.l(O0));
            oq2Var.h.g(this.o1, oq2Var.n);
        }
    }

    @Override // ti3
    public final void k(xi3 xi3Var) {
        if (gj7.w1(this.a).S1().J(xi3Var.getDialogId())) {
            e eVar = this.s1;
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), xi3Var.getDialogId(), leb.a((kf9) xi3Var.getParent()));
        }
    }

    @Override // ti3
    public final boolean l() {
        return true;
    }

    @Override // dz0
    public final void m0() {
        Paint paint = this.I1;
        try {
            super.m0();
            int u0 = aje.u0(aje.U6, this.K0);
            if (paint.getColor() != u0) {
                p0(u0);
                paint.setColor(u0);
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // ti3
    public final void o(xi3 xi3Var) {
        TLRPC.TL_forumTopic g;
        if (xi3Var.getMessage() == null || (g = gj7.w1(this.a).m4.g(-xi3Var.getDialogId(), xa7.j2(this.a, xi3Var.getMessage().k, true, false))) == null) {
            return;
        }
        kt4.m(this.s1, -xi3Var.getDialogId(), g, 0);
    }

    @Override // dz0, android.app.Dialog
    public final void onBackPressed() {
        ms1 ms1Var = this.m1;
        if (ms1Var.getCurrentPosition() <= 0) {
            super.onBackPressed();
            return;
        }
        if (ms1Var.getCurrentPosition() == 2) {
            fo0 fo0Var = this.l1;
            if (fo0Var.f) {
                this.v1.d.i3.g1(1, this.N1.b);
                fo0Var.a(false, true);
                this.s0 = true;
                iv4 iv4Var = this.x1;
                nm.x1(iv4Var.r);
                iv4Var.r.clearFocus();
                return;
            }
        }
        ms1Var.E(0);
    }

    @Override // dz0
    public final boolean z() {
        if (this.k1.f || this.l1.f) {
            return false;
        }
        View currentView = this.m1.getCurrentView();
        if (currentView instanceof rq2) {
            return ((rq2) currentView).e;
        }
        return true;
    }

    public final boolean z0(d3f d3fVar) {
        Object obj = d3fVar.H;
        if (!(obj instanceof zp2)) {
            return false;
        }
        zp2 zp2Var = (zp2) obj;
        long j = zp2Var.a;
        tub O0 = gj7.w1(this.a).O0(Long.valueOf(-j));
        qzc b2 = gj7.w1(this.a).b2(Long.valueOf(j));
        e eVar = this.s1;
        if (b2 != null) {
            eVar.presentFragment(yv1.ra(b2.id));
            return true;
        }
        if (pe2.t0(O0) || pe2.j0(O0)) {
            eVar.presentFragment(yv1.ra(-O0.id));
            return true;
        }
        new up2(getContext(), O0, new zb2(this, zp2Var, (byte) 22)).show();
        return true;
    }

    @Override // ti3
    public final void r() {
    }

    @Override // ti3
    public final void u(xi3 xi3Var) {
    }

    @Override // ti3
    public final void v(xi3 xi3Var) {
    }

    @Override // kc4
    public final void a0(float f, int i) {
    }

    public tq2(e eVar, long j) {
        this(eVar, j, null, null);
    }
}
