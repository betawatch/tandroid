// default package

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class v0h extends PhantomReference {
    public final Set a;
    public final yw b;

    public /* synthetic */ v0h(yi2 yi2Var, ReferenceQueue referenceQueue, Set set, yw ywVar) {
        super(yi2Var, referenceQueue);
        this.a = set;
        this.b = ywVar;
    }
}
