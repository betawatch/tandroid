// default package

import j$.util.Objects;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class tv5 extends ev5 {
    public j08 a;
    public boolean b;

    @Override // ev5
    public final ev5 a(Object obj) {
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
            j08 j08Var = this.a;
            j08 j08Var2 = new j08();
            j08Var2.d(j08Var.c);
            if (j08Var.c != 0) {
                i2 = 0;
                while (i2 != -1) {
                    uaf.j(i2, j08Var.c);
                    Object obj2 = j08Var.a[i2];
                    uaf.j(i2, j08Var.c);
                    j08Var2.e(j08Var.b[i2], obj2);
                    i2++;
                    if (i2 >= j08Var.c) {
                    }
                }
                this.a = j08Var2;
            }
            i2 = -1;
        }
        this.b = false;
        obj.getClass();
        j08 j08Var3 = this.a;
        j08Var3.e(j08Var3.b(obj) + i, obj);
    }
}
