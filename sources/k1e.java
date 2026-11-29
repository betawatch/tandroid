// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class k1e extends k33 {
    public final ni7 b;

    public k1e(ni7 ni7Var) {
        super((byte) 4);
        this.b = ni7Var;
    }

    @Override // k33
    public final Object a(Object obj) {
        fo5 fo5Var = (fo5) obj;
        Context b = this.b.b();
        b25.b.getClass();
        return new kke(fo5Var, u25.a(b) >= 204700000 ? new urc(b, fo5Var) : new q41(b, fo5Var), ldf.c());
    }
}
