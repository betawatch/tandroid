// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class et8 implements doc {
    public int a = 0;
    public byte b;
    public final /* synthetic */ gt8 c;

    public et8(gt8 gt8Var) {
        this.c = gt8Var;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    @Override // doc
    public final void a(int i) {
        int i2 = this.a;
        gt8 gt8Var = this.c;
        ?? r2 = gt8Var.E;
        if (i2 == 0) {
            if (i <= r2) {
                gt8Var.n = (byte) 1;
            } else {
                gt8Var.n = (byte) 2;
            }
            gt8Var.b();
            return;
        }
        if (i <= r2) {
            this.b = (byte) 1;
        } else {
            this.b = (byte) 2;
        }
    }

    @Override // doc
    public final void b(float f, int i, int i2) {
        gt8 gt8Var = this.c;
        gt8Var.y = i;
        gt8Var.x = f;
        gt8Var.d();
    }

    @Override // doc
    public final void c(int i) {
        this.a = i;
        if (i == 0) {
            byte b = this.b;
            gt8 gt8Var = this.c;
            gt8Var.n = b;
            gt8Var.b();
        }
    }
}
