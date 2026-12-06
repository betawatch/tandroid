// default package

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class m0e extends PhantomReference {
    public final Set a;
    public final kw b;

    public /* synthetic */ m0e(jk2 jk2Var, ReferenceQueue referenceQueue, Set set, kw kwVar) {
        super(jk2Var, referenceQueue);
        this.a = set;
        this.b = kwVar;
    }
}
