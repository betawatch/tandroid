// default package

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class age extends PhantomReference {
    public final Set a;
    public final rx b;

    public /* synthetic */ age(fn2 fn2Var, ReferenceQueue referenceQueue, Set set, rx rxVar) {
        super(fn2Var, referenceQueue);
        this.a = set;
        this.b = rxVar;
    }
}
