// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class da3 extends xy2 {
    public Object a;
    public pa3 b;
    public sr2 c;
    public /* synthetic */ Object d;
    public final /* synthetic */ pa3 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public da3(pa3 pa3Var, xy2 xy2Var) {
        super(xy2Var);
        this.e = pa3Var;
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.d(null, this);
    }
}
