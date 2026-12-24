// default package

import j$.util.Objects;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class j16 extends v06 {
    public v68 a;
    public boolean b;

    @Override // v06
    public final v06 a(Object obj) {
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
            v68 v68Var = this.a;
            v68 v68Var2 = new v68();
            v68Var2.d(v68Var.c);
            if (v68Var.c != 0) {
                i2 = 0;
                while (i2 != -1) {
                    alf.j(i2, v68Var.c);
                    Object obj2 = v68Var.a[i2];
                    alf.j(i2, v68Var.c);
                    v68Var2.e(v68Var.b[i2], obj2);
                    i2++;
                    if (i2 >= v68Var.c) {
                    }
                }
                this.a = v68Var2;
            }
            i2 = -1;
        }
        this.b = false;
        obj.getClass();
        v68 v68Var3 = this.a;
        v68Var3.e(v68Var3.b(obj) + i, obj);
    }
}
