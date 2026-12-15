// default package

import j$.util.Objects;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ev5 extends pu5 {
    public zy7 a;
    public boolean b;

    @Override // pu5
    public final pu5 a(Object obj) {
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
            zy7 zy7Var = this.a;
            zy7 zy7Var2 = new zy7();
            zy7Var2.d(zy7Var.c);
            if (zy7Var.c != 0) {
                i2 = 0;
                while (i2 != -1) {
                    a7f.j(i2, zy7Var.c);
                    Object obj2 = zy7Var.a[i2];
                    a7f.j(i2, zy7Var.c);
                    zy7Var2.e(zy7Var.b[i2], obj2);
                    i2++;
                    if (i2 >= zy7Var.c) {
                    }
                }
                this.a = zy7Var2;
            }
            i2 = -1;
        }
        this.b = false;
        obj.getClass();
        zy7 zy7Var3 = this.a;
        zy7Var3.e(zy7Var3.b(obj) + i, obj);
    }
}
