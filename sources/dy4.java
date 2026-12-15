// default package

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class dy4 extends AbstractList implements RandomAccess {
    public final lx4[] a;
    public final pd3 b;

    public dy4(lx4[] lx4VarArr, pd3 pd3Var) {
        this.a = lx4VarArr;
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
        lx4 G = obj instanceof uu6 ? this.b.G((uu6) obj) : null;
        if (G == null) {
            return -1;
        }
        v23 v23Var = lx4.k;
        lx4[] lx4VarArr = this.a;
        int binarySearch = Arrays.binarySearch(lx4VarArr, G, v23Var);
        if (binarySearch >= 0 && lx4VarArr[binarySearch] == G) {
            return binarySearch;
        }
        for (int i = 0; i < lx4VarArr.length; i++) {
            if (lx4VarArr[i].a == G.a) {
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
