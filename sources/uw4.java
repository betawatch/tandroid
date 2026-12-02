// default package

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class uw4 extends AbstractList implements RandomAccess {
    public final ew4[] a;
    public final xw4 b;

    public uw4(ew4[] ew4VarArr, xw4 xw4Var) {
        this.a = ew4VarArr;
        this.b = xw4Var;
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
        ew4 b = obj instanceof ls6 ? this.b.b((ls6) obj) : null;
        if (b == null) {
            return -1;
        }
        b23 b23Var = ew4.k;
        ew4[] ew4VarArr = this.a;
        int binarySearch = Arrays.binarySearch(ew4VarArr, b, b23Var);
        if (binarySearch >= 0 && ew4VarArr[binarySearch] == b) {
            return binarySearch;
        }
        for (int i = 0; i < ew4VarArr.length; i++) {
            if (ew4VarArr[i].a == b.a) {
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
