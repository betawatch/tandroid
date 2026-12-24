// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ix5 extends oz2 {
    public Object a;
    public /* synthetic */ Object b;
    public final /* synthetic */ eyf c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ix5(eyf eyfVar, oz2 oz2Var) {
        super(oz2Var);
        this.c = eyfVar;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.B(null, this);
    }
}
