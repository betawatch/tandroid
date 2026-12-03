// default package

import android.content.Context;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class owa extends lz0 {
    public jm3 O1;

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

    @Override // lz0
    public final lc9 B0(mc9 mc9Var) {
        jm3 jm3Var = new jm3(mc9Var, getContext(), this.a, 0, true, this.H0);
        this.O1 = jm3Var;
        jm3Var.r = false;
        return jm3Var;
    }

    @Override // lz0
    public final CharSequence E0() {
        return pf6.M0(2131745536, null);
    }
}
