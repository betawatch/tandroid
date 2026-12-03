// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ca3 extends yy2 {
    public Object a;
    public oa3 b;
    public mr2 c;
    public /* synthetic */ Object d;
    public final /* synthetic */ oa3 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ca3(oa3 oa3Var, yy2 yy2Var) {
        super(yy2Var);
        this.e = oa3Var;
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.d(null, this);
    }
}
