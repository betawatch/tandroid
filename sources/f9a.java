// default package

import java.util.Iterator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class f9a extends g9a implements Iterator {
    public e9a a;
    public boolean b = true;
    public final /* synthetic */ h9a c;

    public f9a(h9a h9aVar) {
        this.c = h9aVar;
    }

    @Override // g9a
    public final void a(e9a e9aVar) {
        e9a e9aVar2 = this.a;
        if (e9aVar == e9aVar2) {
            e9a e9aVar3 = e9aVar2.d;
            this.a = e9aVar3;
            this.b = e9aVar3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b) {
            return this.c.a != null;
        }
        e9a e9aVar = this.a;
        return (e9aVar == null || e9aVar.c == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.b) {
            this.b = false;
            e9a e9aVar = this.c.a;
            this.a = e9aVar;
            return e9aVar;
        }
        e9a e9aVar2 = this.a;
        e9a e9aVar3 = e9aVar2 != null ? e9aVar2.c : null;
        this.a = e9aVar3;
        return e9aVar3;
    }
}
