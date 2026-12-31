// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class tf4 extends ix2 {
    public vf4 a;
    public bf4 b;
    public boolean c;
    public /* synthetic */ Object d;
    public final /* synthetic */ vf4 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tf4(vf4 vf4Var, ix2 ix2Var) {
        super(ix2Var);
        this.e = vf4Var;
    }

    @Override // ih0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.a(null, this);
    }
}
