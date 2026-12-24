// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class fa3 extends oz2 {
    public yja a;
    public /* synthetic */ Object b;
    public final /* synthetic */ yja c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fa3(yja yjaVar, oz2 oz2Var) {
        super(oz2Var);
        this.c = yjaVar;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.n(this);
    }
}
