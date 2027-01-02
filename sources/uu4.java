// default package

import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class uu4 extends AbstractList implements List, RandomAccess {
    public final Object[] a;
    public final fu4[] b;
    public final kg4 c;

    public uu4(List list, fu4[] fu4VarArr, kg4 kg4Var) {
        this.a = list.toArray();
        this.b = fu4VarArr;
        this.c = kg4Var;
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
        return this.c.b0(this.b[i - objArr.length]);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int binarySearch;
        int i = 0;
        while (true) {
            Object[] objArr = this.a;
            if (i >= objArr.length) {
                if (!(obj instanceof vp6)) {
                    return -1;
                }
                fu4 c0 = this.c.c0((vp6) obj);
                fu4[] fu4VarArr = this.b;
                if (c0 != null && (binarySearch = Arrays.binarySearch(fu4VarArr, c0, fu4.k)) >= 0 && fu4VarArr[binarySearch] == c0) {
                    return objArr.length + binarySearch;
                }
                if (c0 == null) {
                    return -1;
                }
                for (int i2 = 0; i2 < fu4VarArr.length; i2++) {
                    if (fu4VarArr[i2].a == c0.a) {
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
        return dja.k(sb, this.b.length, "]");
    }
}
