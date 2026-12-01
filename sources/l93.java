// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class l93 extends ey2 {
    public u93 a;
    public int b;
    public /* synthetic */ Object c;
    public final /* synthetic */ u93 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l93(u93 u93Var, ey2 ey2Var) {
        super(ey2Var);
        this.d = u93Var;
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.f(this);
    }
}
