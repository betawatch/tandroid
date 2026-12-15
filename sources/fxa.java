// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class fxa implements Iterator {
    public int a = -1;
    public boolean b;
    public Iterator c;
    public final /* synthetic */ dxa d;

    public fxa(dxa dxaVar) {
        this.d = dxaVar;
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
        dxa dxaVar = this.d;
        return i < dxaVar.a.size() || (!dxaVar.b.isEmpty() && a().hasNext());
    }

    @Override // java.util.Iterator
    public final Object next() {
        this.b = true;
        int i = this.a + 1;
        this.a = i;
        dxa dxaVar = this.d;
        return i < dxaVar.a.size() ? (Map.Entry) dxaVar.a.get(this.a) : (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.b) {
            prb.b("remove() was called before next()");
            return;
        }
        this.b = false;
        int i = dxa.f;
        dxa dxaVar = this.d;
        dxaVar.c();
        if (this.a >= dxaVar.a.size()) {
            a().remove();
            return;
        }
        int i2 = this.a;
        this.a = i2 - 1;
        dxaVar.i(i2);
    }
}
