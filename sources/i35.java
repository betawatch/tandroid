// default package

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class i35 extends AbstractList implements RandomAccess {
    public final s25[] a;
    public final sp4 b;

    public i35(s25[] s25VarArr, sp4 sp4Var) {
        this.a = s25VarArr;
        this.b = sp4Var;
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
        s25 D = obj instanceof l17 ? this.b.D((l17) obj) : null;
        if (D == null) {
            return -1;
        }
        b53 b53Var = s25.k;
        s25[] s25VarArr = this.a;
        int binarySearch = Arrays.binarySearch(s25VarArr, D, b53Var);
        if (binarySearch >= 0 && s25VarArr[binarySearch] == D) {
            return binarySearch;
        }
        for (int i = 0; i < s25VarArr.length; i++) {
            if (s25VarArr[i].a == D.a) {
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
