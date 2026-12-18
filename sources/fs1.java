// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class fs1 extends k21 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ int e;
    public final /* synthetic */ bf2 f;
    public final /* synthetic */ zw1 g;

    public /* synthetic */ fs1(zw1 zw1Var, int i, bf2 bf2Var, byte b) {
        this.d = b;
        this.g = zw1Var;
        this.e = i;
        this.f = bf2Var;
    }

    @Override // k21
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    cm.g3(new ce((Object) this, this.e, (byte) 16), 240L);
                    break;
                }
                break;
            case 1:
                if (!z) {
                    cm.g3(new ce((Object) this, this.e, (byte) 19), 240L);
                    break;
                }
                break;
            default:
                if (!z) {
                    cm.g3(new ce((Object) this, this.e, (byte) 20), 240L);
                    break;
                }
                break;
        }
    }

    @Override // k21
    public final void d() {
        byte b = this.d;
        bf2 bf2Var = this.f;
        int i = this.e;
        zw1 zw1Var = this.g;
        switch (b) {
            case 0:
                zw1Var.Bc = i;
                zw1Var.Cc = 6;
                bf2Var.invalidate();
                break;
            case 1:
                zw1Var.Bc = i;
                zw1Var.Cc = 5;
                zw1Var.Ec = null;
                bf2Var.invalidate();
                break;
            default:
                zw1Var.Bc = i;
                zw1Var.Cc = 7;
                bf2Var.invalidate();
                break;
        }
    }
}
