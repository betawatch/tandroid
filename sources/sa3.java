// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class sa3 extends oz2 {
    public Object a;
    public eb3 b;
    public es2 c;
    public /* synthetic */ Object d;
    public final /* synthetic */ eb3 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sa3(eb3 eb3Var, oz2 oz2Var) {
        super(oz2Var);
        this.e = eb3Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.d(null, this);
    }
}
