// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class tw8 implements nsc {
    public int a = 0;
    public byte b;
    public final /* synthetic */ vw8 c;

    public tw8(vw8 vw8Var) {
        this.c = vw8Var;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    @Override // nsc
    public final void a(int i) {
        int i2 = this.a;
        vw8 vw8Var = this.c;
        ?? r2 = vw8Var.E;
        if (i2 == 0) {
            if (i <= r2) {
                vw8Var.n = (byte) 1;
            } else {
                vw8Var.n = (byte) 2;
            }
            vw8Var.b();
            return;
        }
        if (i <= r2) {
            this.b = (byte) 1;
        } else {
            this.b = (byte) 2;
        }
    }

    @Override // nsc
    public final void b(float f, int i, int i2) {
        vw8 vw8Var = this.c;
        vw8Var.y = i;
        vw8Var.x = f;
        vw8Var.d();
    }

    @Override // nsc
    public final void c(int i) {
        this.a = i;
        if (i == 0) {
            byte b = this.b;
            vw8 vw8Var = this.c;
            vw8Var.n = b;
            vw8Var.b();
        }
    }
}
