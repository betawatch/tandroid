// default package

import j$.util.Objects;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ju5 extends ut5 {
    public cy7 a;
    public boolean b;

    @Override // ut5
    public final ut5 a(Object obj) {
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
            cy7 cy7Var = this.a;
            cy7 cy7Var2 = new cy7();
            cy7Var2.d(cy7Var.c);
            if (cy7Var.c != 0) {
                i2 = 0;
                while (i2 != -1) {
                    g5f.j(i2, cy7Var.c);
                    Object obj2 = cy7Var.a[i2];
                    g5f.j(i2, cy7Var.c);
                    cy7Var2.e(cy7Var.b[i2], obj2);
                    i2++;
                    if (i2 >= cy7Var.c) {
                    }
                }
                this.a = cy7Var2;
            }
            i2 = -1;
        }
        this.b = false;
        obj.getClass();
        cy7 cy7Var3 = this.a;
        cy7Var3.e(cy7Var3.b(obj) + i, obj);
    }
}
