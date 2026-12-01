// default package

import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class aw4 extends AbstractList implements List, RandomAccess {
    public final Object[] a;
    public final lv4[] b;
    public final fo3 c;

    public aw4(List list, lv4[] lv4VarArr, fo3 fo3Var) {
        this.a = list.toArray();
        this.b = lv4VarArr;
        this.c = fo3Var;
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
        return this.c.B(this.b[i - objArr.length]);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int binarySearch;
        int i = 0;
        while (true) {
            Object[] objArr = this.a;
            if (i >= objArr.length) {
                if (!(obj instanceof sr6)) {
                    return -1;
                }
                lv4 J = this.c.J((sr6) obj);
                lv4[] lv4VarArr = this.b;
                if (J != null && (binarySearch = Arrays.binarySearch(lv4VarArr, J, lv4.k)) >= 0 && lv4VarArr[binarySearch] == J) {
                    return objArr.length + binarySearch;
                }
                if (J == null) {
                    return -1;
                }
                for (int i2 = 0; i2 < lv4VarArr.length; i2++) {
                    if (lv4VarArr[i2].a == J.a) {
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
        return mm9.k(sb, this.b.length, "]");
    }
}
