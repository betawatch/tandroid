// default package

import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class dx4 extends AbstractList implements List, RandomAccess {
    public final Object[] a;
    public final nw4[] b;
    public final ap3 c;

    public dx4(List list, nw4[] nw4VarArr, ap3 ap3Var) {
        this.a = list.toArray();
        this.b = nw4VarArr;
        this.c = ap3Var;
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
        return this.c.C(this.b[i - objArr.length]);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int binarySearch;
        int i = 0;
        while (true) {
            Object[] objArr = this.a;
            if (i >= objArr.length) {
                if (!(obj instanceof ws6)) {
                    return -1;
                }
                nw4 I = this.c.I((ws6) obj);
                nw4[] nw4VarArr = this.b;
                if (I != null && (binarySearch = Arrays.binarySearch(nw4VarArr, I, nw4.k)) >= 0 && nw4VarArr[binarySearch] == I) {
                    return objArr.length + binarySearch;
                }
                if (I == null) {
                    return -1;
                }
                for (int i2 = 0; i2 < nw4VarArr.length; i2++) {
                    if (nw4VarArr[i2].a == I.a) {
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
        return io9.k(sb, this.b.length, "]");
    }
}
