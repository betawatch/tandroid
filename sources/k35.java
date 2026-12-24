// default package

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class k35 extends AbstractList implements RandomAccess {
    public final u25[] a;
    public final up4 b;

    public k35(u25[] u25VarArr, up4 up4Var) {
        this.a = u25VarArr;
        this.b = up4Var;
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
        u25 D = obj instanceof a27 ? this.b.D((a27) obj) : null;
        if (D == null) {
            return -1;
        }
        d53 d53Var = u25.k;
        u25[] u25VarArr = this.a;
        int binarySearch = Arrays.binarySearch(u25VarArr, D, d53Var);
        if (binarySearch >= 0 && u25VarArr[binarySearch] == D) {
            return binarySearch;
        }
        for (int i = 0; i < u25VarArr.length; i++) {
            if (u25VarArr[i].a == D.a) {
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
