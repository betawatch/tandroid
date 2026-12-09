// default package

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ox4 extends AbstractList implements RandomAccess {
    public final xw4[] a;
    public final tm4 b;

    public ox4(xw4[] xw4VarArr, tm4 tm4Var) {
        this.a = xw4VarArr;
        this.b = tm4Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return this.b.S(this.a[i]);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        xw4 W = obj instanceof hu6 ? this.b.W((hu6) obj) : null;
        if (W == null) {
            return -1;
        }
        l23 l23Var = xw4.k;
        xw4[] xw4VarArr = this.a;
        int binarySearch = Arrays.binarySearch(xw4VarArr, W, l23Var);
        if (binarySearch >= 0 && xw4VarArr[binarySearch] == W) {
            return binarySearch;
        }
        for (int i = 0; i < xw4VarArr.length; i++) {
            if (xw4VarArr[i].a == W.a) {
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
