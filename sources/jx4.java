// default package

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class jx4 extends AbstractList implements RandomAccess {
    public final sw4[] a;
    public final mx4 b;

    public jx4(sw4[] sw4VarArr, mx4 mx4Var) {
        this.a = sw4VarArr;
        this.b = mx4Var;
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
        sw4 b = obj instanceof ct6 ? this.b.b((ct6) obj) : null;
        if (b == null) {
            return -1;
        }
        g23 g23Var = sw4.k;
        sw4[] sw4VarArr = this.a;
        int binarySearch = Arrays.binarySearch(sw4VarArr, b, g23Var);
        if (binarySearch >= 0 && sw4VarArr[binarySearch] == b) {
            return binarySearch;
        }
        for (int i = 0; i < sw4VarArr.length; i++) {
            if (sw4VarArr[i].a == b.a) {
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
