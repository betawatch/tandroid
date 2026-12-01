// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class af4 extends ey2 {
    public cf4 a;
    public je4 b;
    public boolean c;
    public /* synthetic */ Object d;
    public final /* synthetic */ cf4 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public af4(cf4 cf4Var, ey2 ey2Var) {
        super(ey2Var);
        this.e = cf4Var;
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.a(null, this);
    }
}
