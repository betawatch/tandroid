// default package

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class pw4 extends AbstractList implements RandomAccess {
    public final zv4[] a;
    public final bn3 b;

    public pw4(zv4[] zv4VarArr, bn3 bn3Var) {
        this.a = zv4VarArr;
        this.b = bn3Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return this.b.o(this.a[i]);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        zv4 p = obj instanceof ds6 ? this.b.p((ds6) obj) : null;
        if (p == null) {
            return -1;
        }
        m03 m03Var = zv4.k;
        zv4[] zv4VarArr = this.a;
        int binarySearch = Arrays.binarySearch(zv4VarArr, p, m03Var);
        if (binarySearch >= 0 && zv4VarArr[binarySearch] == p) {
            return binarySearch;
        }
        for (int i = 0; i < zv4VarArr.length; i++) {
            if (zv4VarArr[i].a == p.a) {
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
