// default package

import android.view.animation.Interpolator;
import java.util.Collections;
import java.util.Iterator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ej9 implements Iterable {
    public final wd6 a;

    public ej9(dj9 dj9Var, Interpolator interpolator, long j) {
        this.a = new wd6(new cj9(this, dj9Var, (byte) 0), interpolator, j);
    }

    public final void c(Object obj, boolean z) {
        this.a.m(obj != null ? Collections.singletonList(obj) : null, z);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.a.b.iterator();
    }
}
