// default package

import j$.util.Objects;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import java.util.SortedSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class hs5 extends rr5 implements Set, j$.util.Set {
    public static final /* synthetic */ int c = 0;
    public transient vr5 b;

    public static int o(int i) {
        int max = Math.max(i, 2);
        if (max >= 751619276) {
            a7i.e("collection too large", max < 1073741824);
            return TLObject.FLAG_30;
        }
        int highestOneBit = Integer.highestOneBit(max - 1) << 1;
        while (highestOneBit * 0.7d < max) {
            highestOneBit <<= 1;
        }
        return highestOneBit;
    }

    public static hs5 p(int i, Object... objArr) {
        if (i == 0) {
            return de9.s;
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new vpa(obj);
        }
        int o = o(i);
        Object[] objArr2 = new Object[o];
        int i2 = o - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            Object obj2 = objArr[i5];
            if (obj2 == null) {
                scg.i(loa.k(i5, "at index "));
                return null;
            }
            int hashCode = obj2.hashCode();
            int a = vyh.a(hashCode);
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
            return new vpa(obj4);
        }
        if (o(i4) < o / 2) {
            return p(i4, objArr);
        }
        int length = objArr.length;
        if (i4 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new de9(i3, i2, i4, objArr, objArr2);
    }

    public static hs5 q(Collection collection) {
        if ((collection instanceof hs5) && !(collection instanceof SortedSet)) {
            hs5 hs5Var = (hs5) collection;
            if (!hs5Var.m()) {
                return hs5Var;
            }
        }
        Object[] array = collection.toArray();
        return p(array.length, array);
    }

    public static hs5 t(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object... objArr) {
        a7i.e("the total number of elements must fit in an int", objArr.length <= 2147483641);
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

    @Override // rr5
    public vr5 c() {
        vr5 vr5Var = this.b;
        if (vr5Var != null) {
            return vr5Var;
        }
        vr5 r = r();
        this.b = r;
        return r;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof hs5) && s() && ((hs5) obj).s() && hashCode() != obj.hashCode()) {
            return false;
        }
        return d9i.a(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return d9i.c(this);
    }

    public vr5 r() {
        Object[] array = toArray(rr5.a);
        mp4 mp4Var = vr5.b;
        return vr5.o(array.length, array);
    }

    public final boolean s() {
        return this instanceof de9;
    }
}
