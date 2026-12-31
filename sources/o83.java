// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class o83 extends ix2 {
    public Object a;
    public a93 b;
    public cq2 c;
    public /* synthetic */ Object d;
    public final /* synthetic */ a93 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o83(a93 a93Var, ix2 ix2Var) {
        super(ix2Var);
        this.e = a93Var;
    }

    @Override // ih0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.d(null, this);
    }
}
