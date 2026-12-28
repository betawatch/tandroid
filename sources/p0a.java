// default package

import java.util.Iterator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class p0a extends q0a implements Iterator {
    public o0a a;
    public boolean b = true;
    public final /* synthetic */ r0a c;

    public p0a(r0a r0aVar) {
        this.c = r0aVar;
    }

    @Override // q0a
    public final void a(o0a o0aVar) {
        o0a o0aVar2 = this.a;
        if (o0aVar == o0aVar2) {
            o0a o0aVar3 = o0aVar2.d;
            this.a = o0aVar3;
            this.b = o0aVar3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b) {
            return this.c.a != null;
        }
        o0a o0aVar = this.a;
        return (o0aVar == null || o0aVar.c == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.b) {
            this.b = false;
            o0a o0aVar = this.c.a;
            this.a = o0aVar;
            return o0aVar;
        }
        o0a o0aVar2 = this.a;
        o0a o0aVar3 = o0aVar2 != null ? o0aVar2.c : null;
        this.a = o0aVar3;
        return o0aVar3;
    }
}
