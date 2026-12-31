// default package

import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class ow4 extends AbstractList implements List, RandomAccess {
    public final Object[] a;
    public final zv4[] b;
    public final bn3 c;

    public ow4(List list, zv4[] zv4VarArr, bn3 bn3Var) {
        this.a = list.toArray();
        this.b = zv4VarArr;
        this.c = bn3Var;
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
        return this.c.o(this.b[i - objArr.length]);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int binarySearch;
        int i = 0;
        while (true) {
            Object[] objArr = this.a;
            if (i >= objArr.length) {
                if (!(obj instanceof ds6)) {
                    return -1;
                }
                zv4 p = this.c.p((ds6) obj);
                zv4[] zv4VarArr = this.b;
                if (p != null && (binarySearch = Arrays.binarySearch(zv4VarArr, p, zv4.k)) >= 0 && zv4VarArr[binarySearch] == p) {
                    return objArr.length + binarySearch;
                }
                if (p == null) {
                    return -1;
                }
                for (int i2 = 0; i2 < zv4VarArr.length; i2++) {
                    if (zv4VarArr[i2].a == p.a) {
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
        return loa.l(sb, this.b.length, "]");
    }
}
