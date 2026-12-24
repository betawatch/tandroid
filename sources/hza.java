// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class hza implements Iterator {
    public int a = -1;
    public boolean b;
    public Iterator c;
    public final /* synthetic */ fza d;

    public hza(fza fzaVar) {
        this.d = fzaVar;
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
        fza fzaVar = this.d;
        return i < fzaVar.a.size() || (!fzaVar.b.isEmpty() && a().hasNext());
    }

    @Override // java.util.Iterator
    public final Object next() {
        this.b = true;
        int i = this.a + 1;
        this.a = i;
        fza fzaVar = this.d;
        return i < fzaVar.a.size() ? (Map.Entry) fzaVar.a.get(this.a) : (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.b) {
            cub.b("remove() was called before next()");
            return;
        }
        this.b = false;
        int i = fza.f;
        fza fzaVar = this.d;
        fzaVar.c();
        if (this.a >= fzaVar.a.size()) {
            a().remove();
            return;
        }
        int i2 = this.a;
        this.a = i2 - 1;
        fzaVar.i(i2);
    }
}
