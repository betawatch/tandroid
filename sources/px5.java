// default package

import java.util.Iterator;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class px5 extends c8c {
    public final /* synthetic */ cu4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public px5(Iterator it, cu4 cu4Var) {
        super(it);
        this.b = cu4Var;
    }

    @Override // c8c
    public final Object a(Object obj) {
        return this.b.apply(obj);
    }
}
