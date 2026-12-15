// default package

import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class by4 extends AbstractList implements List, RandomAccess {
    public final Object[] a;
    public final kx4[] b;
    public final pd3 c;

    public by4(List list, kx4[] kx4VarArr, pd3 pd3Var) {
        this.a = list.toArray();
        this.b = kx4VarArr;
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
                if (!(obj instanceof tu6)) {
                    return -1;
                }
                kx4 G = this.c.G((tu6) obj);
                kx4[] kx4VarArr = this.b;
                if (G != null && (binarySearch = Arrays.binarySearch(kx4VarArr, G, kx4.k)) >= 0 && kx4VarArr[binarySearch] == G) {
                    return objArr.length + binarySearch;
                }
                if (G == null) {
                    return -1;
                }
                for (int i2 = 0; i2 < kx4VarArr.length; i2++) {
                    if (kx4VarArr[i2].a == G.a) {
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
        return ps9.k(sb, this.b.length, "]");
    }
}
