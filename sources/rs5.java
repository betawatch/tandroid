// default package

import j$.util.Objects;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class rs5 extends cs5 {
    public uv7 a;
    public boolean b;

    @Override // cs5
    public final cs5 a(Object obj) {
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
                    w2f.j(i2, uv7Var.c);
                    Object obj2 = uv7Var.a[i2];
                    w2f.j(i2, uv7Var.c);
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
