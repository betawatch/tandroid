// default package

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class bw4 extends AbstractList implements RandomAccess {
    public final lv4[] a;
    public final fo3 b;

    public bw4(lv4[] lv4VarArr, fo3 fo3Var) {
        this.a = lv4VarArr;
        this.b = fo3Var;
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
        lv4 J = obj instanceof sr6 ? this.b.J((sr6) obj) : null;
        if (J == null) {
            return -1;
        }
        i13 i13Var = lv4.k;
        lv4[] lv4VarArr = this.a;
        int binarySearch = Arrays.binarySearch(lv4VarArr, J, i13Var);
        if (binarySearch >= 0 && lv4VarArr[binarySearch] == J) {
            return binarySearch;
        }
        for (int i = 0; i < lv4VarArr.length; i++) {
            if (lv4VarArr[i].a == J.a) {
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
