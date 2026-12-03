// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class rp4 extends yy2 {
    public sp4 a;
    public Object b;
    public /* synthetic */ Object c;
    public final /* synthetic */ sp4 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rp4(sp4 sp4Var, xy2 xy2Var) {
        super(xy2Var);
        this.d = sp4Var;
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.c(null, this);
    }
}
