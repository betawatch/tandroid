// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class k2b extends sz0 {
    public fn3 O1;

    public k2b(Context context) {
        super(context, (e) null, true, false, (k0c) null);
        F();
        this.u1 = true;
        this.t1 = true;
        P0();
        bi9 bi9Var = this.j1;
        int i = this.s0;
        bi9Var.setPadding(i, 0, i, 0);
        this.j1.l(new eq7(this, (byte) 27));
        this.j1.setOnItemClickListener(new fe9(this, (byte) 11));
    }

    @Override // sz0
    public final ai9 C0(bi9 bi9Var) {
        fn3 fn3Var = new fn3(bi9Var, getContext(), this.a, 0, true, this.H0);
        this.O1 = fn3Var;
        fn3Var.r = false;
        return fn3Var;
    }

    @Override // sz0
    public final CharSequence F0() {
        return wi6.M0(2131745411, null);
    }
}
