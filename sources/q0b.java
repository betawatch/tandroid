// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class q0b extends wz0 {
    public fn3 O1;

    public q0b(Context context) {
        super(context, null, true, false, null);
        G();
        this.u1 = true;
        this.t1 = true;
        O0();
        gg9 gg9Var = this.j1;
        int i = this.s0;
        gg9Var.setPadding(i, 0, i, 0);
        this.j1.k(new cp7(this, (byte) 27));
        this.j1.setOnItemClickListener(new jc9(this, (byte) 11));
    }

    @Override // wz0
    public final fg9 B0(gg9 gg9Var) {
        fn3 fn3Var = new fn3(gg9Var, getContext(), this.a, 0, true, this.H0);
        this.O1 = fn3Var;
        fn3Var.r = false;
        return fn3Var;
    }

    @Override // wz0
    public final CharSequence E0() {
        return ki6.M0(2131745461, null);
    }
}
