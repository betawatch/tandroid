// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class bh4 extends oz2 {
    public ch4 a;
    public Object b;
    public Object c;
    public nh4 d;
    public /* synthetic */ Object e;
    public final /* synthetic */ ch4 f;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bh4(ch4 ch4Var, oz2 oz2Var) {
        super(oz2Var);
        this.f = ch4Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= TLObject.FLAG_31;
        return this.f.b(null, this);
    }
}
