// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class o39 implements x2d {
    public int a = 0;
    public byte b;
    public final /* synthetic */ q39 c;

    public o39(q39 q39Var) {
        this.c = q39Var;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    @Override // x2d
    public final void a(int i) {
        int i2 = this.a;
        q39 q39Var = this.c;
        ?? r2 = q39Var.H;
        if (i2 == 0) {
            if (i <= r2) {
                q39Var.n = (byte) 1;
            } else {
                q39Var.n = (byte) 2;
            }
            q39Var.b();
            return;
        }
        if (i <= r2) {
            this.b = (byte) 1;
        } else {
            this.b = (byte) 2;
        }
    }

    @Override // x2d
    public final void b(float f, int i, int i2) {
        q39 q39Var = this.c;
        q39Var.y = i;
        q39Var.x = f;
        q39Var.d();
    }

    @Override // x2d
    public final void c(int i) {
        this.a = i;
        if (i == 0) {
            byte b = this.b;
            q39 q39Var = this.c;
            q39Var.n = b;
            q39Var.b();
        }
    }
}
