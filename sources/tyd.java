// default package

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
