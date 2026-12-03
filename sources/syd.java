// default package

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class syd extends PhantomReference {
    public final Set a;
    public final fw b;

    public /* synthetic */ syd(fk2 fk2Var, ReferenceQueue referenceQueue, Set set, fw fwVar) {
        super(fk2Var, referenceQueue);
        this.a = set;
        this.b = fwVar;
    }
}
