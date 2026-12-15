// default package

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class ay4 extends AbstractList implements RandomAccess {
    public final ix4[] a;
    public final pd3 b;

    public ay4(ix4[] ix4VarArr, pd3 pd3Var) {
        this.a = ix4VarArr;
        this.b = pd3Var;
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
        ix4 G = obj instanceof qu6 ? this.b.G((qu6) obj) : null;
        if (G == null) {
            return -1;
        }
        v23 v23Var = ix4.k;
        ix4[] ix4VarArr = this.a;
        int binarySearch = Arrays.binarySearch(ix4VarArr, G, v23Var);
        if (binarySearch >= 0 && ix4VarArr[binarySearch] == G) {
            return binarySearch;
        }
        for (int i = 0; i < ix4VarArr.length; i++) {
            if (ix4VarArr[i].a == G.a) {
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
