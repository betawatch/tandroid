// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class c49 implements w3d {
    public int a = 0;
    public byte b;
    public final /* synthetic */ e49 c;

    public c49(e49 e49Var) {
        this.c = e49Var;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    @Override // w3d
    public final void a(int i) {
        int i2 = this.a;
        e49 e49Var = this.c;
        ?? r2 = e49Var.H;
        if (i2 == 0) {
            if (i <= r2) {
                e49Var.n = (byte) 1;
            } else {
                e49Var.n = (byte) 2;
            }
            e49Var.b();
            return;
        }
        if (i <= r2) {
            this.b = (byte) 1;
        } else {
            this.b = (byte) 2;
        }
    }

    @Override // w3d
    public final void b(float f, int i, int i2) {
        e49 e49Var = this.c;
        e49Var.y = i;
        e49Var.x = f;
        e49Var.d();
    }

    @Override // w3d
    public final void c(int i) {
        this.a = i;
        if (i == 0) {
            byte b = this.b;
            e49 e49Var = this.c;
            e49Var.n = b;
            e49Var.b();
        }
    }
}
