// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class b83 extends ix2 {
    public r7g a;
    public /* synthetic */ Object b;
    public final /* synthetic */ r7g c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b83(r7g r7gVar, ix2 ix2Var) {
        super(ix2Var);
        this.c = r7gVar;
    }

    @Override // ih0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.m(this);
    }
}
