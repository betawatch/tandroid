// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class q93 extends yy2 {
    public Object a;
    public Object b;
    public Object c;
    public zd9 d;
    public oa3 e;
    public /* synthetic */ Object f;
    public final /* synthetic */ r93 h;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q93(r93 r93Var, yy2 yy2Var) {
        super(yy2Var);
        this.h = r93Var;
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= TLObject.FLAG_31;
        return this.h.a(null, this);
    }
}
