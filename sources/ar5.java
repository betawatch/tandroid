// default package

import j$.util.Objects;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ar5 extends lq5 {
    public zt7 a;
    public boolean b;

    @Override // lq5
    public final lq5 a(Object obj) {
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
            zt7 zt7Var = this.a;
            zt7 zt7Var2 = new zt7();
            zt7Var2.d(zt7Var.c);
            if (zt7Var.c != 0) {
                i2 = 0;
                while (i2 != -1) {
                    u0f.j(i2, zt7Var.c);
                    Object obj2 = zt7Var.a[i2];
                    u0f.j(i2, zt7Var.c);
                    zt7Var2.e(zt7Var.b[i2], obj2);
                    i2++;
                    if (i2 >= zt7Var.c) {
                    }
                }
                this.a = zt7Var2;
            }
            i2 = -1;
        }
        this.b = false;
        obj.getClass();
        zt7 zt7Var3 = this.a;
        zt7Var3.e(zt7Var3.b(obj) + i, obj);
    }
}
