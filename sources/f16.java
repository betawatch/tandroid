// default package

import j$.util.Objects;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import java.util.SortedSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class f16 extends o06 implements Set, j$.util.Set {
    public static final /* synthetic */ int c = 0;
    public transient t06 b;

    public static int o(int i) {
        int max = Math.max(i, 2);
        if (max >= 751619276) {
            i4h.e("collection too large", max < 1073741824);
            return TLObject.FLAG_30;
        }
        int highestOneBit = Integer.highestOneBit(max - 1) << 1;
        while (highestOneBit * 0.7d < max) {
            highestOneBit <<= 1;
        }
        return highestOneBit;
    }

    public static f16 p(int i, Object... objArr) {
        if (i == 0) {
            return ar9.s;
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new t5b(obj);
        }
        int o = o(i);
        Object[] objArr2 = new Object[o];
        int i2 = o - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            Object obj2 = objArr[i5];
            if (obj2 == null) {
                yaf.i(ayb.i(i5, "at index "));
                return null;
            }
            int hashCode = obj2.hashCode();
            int a = awg.a(hashCode);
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
            return new t5b(obj4);
        }
        if (o(i4) < o / 2) {
            return p(i4, objArr);
        }
        int length = objArr.length;
        if (i4 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new ar9(i3, i2, i4, objArr, objArr2);
    }

    public static f16 q(Collection collection) {
        if ((collection instanceof f16) && !(collection instanceof SortedSet)) {
            f16 f16Var = (f16) collection;
            if (!f16Var.m()) {
                return f16Var;
            }
        }
        Object[] array = collection.toArray();
        return p(array.length, array);
    }

    public static f16 t(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object... objArr) {
        i4h.e("the total number of elements must fit in an int", objArr.length <= 2147483641);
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

    @Override // o06
    public t06 c() {
        t06 t06Var = this.b;
        if (t06Var != null) {
            return t06Var;
        }
        t06 r = r();
        this.b = r;
        return r;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof f16) && s() && ((f16) obj).s() && hashCode() != obj.hashCode()) {
            return false;
        }
        return u6h.a(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return u6h.c(this);
    }

    public t06 r() {
        Object[] array = toArray(o06.a);
        vv4 vv4Var = t06.b;
        return t06.o(array.length, array);
    }

    public final boolean s() {
        return this instanceof ar9;
    }
}
