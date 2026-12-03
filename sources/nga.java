// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class nga extends yy2 {
    public /* synthetic */ Object a;
    public final /* synthetic */ oga b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nga(oga ogaVar, yy2 yy2Var) {
        super(yy2Var);
        this.b = ogaVar;
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= TLObject.FLAG_31;
        return this.b.b(this);
    }
}
