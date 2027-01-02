// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class mb extends nz0 {
    public jgf R1;
    public vkb S1;
    public ArrayList T1;
    public xj6 U1;
    public final boolean V1;
    public final ls0 W1;
    public boolean X1;
    public boolean Y1;
    public boolean Z1;
    public xf1 a2;
    public int b2;

    public mb(e eVar, vkb vkbVar, xj6 xj6Var, boolean z) {
        super(eVar.getContext(), eVar, false, true, 2, eVar.getResourceProvider());
        this.S1 = new vkb();
        this.X1 = false;
        this.Y1 = false;
        this.Z1 = false;
        this.t1 = 0.35f;
        D();
        int i = eve.c5;
        int u0 = eve.u0(i, this.K0);
        this.b2 = u0;
        p0(u0);
        P0();
        this.w1 = true;
        vkb vkbVar2 = this.S1;
        if (vkbVar != null) {
            vkbVar2.join = vkbVar.join;
            vkbVar2.leave = vkbVar.leave;
            vkbVar2.edit_rank = vkbVar.edit_rank;
            vkbVar2.invite = vkbVar.invite;
            vkbVar2.ban = vkbVar.ban;
            vkbVar2.unban = vkbVar.unban;
            vkbVar2.kick = vkbVar.kick;
            vkbVar2.unkick = vkbVar.unkick;
            vkbVar2.promote = vkbVar.promote;
            vkbVar2.demote = vkbVar.demote;
            vkbVar2.info = vkbVar.info;
            vkbVar2.settings = vkbVar.settings;
            vkbVar2.pinned = vkbVar.pinned;
            vkbVar2.edit = vkbVar.edit;
            vkbVar2.delete = vkbVar.delete;
            vkbVar2.group_call = vkbVar.group_call;
            vkbVar2.invites = vkbVar.invites;
        } else {
            vkbVar2.join = true;
            vkbVar2.leave = true;
            vkbVar2.edit_rank = true;
            vkbVar2.invite = true;
            vkbVar2.ban = true;
            vkbVar2.unban = true;
            vkbVar2.kick = true;
            vkbVar2.unkick = true;
            vkbVar2.promote = true;
            vkbVar2.demote = true;
            vkbVar2.info = true;
            vkbVar2.settings = true;
            vkbVar2.pinned = true;
            vkbVar2.edit = true;
            vkbVar2.delete = true;
            vkbVar2.group_call = true;
            vkbVar2.invites = true;
        }
        if (xj6Var != null) {
            this.U1 = xj6Var.clone();
        }
        this.V1 = z;
        this.R1.O(false);
        wb3 wb3Var = new wb3();
        wb3Var.m = false;
        wb3Var.C = false;
        wb3Var.o(q33.h);
        wb3Var.n(350L);
        this.m1.setItemAnimator(wb3Var);
        this.m1.setOnItemClickListener(new l0(this, (byte) 5));
        ls0 ls0Var = new ls0(getContext(), this.K0, (a89) null);
        this.W1 = ls0Var;
        ls0Var.setClickable(true);
        ls0Var.setOrientation(1);
        ls0Var.setPadding(pm.M(10.0f), pm.M(10.0f), pm.M(10.0f), pm.M(10.0f));
        fwe.h(i, this.K0, ls0Var);
        e61 e61Var = new e61(this.K0, getContext(), true);
        e61Var.f();
        e61Var.i(md6.M0(2131750926, null), false, true);
        e61Var.setOnClickListener(new j1(this, (byte) 6));
        ls0Var.addView(e61Var, f2i.r(-1, 48, 87));
        ViewGroup viewGroup = this.b;
        int i2 = this.v0;
        viewGroup.addView(ls0Var, f2i.f(-2.0f, -1, 87, i2, 0, i2, 0));
        a89 a89Var = this.m1;
        int i3 = this.v0;
        a89Var.setPadding(i3, 0, i3, pm.M(68.0f));
        this.m1.z1();
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        jgf jgfVar = new jgf(a89Var, getContext(), this.a, 0, true, new d(this, (byte) 6), this.K0);
        this.R1 = jgfVar;
        return jgfVar;
    }

    @Override // nz0
    public final CharSequence F0() {
        return md6.M0(2131751002, null);
    }

    public final String U0(int i) {
        vkb vkbVar = this.S1;
        if (i == 0) {
            StringBuilder sb = new StringBuilder();
            int i2 = (vkbVar.promote || vkbVar.demote) ? 1 : 0;
            boolean z = this.V1;
            sb.append(i2 + ((z && (vkbVar.kick || vkbVar.ban || vkbVar.unkick || vkbVar.unban)) ? 1 : 0) + ((vkbVar.invite || vkbVar.join) ? 1 : 0) + (vkbVar.leave ? 1 : 0) + (vkbVar.edit_rank ? 1 : 0));
            sb.append("/");
            sb.append(z ? 5 : 3);
            return sb.toString();
        }
        if (i != 1) {
            return ((vkbVar.delete ? 1 : 0) + (vkbVar.edit ? 1 : 0) + (vkbVar.pinned ? 1 : 0)) + "/3";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(((vkbVar.info || vkbVar.settings) ? 1 : 0) + (vkbVar.invites ? 1 : 0) + (vkbVar.group_call ? 1 : 0));
        sb2.append("/3");
        return sb2.toString();
    }

    public final void V0(ArrayList arrayList) {
        this.T1 = arrayList;
        if (arrayList != null && this.U1 == null) {
            this.U1 = new xj6();
            ArrayList arrayList2 = this.T1;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                long n = pth.n(((TLRPC.ChannelParticipant) obj).peer);
                this.U1.k(n, rd7.w1(this.a).b2(Long.valueOf(n)));
            }
        }
        jgf jgfVar = this.R1;
        if (jgfVar != null) {
            jgfVar.O(true);
        }
    }

    @Override // ny0
    public final void k0(float f) {
        super.k0(f);
        this.W1.setTranslationY(-f);
    }

    @Override // ny0
    public final void m0() {
        try {
            super.m0();
            int u0 = eve.u0(eve.c5, this.K0);
            if (u0 != this.b2) {
                this.b2 = u0;
                p0(u0);
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // nz0, ny0
    public final boolean z() {
        return !this.m1.canScrollVertically(-1);
    }
}
