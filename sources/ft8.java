// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ft8 implements eoc {
    public int a = 0;
    public byte b;
    public final /* synthetic */ ht8 c;

    public ft8(ht8 ht8Var) {
        this.c = ht8Var;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    @Override // eoc
    public final void a(int i) {
        int i2 = this.a;
        ht8 ht8Var = this.c;
        ?? r2 = ht8Var.E;
        if (i2 == 0) {
            if (i <= r2) {
                ht8Var.n = (byte) 1;
            } else {
                ht8Var.n = (byte) 2;
            }
            ht8Var.b();
            return;
        }
        if (i <= r2) {
            this.b = (byte) 1;
        } else {
            this.b = (byte) 2;
        }
    }

    @Override // eoc
    public final void b(float f, int i, int i2) {
        ht8 ht8Var = this.c;
        ht8Var.y = i;
        ht8Var.x = f;
        ht8Var.d();
    }

    @Override // eoc
    public final void c(int i) {
        this.a = i;
        if (i == 0) {
            byte b = this.b;
            ht8 ht8Var = this.c;
            ht8Var.n = b;
            ht8Var.b();
        }
    }
}
