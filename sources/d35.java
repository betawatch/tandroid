// default package

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class d35 extends AbstractList implements RandomAccess {
    public final n25[] a;
    public final g35 b;

    public d35(n25[] n25VarArr, g35 g35Var) {
        this.a = n25VarArr;
        this.b = g35Var;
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
        n25 b = obj instanceof f17 ? this.b.b((f17) obj) : null;
        if (b == null) {
            return -1;
        }
        u43 u43Var = n25.k;
        n25[] n25VarArr = this.a;
        int binarySearch = Arrays.binarySearch(n25VarArr, b, u43Var);
        if (binarySearch >= 0 && n25VarArr[binarySearch] == b) {
            return binarySearch;
        }
        for (int i = 0; i < n25VarArr.length; i++) {
            if (n25VarArr[i].a == b.a) {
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
