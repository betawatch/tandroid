// default package

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class rxf extends PhantomReference {
    public final Set a;
    public final px b;

    public /* synthetic */ rxf(wm2 wm2Var, ReferenceQueue referenceQueue, Set set, px pxVar) {
        super(wm2Var, referenceQueue);
        this.a = set;
        this.b = pxVar;
    }
}
