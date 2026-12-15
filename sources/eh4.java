// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class eh4 extends rz2 {
    public fh4 a;
    public Object b;
    public Object c;
    public qh4 d;
    public /* synthetic */ Object e;
    public final /* synthetic */ fh4 f;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eh4(fh4 fh4Var, rz2 rz2Var) {
        super(rz2Var);
        this.f = fh4Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= TLObject.FLAG_31;
        return this.f.b(null, this);
    }
}
