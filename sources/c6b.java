// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class c6b implements Iterator {
    public int a = -1;
    public boolean b;
    public Iterator c;
    public final /* synthetic */ a6b d;

    public c6b(a6b a6bVar) {
        this.d = a6bVar;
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
        a6b a6bVar = this.d;
        return i < a6bVar.a.size() || (!a6bVar.b.isEmpty() && a().hasNext());
    }

    @Override // java.util.Iterator
    public final Object next() {
        this.b = true;
        int i = this.a + 1;
        this.a = i;
        a6b a6bVar = this.d;
        return i < a6bVar.a.size() ? (Map.Entry) a6bVar.a.get(this.a) : (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.b) {
            qac.g("remove() was called before next()");
            return;
        }
        this.b = false;
        int i = a6b.f;
        a6b a6bVar = this.d;
        a6bVar.c();
        if (this.a >= a6bVar.a.size()) {
            a().remove();
            return;
        }
        int i2 = this.a;
        this.a = i2 - 1;
        a6bVar.i(i2);
    }
}
