// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class dq8 implements ukc {
    public int a = 0;
    public byte b;
    public final /* synthetic */ fq8 c;

    public dq8(fq8 fq8Var) {
        this.c = fq8Var;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    @Override // ukc
    public final void a(int i) {
        int i2 = this.a;
        fq8 fq8Var = this.c;
        ?? r2 = fq8Var.E;
        if (i2 == 0) {
            if (i <= r2) {
                fq8Var.n = (byte) 1;
            } else {
                fq8Var.n = (byte) 2;
            }
            fq8Var.b();
            return;
        }
        if (i <= r2) {
            this.b = (byte) 1;
        } else {
            this.b = (byte) 2;
        }
    }

    @Override // ukc
    public final void b(float f, int i, int i2) {
        fq8 fq8Var = this.c;
        fq8Var.y = i;
        fq8Var.x = f;
        fq8Var.d();
    }

    @Override // ukc
    public final void c(int i) {
        this.a = i;
        if (i == 0) {
            byte b = this.b;
            fq8 fq8Var = this.c;
            fq8Var.n = b;
            fq8Var.b();
        }
    }
}
