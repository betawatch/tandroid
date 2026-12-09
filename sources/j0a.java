// default package

import java.util.Iterator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class j0a extends k0a implements Iterator {
    public i0a a;
    public boolean b = true;
    public final /* synthetic */ l0a c;

    public j0a(l0a l0aVar) {
        this.c = l0aVar;
    }

    @Override // k0a
    public final void a(i0a i0aVar) {
        i0a i0aVar2 = this.a;
        if (i0aVar == i0aVar2) {
            i0a i0aVar3 = i0aVar2.d;
            this.a = i0aVar3;
            this.b = i0aVar3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b) {
            return this.c.a != null;
        }
        i0a i0aVar = this.a;
        return (i0aVar == null || i0aVar.c == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.b) {
            this.b = false;
            i0a i0aVar = this.c.a;
            this.a = i0aVar;
            return i0aVar;
        }
        i0a i0aVar2 = this.a;
        i0a i0aVar3 = i0aVar2 != null ? i0aVar2.c : null;
        this.a = i0aVar3;
        return i0aVar3;
    }
}
