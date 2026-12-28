// default package

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ija extends lja {
    public final /* synthetic */ byte b;
    public final /* synthetic */ pv5 c;
    public final /* synthetic */ pv5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ija(pv5 pv5Var, pv5 pv5Var2, byte b) {
        super((byte) 1);
        this.b = b;
        this.c = pv5Var;
        this.d = pv5Var2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.b;
        pv5 pv5Var = this.d;
        pv5 pv5Var2 = this.c;
        switch (b) {
            case 0:
                if (pv5Var2.contains(obj) && pv5Var.contains(obj)) {
                    break;
                }
                break;
            default:
                if (pv5Var2.contains(obj) && !((sua) pv5Var).d.equals(obj)) {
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
        pv5 pv5Var = this.c;
        pv5 pv5Var2 = this.d;
        switch (b) {
            case 0:
                return Collections.disjoint(pv5Var2, pv5Var);
            default:
                return ((sua) pv5Var2).containsAll(pv5Var);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.b) {
            case 0:
                return new o16(this);
            default:
                return new o16(this, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.b;
        pv5 pv5Var = this.d;
        pv5 pv5Var2 = this.c;
        int i = 0;
        switch (b) {
            case 0:
                Iterator it = pv5Var2.iterator();
                while (it.hasNext()) {
                    if (pv5Var.contains(it.next())) {
                        i++;
                    }
                }
                break;
            default:
                Iterator it2 = pv5Var2.iterator();
                while (it2.hasNext()) {
                    if (!((sua) pv5Var).d.equals(it2.next())) {
                        i++;
                    }
                }
                break;
        }
        return i;
    }
}
