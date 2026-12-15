// default package

import java.util.Iterator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class h1a extends k1a implements Iterator {
    public i1a a;
    public i1a b;
    public final /* synthetic */ byte c;

    public h1a(i1a i1aVar, i1a i1aVar2, byte b) {
        this.c = b;
        this.a = i1aVar2;
        this.b = i1aVar;
    }

    @Override // k1a
    public final void a(i1a i1aVar) {
        i1a i1aVar2;
        i1a i1aVar3 = this.a;
        i1a i1aVar4 = null;
        if (i1aVar3 == i1aVar && i1aVar == this.b) {
            this.b = null;
            this.a = null;
            i1aVar3 = null;
        }
        i1a i1aVar5 = i1aVar3;
        if (i1aVar3 == i1aVar) {
            switch (this.c) {
                case 0:
                    i1aVar2 = i1aVar3.d;
                    break;
                default:
                    i1aVar2 = i1aVar3.c;
                    break;
            }
            i1aVar5 = i1aVar2;
            this.a = i1aVar5;
        }
        i1a i1aVar6 = this.b;
        if (i1aVar6 == i1aVar) {
            if (i1aVar6 != i1aVar5 && i1aVar5 != null) {
                i1aVar4 = b(i1aVar6);
            }
            this.b = i1aVar4;
        }
    }

    public final i1a b(i1a i1aVar) {
        switch (this.c) {
            case 0:
                return i1aVar.c;
            default:
                return i1aVar.d;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        i1a i1aVar = this.b;
        i1a i1aVar2 = this.a;
        this.b = (i1aVar == i1aVar2 || i1aVar2 == null) ? null : b(i1aVar);
        return i1aVar;
    }
}
