// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class sw8 implements lsc {
    public int a = 0;
    public byte b;
    public final /* synthetic */ uw8 c;

    public sw8(uw8 uw8Var) {
        this.c = uw8Var;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    @Override // lsc
    public final void a(int i) {
        int i2 = this.a;
        uw8 uw8Var = this.c;
        ?? r2 = uw8Var.E;
        if (i2 == 0) {
            if (i <= r2) {
                uw8Var.n = (byte) 1;
            } else {
                uw8Var.n = (byte) 2;
            }
            uw8Var.b();
            return;
        }
        if (i <= r2) {
            this.b = (byte) 1;
        } else {
            this.b = (byte) 2;
        }
    }

    @Override // lsc
    public final void b(float f, int i, int i2) {
        uw8 uw8Var = this.c;
        uw8Var.y = i;
        uw8Var.x = f;
        uw8Var.d();
    }

    @Override // lsc
    public final void c(int i) {
        this.a = i;
        if (i == 0) {
            byte b = this.b;
            uw8 uw8Var = this.c;
            uw8Var.n = b;
            uw8Var.b();
        }
    }
}
