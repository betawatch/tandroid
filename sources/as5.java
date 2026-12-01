// default package

import j$.util.Objects;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import java.util.SortedSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class as5 extends ir5 implements Set, j$.util.Set {
    public static final /* synthetic */ int c = 0;
    public transient or5 b;

    public static int o(int i) {
        int max = Math.max(i, 2);
        if (max >= 751619276) {
            y1f.e("collection too large", max < 1073741824);
            return TLObject.FLAG_30;
        }
        int highestOneBit = Integer.highestOneBit(max - 1) << 1;
        while (highestOneBit * 0.7d < max) {
            highestOneBit <<= 1;
        }
        return highestOneBit;
    }

    public static as5 p(int i, Object... objArr) {
        if (i == 0) {
            return ke9.s;
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new ora(obj);
        }
        int o = o(i);
        Object[] objArr2 = new Object[o];
        int i2 = o - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            Object obj2 = objArr[i5];
            if (obj2 == null) {
                u5d.j(nm9.j(i5, "at index "));
                return null;
            }
            int hashCode = obj2.hashCode();
            int a = bue.a(hashCode);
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
            return new ora(obj4);
        }
        if (o(i4) < o / 2) {
            return p(i4, objArr);
        }
        int length = objArr.length;
        if (i4 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new ke9(i3, i2, i4, objArr, objArr2);
    }

    public static as5 q(Collection collection) {
        if ((collection instanceof as5) && !(collection instanceof SortedSet)) {
            as5 as5Var = (as5) collection;
            if (!as5Var.m()) {
                return as5Var;
            }
        }
        Object[] array = collection.toArray();
        return p(array.length, array);
    }

    public static as5 s(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object... objArr) {
        y1f.e("the total number of elements must fit in an int", objArr.length <= 2147483641);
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
        if ((obj instanceof as5) && (this instanceof ke9) && (((as5) obj) instanceof ke9) && ((ke9) this).e != obj.hashCode()) {
            return false;
        }
        return o4f.a(this, obj);
    }

    @Override // ir5
    public or5 h() {
        or5 or5Var = this.b;
        if (or5Var != null) {
            return or5Var;
        }
        or5 r = r();
        this.b = r;
        return r;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return o4f.c(this);
    }

    public or5 r() {
        Object[] array = toArray(ir5.a);
        mr5 mr5Var = or5.b;
        return or5.o(array.length, array);
    }
}
