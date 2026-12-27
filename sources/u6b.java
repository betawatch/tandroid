// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class u6b implements Iterator {
    public int a = -1;
    public boolean b;
    public Iterator c;
    public final /* synthetic */ s6b d;

    public u6b(s6b s6bVar) {
        this.d = s6bVar;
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
        s6b s6bVar = this.d;
        return i < s6bVar.a.size() || (!s6bVar.b.isEmpty() && a().hasNext());
    }

    @Override // java.util.Iterator
    public final Object next() {
        this.b = true;
        int i = this.a + 1;
        this.a = i;
        s6b s6bVar = this.d;
        return i < s6bVar.a.size() ? (Map.Entry) s6bVar.a.get(this.a) : (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.b) {
            dld.b("remove() was called before next()");
            return;
        }
        this.b = false;
        int i = s6b.f;
        s6b s6bVar = this.d;
        s6bVar.c();
        if (this.a >= s6bVar.a.size()) {
            a().remove();
            return;
        }
        int i2 = this.a;
        this.a = i2 - 1;
        s6bVar.i(i2);
    }
}
