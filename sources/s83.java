// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class s83 extends ix2 {
    public a93 a;
    public i3b b;
    public boolean c;
    public /* synthetic */ Object d;
    public final /* synthetic */ a93 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s83(a93 a93Var, hx2 hx2Var) {
        super(hx2Var);
        this.e = a93Var;
    }

    @Override // ih0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.g(false, this);
    }
}
