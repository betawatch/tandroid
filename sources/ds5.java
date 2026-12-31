// default package

import j$.util.Objects;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ds5 extends qr5 {
    public iw7 a;
    public boolean b;

    @Override // qr5
    public final qr5 a(Object obj) {
        c(1, obj);
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x001f, code lost:
    
        r3 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(int i, Object obj) {
        int i2;
        Objects.requireNonNull(this.a);
        if (i == 0) {
            return;
        }
        if (this.b) {
            iw7 iw7Var = this.a;
            iw7 iw7Var2 = new iw7();
            iw7Var2.d(iw7Var.c);
            if (iw7Var.c != 0) {
                i2 = 0;
                while (i2 != -1) {
                    a7i.j(i2, iw7Var.c);
                    Object obj2 = iw7Var.a[i2];
                    a7i.j(i2, iw7Var.c);
                    iw7Var2.e(iw7Var.b[i2], obj2);
                    i2++;
                    if (i2 >= iw7Var.c) {
                    }
                }
                this.a = iw7Var2;
            }
            i2 = -1;
        }
        this.b = false;
        obj.getClass();
        iw7 iw7Var3 = this.a;
        iw7Var3.e(iw7Var3.b(obj) + i, obj);
    }
}
