// default package

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class aw4 extends AbstractList implements RandomAccess {
    public final kv4[] a;
    public final eo3 b;

    public aw4(kv4[] kv4VarArr, eo3 eo3Var) {
        this.a = kv4VarArr;
        this.b = eo3Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return this.b.B(this.a[i]);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        kv4 J = obj instanceof rr6 ? this.b.J((rr6) obj) : null;
        if (J == null) {
            return -1;
        }
        i13 i13Var = kv4.k;
        kv4[] kv4VarArr = this.a;
        int binarySearch = Arrays.binarySearch(kv4VarArr, J, i13Var);
        if (binarySearch >= 0 && kv4VarArr[binarySearch] == J) {
            return binarySearch;
        }
        for (int i = 0; i < kv4VarArr.length; i++) {
            if (kv4VarArr[i].a == J.a) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        return indexOf(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.length;
    }
}
