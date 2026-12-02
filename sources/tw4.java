// default package

import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class tw4 extends AbstractList implements List, RandomAccess {
    public final Object[] a;
    public final ew4[] b;
    public final xw4 c;

    public tw4(List list, ew4[] ew4VarArr, xw4 xw4Var) {
        this.a = list.toArray();
        this.b = ew4VarArr;
        this.c = xw4Var;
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
        return this.c.a(this.b[i - objArr.length]);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int binarySearch;
        int i = 0;
        while (true) {
            Object[] objArr = this.a;
            if (i >= objArr.length) {
                if (!(obj instanceof ls6)) {
                    return -1;
                }
                ew4 b = this.c.b((ls6) obj);
                ew4[] ew4VarArr = this.b;
                if (b != null && (binarySearch = Arrays.binarySearch(ew4VarArr, b, ew4.k)) >= 0 && ew4VarArr[binarySearch] == b) {
                    return objArr.length + binarySearch;
                }
                if (b == null) {
                    return -1;
                }
                for (int i2 = 0; i2 < ew4VarArr.length; i2++) {
                    if (ew4VarArr[i2].a == b.a) {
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
        return dn9.l(sb, this.b.length, "]");
    }
}
