// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class uu8 implements aqc {
    public int a = 0;
    public byte b;
    public final /* synthetic */ wu8 c;

    public uu8(wu8 wu8Var) {
        this.c = wu8Var;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    @Override // aqc
    public final void a(int i) {
        int i2 = this.a;
        wu8 wu8Var = this.c;
        ?? r2 = wu8Var.E;
        if (i2 == 0) {
            if (i <= r2) {
                wu8Var.n = (byte) 1;
            } else {
                wu8Var.n = (byte) 2;
            }
            wu8Var.b();
            return;
        }
        if (i <= r2) {
            this.b = (byte) 1;
        } else {
            this.b = (byte) 2;
        }
    }

    @Override // aqc
    public final void b(float f, int i, int i2) {
        wu8 wu8Var = this.c;
        wu8Var.y = i;
        wu8Var.x = f;
        wu8Var.d();
    }

    @Override // aqc
    public final void c(int i) {
        this.a = i;
        if (i == 0) {
            byte b = this.b;
            wu8 wu8Var = this.c;
            wu8Var.n = b;
            wu8Var.b();
        }
    }
}
