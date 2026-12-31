// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class me9 extends ix2 {
    public on7 a;
    public /* synthetic */ Object b;
    public final /* synthetic */ ne9 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public me9(ne9 ne9Var, ix2 ix2Var) {
        super(ix2Var);
        this.c = ne9Var;
    }

    @Override // ih0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.a(this);
    }
}
