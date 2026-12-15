// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class o0b extends wz0 {
    public fn3 O1;

    public o0b(Context context) {
        super(context, null, true, false, null);
        G();
        this.u1 = true;
        this.t1 = true;
        O0();
        eg9 eg9Var = this.j1;
        int i = this.s0;
        eg9Var.setPadding(i, 0, i, 0);
        this.j1.k(new ap7(this, (byte) 27));
        this.j1.setOnItemClickListener(new hc9(this, (byte) 11));
    }

    @Override // wz0
    public final dg9 B0(eg9 eg9Var) {
        fn3 fn3Var = new fn3(eg9Var, getContext(), this.a, 0, true, this.H0);
        this.O1 = fn3Var;
        fn3Var.r = false;
        return fn3Var;
    }

    @Override // wz0
    public final CharSequence E0() {
        return ii6.M0(2131745461, null);
    }
}
