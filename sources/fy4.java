// default package

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class fy4 extends AbstractList implements RandomAccess {
    public final nx4[] a;
    public final pd3 b;

    public fy4(nx4[] nx4VarArr, pd3 pd3Var) {
        this.a = nx4VarArr;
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
        nx4 G = obj instanceof wu6 ? this.b.G((wu6) obj) : null;
        if (G == null) {
            return -1;
        }
        v23 v23Var = nx4.k;
        nx4[] nx4VarArr = this.a;
        int binarySearch = Arrays.binarySearch(nx4VarArr, G, v23Var);
        if (binarySearch >= 0 && nx4VarArr[binarySearch] == G) {
            return binarySearch;
        }
        for (int i = 0; i < nx4VarArr.length; i++) {
            if (nx4VarArr[i].a == G.a) {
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
