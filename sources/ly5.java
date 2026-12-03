// default package

import java.util.Iterator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class ly5 extends v8c {
    public final /* synthetic */ xu4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ly5(Iterator it, xu4 xu4Var) {
        super(it);
        this.b = xu4Var;
    }

    @Override // v8c
    public final Object a(Object obj) {
        return this.b.apply(obj);
    }
}
