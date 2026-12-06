// default package

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class lv2 implements kfa {
    public final AtomicReference a;

    public lv2(qfa qfaVar) {
        this.a = new AtomicReference(qfaVar);
    }

    @Override // kfa
    public final Iterator iterator() {
        kfa kfaVar = (kfa) this.a.getAndSet(null);
        if (kfaVar != null) {
            return kfaVar.iterator();
        }
        fpb.c("This sequence can be consumed only once.");
        return null;
    }
}
