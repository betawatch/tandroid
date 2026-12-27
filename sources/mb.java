// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class mb extends e11 {
    public kce R1;
    public s0c S1;
    public ArrayList T1;
    public dv6 U1;
    public final boolean V1;
    public final vt0 W1;
    public boolean X1;
    public boolean Y1;
    public boolean Z1;
    public zh1 a2;
    public int b2;

    public mb(e eVar, s0c s0cVar, dv6 dv6Var, boolean z) {
        super(eVar.getContext(), eVar, false, true, 2, eVar.getResourceProvider());
        this.S1 = new s0c();
        this.X1 = false;
        this.Y1 = false;
        this.Z1 = false;
        this.t1 = 0.35f;
        D();
        int i = fqd.c5;
        int u0 = fqd.u0(i, this.K0);
        this.b2 = u0;
        p0(u0);
        P0();
        this.w1 = true;
        s0c s0cVar2 = this.S1;
        if (s0cVar != null) {
            s0cVar2.join = s0cVar.join;
            s0cVar2.leave = s0cVar.leave;
            s0cVar2.edit_rank = s0cVar.edit_rank;
            s0cVar2.invite = s0cVar.invite;
            s0cVar2.ban = s0cVar.ban;
            s0cVar2.unban = s0cVar.unban;
            s0cVar2.kick = s0cVar.kick;
            s0cVar2.unkick = s0cVar.unkick;
            s0cVar2.promote = s0cVar.promote;
            s0cVar2.demote = s0cVar.demote;
            s0cVar2.info = s0cVar.info;
            s0cVar2.settings = s0cVar.settings;
            s0cVar2.pinned = s0cVar.pinned;
            s0cVar2.edit = s0cVar.edit;
            s0cVar2.delete = s0cVar.delete;
            s0cVar2.group_call = s0cVar.group_call;
            s0cVar2.invites = s0cVar.invites;
        } else {
            s0cVar2.join = true;
            s0cVar2.leave = true;
            s0cVar2.edit_rank = true;
            s0cVar2.invite = true;
            s0cVar2.ban = true;
            s0cVar2.unban = true;
            s0cVar2.kick = true;
            s0cVar2.unkick = true;
            s0cVar2.promote = true;
            s0cVar2.demote = true;
            s0cVar2.info = true;
            s0cVar2.settings = true;
            s0cVar2.pinned = true;
            s0cVar2.edit = true;
            s0cVar2.delete = true;
            s0cVar2.group_call = true;
            s0cVar2.invites = true;
        }
        if (dv6Var != null) {
            this.U1 = dv6Var.clone();
        }
        this.V1 = z;
        this.R1.O(false);
        kh3 kh3Var = new kh3();
        kh3Var.m = false;
        kh3Var.C = false;
        kh3Var.o(c93.h);
        kh3Var.n(350L);
        this.m1.setItemAnimator(kh3Var);
        this.m1.setOnItemClickListener(new l0(this, (byte) 5));
        vt0 vt0Var = new vt0(getContext(), this.K0, (pn9) null);
        this.W1 = vt0Var;
        vt0Var.setClickable(true);
        vt0Var.setOrientation(1);
        vt0Var.setPadding(an.M(10.0f), an.M(10.0f), an.M(10.0f), an.M(10.0f));
        hrd.h(i, this.K0, vt0Var);
        y71 y71Var = new y71(this.K0, getContext(), true);
        y71Var.f();
        y71Var.i(oo6.M0(2131750926, null), false, true);
        y71Var.setOnClickListener(new j1(this, (byte) 6));
        vt0Var.addView(y71Var, hyg.r(-1, 48, 87));
        ViewGroup viewGroup = this.b;
        int i2 = this.v0;
        viewGroup.addView(vt0Var, hyg.f(-2.0f, -1, 87, i2, 0, i2, 0));
        pn9 pn9Var = this.m1;
        int i3 = this.v0;
        pn9Var.setPadding(i3, 0, i3, an.M(68.0f));
        this.m1.z1();
    }

    @Override // e11
    public final on9 C0(pn9 pn9Var) {
        kce kceVar = new kce(pn9Var, getContext(), this.a, 0, true, new d(this, (byte) 6), this.K0);
        this.R1 = kceVar;
        return kceVar;
    }

    @Override // e11
    public final CharSequence F0() {
        return oo6.M0(2131751002, null);
    }

    public final String U0(int i) {
        s0c s0cVar = this.S1;
        if (i == 0) {
            StringBuilder sb = new StringBuilder();
            int i2 = (s0cVar.promote || s0cVar.demote) ? 1 : 0;
            boolean z = this.V1;
            sb.append(i2 + ((z && (s0cVar.kick || s0cVar.ban || s0cVar.unkick || s0cVar.unban)) ? 1 : 0) + ((s0cVar.invite || s0cVar.join) ? 1 : 0) + (s0cVar.leave ? 1 : 0) + (s0cVar.edit_rank ? 1 : 0));
            sb.append("/");
            sb.append(z ? 5 : 3);
            return sb.toString();
        }
        if (i != 1) {
            return ((s0cVar.delete ? 1 : 0) + (s0cVar.edit ? 1 : 0) + (s0cVar.pinned ? 1 : 0)) + "/3";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(((s0cVar.info || s0cVar.settings) ? 1 : 0) + (s0cVar.invites ? 1 : 0) + (s0cVar.group_call ? 1 : 0));
        sb2.append("/3");
        return sb2.toString();
    }

    public final void V0(ArrayList arrayList) {
        this.T1 = arrayList;
        if (arrayList != null && this.U1 == null) {
            this.U1 = new dv6();
            ArrayList arrayList2 = this.T1;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                long n = cm3.n(((TLRPC.ChannelParticipant) obj).peer);
                this.U1.k(n, wp7.w1(this.a).b2(Long.valueOf(n)));
            }
        }
        kce kceVar = this.R1;
        if (kceVar != null) {
            kceVar.O(true);
        }
    }

    @Override // d01
    public final void k0(float f) {
        super.k0(f);
        this.W1.setTranslationY(-f);
    }

    @Override // d01
    public final void m0() {
        try {
            super.m0();
            int u0 = fqd.u0(fqd.c5, this.K0);
            if (u0 != this.b2) {
                this.b2 = u0;
                p0(u0);
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // e11, d01
    public final boolean z() {
        return !this.m1.canScrollVertically(-1);
    }
}
