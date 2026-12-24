// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ga3 extends oz2 {
    public Object a;
    public Object b;
    public Object c;
    public mj9 d;
    public eb3 e;
    public /* synthetic */ Object f;
    public final /* synthetic */ ha3 h;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ga3(ha3 ha3Var, oz2 oz2Var) {
        super(oz2Var);
        this.h = ha3Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= TLObject.FLAG_31;
        return this.h.a(null, this);
    }
}
