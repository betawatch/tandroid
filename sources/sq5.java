// default package

import j$.util.Objects;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class sq5 extends dq5 {
    public bt7 a;
    public boolean b;

    @Override // dq5
    public final dq5 a(Object obj) {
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
            bt7 bt7Var = this.a;
            bt7 bt7Var2 = new bt7();
            bt7Var2.d(bt7Var.c);
            if (bt7Var.c != 0) {
                i2 = 0;
                while (i2 != -1) {
                    kze.j(i2, bt7Var.c);
                    Object obj2 = bt7Var.a[i2];
                    kze.j(i2, bt7Var.c);
                    bt7Var2.e(bt7Var.b[i2], obj2);
                    i2++;
                    if (i2 >= bt7Var.c) {
                    }
                }
                this.a = bt7Var2;
            }
            i2 = -1;
        }
        this.b = false;
        obj.getClass();
        bt7 bt7Var3 = this.a;
        bt7Var3.e(bt7Var3.b(obj) + i, obj);
    }
}
