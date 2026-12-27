// default package

import java.util.Iterator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class d9a extends g9a implements Iterator {
    public e9a a;
    public e9a b;
    public final /* synthetic */ byte c;

    public d9a(e9a e9aVar, e9a e9aVar2, byte b) {
        this.c = b;
        this.a = e9aVar2;
        this.b = e9aVar;
    }

    @Override // g9a
    public final void a(e9a e9aVar) {
        e9a e9aVar2;
        e9a e9aVar3 = this.a;
        e9a e9aVar4 = null;
        if (e9aVar3 == e9aVar && e9aVar == this.b) {
            this.b = null;
            this.a = null;
            e9aVar3 = null;
        }
        e9a e9aVar5 = e9aVar3;
        if (e9aVar3 == e9aVar) {
            switch (this.c) {
                case 0:
                    e9aVar2 = e9aVar3.d;
                    break;
                default:
                    e9aVar2 = e9aVar3.c;
                    break;
            }
            e9aVar5 = e9aVar2;
            this.a = e9aVar5;
        }
        e9a e9aVar6 = this.b;
        if (e9aVar6 == e9aVar) {
            if (e9aVar6 != e9aVar5 && e9aVar5 != null) {
                e9aVar4 = b(e9aVar6);
            }
            this.b = e9aVar4;
        }
    }

    public final e9a b(e9a e9aVar) {
        switch (this.c) {
            case 0:
                return e9aVar.c;
            default:
                return e9aVar.d;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        e9a e9aVar = this.b;
        e9a e9aVar2 = this.a;
        this.b = (e9aVar == e9aVar2 || e9aVar2 == null) ? null : b(e9aVar);
        return e9aVar;
    }
}
