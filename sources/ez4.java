// default package

import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class ez4 extends AbstractList implements List, RandomAccess {
    public final Object[] a;
    public final py4[] b;
    public final nk4 c;

    public ez4(List list, py4[] py4VarArr, nk4 nk4Var) {
        this.a = list.toArray();
        this.b = py4VarArr;
        this.c = nk4Var;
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
        return this.c.I1(this.b[i - objArr.length]);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int binarySearch;
        int i = 0;
        while (true) {
            Object[] objArr = this.a;
            if (i >= objArr.length) {
                if (!(obj instanceof bw6)) {
                    return -1;
                }
                py4 a2 = this.c.a2((bw6) obj);
                py4[] py4VarArr = this.b;
                if (a2 != null && (binarySearch = Arrays.binarySearch(py4VarArr, a2, py4.k)) >= 0 && py4VarArr[binarySearch] == a2) {
                    return objArr.length + binarySearch;
                }
                if (a2 == null) {
                    return -1;
                }
                for (int i2 = 0; i2 < py4VarArr.length; i2++) {
                    if (py4VarArr[i2].a == a2.a) {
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
        return mob.k(sb, this.b.length, "]");
    }
}
