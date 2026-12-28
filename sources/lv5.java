// default package

import j$.util.Objects;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class lv5 extends xu5 {
    public jz7 a;
    public boolean b;

    @Override // xu5
    public final xu5 a(Object obj) {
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
            jz7 jz7Var = this.a;
            jz7 jz7Var2 = new jz7();
            jz7Var2.d(jz7Var.c);
            if (jz7Var.c != 0) {
                i2 = 0;
                while (i2 != -1) {
                    evh.j(i2, jz7Var.c);
                    Object obj2 = jz7Var.a[i2];
                    evh.j(i2, jz7Var.c);
                    jz7Var2.e(jz7Var.b[i2], obj2);
                    i2++;
                    if (i2 >= jz7Var.c) {
                    }
                }
                this.a = jz7Var2;
            }
            i2 = -1;
        }
        this.b = false;
        obj.getClass();
        jz7 jz7Var3 = this.a;
        jz7Var3.e(jz7Var3.b(obj) + i, obj);
    }
}
