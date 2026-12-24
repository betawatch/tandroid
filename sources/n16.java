// default package

import j$.util.Objects;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import java.util.SortedSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class n16 extends w06 implements Set, j$.util.Set {
    public static final /* synthetic */ int c = 0;
    public transient b16 b;

    public static int o(int i) {
        int max = Math.max(i, 2);
        if (max >= 751619276) {
            alf.e("collection too large", max < 1073741824);
            return TLObject.FLAG_30;
        }
        int highestOneBit = Integer.highestOneBit(max - 1) << 1;
        while (highestOneBit * 0.7d < max) {
            highestOneBit <<= 1;
        }
        return highestOneBit;
    }

    public static n16 p(int i, Object... objArr) {
        if (i == 0) {
            return gr9.s;
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new a6b(obj);
        }
        int o = o(i);
        Object[] objArr2 = new Object[o];
        int i2 = o - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            Object obj2 = objArr[i5];
            if (obj2 == null) {
                uod.j(dg9.m(i5, "at index "));
                return null;
            }
            int hashCode = obj2.hashCode();
            int a = tcf.a(hashCode);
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
            return new a6b(obj4);
        }
        if (o(i4) < o / 2) {
            return p(i4, objArr);
        }
        int length = objArr.length;
        if (i4 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new gr9(i3, i2, i4, objArr, objArr2);
    }

    public static n16 q(Collection collection) {
        if ((collection instanceof n16) && !(collection instanceof SortedSet)) {
            n16 n16Var = (n16) collection;
            if (!n16Var.m()) {
                return n16Var;
            }
        }
        Object[] array = collection.toArray();
        return p(array.length, array);
    }

    public static n16 t(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object... objArr) {
        alf.e("the total number of elements must fit in an int", objArr.length <= 2147483641);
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

    @Override // w06
    public b16 c() {
        b16 b16Var = this.b;
        if (b16Var != null) {
            return b16Var;
        }
        b16 r = r();
        this.b = r;
        return r;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof n16) && s() && ((n16) obj).s() && hashCode() != obj.hashCode()) {
            return false;
        }
        return inf.a(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return inf.c(this);
    }

    public b16 r() {
        Object[] array = toArray(w06.a);
        bw4 bw4Var = b16.b;
        return b16.o(array.length, array);
    }

    public final boolean s() {
        return this instanceof gr9;
    }
}
