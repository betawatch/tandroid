// default package

import j$.util.Objects;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import java.util.SortedSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class iv5 extends qu5 implements Set, j$.util.Set {
    public static final /* synthetic */ int c = 0;
    public transient wu5 b;

    public static int o(int i) {
        int max = Math.max(i, 2);
        if (max >= 751619276) {
            a7f.e("collection too large", max < 1073741824);
            return TLObject.FLAG_30;
        }
        int highestOneBit = Integer.highestOneBit(max - 1) << 1;
        while (highestOneBit * 0.7d < max) {
            highestOneBit <<= 1;
        }
        return highestOneBit;
    }

    public static iv5 p(int i, Object... objArr) {
        if (i == 0) {
            return mi9.s;
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new cwa(obj);
        }
        int o = o(i);
        Object[] objArr2 = new Object[o];
        int i2 = o - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            Object obj2 = objArr[i5];
            if (obj2 == null) {
                oad.f(ms9.j(i5, "at index "));
                return null;
            }
            int hashCode = obj2.hashCode();
            int a = cze.a(hashCode);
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
            return new cwa(obj4);
        }
        if (o(i4) < o / 2) {
            return p(i4, objArr);
        }
        int length = objArr.length;
        if (i4 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new mi9(i3, i2, i4, objArr, objArr2);
    }

    public static iv5 q(Collection collection) {
        if ((collection instanceof iv5) && !(collection instanceof SortedSet)) {
            iv5 iv5Var = (iv5) collection;
            if (!iv5Var.m()) {
                return iv5Var;
            }
        }
        Object[] array = collection.toArray();
        return p(array.length, array);
    }

    public static iv5 s(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object... objArr) {
        a7f.e("the total number of elements must fit in an int", objArr.length <= 2147483641);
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
        if ((obj instanceof iv5) && (this instanceof mi9) && (((iv5) obj) instanceof mi9) && ((mi9) this).e != obj.hashCode()) {
            return false;
        }
        return p9f.a(this, obj);
    }

    @Override // qu5
    public wu5 h() {
        wu5 wu5Var = this.b;
        if (wu5Var != null) {
            return wu5Var;
        }
        wu5 r = r();
        this.b = r;
        return r;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return p9f.c(this);
    }

    public wu5 r() {
        Object[] array = toArray(qu5.a);
        uu5 uu5Var = wu5.b;
        return wu5.o(array.length, array);
    }
}
