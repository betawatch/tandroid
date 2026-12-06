// default package

import j$.util.Objects;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class jt5 extends qs5 {
    @Override // rs5
    public final /* bridge */ /* synthetic */ rs5 a(Object obj) {
        f(obj);
        return this;
    }

    public final void f(Object obj) {
        obj.getClass();
        c(obj);
    }

    public final kt5 g() {
        int i = this.b;
        if (i == 0) {
            int i2 = kt5.c;
            return pg9.s;
        }
        Object[] objArr = this.a;
        if (i != 1) {
            kt5 p = kt5.p(i, objArr);
            this.b = p.size();
            this.c = true;
            return p;
        }
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        int i3 = kt5.c;
        return new dua(obj);
    }
}
