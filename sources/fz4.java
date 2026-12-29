// default package

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class fz4 extends AbstractList implements RandomAccess {
    public final py4[] a;
    public final nk4 b;

    public fz4(py4[] py4VarArr, nk4 nk4Var) {
        this.a = py4VarArr;
        this.b = nk4Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return this.b.I1(this.a[i]);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        py4 a2 = obj instanceof bw6 ? this.b.a2((bw6) obj) : null;
        if (a2 == null) {
            return -1;
        }
        b23 b23Var = py4.k;
        py4[] py4VarArr = this.a;
        int binarySearch = Arrays.binarySearch(py4VarArr, a2, b23Var);
        if (binarySearch >= 0 && py4VarArr[binarySearch] == a2) {
            return binarySearch;
        }
        for (int i = 0; i < py4VarArr.length; i++) {
            if (py4VarArr[i].a == a2.a) {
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
