// default package

import android.view.animation.Interpolator;
import java.util.Collections;
import java.util.Iterator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class os9 implements Iterable {
    public final hk6 a;

    public os9(ns9 ns9Var, Interpolator interpolator, long j) {
        this.a = new hk6(new ct4(this, ns9Var, false, (byte) 25), interpolator, j);
    }

    public final void c(Object obj, boolean z) {
        this.a.m(obj != null ? Collections.singletonList(obj) : null, z);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.a.b.iterator();
    }
}
