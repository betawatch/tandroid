// default package

import j$.util.Objects;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class iq5 extends rp5 {
    public Object[] d;
    public int e;

    @Override // sp5
    public final /* bridge */ /* synthetic */ sp5 a(Object obj) {
        f(obj);
        return this;
    }

    public final void f(Object obj) {
        obj.getClass();
        if (this.d != null) {
            int o = jq5.o(this.b);
            Object[] objArr = this.d;
            if (o <= objArr.length) {
                int length = objArr.length - 1;
                int hashCode = obj.hashCode();
                int a = syh.a(hashCode);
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

    public final jq5 h() {
        jq5 p;
        int i = this.b;
        if (i == 0) {
            int i2 = jq5.c;
            return ka9.s;
        }
        if (i == 1) {
            Object obj = this.a[0];
            Objects.requireNonNull(obj);
            int i3 = jq5.c;
            return new yka(obj);
        }
        if (this.d == null || jq5.o(i) != this.d.length) {
            p = jq5.p(this.b, this.a);
            this.b = p.size();
        } else {
            int i4 = this.b;
            Object[] objArr = this.a;
            int length = objArr.length;
            if (i4 < (length >> 1) + (length >> 2)) {
                objArr = Arrays.copyOf(objArr, i4);
            }
            p = new ka9(this.e, r9.length - 1, this.b, objArr, this.d);
        }
        this.c = true;
        this.d = null;
        return p;
    }
}
