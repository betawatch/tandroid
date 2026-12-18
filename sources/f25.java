// default package

import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class f25 extends AbstractList implements List, RandomAccess {
    public final Object[] a;
    public final q15[] b;
    public final br4 c;

    public f25(List list, q15[] q15VarArr, br4 br4Var) {
        this.a = list.toArray();
        this.b = q15VarArr;
        this.c = br4Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        Object[] objArr = this.a;
        if (i < objArr.length) {
            return objArr[i];
        }
        return this.c.A(this.b[i - objArr.length]);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int binarySearch;
        int i = 0;
        while (true) {
            Object[] objArr = this.a;
            if (i >= objArr.length) {
                if (!(obj instanceof p07)) {
                    return -1;
                }
                q15 C = this.c.C((p07) obj);
                q15[] q15VarArr = this.b;
                if (C != null && (binarySearch = Arrays.binarySearch(q15VarArr, C, q15.k)) >= 0 && q15VarArr[binarySearch] == C) {
                    return objArr.length + binarySearch;
                }
                if (C == null) {
                    return -1;
                }
                for (int i2 = 0; i2 < q15VarArr.length; i2++) {
                    if (q15VarArr[i2].a == C.a) {
                        return objArr.length + i2;
                    }
                }
                return -1;
            }
            if (objArr[i] == obj) {
                return i;
            }
            i++;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        return indexOf(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.length + this.b.length;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        StringBuilder sb = new StringBuilder("GalleryPhotoList[");
        sb.append(this.a.length);
        sb.append(" + ");
        return cyb.h(sb, this.b.length, "]");
    }
}
