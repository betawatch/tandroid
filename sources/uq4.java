// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class uq4 extends oz2 {
    public vq4 a;
    public Object b;
    public /* synthetic */ Object c;
    public final /* synthetic */ vq4 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uq4(vq4 vq4Var, nz2 nz2Var) {
        super(nz2Var);
        this.d = vq4Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.c(null, this);
    }
}
