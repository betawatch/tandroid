// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class bya extends mz0 {
    public jm3 O1;

    public bya(Context context) {
        super(context, null, true, false, null);
        F();
        this.u1 = true;
        this.t1 = true;
        O0();
        td9 td9Var = this.j1;
        int i = this.s0;
        td9Var.setPadding(i, 0, i, 0);
        this.j1.j(new qr7(this, (byte) 26));
        this.j1.setOnItemClickListener(new la9(this, (byte) 10));
    }

    @Override // mz0
    public final sd9 B0(td9 td9Var) {
        jm3 jm3Var = new jm3(td9Var, getContext(), this.a, 0, true, this.H0);
        this.O1 = jm3Var;
        jm3Var.r = false;
        return jm3Var;
    }

    @Override // mz0
    public final CharSequence E0() {
        return ag6.M0(2131745493, null);
    }
}
