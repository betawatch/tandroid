// default package

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class ez4 extends AbstractList implements RandomAccess {
    public final oy4[] a;
    public final mk4 b;

    public ez4(oy4[] oy4VarArr, mk4 mk4Var) {
        this.a = oy4VarArr;
        this.b = mk4Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return this.b.H1(this.a[i]);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        oy4 a2 = obj instanceof uu6 ? this.b.a2((uu6) obj) : null;
        if (a2 == null) {
            return -1;
        }
        a23 a23Var = oy4.k;
        oy4[] oy4VarArr = this.a;
        int binarySearch = Arrays.binarySearch(oy4VarArr, a2, a23Var);
        if (binarySearch >= 0 && oy4VarArr[binarySearch] == a2) {
            return binarySearch;
        }
        for (int i = 0; i < oy4VarArr.length; i++) {
            if (oy4VarArr[i].a == a2.a) {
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
