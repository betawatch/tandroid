// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class g2 extends oz2 {
    public z2a a;
    public /* synthetic */ Object b;
    public final /* synthetic */ oq9 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(oq9 oq9Var, nz2 nz2Var) {
        super(nz2Var);
        this.c = oq9Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.e(null, this);
    }
}
