// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class jta implements Iterator {
    public int a = -1;
    public boolean b;
    public Iterator c;
    public final /* synthetic */ hta d;

    public jta(hta htaVar) {
        this.d = htaVar;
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
        hta htaVar = this.d;
        return i < htaVar.a.size() || (!htaVar.b.isEmpty() && a().hasNext());
    }

    @Override // java.util.Iterator
    public final Object next() {
        this.b = true;
        int i = this.a + 1;
        this.a = i;
        hta htaVar = this.d;
        return i < htaVar.a.size() ? (Map.Entry) htaVar.a.get(this.a) : (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.b) {
            knb.g("remove() was called before next()");
            return;
        }
        this.b = false;
        int i = hta.f;
        hta htaVar = this.d;
        htaVar.c();
        if (this.a >= htaVar.a.size()) {
            a().remove();
            return;
        }
        int i2 = this.a;
        this.a = i2 - 1;
        htaVar.i(i2);
    }
}
