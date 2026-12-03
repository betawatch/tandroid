// default package

import android.content.Context;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class owa extends mz0 {
    public km3 O1;

    public owa(Context context) {
        super(context, null, true, false, null);
        F();
        this.u1 = true;
        this.t1 = true;
        O0();
        mc9 mc9Var = this.j1;
        int i = this.s0;
        mc9Var.setPadding(i, 0, i, 0);
        this.j1.j(new mu7(this, (byte) 25));
        this.j1.setOnItemClickListener(new d99(this, (byte) 10));
    }

    @Override // mz0
    public final lc9 B0(mc9 mc9Var) {
        km3 km3Var = new km3(mc9Var, getContext(), this.a, 0, true, this.H0);
        this.O1 = km3Var;
        km3Var.r = false;
        return km3Var;
    }

    @Override // mz0
    public final CharSequence E0() {
        return qf6.M0(2131745533, null);
    }
}
