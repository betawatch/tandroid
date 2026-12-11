// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class qv8 implements kqc {
    public int a = 0;
    public byte b;
    public final /* synthetic */ sv8 c;

    public qv8(sv8 sv8Var) {
        this.c = sv8Var;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    @Override // kqc
    public final void a(int i) {
        int i2 = this.a;
        sv8 sv8Var = this.c;
        ?? r2 = sv8Var.E;
        if (i2 == 0) {
            if (i <= r2) {
                sv8Var.n = (byte) 1;
            } else {
                sv8Var.n = (byte) 2;
            }
            sv8Var.b();
            return;
        }
        if (i <= r2) {
            this.b = (byte) 1;
        } else {
            this.b = (byte) 2;
        }
    }

    @Override // kqc
    public final void b(float f, int i, int i2) {
        sv8 sv8Var = this.c;
        sv8Var.y = i;
        sv8Var.x = f;
        sv8Var.d();
    }

    @Override // kqc
    public final void c(int i) {
        this.a = i;
        if (i == 0) {
            byte b = this.b;
            sv8 sv8Var = this.c;
            sv8Var.n = b;
            sv8Var.b();
        }
    }
}
