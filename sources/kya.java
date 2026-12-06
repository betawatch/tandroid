// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class kya extends rz0 {
    public pm3 O1;

    public kya(Context context) {
        super(context, null, true, false, null);
        F();
        this.u1 = true;
        this.t1 = true;
        O0();
        ce9 ce9Var = this.j1;
        int i = this.s0;
        ce9Var.setPadding(i, 0, i, 0);
        this.j1.j(new wr7(this, (byte) 26));
        this.j1.setOnItemClickListener(new ua9(this, (byte) 10));
    }

    @Override // rz0
    public final be9 B0(ce9 ce9Var) {
        pm3 pm3Var = new pm3(ce9Var, getContext(), this.a, 0, true, this.H0);
        this.O1 = pm3Var;
        pm3Var.r = false;
        return pm3Var;
    }

    @Override // rz0
    public final CharSequence E0() {
        return fg6.M0(2131745494, null);
    }
}
