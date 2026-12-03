// default package

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class tw4 extends AbstractList implements RandomAccess {
    public final dw4[] a;
    public final ww4 b;

    public tw4(dw4[] dw4VarArr, ww4 ww4Var) {
        this.a = dw4VarArr;
        this.b = ww4Var;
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
        dw4 b = obj instanceof ks6 ? this.b.b((ks6) obj) : null;
        if (b == null) {
            return -1;
        }
        b23 b23Var = dw4.k;
        dw4[] dw4VarArr = this.a;
        int binarySearch = Arrays.binarySearch(dw4VarArr, b, b23Var);
        if (binarySearch >= 0 && dw4VarArr[binarySearch] == b) {
            return binarySearch;
        }
        for (int i = 0; i < dw4VarArr.length; i++) {
            if (dw4VarArr[i].a == b.a) {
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
