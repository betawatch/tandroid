// default package

import j$.util.Objects;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class hv5 extends su5 {
    public dz7 a;
    public boolean b;

    @Override // su5
    public final su5 a(Object obj) {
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
            dz7 dz7Var = this.a;
            dz7 dz7Var2 = new dz7();
            dz7Var2.d(dz7Var.c);
            if (dz7Var.c != 0) {
                i2 = 0;
                while (i2 != -1) {
                    m7f.j(i2, dz7Var.c);
                    Object obj2 = dz7Var.a[i2];
                    m7f.j(i2, dz7Var.c);
                    dz7Var2.e(dz7Var.b[i2], obj2);
                    i2++;
                    if (i2 >= dz7Var.c) {
                    }
                }
                this.a = dz7Var2;
            }
            i2 = -1;
        }
        this.b = false;
        obj.getClass();
        dz7 dz7Var3 = this.a;
        dz7Var3.e(dz7Var3.b(obj) + i, obj);
    }
}
