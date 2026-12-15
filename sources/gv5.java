// default package

import j$.util.Objects;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class gv5 extends ru5 {
    public cz7 a;
    public boolean b;

    @Override // ru5
    public final ru5 a(Object obj) {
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
            cz7 cz7Var = this.a;
            cz7 cz7Var2 = new cz7();
            cz7Var2.d(cz7Var.c);
            if (cz7Var.c != 0) {
                i2 = 0;
                while (i2 != -1) {
                    k7f.j(i2, cz7Var.c);
                    Object obj2 = cz7Var.a[i2];
                    k7f.j(i2, cz7Var.c);
                    cz7Var2.e(cz7Var.b[i2], obj2);
                    i2++;
                    if (i2 >= cz7Var.c) {
                    }
                }
                this.a = cz7Var2;
            }
            i2 = -1;
        }
        this.b = false;
        obj.getClass();
        cz7 cz7Var3 = this.a;
        cz7Var3.e(cz7Var3.b(obj) + i, obj);
    }
}
