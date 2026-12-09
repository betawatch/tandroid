// default package

import j$.util.Objects;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class nu5 extends ut5 {
    @Override // vt5
    public final /* bridge */ /* synthetic */ vt5 a(Object obj) {
        f(obj);
        return this;
    }

    public final void f(Object obj) {
        obj.getClass();
        c(obj);
    }

    public final ou5 g() {
        int i = this.b;
        if (i == 0) {
            int i2 = ou5.c;
            return th9.s;
        }
        Object[] objArr = this.a;
        if (i != 1) {
            ou5 p = ou5.p(i, objArr);
            this.b = p.size();
            this.c = true;
            return p;
        }
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        int i3 = ou5.c;
        return new ava(obj);
    }
}
