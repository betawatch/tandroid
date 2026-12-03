// default package

import j$.util.Objects;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ss5 extends ds5 {
    public uv7 a;
    public boolean b;

    @Override // ds5
    public final ds5 a(Object obj) {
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
            uv7 uv7Var = this.a;
            uv7 uv7Var2 = new uv7();
            uv7Var2.d(uv7Var.c);
            if (uv7Var.c != 0) {
                i2 = 0;
                while (i2 != -1) {
                    v2f.j(i2, uv7Var.c);
                    Object obj2 = uv7Var.a[i2];
                    v2f.j(i2, uv7Var.c);
                    uv7Var2.e(uv7Var.b[i2], obj2);
                    i2++;
                    if (i2 >= uv7Var.c) {
                    }
                }
                this.a = uv7Var2;
            }
            i2 = -1;
        }
        this.b = false;
        obj.getClass();
        uv7 uv7Var3 = this.a;
        uv7Var3.e(uv7Var3.b(obj) + i, obj);
    }
}
