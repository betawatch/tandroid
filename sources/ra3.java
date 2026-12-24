// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ra3 extends oz2 {
    public eb3 a;
    public or7 b;
    public /* synthetic */ Object c;
    public final /* synthetic */ eb3 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ra3(eb3 eb3Var, oz2 oz2Var) {
        super(oz2Var);
        this.d = eb3Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.b(this);
    }
}
