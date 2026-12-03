// default package

import android.content.Context;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class s4e extends c43 {
    public final pk7 b;

    public s4e(pk7 pk7Var) {
        super((byte) 4);
        this.b = pk7Var;
    }

    @Override // c43
    public final Object a(Object obj) {
        gq5 gq5Var = (gq5) obj;
        Context b = this.b.b();
        u35.b.getClass();
        return new rne(gq5Var, n45.a(b) >= 204700000 ? new uuc(b, gq5Var) : new p41(b, gq5Var), tgf.c());
    }
}
