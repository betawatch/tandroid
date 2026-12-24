// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class bcb extends oz2 {
    public ccb a;
    public kq4 b;
    public dcb c;
    public f26 d;
    public Object e;
    public /* synthetic */ Object f;
    public final /* synthetic */ ccb h;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bcb(ccb ccbVar, nz2 nz2Var) {
        super(nz2Var);
        this.h = ccbVar;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= TLObject.FLAG_31;
        this.h.e(null, this);
        return j03.a;
    }
}
