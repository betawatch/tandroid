// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class af4 extends ey2 {
    public bf4 a;
    public Object b;
    public Object c;
    public mf4 d;
    public /* synthetic */ Object e;
    public final /* synthetic */ bf4 f;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public af4(bf4 bf4Var, ey2 ey2Var) {
        super(ey2Var);
        this.f = bf4Var;
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= TLObject.FLAG_31;
        return this.f.b(null, this);
    }
}
