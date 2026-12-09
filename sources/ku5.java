// default package

import j$.util.Objects;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ku5 extends vt5 {
    public py7 a;
    public boolean b;

    @Override // vt5
    public final vt5 a(Object obj) {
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
            py7 py7Var = this.a;
            py7 py7Var2 = new py7();
            py7Var2.d(py7Var.c);
            if (py7Var.c != 0) {
                i2 = 0;
                while (i2 != -1) {
                    p5f.j(i2, py7Var.c);
                    Object obj2 = py7Var.a[i2];
                    p5f.j(i2, py7Var.c);
                    py7Var2.e(py7Var.b[i2], obj2);
                    i2++;
                    if (i2 >= py7Var.c) {
                    }
                }
                this.a = py7Var2;
            }
            i2 = -1;
        }
        this.b = false;
        obj.getClass();
        py7 py7Var3 = this.a;
        py7Var3.e(py7Var3.b(obj) + i, obj);
    }
}
