// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class n0b extends wz0 {
    public fn3 O1;

    public n0b(Context context) {
        super(context, null, true, false, null);
        G();
        this.u1 = true;
        this.t1 = true;
        O0();
        dg9 dg9Var = this.j1;
        int i = this.s0;
        dg9Var.setPadding(i, 0, i, 0);
        this.j1.k(new zo7(this, (byte) 27));
        this.j1.setOnItemClickListener(new gc9(this, (byte) 11));
    }

    @Override // wz0
    public final cg9 B0(dg9 dg9Var) {
        fn3 fn3Var = new fn3(dg9Var, getContext(), this.a, 0, true, this.H0);
        this.O1 = fn3Var;
        fn3Var.r = false;
        return fn3Var;
    }

    @Override // wz0
    public final CharSequence E0() {
        return hi6.M0(2131745461, null);
    }
}
