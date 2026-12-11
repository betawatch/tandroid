// default package

import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class lx4 extends AbstractList implements List, RandomAccess {
    public final Object[] a;
    public final vw4[] b;
    public final w64 c;

    public lx4(List list, vw4[] vw4VarArr, w64 w64Var) {
        this.a = list.toArray();
        this.b = vw4VarArr;
        this.c = w64Var;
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
        return this.c.M(this.b[i - objArr.length]);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int binarySearch;
        int i = 0;
        while (true) {
            Object[] objArr = this.a;
            if (i >= objArr.length) {
                if (!(obj instanceof vt6)) {
                    return -1;
                }
                vw4 R = this.c.R((vt6) obj);
                vw4[] vw4VarArr = this.b;
                if (R != null && (binarySearch = Arrays.binarySearch(vw4VarArr, R, vw4.k)) >= 0 && vw4VarArr[binarySearch] == R) {
                    return objArr.length + binarySearch;
                }
                if (R == null) {
                    return -1;
                }
                for (int i2 = 0; i2 < vw4VarArr.length; i2++) {
                    if (vw4VarArr[i2].a == R.a) {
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
        return gp9.l(sb, this.b.length, "]");
    }
}
