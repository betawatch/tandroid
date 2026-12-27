// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class mb extends e11 {
    public wde R1;
    public z1c S1;
    public ArrayList T1;
    public fv6 U1;
    public final boolean V1;
    public final vt0 W1;
    public boolean X1;
    public boolean Y1;
    public boolean Z1;
    public ai1 a2;
    public int b2;

    public mb(e eVar, z1c z1cVar, fv6 fv6Var, boolean z) {
        super(eVar.getContext(), eVar, false, true, 2, eVar.getResourceProvider());
        this.S1 = new z1c();
        this.X1 = false;
        this.Y1 = false;
        this.Z1 = false;
        this.t1 = 0.35f;
        D();
        int i = ord.c5;
        int u0 = ord.u0(i, this.K0);
        this.b2 = u0;
        p0(u0);
        P0();
        this.w1 = true;
        z1c z1cVar2 = this.S1;
        if (z1cVar != null) {
            z1cVar2.join = z1cVar.join;
            z1cVar2.leave = z1cVar.leave;
            z1cVar2.edit_rank = z1cVar.edit_rank;
            z1cVar2.invite = z1cVar.invite;
            z1cVar2.ban = z1cVar.ban;
            z1cVar2.unban = z1cVar.unban;
            z1cVar2.kick = z1cVar.kick;
            z1cVar2.unkick = z1cVar.unkick;
            z1cVar2.promote = z1cVar.promote;
            z1cVar2.demote = z1cVar.demote;
            z1cVar2.info = z1cVar.info;
            z1cVar2.settings = z1cVar.settings;
            z1cVar2.pinned = z1cVar.pinned;
            z1cVar2.edit = z1cVar.edit;
            z1cVar2.delete = z1cVar.delete;
            z1cVar2.group_call = z1cVar.group_call;
            z1cVar2.invites = z1cVar.invites;
        } else {
            z1cVar2.join = true;
            z1cVar2.leave = true;
            z1cVar2.edit_rank = true;
            z1cVar2.invite = true;
            z1cVar2.ban = true;
            z1cVar2.unban = true;
            z1cVar2.kick = true;
            z1cVar2.unkick = true;
            z1cVar2.promote = true;
            z1cVar2.demote = true;
            z1cVar2.info = true;
            z1cVar2.settings = true;
            z1cVar2.pinned = true;
            z1cVar2.edit = true;
            z1cVar2.delete = true;
            z1cVar2.group_call = true;
            z1cVar2.invites = true;
        }
        if (fv6Var != null) {
            this.U1 = fv6Var.clone();
        }
        this.V1 = z;
        this.R1.O(false);
        lh3 lh3Var = new lh3();
        lh3Var.m = false;
        lh3Var.C = false;
        lh3Var.o(d93.h);
        lh3Var.n(350L);
        this.m1.setItemAnimator(lh3Var);
        this.m1.setOnItemClickListener(new l0(this, (byte) 5));
        vt0 vt0Var = new vt0(getContext(), this.K0, (oo9) null);
        this.W1 = vt0Var;
        vt0Var.setClickable(true);
        vt0Var.setOrientation(1);
        vt0Var.setPadding(an.M(10.0f), an.M(10.0f), an.M(10.0f), an.M(10.0f));
        qsd.h(i, this.K0, vt0Var);
        z71 z71Var = new z71(this.K0, getContext(), true);
        z71Var.f();
        z71Var.i(qo6.M0(2131750926, null), false, true);
        z71Var.setOnClickListener(new j1(this, (byte) 6));
        vt0Var.addView(z71Var, tzg.r(-1, 48, 87));
        ViewGroup viewGroup = this.b;
        int i2 = this.v0;
        viewGroup.addView(vt0Var, tzg.f(-2.0f, -1, 87, i2, 0, i2, 0));
        oo9 oo9Var = this.m1;
        int i3 = this.v0;
        oo9Var.setPadding(i3, 0, i3, an.M(68.0f));
        this.m1.z1();
    }

    @Override // e11
    public final no9 C0(oo9 oo9Var) {
        wde wdeVar = new wde(oo9Var, getContext(), this.a, 0, true, new d(this, (byte) 6), this.K0);
        this.R1 = wdeVar;
        return wdeVar;
    }

    @Override // e11
    public final CharSequence F0() {
        return qo6.M0(2131751002, null);
    }

    public final String U0(int i) {
        z1c z1cVar = this.S1;
        if (i == 0) {
            StringBuilder sb = new StringBuilder();
            int i2 = (z1cVar.promote || z1cVar.demote) ? 1 : 0;
            boolean z = this.V1;
            sb.append(i2 + ((z && (z1cVar.kick || z1cVar.ban || z1cVar.unkick || z1cVar.unban)) ? 1 : 0) + ((z1cVar.invite || z1cVar.join) ? 1 : 0) + (z1cVar.leave ? 1 : 0) + (z1cVar.edit_rank ? 1 : 0));
            sb.append("/");
            sb.append(z ? 5 : 3);
            return sb.toString();
        }
        if (i != 1) {
            return ((z1cVar.delete ? 1 : 0) + (z1cVar.edit ? 1 : 0) + (z1cVar.pinned ? 1 : 0)) + "/3";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(((z1cVar.info || z1cVar.settings) ? 1 : 0) + (z1cVar.invites ? 1 : 0) + (z1cVar.group_call ? 1 : 0));
        sb2.append("/3");
        return sb2.toString();
    }

    public final void V0(ArrayList arrayList) {
        this.T1 = arrayList;
        if (arrayList != null && this.U1 == null) {
            this.U1 = new fv6();
            ArrayList arrayList2 = this.T1;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                long n = dm3.n(((TLRPC.ChannelParticipant) obj).peer);
                this.U1.k(n, kq7.w1(this.a).b2(Long.valueOf(n)));
            }
        }
        wde wdeVar = this.R1;
        if (wdeVar != null) {
            wdeVar.O(true);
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
            int u0 = ord.u0(ord.c5, this.K0);
            if (u0 != this.b2) {
                this.b2 = u0;
                p0(u0);
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // e11, d01
    public final boolean z() {
        return !this.m1.canScrollVertically(-1);
    }
}
