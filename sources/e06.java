// default package

import java.util.Iterator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class e06 extends jbc {
    public final /* synthetic */ pv4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e06(Iterator it, pv4 pv4Var) {
        super(it);
        this.b = pv4Var;
    }

    @Override // jbc
    public final Object a(Object obj) {
        return this.b.apply(obj);
    }
}
