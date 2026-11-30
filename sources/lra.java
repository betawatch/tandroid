// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class lra implements Iterator {
    public int a = -1;
    public boolean b;
    public Iterator c;
    public final /* synthetic */ jra d;

    public lra(jra jraVar) {
        this.d = jraVar;
    }

    public final Iterator a() {
        Iterator it = this.c;
        if (it != null) {
            return it;
        }
        Iterator it2 = this.d.b.entrySet().iterator();
        this.c = it2;
        return it2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.a + 1;
        jra jraVar = this.d;
        return i < jraVar.a.size() || (!jraVar.b.isEmpty() && a().hasNext());
    }

    @Override // java.util.Iterator
    public final Object next() {
        this.b = true;
        int i = this.a + 1;
        this.a = i;
        jra jraVar = this.d;
        return i < jraVar.a.size() ? (Map.Entry) jraVar.a.get(this.a) : (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.b) {
            llb.g("remove() was called before next()");
            return;
        }
        this.b = false;
        int i = jra.f;
        jra jraVar = this.d;
        jraVar.c();
        if (this.a >= jraVar.a.size()) {
            a().remove();
            return;
        }
        int i2 = this.a;
        this.a = i2 - 1;
        jraVar.i(i2);
    }
}
