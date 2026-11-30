// default package

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class pwd extends PhantomReference {
    public final Set a;
    public final sv b;

    public /* synthetic */ pwd(yi2 yi2Var, ReferenceQueue referenceQueue, Set set, sv svVar) {
        super(yi2Var, referenceQueue);
        this.a = set;
        this.b = svVar;
    }
}
