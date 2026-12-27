// default package

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class e35 extends AbstractList implements RandomAccess {
    public final o25[] a;
    public final h35 b;

    public e35(o25[] o25VarArr, h35 h35Var) {
        this.a = o25VarArr;
        this.b = h35Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return this.b.a(this.a[i]);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        o25 b = obj instanceof t17 ? this.b.b((t17) obj) : null;
        if (b == null) {
            return -1;
        }
        v43 v43Var = o25.k;
        o25[] o25VarArr = this.a;
        int binarySearch = Arrays.binarySearch(o25VarArr, b, v43Var);
        if (binarySearch >= 0 && o25VarArr[binarySearch] == b) {
            return binarySearch;
        }
        for (int i = 0; i < o25VarArr.length; i++) {
            if (o25VarArr[i].a == b.a) {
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
