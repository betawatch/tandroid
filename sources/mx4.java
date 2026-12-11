// default package

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class mx4 extends AbstractList implements RandomAccess {
    public final vw4[] a;
    public final w64 b;

    public mx4(vw4[] vw4VarArr, w64 w64Var) {
        this.a = vw4VarArr;
        this.b = w64Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return this.b.M(this.a[i]);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        vw4 R = obj instanceof vt6 ? this.b.R((vt6) obj) : null;
        if (R == null) {
            return -1;
        }
        j23 j23Var = vw4.k;
        vw4[] vw4VarArr = this.a;
        int binarySearch = Arrays.binarySearch(vw4VarArr, R, j23Var);
        if (binarySearch >= 0 && vw4VarArr[binarySearch] == R) {
            return binarySearch;
        }
        for (int i = 0; i < vw4VarArr.length; i++) {
            if (vw4VarArr[i].a == R.a) {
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
