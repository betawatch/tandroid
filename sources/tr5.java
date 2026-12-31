// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class tr5 extends pr5 {
    @Override // qr5
    public final qr5 a(Object obj) {
        c(obj);
        return this;
    }

    public final void f(Object... objArr) {
        int length = objArr.length;
        q5i.a(length, objArr);
        e(length);
        System.arraycopy(objArr, 0, this.a, this.b, length);
        this.b += length;
    }

    public final wd9 g() {
        this.c = true;
        return vr5.o(this.b, this.a);
    }
}
