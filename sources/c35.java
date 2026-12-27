// default package

import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class c35 extends AbstractList implements List, RandomAccess {
    public final Object[] a;
    public final n25[] b;
    public final g35 c;

    public c35(List list, n25[] n25VarArr, g35 g35Var) {
        this.a = list.toArray();
        this.b = n25VarArr;
        this.c = g35Var;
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
                if (!(obj instanceof f17)) {
                    return -1;
                }
                n25 b = this.c.b((f17) obj);
                n25[] n25VarArr = this.b;
                if (b != null && (binarySearch = Arrays.binarySearch(n25VarArr, b, n25.k)) >= 0 && n25VarArr[binarySearch] == b) {
                    return objArr.length + binarySearch;
                }
                if (b == null) {
                    return -1;
                }
                for (int i2 = 0; i2 < n25VarArr.length; i2++) {
                    if (n25VarArr[i2].a == b.a) {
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
        return uwb.j(sb, this.b.length, "]");
    }
}
