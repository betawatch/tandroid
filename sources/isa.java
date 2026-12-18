// default package

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class isa extends lsa {
    public final /* synthetic */ byte b;
    public final /* synthetic */ g06 c;
    public final /* synthetic */ g06 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ isa(g06 g06Var, g06 g06Var2, byte b) {
        super((byte) 1);
        this.b = b;
        this.c = g06Var;
        this.d = g06Var2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.b;
        g06 g06Var = this.d;
        g06 g06Var2 = this.c;
        switch (b) {
            case 0:
                if (g06Var2.contains(obj) && g06Var.contains(obj)) {
                    break;
                }
                break;
            default:
                if (g06Var2.contains(obj) && !((e4b) g06Var).d.equals(obj)) {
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
        g06 g06Var = this.c;
        g06 g06Var2 = this.d;
        switch (b) {
            case 0:
                return Collections.disjoint(g06Var2, g06Var);
            default:
                return ((e4b) g06Var2).containsAll(g06Var);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.b) {
            case 0:
                return new g66(this);
            default:
                return new g66(this, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.b;
        g06 g06Var = this.d;
        g06 g06Var2 = this.c;
        int i = 0;
        switch (b) {
            case 0:
                Iterator it = g06Var2.iterator();
                while (it.hasNext()) {
                    if (g06Var.contains(it.next())) {
                        i++;
                    }
                }
                break;
            default:
                Iterator it2 = g06Var2.iterator();
                while (it2.hasNext()) {
                    if (!((e4b) g06Var).d.equals(it2.next())) {
                        i++;
                    }
                }
                break;
        }
        return i;
    }
}
