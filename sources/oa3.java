// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class oa3 extends oz2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ pa3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oa3(pa3 pa3Var, nz2 nz2Var) {
        super(nz2Var);
        this.c = pa3Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.c(null, this);
    }
}
