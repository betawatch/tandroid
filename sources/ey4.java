// default package

import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ey4 extends AbstractList implements List, RandomAccess {
    public final Object[] a;
    public final nx4[] b;
    public final pd3 c;

    public ey4(List list, nx4[] nx4VarArr, pd3 pd3Var) {
        this.a = list.toArray();
        this.b = nx4VarArr;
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
                if (!(obj instanceof wu6)) {
                    return -1;
                }
                nx4 G = this.c.G((wu6) obj);
                nx4[] nx4VarArr = this.b;
                if (G != null && (binarySearch = Arrays.binarySearch(nx4VarArr, G, nx4.k)) >= 0 && nx4VarArr[binarySearch] == G) {
                    return objArr.length + binarySearch;
                }
                if (G == null) {
                    return -1;
                }
                for (int i2 = 0; i2 < nx4VarArr.length; i2++) {
                    if (nx4VarArr[i2].a == G.a) {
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
        return ss9.k(sb, this.b.length, "]");
    }
}
