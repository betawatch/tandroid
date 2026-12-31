// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class c83 extends ix2 {
    public Object a;
    public Object b;
    public Object c;
    public cd9 d;
    public a93 e;
    public /* synthetic */ Object f;
    public final /* synthetic */ d83 h;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c83(d83 d83Var, ix2 ix2Var) {
        super(ix2Var);
        this.h = d83Var;
    }

    @Override // ih0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= TLObject.FLAG_31;
        return this.h.a(null, this);
    }
}
