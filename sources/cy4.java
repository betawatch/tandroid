// default package

import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class cy4 extends AbstractList implements List, RandomAccess {
    public final Object[] a;
    public final lx4[] b;
    public final pd3 c;

    public cy4(List list, lx4[] lx4VarArr, pd3 pd3Var) {
        this.a = list.toArray();
        this.b = lx4VarArr;
        this.c = pd3Var;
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
                if (!(obj instanceof uu6)) {
                    return -1;
                }
                lx4 G = this.c.G((uu6) obj);
                lx4[] lx4VarArr = this.b;
                if (G != null && (binarySearch = Arrays.binarySearch(lx4VarArr, G, lx4.k)) >= 0 && lx4VarArr[binarySearch] == G) {
                    return objArr.length + binarySearch;
                }
                if (G == null) {
                    return -1;
                }
                for (int i2 = 0; i2 < lx4VarArr.length; i2++) {
                    if (lx4VarArr[i2].a == G.a) {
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
        return qs9.k(sb, this.b.length, "]");
    }
}
