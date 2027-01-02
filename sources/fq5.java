// default package

import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fq5 extends sp5 {
    public st7 a;
    public boolean b;

    @Override // sp5
    public final sp5 a(Object obj) {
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
            st7 st7Var = this.a;
            st7 st7Var2 = new st7();
            st7Var2.d(st7Var.c);
            if (st7Var.c != 0) {
                i2 = 0;
                while (i2 != -1) {
                    d7i.j(i2, st7Var.c);
                    Object obj2 = st7Var.a[i2];
                    d7i.j(i2, st7Var.c);
                    st7Var2.e(st7Var.b[i2], obj2);
                    i2++;
                    if (i2 >= st7Var.c) {
                    }
                }
                this.a = st7Var2;
            }
            i2 = -1;
        }
        this.b = false;
        obj.getClass();
        st7 st7Var3 = this.a;
        st7Var3.e(st7Var3.b(obj) + i, obj);
    }
}
