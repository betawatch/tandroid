// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class pr4 extends vy2 {
    public qr4 a;
    public Object b;
    public /* synthetic */ Object c;
    public final /* synthetic */ qr4 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pr4(qr4 qr4Var, uy2 uy2Var) {
        super(uy2Var);
        this.d = qr4Var;
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.c(null, this);
    }
}
