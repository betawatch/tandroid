// default package

import java.util.Iterator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class g1a extends h1a implements Iterator {
    public f1a a;
    public boolean b = true;
    public final /* synthetic */ i1a c;

    public g1a(i1a i1aVar) {
        this.c = i1aVar;
    }

    @Override // h1a
    public final void a(f1a f1aVar) {
        f1a f1aVar2 = this.a;
        if (f1aVar == f1aVar2) {
            f1a f1aVar3 = f1aVar2.d;
            this.a = f1aVar3;
            this.b = f1aVar3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b) {
            return this.c.a != null;
        }
        f1a f1aVar = this.a;
        return (f1aVar == null || f1aVar.c == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.b) {
            this.b = false;
            f1a f1aVar = this.c.a;
            this.a = f1aVar;
            return f1aVar;
        }
        f1a f1aVar2 = this.a;
        f1a f1aVar3 = f1aVar2 != null ? f1aVar2.c : null;
        this.a = f1aVar3;
        return f1aVar3;
    }
}
