// default package

import android.view.animation.Interpolator;
import java.util.Collections;
import java.util.Iterator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ul9 implements Iterable {
    public final ge6 a;

    public ul9(tl9 tl9Var, Interpolator interpolator, long j) {
        this.a = new ge6(new xq4(this, tl9Var, false, (byte) 23), interpolator, j);
    }

    public final void c(Object obj, boolean z) {
        this.a.m(obj != null ? Collections.singletonList(obj) : null, z);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.a.b.iterator();
    }
}
