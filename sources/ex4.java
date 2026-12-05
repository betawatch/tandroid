// default package

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ex4 extends AbstractList implements RandomAccess {
    public final nw4[] a;
    public final ap3 b;

    public ex4(nw4[] nw4VarArr, ap3 ap3Var) {
        this.a = nw4VarArr;
        this.b = ap3Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return this.b.C(this.a[i]);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        nw4 I = obj instanceof ws6 ? this.b.I((ws6) obj) : null;
        if (I == null) {
            return -1;
        }
        b23 b23Var = nw4.k;
        nw4[] nw4VarArr = this.a;
        int binarySearch = Arrays.binarySearch(nw4VarArr, I, b23Var);
        if (binarySearch >= 0 && nw4VarArr[binarySearch] == I) {
            return binarySearch;
        }
        for (int i = 0; i < nw4VarArr.length; i++) {
            if (nw4VarArr[i].a == I.a) {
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
