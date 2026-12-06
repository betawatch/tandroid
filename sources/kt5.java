// default package

import j$.util.Objects;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import java.util.SortedSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class kt5 extends ss5 implements Set, j$.util.Set {
    public static final /* synthetic */ int c = 0;
    public transient ys5 b;

    public static int o(int i) {
        int max = Math.max(i, 2);
        if (max >= 751619276) {
            u4f.e("collection too large", max < 1073741824);
            return TLObject.FLAG_30;
        }
        int highestOneBit = Integer.highestOneBit(max - 1) << 1;
        while (highestOneBit * 0.7d < max) {
            highestOneBit <<= 1;
        }
        return highestOneBit;
    }

    public static kt5 p(int i, Object... objArr) {
        if (i == 0) {
            return pg9.s;
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new dua(obj);
        }
        int o = o(i);
        Object[] objArr2 = new Object[o];
        int i2 = o - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            Object obj2 = objArr[i5];
            if (obj2 == null) {
                i8d.i(to9.k(i5, "at index "));
                return null;
            }
            int hashCode = obj2.hashCode();
            int a = twe.a(hashCode);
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
            return new dua(obj4);
        }
        if (o(i4) < o / 2) {
            return p(i4, objArr);
        }
        int length = objArr.length;
        if (i4 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new pg9(i3, i2, i4, objArr, objArr2);
    }

    public static kt5 q(Collection collection) {
        if ((collection instanceof kt5) && !(collection instanceof SortedSet)) {
            kt5 kt5Var = (kt5) collection;
            if (!kt5Var.m()) {
                return kt5Var;
            }
        }
        Object[] array = collection.toArray();
        return p(array.length, array);
    }

    public static kt5 s(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object... objArr) {
        u4f.e("the total number of elements must fit in an int", objArr.length <= 2147483641);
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
        if ((obj instanceof kt5) && (this instanceof pg9) && (((kt5) obj) instanceof pg9) && ((pg9) this).e != obj.hashCode()) {
            return false;
        }
        return j7f.a(this, obj);
    }

    @Override // ss5
    public ys5 h() {
        ys5 ys5Var = this.b;
        if (ys5Var != null) {
            return ys5Var;
        }
        ys5 r = r();
        this.b = r;
        return r;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return j7f.c(this);
    }

    public ys5 r() {
        Object[] array = toArray(ss5.a);
        ws5 ws5Var = ys5.b;
        return ys5.o(array.length, array);
    }
}
