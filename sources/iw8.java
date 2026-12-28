// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class iw8 implements bff {
    public int a = 0;
    public byte b;
    public final /* synthetic */ lw8 c;

    public iw8(lw8 lw8Var) {
        this.c = lw8Var;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    @Override // bff
    public final void a(int i) {
        int i2 = this.a;
        lw8 lw8Var = this.c;
        ?? r2 = lw8Var.H;
        if (i2 == 0) {
            if (i <= r2) {
                lw8Var.n = (byte) 1;
            } else {
                lw8Var.n = (byte) 2;
            }
            lw8Var.b();
            return;
        }
        if (i <= r2) {
            this.b = (byte) 1;
        } else {
            this.b = (byte) 2;
        }
    }

    @Override // bff
    public final void b(float f, int i, int i2) {
        lw8 lw8Var = this.c;
        lw8Var.y = i;
        lw8Var.x = f;
        lw8Var.d();
    }

    @Override // bff
    public final void c(int i) {
        this.a = i;
        if (i == 0) {
            byte b = this.b;
            lw8 lw8Var = this.c;
            lw8Var.n = b;
            lw8Var.b();
        }
    }
}
