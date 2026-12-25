// default package

import java.util.Iterator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class m9a extends n9a implements Iterator {
    public l9a a;
    public boolean b = true;
    public final /* synthetic */ o9a c;

    public m9a(o9a o9aVar) {
        this.c = o9aVar;
    }

    @Override // n9a
    public final void a(l9a l9aVar) {
        l9a l9aVar2 = this.a;
        if (l9aVar == l9aVar2) {
            l9a l9aVar3 = l9aVar2.d;
            this.a = l9aVar3;
            this.b = l9aVar3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b) {
            return this.c.a != null;
        }
        l9a l9aVar = this.a;
        return (l9aVar == null || l9aVar.c == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.b) {
            this.b = false;
            l9a l9aVar = this.c.a;
            this.a = l9aVar;
            return l9aVar;
        }
        l9a l9aVar2 = this.a;
        l9a l9aVar3 = l9aVar2 != null ? l9aVar2.c : null;
        this.a = l9aVar3;
        return l9aVar3;
    }
}
