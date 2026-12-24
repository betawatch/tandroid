// default package

import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class j35 extends AbstractList implements List, RandomAccess {
    public final Object[] a;
    public final u25[] b;
    public final up4 c;

    public j35(List list, u25[] u25VarArr, up4 up4Var) {
        this.a = list.toArray();
        this.b = u25VarArr;
        this.c = up4Var;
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
                if (!(obj instanceof a27)) {
                    return -1;
                }
                u25 D = this.c.D((a27) obj);
                u25[] u25VarArr = this.b;
                if (D != null && (binarySearch = Arrays.binarySearch(u25VarArr, D, u25.k)) >= 0 && u25VarArr[binarySearch] == D) {
                    return objArr.length + binarySearch;
                }
                if (D == null) {
                    return -1;
                }
                for (int i2 = 0; i2 < u25VarArr.length; i2++) {
                    if (u25VarArr[i2].a == D.a) {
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
        return xyb.i(sb, this.b.length, "]");
    }
}
