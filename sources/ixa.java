// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ixa implements Iterator {
    public int a = -1;
    public boolean b;
    public Iterator c;
    public final /* synthetic */ gxa d;

    public ixa(gxa gxaVar) {
        this.d = gxaVar;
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
        gxa gxaVar = this.d;
        return i < gxaVar.a.size() || (!gxaVar.b.isEmpty() && a().hasNext());
    }

    @Override // java.util.Iterator
    public final Object next() {
        this.b = true;
        int i = this.a + 1;
        this.a = i;
        gxa gxaVar = this.d;
        return i < gxaVar.a.size() ? (Map.Entry) gxaVar.a.get(this.a) : (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.b) {
            vrb.b("remove() was called before next()");
            return;
        }
        this.b = false;
        int i = gxa.f;
        gxa gxaVar = this.d;
        gxaVar.c();
        if (this.a >= gxaVar.a.size()) {
            a().remove();
            return;
        }
        int i2 = this.a;
        this.a = i2 - 1;
        gxaVar.i(i2);
    }
}
