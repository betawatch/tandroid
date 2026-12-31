// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class uf4 extends ix2 {
    public vf4 a;
    public Object b;
    public Object c;
    public gg4 d;
    public /* synthetic */ Object e;
    public final /* synthetic */ vf4 f;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uf4(vf4 vf4Var, ix2 ix2Var) {
        super(ix2Var);
        this.f = vf4Var;
    }

    @Override // ih0
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= TLObject.FLAG_31;
        return this.f.b(null, this);
    }
}
