// default package

import j$.util.Objects;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class gt5 extends rs5 {
    public kx7 a;
    public boolean b;

    @Override // rs5
    public final rs5 a(Object obj) {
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
            kx7 kx7Var = this.a;
            kx7 kx7Var2 = new kx7();
            kx7Var2.d(kx7Var.c);
            if (kx7Var.c != 0) {
                i2 = 0;
                while (i2 != -1) {
                    u4f.j(i2, kx7Var.c);
                    Object obj2 = kx7Var.a[i2];
                    u4f.j(i2, kx7Var.c);
                    kx7Var2.e(kx7Var.b[i2], obj2);
                    i2++;
                    if (i2 >= kx7Var.c) {
                    }
                }
                this.a = kx7Var2;
            }
            i2 = -1;
        }
        this.b = false;
        obj.getClass();
        kx7 kx7Var3 = this.a;
        kx7Var3.e(kx7Var3.b(obj) + i, obj);
    }
}
