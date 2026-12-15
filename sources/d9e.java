// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class d9e extends x43 {
    public final an7 b;

    public d9e(an7 an7Var) {
        super((byte) 4);
        this.b = an7Var;
    }

    @Override // x43
    public final Object a(Object obj) {
        vs5 vs5Var = (vs5) obj;
        Context b = this.b.b();
        f65.b.getClass();
        return new cse(vs5Var, y65.a(b) >= 204700000 ? new fzc(b, vs5Var) : new z41(b, vs5Var), dlf.c());
    }
}
