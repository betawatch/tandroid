// default package

import j$.util.Objects;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class b16 extends n06 {
    public q68 a;
    public boolean b;

    @Override // n06
    public final n06 a(Object obj) {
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
            q68 q68Var = this.a;
            q68 q68Var2 = new q68();
            q68Var2.d(q68Var.c);
            if (q68Var.c != 0) {
                i2 = 0;
                while (i2 != -1) {
                    i4h.j(i2, q68Var.c);
                    Object obj2 = q68Var.a[i2];
                    i4h.j(i2, q68Var.c);
                    q68Var2.e(q68Var.b[i2], obj2);
                    i2++;
                    if (i2 >= q68Var.c) {
                    }
                }
                this.a = q68Var2;
            }
            i2 = -1;
        }
        this.b = false;
        obj.getClass();
        q68 q68Var3 = this.a;
        q68Var3.e(q68Var3.b(obj) + i, obj);
    }
}
