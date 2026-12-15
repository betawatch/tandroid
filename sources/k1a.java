// default package

import java.util.Iterator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class k1a extends n1a implements Iterator {
    public l1a a;
    public l1a b;
    public final /* synthetic */ byte c;

    public k1a(l1a l1aVar, l1a l1aVar2, byte b) {
        this.c = b;
        this.a = l1aVar2;
        this.b = l1aVar;
    }

    @Override // n1a
    public final void a(l1a l1aVar) {
        l1a l1aVar2;
        l1a l1aVar3 = this.a;
        l1a l1aVar4 = null;
        if (l1aVar3 == l1aVar && l1aVar == this.b) {
            this.b = null;
            this.a = null;
            l1aVar3 = null;
        }
        l1a l1aVar5 = l1aVar3;
        if (l1aVar3 == l1aVar) {
            switch (this.c) {
                case 0:
                    l1aVar2 = l1aVar3.d;
                    break;
                default:
                    l1aVar2 = l1aVar3.c;
                    break;
            }
            l1aVar5 = l1aVar2;
            this.a = l1aVar5;
        }
        l1a l1aVar6 = this.b;
        if (l1aVar6 == l1aVar) {
            if (l1aVar6 != l1aVar5 && l1aVar5 != null) {
                l1aVar4 = b(l1aVar6);
            }
            this.b = l1aVar4;
        }
    }

    public final l1a b(l1a l1aVar) {
        switch (this.c) {
            case 0:
                return l1aVar.c;
            default:
                return l1aVar.d;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        l1a l1aVar = this.b;
        l1a l1aVar2 = this.a;
        this.b = (l1aVar == l1aVar2 || l1aVar2 == null) ? null : b(l1aVar);
        return l1aVar;
    }
}
