// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class f2 extends ix2 {
    public ew9 a;
    public /* synthetic */ Object b;
    public final /* synthetic */ fx6 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(fx6 fx6Var, hx2 hx2Var) {
        super(hx2Var);
        this.c = fx6Var;
    }

    @Override // ih0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.o(null, this);
    }
}
