// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ga3 extends vy2 {
    public oa3 a;
    public n8b b;
    public boolean c;
    public /* synthetic */ Object d;
    public final /* synthetic */ oa3 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ga3(oa3 oa3Var, uy2 uy2Var) {
        super(uy2Var);
        this.e = oa3Var;
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.g(false, this);
    }
}
