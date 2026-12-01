// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class bf4 extends ey2 {
    public cf4 a;
    public Object b;
    public Object c;
    public nf4 d;
    public /* synthetic */ Object e;
    public final /* synthetic */ cf4 f;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bf4(cf4 cf4Var, ey2 ey2Var) {
        super(ey2Var);
        this.f = cf4Var;
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= TLObject.FLAG_31;
        return this.f.b(null, this);
    }
}
