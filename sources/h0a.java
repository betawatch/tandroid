// default package

import java.util.Iterator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class h0a extends k0a implements Iterator {
    public i0a a;
    public i0a b;
    public final /* synthetic */ byte c;

    public h0a(i0a i0aVar, i0a i0aVar2, byte b) {
        this.c = b;
        this.a = i0aVar2;
        this.b = i0aVar;
    }

    @Override // k0a
    public final void a(i0a i0aVar) {
        i0a i0aVar2;
        i0a i0aVar3 = this.a;
        i0a i0aVar4 = null;
        if (i0aVar3 == i0aVar && i0aVar == this.b) {
            this.b = null;
            this.a = null;
            i0aVar3 = null;
        }
        i0a i0aVar5 = i0aVar3;
        if (i0aVar3 == i0aVar) {
            switch (this.c) {
                case 0:
                    i0aVar2 = i0aVar3.d;
                    break;
                default:
                    i0aVar2 = i0aVar3.c;
                    break;
            }
            i0aVar5 = i0aVar2;
            this.a = i0aVar5;
        }
        i0a i0aVar6 = this.b;
        if (i0aVar6 == i0aVar) {
            if (i0aVar6 != i0aVar5 && i0aVar5 != null) {
                i0aVar4 = b(i0aVar6);
            }
            this.b = i0aVar4;
        }
    }

    public final i0a b(i0a i0aVar) {
        switch (this.c) {
            case 0:
                return i0aVar.c;
            default:
                return i0aVar.d;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        i0a i0aVar = this.b;
        i0a i0aVar2 = this.a;
        this.b = (i0aVar == i0aVar2 || i0aVar2 == null) ? null : b(i0aVar);
        return i0aVar;
    }
}
