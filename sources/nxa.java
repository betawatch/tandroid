// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class nxa implements Iterator {
    public int a = -1;
    public boolean b;
    public Iterator c;
    public final /* synthetic */ lxa d;

    public nxa(lxa lxaVar) {
        this.d = lxaVar;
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
        lxa lxaVar = this.d;
        return i < lxaVar.a.size() || (!lxaVar.b.isEmpty() && a().hasNext());
    }

    @Override // java.util.Iterator
    public final Object next() {
        this.b = true;
        int i = this.a + 1;
        this.a = i;
        lxa lxaVar = this.d;
        return i < lxaVar.a.size() ? (Map.Entry) lxaVar.a.get(this.a) : (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.b) {
            rfe.b("remove() was called before next()");
            return;
        }
        this.b = false;
        int i = lxa.f;
        lxa lxaVar = this.d;
        lxaVar.c();
        if (this.a >= lxaVar.a.size()) {
            a().remove();
            return;
        }
        int i2 = this.a;
        this.a = i2 - 1;
        lxaVar.i(i2);
    }
}
