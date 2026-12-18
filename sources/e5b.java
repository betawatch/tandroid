// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class e5b implements Iterator {
    public int a = -1;
    public boolean b;
    public Iterator c;
    public final /* synthetic */ c5b d;

    public e5b(c5b c5bVar) {
        this.d = c5bVar;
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
        c5b c5bVar = this.d;
        return i < c5bVar.a.size() || (!c5bVar.b.isEmpty() && a().hasNext());
    }

    @Override // java.util.Iterator
    public final Object next() {
        this.b = true;
        int i = this.a + 1;
        this.a = i;
        c5b c5bVar = this.d;
        return i < c5bVar.a.size() ? (Map.Entry) c5bVar.a.get(this.a) : (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.b) {
            wzb.b("remove() was called before next()");
            return;
        }
        this.b = false;
        int i = c5b.f;
        c5b c5bVar = this.d;
        c5bVar.c();
        if (this.a >= c5bVar.a.size()) {
            a().remove();
            return;
        }
        int i2 = this.a;
        this.a = i2 - 1;
        c5bVar.i(i2);
    }
}
