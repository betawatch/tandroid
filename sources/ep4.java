// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ep4 extends ix2 {
    public fp4 a;
    public Object b;
    public /* synthetic */ Object c;
    public final /* synthetic */ fp4 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ep4(fp4 fp4Var, hx2 hx2Var) {
        super(hx2Var);
        this.d = fp4Var;
    }

    @Override // ih0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.c(null, this);
    }
}
