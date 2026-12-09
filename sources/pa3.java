// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class pa3 extends hz2 {
    public xa3 a;
    public t8b b;
    public boolean c;
    public /* synthetic */ Object d;
    public final /* synthetic */ xa3 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pa3(xa3 xa3Var, gz2 gz2Var) {
        super(gz2Var);
        this.e = xa3Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.g(false, this);
    }
}
