// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class g7e extends m43 {
    public final mm7 b;

    public g7e(mm7 mm7Var) {
        super((byte) 4);
        this.b = mm7Var;
    }

    @Override // m43
    public final Object a(Object obj) {
        yr5 yr5Var = (yr5) obj;
        Context b = this.b.b();
        m55.b.getClass();
        return new fqe(yr5Var, f65.a(b) >= 204700000 ? new kxc(b, yr5Var) : new z41(b, yr5Var), hjf.c());
    }
}
