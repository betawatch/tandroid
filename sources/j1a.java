// default package

import java.util.Iterator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class j1a extends k1a implements Iterator {
    public i1a a;
    public boolean b = true;
    public final /* synthetic */ l1a c;

    public j1a(l1a l1aVar) {
        this.c = l1aVar;
    }

    @Override // k1a
    public final void a(i1a i1aVar) {
        i1a i1aVar2 = this.a;
        if (i1aVar == i1aVar2) {
            i1a i1aVar3 = i1aVar2.d;
            this.a = i1aVar3;
            this.b = i1aVar3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b) {
            return this.c.a != null;
        }
        i1a i1aVar = this.a;
        return (i1aVar == null || i1aVar.c == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.b) {
            this.b = false;
            i1a i1aVar = this.c.a;
            this.a = i1aVar;
            return i1aVar;
        }
        i1a i1aVar2 = this.a;
        i1a i1aVar3 = i1aVar2 != null ? i1aVar2.c : null;
        this.a = i1aVar3;
        return i1aVar3;
    }
}
