// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class pw8 implements dsc {
    public int a = 0;
    public byte b;
    public final /* synthetic */ rw8 c;

    public pw8(rw8 rw8Var) {
        this.c = rw8Var;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    @Override // dsc
    public final void a(int i) {
        int i2 = this.a;
        rw8 rw8Var = this.c;
        ?? r2 = rw8Var.E;
        if (i2 == 0) {
            if (i <= r2) {
                rw8Var.n = (byte) 1;
            } else {
                rw8Var.n = (byte) 2;
            }
            rw8Var.b();
            return;
        }
        if (i <= r2) {
            this.b = (byte) 1;
        } else {
            this.b = (byte) 2;
        }
    }

    @Override // dsc
    public final void b(float f, int i, int i2) {
        rw8 rw8Var = this.c;
        rw8Var.y = i;
        rw8Var.x = f;
        rw8Var.d();
    }

    @Override // dsc
    public final void c(int i) {
        this.a = i;
        if (i == 0) {
            byte b = this.b;
            rw8 rw8Var = this.c;
            rw8Var.n = b;
            rw8Var.b();
        }
    }
}
