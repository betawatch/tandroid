// default package

import java.util.Iterator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class m76 extends nmc {
    public final /* synthetic */ k15 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m76(Iterator it, k15 k15Var) {
        super(it);
        this.b = k15Var;
    }

    @Override // nmc
    public final Object a(Object obj) {
        return this.b.apply(obj);
    }
}
