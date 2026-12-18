// default package

import j$.util.Objects;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class c06 extends oz5 {
    public g58 a;
    public boolean b;

    @Override // oz5
    public final oz5 a(Object obj) {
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
            g58 g58Var = this.a;
            g58 g58Var2 = new g58();
            g58Var2.d(g58Var.c);
            if (g58Var.c != 0) {
                i2 = 0;
                while (i2 != -1) {
                    nif.j(i2, g58Var.c);
                    Object obj2 = g58Var.a[i2];
                    nif.j(i2, g58Var.c);
                    g58Var2.e(g58Var.b[i2], obj2);
                    i2++;
                    if (i2 >= g58Var.c) {
                    }
                }
                this.a = g58Var2;
            }
            i2 = -1;
        }
        this.b = false;
        obj.getClass();
        g58 g58Var3 = this.a;
        g58Var3.e(g58Var3.b(obj) + i, obj);
    }
}
