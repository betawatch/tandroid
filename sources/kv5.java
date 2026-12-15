// default package

import j$.util.Objects;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import java.util.SortedSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class kv5 extends su5 implements Set, j$.util.Set {
    public static final /* synthetic */ int c = 0;
    public transient yu5 b;

    public static int o(int i) {
        int max = Math.max(i, 2);
        if (max >= 751619276) {
            k7f.e("collection too large", max < 1073741824);
            return TLObject.FLAG_30;
        }
        int highestOneBit = Integer.highestOneBit(max - 1) << 1;
        while (highestOneBit * 0.7d < max) {
            highestOneBit <<= 1;
        }
        return highestOneBit;
    }

    public static kv5 p(int i, Object... objArr) {
        if (i == 0) {
            return pi9.s;
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new fwa(obj);
        }
        int o = o(i);
        Object[] objArr2 = new Object[o];
        int i2 = o - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            Object obj2 = objArr[i5];
            if (obj2 == null) {
                xad.f(ps9.j(i5, "at index "));
                return null;
            }
            int hashCode = obj2.hashCode();
            int a = mze.a(hashCode);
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
            return new fwa(obj4);
        }
        if (o(i4) < o / 2) {
            return p(i4, objArr);
        }
        int length = objArr.length;
        if (i4 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new pi9(i3, i2, i4, objArr, objArr2);
    }

    public static kv5 q(Collection collection) {
        if ((collection instanceof kv5) && !(collection instanceof SortedSet)) {
            kv5 kv5Var = (kv5) collection;
            if (!kv5Var.m()) {
                return kv5Var;
            }
        }
        Object[] array = collection.toArray();
        return p(array.length, array);
    }

    public static kv5 s(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object... objArr) {
        k7f.e("the total number of elements must fit in an int", objArr.length <= 2147483641);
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
        if ((obj instanceof kv5) && (this instanceof pi9) && (((kv5) obj) instanceof pi9) && ((pi9) this).e != obj.hashCode()) {
            return false;
        }
        return z9f.a(this, obj);
    }

    @Override // su5
    public yu5 h() {
        yu5 yu5Var = this.b;
        if (yu5Var != null) {
            return yu5Var;
        }
        yu5 r = r();
        this.b = r;
        return r;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return z9f.c(this);
    }

    public yu5 r() {
        Object[] array = toArray(su5.a);
        wu5 wu5Var = yu5.b;
        return yu5.o(array.length, array);
    }
}
