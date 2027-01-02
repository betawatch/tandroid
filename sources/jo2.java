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
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jo2 extends ny0 implements fq7, s84, bg3 {
    public static final /* synthetic */ int O1 = 0;
    public final wb A1;
    public final wb B1;
    public final j45 C1;
    public final j45 D1;
    public final View E1;
    public final ro2 F1;
    public final boolean G1;
    public final j71 H1;
    public final Paint I1;
    public ArrayList J1;
    public String K1;
    public String L1;
    public wr5 M1;
    public wr5 N1;
    public final wn0 k1;
    public final wn0 l1;
    public final lr1 m1;
    public final long n1;
    public jlb o1;
    public boolean p1;
    public e61 q1;
    public e61 r1;
    public final e s1;
    public final eo2 t1;
    public final do2 u1;
    public final do2 v1;
    public final br4 w1;
    public final br4 x1;
    public final oh4 y1;
    public final ogf z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public jo2(e eVar, long j, ArrayList arrayList, j71 j71Var) {
        super(eVar.getResourceProvider(), eVar.getContext(), true, true);
        byte b = 1;
        q33 q33Var = q33.h;
        this.k1 = new wn0(1, this, q33Var, 350L, false);
        this.l1 = new wn0(2, this, q33Var, 350L, false);
        this.C1 = new j45(2);
        this.D1 = new j45(8);
        Paint paint = new Paint(1);
        this.I1 = paint;
        wr5 wr5Var = wr5.e;
        this.M1 = wr5Var;
        this.N1 = wr5Var;
        pm.T(getWindow());
        this.s1 = eVar;
        byte b2 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        this.G1 = arrayList != null;
        this.J1 = arrayList;
        this.H1 = j71Var;
        Context context = eVar.getContext();
        jq7.f(this.a).b(this, jq7.V);
        jq7.f(this.a).b(this, 2);
        int i = eve.U6;
        paint.setColor(eve.u0(i, this.K0));
        G(i);
        this.b = new fo2(this, context);
        lr1 lr1Var = new lr1(b, context, this);
        this.m1 = lr1Var;
        int i2 = this.v0;
        lr1Var.setPadding(i2, 0, i2, 0);
        this.b.addView(this.m1, f2i.e(-1, -1, jq7.D1));
        byte b3 = 10;
        this.A1 = new wb(b3, context, this);
        this.B1 = new wb(b3, context, this);
        br4 br4Var = new br4(context, this.K0);
        this.w1 = br4Var;
        br4Var.setCloseButtonVisible(true);
        br4Var.y = true;
        br4Var.updateColors();
        String M0 = md6.M0(2131745365, null);
        n7 n7Var = br4Var.r;
        n7Var.setHint(M0);
        n7Var.addTextChangedListener(new co2(this, b2));
        br4Var.setVisibility(8);
        br4 br4Var2 = new br4(context, this.K0);
        this.x1 = br4Var2;
        br4Var2.setCloseButtonVisible(true);
        br4Var2.y = true;
        br4Var2.updateColors();
        String M02 = md6.M0(2131745365, null);
        n7 n7Var2 = br4Var2.r;
        n7Var2.setHint(M02);
        n7Var2.addTextChangedListener(new co2(this, b));
        br4Var2.setVisibility(8);
        ogf ogfVar = new ogf(context, this.a, 0, false, new yn2(this, objArr4 == true ? 1 : 0), new zn2(this, objArr3 == true ? 1 : 0), null, this.K0);
        this.z1 = ogfVar;
        ogfVar.l(new un2(this, b));
        ogfVar.setClipToPadding(false);
        ogfVar.setVisibility(8);
        ogfVar.z1();
        ogfVar.j3.r = false;
        ogfVar.setPadding(0, pm.M(52.0f) + pm.m, 0, pm.n);
        oh4 oh4Var = new oh4(eVar);
        this.y1 = oh4Var;
        oh4Var.setVisibility(8);
        oh4Var.setBackground(null);
        oh4Var.setChatPreviewDelegate(new qh7((byte) 16));
        oh4Var.setUiCallback(new t25(this));
        oh4Var.b.setClipToPadding(false);
        this.E1 = new View(getContext());
        Context context2 = getContext();
        ave aveVar = this.K0;
        ro2 ro2Var = new ro2(context2, aveVar, new d41((FrameLayout) this.b, aveVar), this.a, j);
        this.F1 = ro2Var;
        ro2Var.h = new xy6(this, eVar, objArr2 == true ? 1 : 0, (byte) 21);
        this.n1 = j;
        this.o1 = rd7.w1(this.a).O0(Long.valueOf(j));
        rd7.w1(this.a).P0(j);
        jlb jlbVar = this.o1;
        this.p1 = jlbVar != null && jlbVar.collapsed_in_dialogs;
        ei4 ei4Var = new ei4(R.drawable.search_users_filled, 4, pth.t(jlbVar));
        ei4Var.f = this.o1;
        ei4Var.h = false;
        ArrayList arrayList2 = br4Var.K;
        arrayList2.add(ei4Var);
        br4Var.N = arrayList2.size() - 1;
        br4Var.f();
        p0(eve.u0(i, this.K0));
        this.u1 = new do2(this, context, (byte) 1);
        this.t1 = new eo2(this, context);
        this.v1 = new do2(this, context, (byte) 0);
        this.m1.setAdapter(new zl2(this, b));
        br4Var.setCloseButtonOnClickListener(new ao2(this, objArr == true ? 1 : 0));
        br4Var2.setCloseButtonOnClickListener(new ao2(this, b));
        ro2Var.d();
        rd7.w1(this.a).h3(0, j, true);
        w31.a((FrameLayout) this.b, new j00((byte) 6));
        ViewGroup viewGroup = this.b;
        zn2 zn2Var = new zn2(this, b);
        WeakHashMap weakHashMap = eqf.a;
        wpf.i(viewGroup, zn2Var);
    }

    public final void A0(ArrayList arrayList, boolean z) {
        String str;
        int i = 0;
        if (!z) {
            arrayList.add(zef.G(99, (int) (pm.q.y * 0.35f)));
            arrayList.add(zef.G(0, pm.M(56.0f)));
        }
        if (this.J1 != null) {
            String lowerCase = (!z || (str = this.L1) == null) ? null : str.toLowerCase();
            ArrayList arrayList2 = this.J1;
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                jlb jlbVar = (jlb) obj;
                if (!z || TextUtils.isEmpty(lowerCase)) {
                    arrayList.add(zef.x(jlbVar));
                } else {
                    String str2 = jlbVar.title;
                    if (str2 != null && str2.toLowerCase().contains(lowerCase)) {
                        arrayList.add(zef.x(jlbVar));
                    }
                }
            }
        }
    }

    public final void B0(jlb jlbVar, long j, boolean z) {
        long j2 = -jlbVar.id;
        boolean V = lc2.V(jlbVar);
        if (lc2.T(jlbVar)) {
            rd7.w1(this.a).b3(j2, j, false, z, new bo2(this, V, (byte) 0));
            return;
        }
        bf bfVar = new bf(3, null, getContext());
        bfVar.r(250L);
        rd7.w1(this.a).R(getContext(), -j2, null, new bn2(this, bfVar, j, z, (byte) 1), null);
    }

    @Override // ny0
    public final void C() {
        jq7.f(this.a).n(this, jq7.V);
        jq7.f(this.a).n(this, 2);
        super.C();
    }

    public final void C0(zef zefVar) {
        Object obj = zefVar.H;
        if (obj instanceof jlb) {
            jlb jlbVar = (jlb) obj;
            if (!this.G1) {
                new wm2(getContext(), this.o1, -jlbVar.id, new aw1(this, jlbVar, (byte) 11)).show();
            } else {
                this.H1.a(jlbVar);
                dismiss();
            }
        }
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        if (i == 1) {
            float a = twh.a(f);
            float V1 = pm.V1(0.9f, 1.0f, a);
            eo2 eo2Var = this.t1;
            eo2Var.a.setAlpha(a);
            eo2Var.a.setScaleX(V1);
            eo2Var.a.setScaleY(V1);
            eo2Var.a.setVisibility(a > 0.0f ? 0 : 8);
            float V12 = pm.V1(0.9f, 1.0f, f);
            br4 br4Var = this.w1;
            br4Var.setAlpha(f);
            br4Var.setScaleX(V12);
            br4Var.setScaleY(V12);
            br4Var.setVisibility(f > 0.0f ? 0 : 8);
            eo2Var.d.setAlpha(a);
            eo2Var.d.setVisibility(a > 0.0f ? 0 : 8);
            this.q1.setAlpha(a);
            this.q1.setScaleX(pm.V1(0.95f, 1.0f, a));
            this.q1.setScaleY(pm.V1(0.95f, 1.0f, a));
            this.q1.setVisibility(a > 0.0f ? 0 : 8);
            oh4 oh4Var = this.y1;
            oh4Var.setAlpha(f);
            oh4Var.setVisibility(f > 0.0f ? 0 : 8);
            this.b.invalidate();
            this.A1.invalidate();
        }
        if (i == 2) {
            float a2 = twh.a(f);
            float V13 = pm.V1(0.9f, 1.0f, a2);
            do2 do2Var = this.v1;
            do2Var.a.setAlpha(a2);
            do2Var.a.setScaleX(V13);
            do2Var.a.setScaleY(V13);
            do2Var.a.setVisibility(a2 > 0.0f ? 0 : 8);
            float V14 = pm.V1(0.9f, 1.0f, f);
            br4 br4Var2 = this.x1;
            br4Var2.setAlpha(f);
            br4Var2.setScaleX(V14);
            br4Var2.setScaleY(V14);
            br4Var2.setVisibility(f > 0.0f ? 0 : 8);
            do2Var.d.setAlpha(a2);
            do2Var.d.setVisibility(a2 > 0.0f ? 0 : 8);
            if (!this.G1) {
                this.r1.setAlpha(a2);
                this.r1.setScaleX(pm.V1(0.95f, 1.0f, a2));
                this.r1.setScaleY(pm.V1(0.95f, 1.0f, a2));
                this.r1.setVisibility(a2 > 0.0f ? 0 : 8);
            }
            ogf ogfVar = this.z1;
            ogfVar.setAlpha(f);
            ogfVar.setVisibility(f > 0.0f ? 0 : 8);
            this.b.invalidate();
            this.B1.invalidate();
        }
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = jq7.V;
        long j = this.n1;
        eo2 eo2Var = this.t1;
        if (i == i3) {
            if (((nlb) objArr[0]).id == j) {
                eo2Var.d.j3.O(true);
            }
        } else if (i == 2) {
            Integer num = (Integer) objArr[0];
            int intValue = num.intValue();
            int i4 = rd7.A5;
            if ((intValue & TLObject.FLAG_13) == 0 && (num.intValue() & 2) == 0 && (num.intValue() & 8) == 0 && (num.intValue() & 16) == 0) {
                return;
            }
            jlb O0 = rd7.w1(this.a).O0(Long.valueOf(j));
            this.o1 = O0;
            eo2Var.a.setTitle(pth.l(O0));
            eo2Var.h.h(this.o1, eo2Var.n);
        }
    }

    @Override // bg3
    public final void k(fg3 fg3Var) {
        if (rd7.w1(this.a).S1().J(fg3Var.getDialogId())) {
            e eVar = this.s1;
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), fg3Var.getDialogId(), w3b.a((a89) fg3Var.getParent()));
        }
    }

    @Override // bg3
    public final boolean l() {
        return true;
    }

    @Override // ny0
    public final void m0() {
        Paint paint = this.I1;
        try {
            super.m0();
            int u0 = eve.u0(eve.U6, this.K0);
            if (paint.getColor() != u0) {
                p0(u0);
                paint.setColor(u0);
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // bg3
    public final void n(fg3 fg3Var) {
        xvb g;
        if (fg3Var.getMessage() == null || (g = rd7.w1(this.a).m4.g(-fg3Var.getDialogId(), n57.j2(this.a, fg3Var.getMessage().k, true, false))) == null) {
            return;
        }
        dp4.m(this.s1, -fg3Var.getDialogId(), g, 0);
    }

    @Override // ny0, android.app.Dialog
    public final void onBackPressed() {
        lr1 lr1Var = this.m1;
        if (lr1Var.getCurrentPosition() <= 0) {
            super.onBackPressed();
            return;
        }
        if (lr1Var.getCurrentPosition() == 2) {
            wn0 wn0Var = this.l1;
            if (wn0Var.f) {
                this.v1.d.i3.g1(1, this.N1.b);
                wn0Var.a(false, true);
                this.s0 = true;
                br4 br4Var = this.x1;
                pm.x1(br4Var.r);
                br4Var.r.clearFocus();
                return;
            }
        }
        lr1Var.E(0);
    }

    @Override // ny0
    public final boolean z() {
        if (this.k1.f || this.l1.f) {
            return false;
        }
        View currentView = this.m1.getCurrentView();
        if (currentView instanceof ho2) {
            return ((ho2) currentView).e;
        }
        return true;
    }

    public final boolean z0(zef zefVar) {
        Object obj = zefVar.H;
        if (!(obj instanceof pn2)) {
            return false;
        }
        pn2 pn2Var = (pn2) obj;
        long j = pn2Var.a;
        jlb O0 = rd7.w1(this.a).O0(Long.valueOf(-j));
        w8d b2 = rd7.w1(this.a).b2(Long.valueOf(j));
        e eVar = this.s1;
        if (b2 != null) {
            eVar.presentFragment(ku1.ra(b2.id));
            return true;
        }
        if (lc2.t0(O0) || lc2.j0(O0)) {
            eVar.presentFragment(ku1.ra(-O0.id));
            return true;
        }
        new ln2(getContext(), O0, new x92(this, pn2Var, (byte) 22)).show();
        return true;
    }

    @Override // bg3
    public final void r() {
    }

    @Override // bg3
    public final void u(fg3 fg3Var) {
    }

    @Override // bg3
    public final void v(fg3 fg3Var) {
    }

    @Override // s84
    public final void f0(float f, int i) {
    }

    public jo2(e eVar, long j) {
        this(eVar, j, null, null);
    }
}
