// default package

import j$.util.Objects;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class jv5 extends qu5 {
    @Override // ru5
    public final /* bridge */ /* synthetic */ ru5 a(Object obj) {
        f(obj);
        return this;
    }

    public final void f(Object obj) {
        obj.getClass();
        c(obj);
    }

    public final kv5 g() {
        int i = this.b;
        if (i == 0) {
            int i2 = kv5.c;
            return pi9.s;
        }
        Object[] objArr = this.a;
        if (i != 1) {
            kv5 p = kv5.p(i, objArr);
            this.b = p.size();
            this.c = true;
            return p;
        }
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        int i3 = kv5.c;
        return new fwa(obj);
    }
}
