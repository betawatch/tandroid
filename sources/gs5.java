// default package

import j$.util.Objects;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class gs5 extends pr5 {
    public Object[] d;
    public int e;

    @Override // qr5
    public final /* bridge */ /* synthetic */ qr5 a(Object obj) {
        f(obj);
        return this;
    }

    public final void f(Object obj) {
        obj.getClass();
        if (this.d != null) {
            int o = hs5.o(this.b);
            Object[] objArr = this.d;
            if (o <= objArr.length) {
                int length = objArr.length - 1;
                int hashCode = obj.hashCode();
                int a = vyh.a(hashCode);
                while (true) {
                    int i = a & length;
                    Object[] objArr2 = this.d;
                    Object obj2 = objArr2[i];
                    if (obj2 == null) {
                        objArr2[i] = obj;
                        this.e += hashCode;
                        c(obj);
                        return;
                    } else if (obj2.equals(obj)) {
                        return;
                    } else {
                        a = i + 1;
                    }
                }
            }
        }
        this.d = null;
        c(obj);
    }

    public final void g(Collection collection) {
        collection.getClass();
        if (this.d == null) {
            d(collection);
            return;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            f(it.next());
        }
    }

    public final hs5 h() {
        hs5 p;
        int i = this.b;
        if (i == 0) {
            int i2 = hs5.c;
            return de9.s;
        }
        if (i == 1) {
            Object obj = this.a[0];
            Objects.requireNonNull(obj);
            int i3 = hs5.c;
            return new vpa(obj);
        }
        if (this.d == null || hs5.o(i) != this.d.length) {
            p = hs5.p(this.b, this.a);
            this.b = p.size();
        } else {
            int i4 = this.b;
            Object[] objArr = this.a;
            int length = objArr.length;
            if (i4 < (length >> 1) + (length >> 2)) {
                objArr = Arrays.copyOf(objArr, i4);
            }
            p = new de9(this.e, r9.length - 1, this.b, objArr, this.d);
        }
        this.c = true;
        this.d = null;
        return p;
    }
}
