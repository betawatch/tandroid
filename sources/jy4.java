// default package

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class jy4 extends AbstractList implements RandomAccess {
    public final sx4[] a;
    public final en4 b;

    public jy4(sx4[] sx4VarArr, en4 en4Var) {
        this.a = sx4VarArr;
        this.b = en4Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return this.b.I(this.a[i]);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        sx4 L = obj instanceof xv6 ? this.b.L((xv6) obj) : null;
        if (L == null) {
            return -1;
        }
        t23 t23Var = sx4.k;
        sx4[] sx4VarArr = this.a;
        int binarySearch = Arrays.binarySearch(sx4VarArr, L, t23Var);
        if (binarySearch >= 0 && sx4VarArr[binarySearch] == L) {
            return binarySearch;
        }
        for (int i = 0; i < sx4VarArr.length; i++) {
            if (sx4VarArr[i].a == L.a) {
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
