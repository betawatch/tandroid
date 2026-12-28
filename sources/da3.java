// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class da3 extends vy2 {
    public oa3 a;
    public oq7 b;
    public /* synthetic */ Object c;
    public final /* synthetic */ oa3 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public da3(oa3 oa3Var, vy2 vy2Var) {
        super(vy2Var);
        this.d = oa3Var;
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.e(this);
    }
}
