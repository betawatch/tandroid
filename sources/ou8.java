// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ou8 implements tpc {
    public int a = 0;
    public byte b;
    public final /* synthetic */ qu8 c;

    public ou8(qu8 qu8Var) {
        this.c = qu8Var;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    @Override // tpc
    public final void a(int i) {
        int i2 = this.a;
        qu8 qu8Var = this.c;
        ?? r2 = qu8Var.E;
        if (i2 == 0) {
            if (i <= r2) {
                qu8Var.n = (byte) 1;
            } else {
                qu8Var.n = (byte) 2;
            }
            qu8Var.b();
            return;
        }
        if (i <= r2) {
            this.b = (byte) 1;
        } else {
            this.b = (byte) 2;
        }
    }

    @Override // tpc
    public final void b(float f, int i, int i2) {
        qu8 qu8Var = this.c;
        qu8Var.y = i;
        qu8Var.x = f;
        qu8Var.d();
    }

    @Override // tpc
    public final void c(int i) {
        this.a = i;
        if (i == 0) {
            byte b = this.b;
            qu8 qu8Var = this.c;
            qu8Var.n = b;
            qu8Var.b();
        }
    }
}
