// default package

import android.view.animation.Interpolator;
import java.util.Collections;
import java.util.Iterator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jr9 implements Iterable {
    public final zj6 a;

    public jr9(ir9 ir9Var, Interpolator interpolator, long j) {
        this.a = new zj6(new ts4(this, ir9Var, false, (byte) 25), interpolator, j);
    }

    public final void c(Object obj, boolean z) {
        this.a.m(obj != null ? Collections.singletonList(obj) : null, z);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.a.b.iterator();
    }
}
