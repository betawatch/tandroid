// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class ga3 extends yy2 {
    public oa3 a;
    public a6b b;
    public boolean c;
    public /* synthetic */ Object d;
    public final /* synthetic */ oa3 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ga3(oa3 oa3Var, xy2 xy2Var) {
        super(xy2Var);
        this.e = oa3Var;
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.g(false, this);
    }
}
