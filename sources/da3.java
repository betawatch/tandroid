// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class da3 extends yy2 {
    public oa3 a;
    public zn7 b;
    public /* synthetic */ Object c;
    public final /* synthetic */ oa3 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public da3(oa3 oa3Var, yy2 yy2Var) {
        super(yy2Var);
        this.d = oa3Var;
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.e(this);
    }
}
