// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class qr4 extends xy2 {
    public rr4 a;
    public Object b;
    public /* synthetic */ Object c;
    public final /* synthetic */ rr4 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qr4(rr4 rr4Var, wy2 wy2Var) {
        super(wy2Var);
        this.d = rr4Var;
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.c(null, this);
    }
}
