// default package

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class g25 extends AbstractList implements RandomAccess {
    public final q15[] a;
    public final br4 b;

    public g25(q15[] q15VarArr, br4 br4Var) {
        this.a = q15VarArr;
        this.b = br4Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return this.b.A(this.a[i]);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        q15 C = obj instanceof p07 ? this.b.C((p07) obj) : null;
        if (C == null) {
            return -1;
        }
        a43 a43Var = q15.k;
        q15[] q15VarArr = this.a;
        int binarySearch = Arrays.binarySearch(q15VarArr, C, a43Var);
        if (binarySearch >= 0 && q15VarArr[binarySearch] == C) {
            return binarySearch;
        }
        for (int i = 0; i < q15VarArr.length; i++) {
            if (q15VarArr[i].a == C.a) {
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
