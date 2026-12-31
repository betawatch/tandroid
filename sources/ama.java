// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ama extends ix2 {
    public bma a;
    public /* synthetic */ Object b;
    public final /* synthetic */ bma c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ama(bma bmaVar, ix2 ix2Var) {
        super(ix2Var);
        this.c = bmaVar;
    }

    @Override // ih0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.a(null, this);
    }
}
