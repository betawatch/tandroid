// default package

import j$.util.Objects;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class f16 extends r06 {
    public h68 a;
    public boolean b;

    @Override // r06
    public final r06 a(Object obj) {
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
            h68 h68Var = this.a;
            h68 h68Var2 = new h68();
            h68Var2.d(h68Var.c);
            if (h68Var.c != 0) {
                i2 = 0;
                while (i2 != -1) {
                    tjf.j(i2, h68Var.c);
                    Object obj2 = h68Var.a[i2];
                    tjf.j(i2, h68Var.c);
                    h68Var2.e(h68Var.b[i2], obj2);
                    i2++;
                    if (i2 >= h68Var.c) {
                    }
                }
                this.a = h68Var2;
            }
            i2 = -1;
        }
        this.b = false;
        obj.getClass();
        h68 h68Var3 = this.a;
        h68Var3.e(h68Var3.b(obj) + i, obj);
    }
}
