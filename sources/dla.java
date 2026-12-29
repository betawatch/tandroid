// default package

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class dla extends gla {
    public final /* synthetic */ byte b;
    public final /* synthetic */ rv5 c;
    public final /* synthetic */ rv5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dla(rv5 rv5Var, rv5 rv5Var2, byte b) {
        super((byte) 1);
        this.b = b;
        this.c = rv5Var;
        this.d = rv5Var2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.b;
        rv5 rv5Var = this.d;
        rv5 rv5Var2 = this.c;
        switch (b) {
            case 0:
                if (rv5Var2.contains(obj) && rv5Var.contains(obj)) {
                    break;
                }
                break;
            default:
                if (rv5Var2.contains(obj) && !((mwa) rv5Var).d.equals(obj)) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        switch (this.b) {
            case 0:
                return this.c.containsAll(collection) && this.d.containsAll(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        byte b = this.b;
        rv5 rv5Var = this.c;
        rv5 rv5Var2 = this.d;
        switch (b) {
            case 0:
                return Collections.disjoint(rv5Var2, rv5Var);
            default:
                return ((mwa) rv5Var2).containsAll(rv5Var);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.b) {
            case 0:
                return new p16(this);
            default:
                return new p16(this, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.b;
        rv5 rv5Var = this.d;
        rv5 rv5Var2 = this.c;
        int i = 0;
        switch (b) {
            case 0:
                Iterator it = rv5Var2.iterator();
                while (it.hasNext()) {
                    if (rv5Var.contains(it.next())) {
                        i++;
                    }
                }
                break;
            default:
                Iterator it2 = rv5Var2.iterator();
                while (it2.hasNext()) {
                    if (!((mwa) rv5Var).d.equals(it2.next())) {
                        i++;
                    }
                }
                break;
        }
        return i;
    }
}
