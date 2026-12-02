// default package

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class tyd extends PhantomReference {
    public final Set a;
    public final ew b;

    public /* synthetic */ tyd(ek2 ek2Var, ReferenceQueue referenceQueue, Set set, ew ewVar) {
        super(ek2Var, referenceQueue);
        this.a = set;
        this.b = ewVar;
    }
}
