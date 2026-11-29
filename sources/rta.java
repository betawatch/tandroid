// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class rta extends nz0 {
    public tl3 S1;

    public rta(Context context) {
        super(context, null, true, false, null);
        J();
        this.y1 = true;
        this.x1 = true;
        U0();
        u99 u99Var = this.n1;
        int i = this.u0;
        u99Var.setPadding(i, 0, i, 0);
        this.n1.j(new ur7(this, (byte) 24));
        this.n1.setOnItemClickListener(new u59(this, (byte) 11));
    }

    @Override // nz0
    public final t99 H0(u99 u99Var) {
        tl3 tl3Var = new tl3(u99Var, getContext(), this.a, 0, true, this.J0);
        this.S1 = tl3Var;
        tl3Var.r = false;
        return tl3Var;
    }

    @Override // nz0
    public final CharSequence K0() {
        return nd6.M0(2131745517, null);
    }
}
