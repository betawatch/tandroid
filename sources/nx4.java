// default package

import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class nx4 extends AbstractList implements List, RandomAccess {
    public final Object[] a;
    public final xw4[] b;
    public final tm4 c;

    public nx4(List list, xw4[] xw4VarArr, tm4 tm4Var) {
        this.a = list.toArray();
        this.b = xw4VarArr;
        this.c = tm4Var;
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
        return this.c.S(this.b[i - objArr.length]);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int binarySearch;
        int i = 0;
        while (true) {
            Object[] objArr = this.a;
            if (i >= objArr.length) {
                if (!(obj instanceof hu6)) {
                    return -1;
                }
                xw4 W = this.c.W((hu6) obj);
                xw4[] xw4VarArr = this.b;
                if (W != null && (binarySearch = Arrays.binarySearch(xw4VarArr, W, xw4.k)) >= 0 && xw4VarArr[binarySearch] == W) {
                    return objArr.length + binarySearch;
                }
                if (W == null) {
                    return -1;
                }
                for (int i2 = 0; i2 < xw4VarArr.length; i2++) {
                    if (xw4VarArr[i2].a == W.a) {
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
        return op9.l(sb, this.b.length, "]");
    }
}
