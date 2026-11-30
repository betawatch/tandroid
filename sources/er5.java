// default package

import j$.util.Objects;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import java.util.SortedSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class er5 extends mq5 implements Set, j$.util.Set {
    public static final /* synthetic */ int c = 0;
    public transient sq5 b;

    public static int o(int i) {
        int max = Math.max(i, 2);
        if (max >= 751619276) {
            u0f.e("collection too large", max < 1073741824);
            return TLObject.FLAG_30;
        }
        int highestOneBit = Integer.highestOneBit(max - 1) << 1;
        while (highestOneBit * 0.7d < max) {
            highestOneBit <<= 1;
        }
        return highestOneBit;
    }

    public static er5 p(int i, Object... objArr) {
        if (i == 0) {
            return fd9.s;
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new hqa(obj);
        }
        int o = o(i);
        Object[] objArr2 = new Object[o];
        int i2 = o - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            Object obj2 = objArr[i5];
            if (obj2 == null) {
                p4d.j(jl9.j(i5, "at index "));
                return null;
            }
            int hashCode = obj2.hashCode();
            int a = xse.a(hashCode);
            while (true) {
                int i6 = a & i2;
                Object obj3 = objArr2[i6];
                if (obj3 == null) {
                    objArr[i4] = obj2;
                    objArr2[i6] = obj2;
                    i3 += hashCode;
                    i4++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                a++;
            }
        }
        Arrays.fill(objArr, i4, i, (Object) null);
        if (i4 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new hqa(obj4);
        }
        if (o(i4) < o / 2) {
            return p(i4, objArr);
        }
        int length = objArr.length;
        if (i4 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new fd9(i3, i2, i4, objArr, objArr2);
    }

    public static er5 q(Collection collection) {
        if ((collection instanceof er5) && !(collection instanceof SortedSet)) {
            er5 er5Var = (er5) collection;
            if (!er5Var.m()) {
                return er5Var;
            }
        }
        Object[] array = collection.toArray();
        return p(array.length, array);
    }

    public static er5 s(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object... objArr) {
        u0f.e("the total number of elements must fit in an int", objArr.length <= 2147483641);
        int length = objArr.length + 6;
        Object[] objArr2 = new Object[length];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        System.arraycopy(objArr, 0, objArr2, 6, objArr.length);
        return p(length, objArr2);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof er5) && (this instanceof fd9) && (((er5) obj) instanceof fd9) && ((fd9) this).e != obj.hashCode()) {
            return false;
        }
        return i3f.a(this, obj);
    }

    @Override // mq5
    public sq5 h() {
        sq5 sq5Var = this.b;
        if (sq5Var != null) {
            return sq5Var;
        }
        sq5 r = r();
        this.b = r;
        return r;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return i3f.c(this);
    }

    public sq5 r() {
        Object[] array = toArray(mq5.a);
        qq5 qq5Var = sq5.b;
        return sq5.o(array.length, array);
    }
}
