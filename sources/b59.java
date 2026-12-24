// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class b59 implements h5d {
    public int a = 0;
    public byte b;
    public final /* synthetic */ d59 c;

    public b59(d59 d59Var) {
        this.c = d59Var;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    @Override // h5d
    public final void a(int i) {
        int i2 = this.a;
        d59 d59Var = this.c;
        ?? r2 = d59Var.H;
        if (i2 == 0) {
            if (i <= r2) {
                d59Var.n = (byte) 1;
            } else {
                d59Var.n = (byte) 2;
            }
            d59Var.b();
            return;
        }
        if (i <= r2) {
            this.b = (byte) 1;
        } else {
            this.b = (byte) 2;
        }
    }

    @Override // h5d
    public final void b(float f, int i, int i2) {
        d59 d59Var = this.c;
        d59Var.y = i;
        d59Var.x = f;
        d59Var.d();
    }

    @Override // h5d
    public final void c(int i) {
        this.a = i;
        if (i == 0) {
            byte b = this.b;
            d59 d59Var = this.c;
            d59Var.n = b;
            d59Var.b();
        }
    }
}
