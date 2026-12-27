// default package

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class sta extends vta {
    public final /* synthetic */ byte b;
    public final /* synthetic */ f16 c;
    public final /* synthetic */ f16 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sta(f16 f16Var, f16 f16Var2, byte b) {
        super((byte) 1);
        this.b = b;
        this.c = f16Var;
        this.d = f16Var2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.b;
        f16 f16Var = this.d;
        f16 f16Var2 = this.c;
        switch (b) {
            case 0:
                if (f16Var2.contains(obj) && f16Var.contains(obj)) {
                    break;
                }
                break;
            default:
                if (f16Var2.contains(obj) && !((t5b) f16Var).d.equals(obj)) {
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
        f16 f16Var = this.c;
        f16 f16Var2 = this.d;
        switch (b) {
            case 0:
                return Collections.disjoint(f16Var2, f16Var);
            default:
                return ((t5b) f16Var2).containsAll(f16Var);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.b) {
            case 0:
                return new g76(this);
            default:
                return new g76(this, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.b;
        f16 f16Var = this.d;
        f16 f16Var2 = this.c;
        int i = 0;
        switch (b) {
            case 0:
                Iterator it = f16Var2.iterator();
                while (it.hasNext()) {
                    if (f16Var.contains(it.next())) {
                        i++;
                    }
                }
                break;
            default:
                Iterator it2 = f16Var2.iterator();
                while (it2.hasNext()) {
                    if (!((t5b) f16Var).d.equals(it2.next())) {
                        i++;
                    }
                }
                break;
        }
        return i;
    }
}
