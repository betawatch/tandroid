// default package

import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class dv4 extends AbstractList implements List, RandomAccess {
    public final Object[] a;
    public final ou4[] b;
    public final ci4 c;

    public dv4(List list, ou4[] ou4VarArr, ci4 ci4Var) {
        this.a = list.toArray();
        this.b = ou4VarArr;
        this.c = ci4Var;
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
                if (!(obj instanceof lq6)) {
                    return -1;
                }
                ou4 O = this.c.O((lq6) obj);
                ou4[] ou4VarArr = this.b;
                if (O != null && (binarySearch = Arrays.binarySearch(ou4VarArr, O, ou4.k)) >= 0 && ou4VarArr[binarySearch] == O) {
                    return objArr.length + binarySearch;
                }
                if (O == null) {
                    return -1;
                }
                for (int i2 = 0; i2 < ou4VarArr.length; i2++) {
                    if (ou4VarArr[i2].a == O.a) {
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
        return mk9.l(sb, this.b.length, "]");
    }
}
