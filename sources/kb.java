// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class kb extends d01 {
    public f8f R1;
    public pwb S1;
    public ArrayList T1;
    public sp6 U1;
    public final boolean V1;
    public final ys0 W1;
    public boolean X1;
    public boolean Y1;
    public boolean Z1;
    public tg1 a2;
    public int b2;

    public kb(e eVar, pwb pwbVar, sp6 sp6Var, boolean z) {
        super(eVar.getContext(), eVar, false, true, 2, eVar.getResourceProvider());
        this.S1 = new pwb();
        this.X1 = false;
        this.Y1 = false;
        this.Z1 = false;
        this.t1 = 0.35f;
        D();
        int i = yle.c5;
        int u0 = yle.u0(i, this.K0);
        this.b2 = u0;
        p0(u0);
        P0();
        this.w1 = true;
        pwb pwbVar2 = this.S1;
        if (pwbVar != null) {
            pwbVar2.join = pwbVar.join;
            pwbVar2.leave = pwbVar.leave;
            pwbVar2.edit_rank = pwbVar.edit_rank;
            pwbVar2.invite = pwbVar.invite;
            pwbVar2.ban = pwbVar.ban;
            pwbVar2.unban = pwbVar.unban;
            pwbVar2.kick = pwbVar.kick;
            pwbVar2.unkick = pwbVar.unkick;
            pwbVar2.promote = pwbVar.promote;
            pwbVar2.demote = pwbVar.demote;
            pwbVar2.info = pwbVar.info;
            pwbVar2.settings = pwbVar.settings;
            pwbVar2.pinned = pwbVar.pinned;
            pwbVar2.edit = pwbVar.edit;
            pwbVar2.delete = pwbVar.delete;
            pwbVar2.group_call = pwbVar.group_call;
            pwbVar2.invites = pwbVar.invites;
        } else {
            pwbVar2.join = true;
            pwbVar2.leave = true;
            pwbVar2.edit_rank = true;
            pwbVar2.invite = true;
            pwbVar2.ban = true;
            pwbVar2.unban = true;
            pwbVar2.kick = true;
            pwbVar2.unkick = true;
            pwbVar2.promote = true;
            pwbVar2.demote = true;
            pwbVar2.info = true;
            pwbVar2.settings = true;
            pwbVar2.pinned = true;
            pwbVar2.edit = true;
            pwbVar2.delete = true;
            pwbVar2.group_call = true;
            pwbVar2.invites = true;
        }
        if (sp6Var != null) {
            this.U1 = sp6Var.clone();
        }
        this.V1 = z;
        this.R1.O(false);
        re3 re3Var = new re3();
        re3Var.m = false;
        re3Var.C = false;
        re3Var.o(i63.h);
        re3Var.n(350L);
        this.m1.setItemAnimator(re3Var);
        this.m1.setOnItemClickListener(new l0(this, (byte) 5));
        ys0 ys0Var = new ys0(getContext(), this.K0, (ch9) null);
        this.W1 = ys0Var;
        ys0Var.setClickable(true);
        ys0Var.setOrientation(1);
        ys0Var.setPadding(nm.M(10.0f), nm.M(10.0f), nm.M(10.0f), nm.M(10.0f));
        ane.h(i, this.K0, ys0Var);
        w61 w61Var = new w61(this.K0, getContext(), true);
        w61Var.f();
        w61Var.i(fj6.M0(2131750926, null), false, true);
        w61Var.setOnClickListener(new j1(this, (byte) 6));
        ys0Var.addView(w61Var, euh.r(-1, 48, 87));
        ViewGroup viewGroup = this.b;
        int i2 = this.v0;
        viewGroup.addView(ys0Var, euh.f(-2.0f, -1, 87, i2, 0, i2, 0));
        ch9 ch9Var = this.m1;
        int i3 = this.v0;
        ch9Var.setPadding(i3, 0, i3, nm.M(68.0f));
        this.m1.z1();
    }

    @Override // d01
    public final bh9 C0(ch9 ch9Var) {
        f8f f8fVar = new f8f(ch9Var, getContext(), this.a, 0, true, new d(this, (byte) 6), this.K0);
        this.R1 = f8fVar;
        return f8fVar;
    }

    @Override // d01
    public final CharSequence F0() {
        return fj6.M0(2131751002, null);
    }

    public final String U0(int i) {
        pwb pwbVar = this.S1;
        if (i == 0) {
            StringBuilder sb = new StringBuilder();
            int i2 = (pwbVar.promote || pwbVar.demote) ? 1 : 0;
            boolean z = this.V1;
            sb.append(i2 + ((z && (pwbVar.kick || pwbVar.ban || pwbVar.unkick || pwbVar.unban)) ? 1 : 0) + ((pwbVar.invite || pwbVar.join) ? 1 : 0) + (pwbVar.leave ? 1 : 0) + (pwbVar.edit_rank ? 1 : 0));
            sb.append("/");
            sb.append(z ? 5 : 3);
            return sb.toString();
        }
        if (i != 1) {
            return ((pwbVar.delete ? 1 : 0) + (pwbVar.edit ? 1 : 0) + (pwbVar.pinned ? 1 : 0)) + "/3";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(((pwbVar.info || pwbVar.settings) ? 1 : 0) + (pwbVar.invites ? 1 : 0) + (pwbVar.group_call ? 1 : 0));
        sb2.append("/3");
        return sb2.toString();
    }

    public final void V0(ArrayList arrayList) {
        this.T1 = arrayList;
        if (arrayList != null && this.U1 == null) {
            this.U1 = new sp6();
            ArrayList arrayList2 = this.T1;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                long n = gj3.n(((TLRPC.ChannelParticipant) obj).peer);
                this.U1.k(n, mk7.w1(this.a).b2(Long.valueOf(n)));
            }
        }
        f8f f8fVar = this.R1;
        if (f8fVar != null) {
            f8fVar.O(true);
        }
    }

    @Override // dz0
    public final void k0(float f) {
        super.k0(f);
        this.W1.setTranslationY(-f);
    }

    @Override // dz0
    public final void m0() {
        try {
            super.m0();
            int u0 = yle.u0(yle.c5, this.K0);
            if (u0 != this.b2) {
                this.b2 = u0;
                p0(u0);
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // d01, dz0
    public final boolean z() {
        return !this.m1.canScrollVertically(-1);
    }
}
