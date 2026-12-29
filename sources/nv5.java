// default package

import j$.util.Objects;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class nv5 extends zu5 {
    public p08 a;
    public boolean b;

    @Override // zu5
    public final zu5 a(Object obj) {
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
            p08 p08Var = this.a;
            p08 p08Var2 = new p08();
            p08Var2.d(p08Var.c);
            if (p08Var.c != 0) {
                i2 = 0;
                while (i2 != -1) {
                    wyh.j(i2, p08Var.c);
                    Object obj2 = p08Var.a[i2];
                    wyh.j(i2, p08Var.c);
                    p08Var2.e(p08Var.b[i2], obj2);
                    i2++;
                    if (i2 >= p08Var.c) {
                    }
                }
                this.a = p08Var2;
            }
            i2 = -1;
        }
        this.b = false;
        obj.getClass();
        p08 p08Var3 = this.a;
        p08Var3.e(p08Var3.b(obj) + i, obj);
    }
}
