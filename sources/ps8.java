// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ps8 implements fnc {
    public int a = 0;
    public byte b;
    public final /* synthetic */ rs8 c;

    public ps8(rs8 rs8Var) {
        this.c = rs8Var;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    @Override // fnc
    public final void a(int i) {
        int i2 = this.a;
        rs8 rs8Var = this.c;
        ?? r2 = rs8Var.E;
        if (i2 == 0) {
            if (i <= r2) {
                rs8Var.n = (byte) 1;
            } else {
                rs8Var.n = (byte) 2;
            }
            rs8Var.b();
            return;
        }
        if (i <= r2) {
            this.b = (byte) 1;
        } else {
            this.b = (byte) 2;
        }
    }

    @Override // fnc
    public final void b(float f, int i, int i2) {
        rs8 rs8Var = this.c;
        rs8Var.y = i;
        rs8Var.x = f;
        rs8Var.d();
    }

    @Override // fnc
    public final void c(int i) {
        this.a = i;
        if (i == 0) {
            byte b = this.b;
            rs8 rs8Var = this.c;
            rs8Var.n = b;
            rs8Var.b();
        }
    }
}
