// default package

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class cy4 extends AbstractList implements RandomAccess {
    public final kx4[] a;
    public final pd3 b;

    public cy4(kx4[] kx4VarArr, pd3 pd3Var) {
        this.a = kx4VarArr;
        this.b = pd3Var;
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
        kx4 G = obj instanceof tu6 ? this.b.G((tu6) obj) : null;
        if (G == null) {
            return -1;
        }
        v23 v23Var = kx4.k;
        kx4[] kx4VarArr = this.a;
        int binarySearch = Arrays.binarySearch(kx4VarArr, G, v23Var);
        if (binarySearch >= 0 && kx4VarArr[binarySearch] == G) {
            return binarySearch;
        }
        for (int i = 0; i < kx4VarArr.length; i++) {
            if (kx4VarArr[i].a == G.a) {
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
