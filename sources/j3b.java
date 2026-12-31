// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class j3b extends ix2 {
    public k3b a;
    public uo4 b;
    public l3b c;
    public xy5 d;
    public Object e;
    public /* synthetic */ Object f;
    public final /* synthetic */ k3b h;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3b(k3b k3bVar, hx2 hx2Var) {
        super(hx2Var);
        this.h = k3bVar;
    }

    @Override // ih0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= TLObject.FLAG_31;
        this.h.o(null, this);
        return dy2.a;
    }
}
