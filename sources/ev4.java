// default package

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class ev4 extends AbstractList implements RandomAccess {
    public final ou4[] a;
    public final ci4 b;

    public ev4(ou4[] ou4VarArr, ci4 ci4Var) {
        this.a = ou4VarArr;
        this.b = ci4Var;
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
        ou4 O = obj instanceof lq6 ? this.b.O((lq6) obj) : null;
        if (O == null) {
            return -1;
        }
        k13 k13Var = ou4.k;
        ou4[] ou4VarArr = this.a;
        int binarySearch = Arrays.binarySearch(ou4VarArr, O, k13Var);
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
