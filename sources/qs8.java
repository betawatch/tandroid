// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class qs8 implements jnc {
    public int a = 0;
    public byte b;
    public final /* synthetic */ ss8 c;

    public qs8(ss8 ss8Var) {
        this.c = ss8Var;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    @Override // jnc
    public final void a(int i) {
        int i2 = this.a;
        ss8 ss8Var = this.c;
        ?? r2 = ss8Var.E;
        if (i2 == 0) {
            if (i <= r2) {
                ss8Var.n = (byte) 1;
            } else {
                ss8Var.n = (byte) 2;
            }
            ss8Var.b();
            return;
        }
        if (i <= r2) {
            this.b = (byte) 1;
        } else {
            this.b = (byte) 2;
        }
    }

    @Override // jnc
    public final void b(float f, int i, int i2) {
        ss8 ss8Var = this.c;
        ss8Var.y = i;
        ss8Var.x = f;
        ss8Var.d();
    }

    @Override // jnc
    public final void c(int i) {
        this.a = i;
        if (i == 0) {
            byte b = this.b;
            ss8 ss8Var = this.c;
            ss8Var.n = b;
            ss8Var.b();
        }
    }
}
