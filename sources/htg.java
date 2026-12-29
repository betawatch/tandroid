// default package

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class htg extends PhantomReference {
    public final Set a;
    public final bx b;

    public /* synthetic */ htg(kk2 kk2Var, ReferenceQueue referenceQueue, Set set, bx bxVar) {
        super(kk2Var, referenceQueue);
        this.a = set;
        this.b = bxVar;
    }
}
