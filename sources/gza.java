// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class gza extends wz0 {
    public tm3 O1;

    public gza(Context context) {
        super(context, null, true, false, null);
        G();
        this.u1 = true;
        this.t1 = true;
        O0();
        hf9 hf9Var = this.j1;
        int i = this.s0;
        hf9Var.setPadding(i, 0, i, 0);
        this.j1.j(new no7(this, (byte) 27));
        this.j1.setOnItemClickListener(new lb9(this, (byte) 11));
    }

    @Override // wz0
    public final gf9 B0(hf9 hf9Var) {
        tm3 tm3Var = new tm3(hf9Var, getContext(), this.a, 0, true, this.H0);
        this.O1 = tm3Var;
        tm3Var.r = false;
        return tm3Var;
    }

    @Override // wz0
    public final CharSequence E0() {
        return kh6.M0(2131745485, null);
    }
}
