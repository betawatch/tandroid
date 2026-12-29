// default package

import java.util.Iterator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class g2a extends j2a implements Iterator {
    public h2a a;
    public h2a b;
    public final /* synthetic */ byte c;

    public g2a(h2a h2aVar, h2a h2aVar2, byte b) {
        this.c = b;
        this.a = h2aVar2;
        this.b = h2aVar;
    }

    @Override // j2a
    public final void a(h2a h2aVar) {
        h2a h2aVar2;
        h2a h2aVar3 = this.a;
        h2a h2aVar4 = null;
        if (h2aVar3 == h2aVar && h2aVar == this.b) {
            this.b = null;
            this.a = null;
            h2aVar3 = null;
        }
        h2a h2aVar5 = h2aVar3;
        if (h2aVar3 == h2aVar) {
            switch (this.c) {
                case 0:
                    h2aVar2 = h2aVar3.d;
                    break;
                default:
                    h2aVar2 = h2aVar3.c;
                    break;
            }
            h2aVar5 = h2aVar2;
            this.a = h2aVar5;
        }
        h2a h2aVar6 = this.b;
        if (h2aVar6 == h2aVar) {
            if (h2aVar6 != h2aVar5 && h2aVar5 != null) {
                h2aVar4 = b(h2aVar6);
            }
            this.b = h2aVar4;
        }
    }

    public final h2a b(h2a h2aVar) {
        switch (this.c) {
            case 0:
                return h2aVar.c;
            default:
                return h2aVar.d;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        h2a h2aVar = this.b;
        h2a h2aVar2 = this.a;
        this.b = (h2aVar == h2aVar2 || h2aVar2 == null) ? null : b(h2aVar);
        return h2aVar;
    }
}
