// default package

import j$.util.Objects;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class qs5 extends bs5 {
    public tv7 a;
    public boolean b;

    @Override // bs5
    public final bs5 a(Object obj) {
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
            tv7 tv7Var = this.a;
            tv7 tv7Var2 = new tv7();
            tv7Var2.d(tv7Var.c);
            if (tv7Var.c != 0) {
                i2 = 0;
                while (i2 != -1) {
                    v2f.j(i2, tv7Var.c);
                    Object obj2 = tv7Var.a[i2];
                    v2f.j(i2, tv7Var.c);
                    tv7Var2.e(tv7Var.b[i2], obj2);
                    i2++;
                    if (i2 >= tv7Var.c) {
                    }
                }
                this.a = tv7Var2;
            }
            i2 = -1;
        }
        this.b = false;
        obj.getClass();
        tv7 tv7Var3 = this.a;
        tv7Var3.e(tv7Var3.b(obj) + i, obj);
    }
}
