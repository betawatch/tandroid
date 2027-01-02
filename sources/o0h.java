// default package

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class o0h extends PhantomReference {
    public final Set a;
    public final yw b;

    public /* synthetic */ o0h(ci2 ci2Var, ReferenceQueue referenceQueue, Set set, yw ywVar) {
        super(ci2Var, referenceQueue);
        this.a = set;
        this.b = ywVar;
    }
}
