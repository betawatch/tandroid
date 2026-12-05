// default package

import j$.util.Objects;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ct5 extends js5 {
    @Override // ks5
    public final /* bridge */ /* synthetic */ ks5 a(Object obj) {
        f(obj);
        return this;
    }

    public final void f(Object obj) {
        obj.getClass();
        c(obj);
    }

    public final dt5 g() {
        int i = this.b;
        if (i == 0) {
            int i2 = dt5.c;
            return fg9.s;
        }
        Object[] objArr = this.a;
        if (i != 1) {
            dt5 p = dt5.p(i, objArr);
            this.b = p.size();
            this.c = true;
            return p;
        }
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        int i3 = dt5.c;
        return new qta(obj);
    }
}
