// default package

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ssa extends vsa {
    public final /* synthetic */ byte b;
    public final /* synthetic */ d16 c;
    public final /* synthetic */ d16 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ssa(d16 d16Var, d16 d16Var2, byte b) {
        super((byte) 1);
        this.b = b;
        this.c = d16Var;
        this.d = d16Var2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.b;
        d16 d16Var = this.d;
        d16 d16Var2 = this.c;
        switch (b) {
            case 0:
                if (d16Var2.contains(obj) && d16Var.contains(obj)) {
                    break;
                }
                break;
            default:
                if (d16Var2.contains(obj) && !((u4b) d16Var).d.equals(obj)) {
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
        d16 d16Var = this.c;
        d16 d16Var2 = this.d;
        switch (b) {
            case 0:
                return Collections.disjoint(d16Var2, d16Var);
            default:
                return ((u4b) d16Var2).containsAll(d16Var);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.b) {
            case 0:
                return new e76(this);
            default:
                return new e76(this, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.b;
        d16 d16Var = this.d;
        d16 d16Var2 = this.c;
        int i = 0;
        switch (b) {
            case 0:
                Iterator it = d16Var2.iterator();
                while (it.hasNext()) {
                    if (d16Var.contains(it.next())) {
                        i++;
                    }
                }
                break;
            default:
                Iterator it2 = d16Var2.iterator();
                while (it2.hasNext()) {
                    if (!((u4b) d16Var).d.equals(it2.next())) {
                        i++;
                    }
                }
                break;
        }
        return i;
    }
}
