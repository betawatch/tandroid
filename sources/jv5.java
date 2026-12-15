// default package

import j$.util.Objects;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class jv5 extends uu5 {
    public fz7 a;
    public boolean b;

    @Override // uu5
    public final uu5 a(Object obj) {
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
            fz7 fz7Var = this.a;
            fz7 fz7Var2 = new fz7();
            fz7Var2.d(fz7Var.c);
            if (fz7Var.c != 0) {
                i2 = 0;
                while (i2 != -1) {
                    o7f.j(i2, fz7Var.c);
                    Object obj2 = fz7Var.a[i2];
                    o7f.j(i2, fz7Var.c);
                    fz7Var2.e(fz7Var.b[i2], obj2);
                    i2++;
                    if (i2 >= fz7Var.c) {
                    }
                }
                this.a = fz7Var2;
            }
            i2 = -1;
        }
        this.b = false;
        obj.getClass();
        fz7 fz7Var3 = this.a;
        fz7Var3.e(fz7Var3.b(obj) + i, obj);
    }
}
