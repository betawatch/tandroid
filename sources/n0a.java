// default package

import java.util.Iterator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class n0a extends q0a implements Iterator {
    public o0a a;
    public o0a b;
    public final /* synthetic */ byte c;

    public n0a(o0a o0aVar, o0a o0aVar2, byte b) {
        this.c = b;
        this.a = o0aVar2;
        this.b = o0aVar;
    }

    @Override // q0a
    public final void a(o0a o0aVar) {
        o0a o0aVar2;
        o0a o0aVar3 = this.a;
        o0a o0aVar4 = null;
        if (o0aVar3 == o0aVar && o0aVar == this.b) {
            this.b = null;
            this.a = null;
            o0aVar3 = null;
        }
        o0a o0aVar5 = o0aVar3;
        if (o0aVar3 == o0aVar) {
            switch (this.c) {
                case 0:
                    o0aVar2 = o0aVar3.d;
                    break;
                default:
                    o0aVar2 = o0aVar3.c;
                    break;
            }
            o0aVar5 = o0aVar2;
            this.a = o0aVar5;
        }
        o0a o0aVar6 = this.b;
        if (o0aVar6 == o0aVar) {
            if (o0aVar6 != o0aVar5 && o0aVar5 != null) {
                o0aVar4 = b(o0aVar6);
            }
            this.b = o0aVar4;
        }
    }

    public final o0a b(o0a o0aVar) {
        switch (this.c) {
            case 0:
                return o0aVar.c;
            default:
                return o0aVar.d;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        o0a o0aVar = this.b;
        o0a o0aVar2 = this.a;
        this.b = (o0aVar == o0aVar2 || o0aVar2 == null) ? null : b(o0aVar);
        return o0aVar;
    }
}
