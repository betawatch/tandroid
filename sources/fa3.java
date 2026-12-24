// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class fa3 extends oz2 {
    public yja a;
    public /* synthetic */ Object b;
    public final /* synthetic */ yja c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fa3(yja yjaVar, oz2 oz2Var) {
        super(oz2Var);
        this.c = yjaVar;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.n(this);
    }
}
