// default package

import java.util.Iterator;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class f3a extends g3a implements Iterator {
    public e3a a;
    public boolean b = true;
    public final /* synthetic */ h3a c;

    public f3a(h3a h3aVar) {
        this.c = h3aVar;
    }

    @Override // g3a
    public final void a(e3a e3aVar) {
        e3a e3aVar2 = this.a;
        if (e3aVar == e3aVar2) {
            e3a e3aVar3 = e3aVar2.d;
            this.a = e3aVar3;
            this.b = e3aVar3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b) {
            return this.c.a != null;
        }
        e3a e3aVar = this.a;
        return (e3aVar == null || e3aVar.c == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.b) {
            this.b = false;
            e3a e3aVar = this.c.a;
            this.a = e3aVar;
            return e3aVar;
        }
        e3a e3aVar2 = this.a;
        e3a e3aVar3 = e3aVar2 != null ? e3aVar2.c : null;
        this.a = e3aVar3;
        return e3aVar3;
    }
}
