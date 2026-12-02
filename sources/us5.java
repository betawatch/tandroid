// default package

import j$.util.Objects;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class us5 extends bs5 {
    @Override // cs5
    public final /* bridge */ /* synthetic */ cs5 a(Object obj) {
        f(obj);
        return this;
    }

    public final void f(Object obj) {
        obj.getClass();
        c(obj);
    }

    public final vs5 g() {
        int i = this.b;
        if (i == 0) {
            int i2 = vs5.c;
            return af9.s;
        }
        Object[] objArr = this.a;
        if (i != 1) {
            vs5 p = vs5.p(i, objArr);
            this.b = p.size();
            this.c = true;
            return p;
        }
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        int i3 = vs5.c;
        return new esa(obj);
    }
}
