// default package

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class kb extends d01 {
    public o4f R1;
    public hub S1;
    public ArrayList T1;
    public xo6 U1;
    public final boolean V1;
    public final ys0 W1;
    public boolean X1;
    public boolean Y1;
    public boolean Z1;
    public sg1 a2;
    public int b2;

    public kb(e eVar, hub hubVar, xo6 xo6Var, boolean z) {
        super(eVar.getContext(), eVar, false, true, 2, eVar.getResourceProvider());
        this.S1 = new hub();
        this.X1 = false;
        this.Y1 = false;
        this.Z1 = false;
        this.t1 = 0.35f;
        D();
        int i = aje.c5;
        int u0 = aje.u0(i, this.K0);
        this.b2 = u0;
        p0(u0);
        P0();
        this.w1 = true;
        hub hubVar2 = this.S1;
        if (hubVar != null) {
            hubVar2.join = hubVar.join;
            hubVar2.leave = hubVar.leave;
            hubVar2.edit_rank = hubVar.edit_rank;
            hubVar2.invite = hubVar.invite;
            hubVar2.ban = hubVar.ban;
            hubVar2.unban = hubVar.unban;
            hubVar2.kick = hubVar.kick;
            hubVar2.unkick = hubVar.unkick;
            hubVar2.promote = hubVar.promote;
            hubVar2.demote = hubVar.demote;
            hubVar2.info = hubVar.info;
            hubVar2.settings = hubVar.settings;
            hubVar2.pinned = hubVar.pinned;
            hubVar2.edit = hubVar.edit;
            hubVar2.delete = hubVar.delete;
            hubVar2.group_call = hubVar.group_call;
            hubVar2.invites = hubVar.invites;
        } else {
            hubVar2.join = true;
            hubVar2.leave = true;
            hubVar2.edit_rank = true;
            hubVar2.invite = true;
            hubVar2.ban = true;
            hubVar2.unban = true;
            hubVar2.kick = true;
            hubVar2.unkick = true;
            hubVar2.promote = true;
            hubVar2.demote = true;
            hubVar2.info = true;
            hubVar2.settings = true;
            hubVar2.pinned = true;
            hubVar2.edit = true;
            hubVar2.delete = true;
            hubVar2.group_call = true;
            hubVar2.invites = true;
        }
        if (xo6Var != null) {
            this.U1 = xo6Var.clone();
        }
        this.V1 = z;
        this.R1.O(false);
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        qe3Var.o(h63.h);
        qe3Var.n(350L);
        this.m1.setItemAnimator(qe3Var);
        this.m1.setOnItemClickListener(new l0(this, (byte) 5));
        ys0 ys0Var = new ys0(getContext(), this.K0, (kf9) null);
        this.W1 = ys0Var;
        ys0Var.setClickable(true);
        ys0Var.setOrientation(1);
        ys0Var.setPadding(nm.M(10.0f), nm.M(10.0f), nm.M(10.0f), nm.M(10.0f));
        cke.h(i, this.K0, ys0Var);
        v61 v61Var = new v61(this.K0, getContext(), true);
        v61Var.f();
        v61Var.i(ki6.M0(2131750926, null), false, true);
        v61Var.setOnClickListener(new j1(this, (byte) 6));
        ys0Var.addView(v61Var, nqh.r(-1, 48, 87));
        ViewGroup viewGroup = this.b;
        int i2 = this.v0;
        viewGroup.addView(ys0Var, nqh.f(-2.0f, -1, 87, i2, 0, i2, 0));
        kf9 kf9Var = this.m1;
        int i3 = this.v0;
        kf9Var.setPadding(i3, 0, i3, nm.M(68.0f));
        this.m1.z1();
    }

    @Override // d01
    public final jf9 C0(kf9 kf9Var) {
        o4f o4fVar = new o4f(kf9Var, getContext(), this.a, 0, true, new d(this, (byte) 6), this.K0);
        this.R1 = o4fVar;
        return o4fVar;
    }

    @Override // d01
    public final CharSequence F0() {
        return ki6.M0(2131751002, null);
    }

    public final String U0(int i) {
        hub hubVar = this.S1;
        if (i == 0) {
            StringBuilder sb = new StringBuilder();
            int i2 = (hubVar.promote || hubVar.demote) ? 1 : 0;
            boolean z = this.V1;
            sb.append(i2 + ((z && (hubVar.kick || hubVar.ban || hubVar.unkick || hubVar.unban)) ? 1 : 0) + ((hubVar.invite || hubVar.join) ? 1 : 0) + (hubVar.leave ? 1 : 0) + (hubVar.edit_rank ? 1 : 0));
            sb.append("/");
            sb.append(z ? 5 : 3);
            return sb.toString();
        }
        if (i != 1) {
            return ((hubVar.delete ? 1 : 0) + (hubVar.edit ? 1 : 0) + (hubVar.pinned ? 1 : 0)) + "/3";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(((hubVar.info || hubVar.settings) ? 1 : 0) + (hubVar.invites ? 1 : 0) + (hubVar.group_call ? 1 : 0));
        sb2.append("/3");
        return sb2.toString();
    }

    public final void V0(ArrayList arrayList) {
        this.T1 = arrayList;
        if (arrayList != null && this.U1 == null) {
            this.U1 = new xo6();
            ArrayList arrayList2 = this.T1;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                long n = fj3.n(((TLRPC.ChannelParticipant) obj).peer);
                this.U1.k(n, gj7.w1(this.a).b2(Long.valueOf(n)));
            }
        }
        o4f o4fVar = this.R1;
        if (o4fVar != null) {
            o4fVar.O(true);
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
            int u0 = aje.u0(aje.c5, this.K0);
            if (u0 != this.b2) {
                this.b2 = u0;
                p0(u0);
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // d01, dz0
    public final boolean z() {
        return !this.m1.canScrollVertically(-1);
    }
}
