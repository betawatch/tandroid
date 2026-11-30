// default package

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ev4 extends AbstractList implements RandomAccess {
    public final ou4[] a;
    public final zh4 b;

    public ev4(ou4[] ou4VarArr, zh4 zh4Var) {
        this.a = ou4VarArr;
        this.b = zh4Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return this.b.M(this.a[i]);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        ou4 O = obj instanceof uq6 ? this.b.O((uq6) obj) : null;
        if (O == null) {
            return -1;
        }
        p03 p03Var = ou4.k;
        ou4[] ou4VarArr = this.a;
        int binarySearch = Arrays.binarySearch(ou4VarArr, O, p03Var);
        if (binarySearch >= 0 && ou4VarArr[binarySearch] == O) {
            return binarySearch;
        }
        for (int i = 0; i < ou4VarArr.length; i++) {
            if (ou4VarArr[i].a == O.a) {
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
