// default package

import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class h35 extends AbstractList implements List, RandomAccess {
    public final Object[] a;
    public final s25[] b;
    public final sp4 c;

    public h35(List list, s25[] s25VarArr, sp4 sp4Var) {
        this.a = list.toArray();
        this.b = s25VarArr;
        this.c = sp4Var;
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
                if (!(obj instanceof l17)) {
                    return -1;
                }
                s25 D = this.c.D((l17) obj);
                s25[] s25VarArr = this.b;
                if (D != null && (binarySearch = Arrays.binarySearch(s25VarArr, D, s25.k)) >= 0 && s25VarArr[binarySearch] == D) {
                    return objArr.length + binarySearch;
                }
                if (D == null) {
                    return -1;
                }
                for (int i2 = 0; i2 < s25VarArr.length; i2++) {
                    if (s25VarArr[i2].a == D.a) {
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
        return bxb.j(sb, this.b.length, "]");
    }
}
