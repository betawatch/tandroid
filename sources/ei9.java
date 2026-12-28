// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ei9 extends vy2 {
    public oq7 a;
    public /* synthetic */ Object b;
    public final /* synthetic */ fi9 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ei9(fi9 fi9Var, vy2 vy2Var) {
        super(vy2Var);
        this.c = fi9Var;
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.a(this);
    }
}
