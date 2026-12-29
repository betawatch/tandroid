// default package

import java.util.Iterator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class i2a extends j2a implements Iterator {
    public h2a a;
    public boolean b = true;
    public final /* synthetic */ k2a c;

    public i2a(k2a k2aVar) {
        this.c = k2aVar;
    }

    @Override // j2a
    public final void a(h2a h2aVar) {
        h2a h2aVar2 = this.a;
        if (h2aVar == h2aVar2) {
            h2a h2aVar3 = h2aVar2.d;
            this.a = h2aVar3;
            this.b = h2aVar3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b) {
            return this.c.a != null;
        }
        h2a h2aVar = this.a;
        return (h2aVar == null || h2aVar.c == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.b) {
            this.b = false;
            h2a h2aVar = this.c.a;
            this.a = h2aVar;
            return h2aVar;
        }
        h2a h2aVar2 = this.a;
        h2a h2aVar3 = h2aVar2 != null ? h2aVar2.c : null;
        this.a = h2aVar3;
        return h2aVar3;
    }
}
