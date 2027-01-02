// default package

import android.view.animation.Interpolator;
import java.util.Collections;
import java.util.Iterator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class sb9 implements Iterable {
    public final j86 a;

    public sb9(rb9 rb9Var, Interpolator interpolator, long j) {
        this.a = new j86(new lq8(this, rb9Var, false, (byte) 4), interpolator, j);
    }

    public final void c(Object obj, boolean z) {
        this.a.m(obj != null ? Collections.singletonList(obj) : null, z);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.a.b.iterator();
    }
}
