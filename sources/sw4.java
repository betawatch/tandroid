// default package

import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class sw4 extends AbstractList implements List, RandomAccess {
    public final Object[] a;
    public final dw4[] b;
    public final ww4 c;

    public sw4(List list, dw4[] dw4VarArr, ww4 ww4Var) {
        this.a = list.toArray();
        this.b = dw4VarArr;
        this.c = ww4Var;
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
                if (!(obj instanceof ks6)) {
                    return -1;
                }
                dw4 b = this.c.b((ks6) obj);
                dw4[] dw4VarArr = this.b;
                if (b != null && (binarySearch = Arrays.binarySearch(dw4VarArr, b, dw4.k)) >= 0 && dw4VarArr[binarySearch] == b) {
                    return objArr.length + binarySearch;
                }
                if (b == null) {
                    return -1;
                }
                for (int i2 = 0; i2 < dw4VarArr.length; i2++) {
                    if (dw4VarArr[i2].a == b.a) {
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
        return cn9.l(sb, this.b.length, "]");
    }
}
