// default package

import java.util.AbstractCollection;
import java.util.Iterator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class k76 extends bw4 {
    public final /* synthetic */ AbstractCollection a;
    public final /* synthetic */ rz8 b;

    public k76(AbstractCollection abstractCollection, rz8 rz8Var) {
        this.a = abstractCollection;
        this.b = rz8Var;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        Iterator it = this.a.iterator();
        it.getClass();
        return new l76(it, this.b);
    }
}
