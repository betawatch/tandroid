// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class lr8 implements cmc {
    public int a = 0;
    public byte b;
    public final /* synthetic */ nr8 c;

    public lr8(nr8 nr8Var) {
        this.c = nr8Var;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    @Override // cmc
    public final void a(int i) {
        int i2 = this.a;
        nr8 nr8Var = this.c;
        ?? r2 = nr8Var.E;
        if (i2 == 0) {
            if (i <= r2) {
                nr8Var.n = (byte) 1;
            } else {
                nr8Var.n = (byte) 2;
            }
            nr8Var.b();
            return;
        }
        if (i <= r2) {
            this.b = (byte) 1;
        } else {
            this.b = (byte) 2;
        }
    }

    @Override // cmc
    public final void b(float f, int i, int i2) {
        nr8 nr8Var = this.c;
        nr8Var.y = i;
        nr8Var.x = f;
        nr8Var.d();
    }

    @Override // cmc
    public final void c(int i) {
        this.a = i;
        if (i == 0) {
            byte b = this.b;
            nr8 nr8Var = this.c;
            nr8Var.n = b;
            nr8Var.b();
        }
    }
}
