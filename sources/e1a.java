// default package

import java.util.Iterator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class e1a extends h1a implements Iterator {
    public f1a a;
    public f1a b;
    public final /* synthetic */ byte c;

    public e1a(f1a f1aVar, f1a f1aVar2, byte b) {
        this.c = b;
        this.a = f1aVar2;
        this.b = f1aVar;
    }

    @Override // h1a
    public final void a(f1a f1aVar) {
        f1a f1aVar2;
        f1a f1aVar3 = this.a;
        f1a f1aVar4 = null;
        if (f1aVar3 == f1aVar && f1aVar == this.b) {
            this.b = null;
            this.a = null;
            f1aVar3 = null;
        }
        f1a f1aVar5 = f1aVar3;
        if (f1aVar3 == f1aVar) {
            switch (this.c) {
                case 0:
                    f1aVar2 = f1aVar3.d;
                    break;
                default:
                    f1aVar2 = f1aVar3.c;
                    break;
            }
            f1aVar5 = f1aVar2;
            this.a = f1aVar5;
        }
        f1a f1aVar6 = this.b;
        if (f1aVar6 == f1aVar) {
            if (f1aVar6 != f1aVar5 && f1aVar5 != null) {
                f1aVar4 = b(f1aVar6);
            }
            this.b = f1aVar4;
        }
    }

    public final f1a b(f1a f1aVar) {
        switch (this.c) {
            case 0:
                return f1aVar.c;
            default:
                return f1aVar.d;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        f1a f1aVar = this.b;
        f1a f1aVar2 = this.a;
        this.b = (f1aVar == f1aVar2 || f1aVar2 == null) ? null : b(f1aVar);
        return f1aVar;
    }
}
