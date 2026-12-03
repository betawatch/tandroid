// default package

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
