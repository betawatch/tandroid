// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class te8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cf8 b;

    public /* synthetic */ te8(cf8 cf8Var, byte b) {
        this.a = b;
        this.b = cf8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cf8 cf8Var = this.b;
        switch (b) {
            case 0:
                hf8 hf8Var = cf8Var.x;
                df8 df8Var = hf8Var.r1;
                if (df8Var != null) {
                    smb smbVar = ((jmb) df8Var).d;
                    smbVar.Z0 = false;
                    smbVar.U();
                }
                hf8Var.W0(false);
                hf8Var.I2 = true;
                hf8Var.l0.E(true);
                break;
            case 1:
                hf8 hf8Var2 = cf8Var.x;
                hf8Var2.u3 = true;
                hf8Var2.setActive(false);
                break;
            case 2:
                hf8 hf8Var3 = cf8Var.x;
                hf8Var3.u3 = true;
                hf8Var3.setActive(false);
                break;
            default:
                ((jmb) cf8Var.x.r1).g(false);
                break;
        }
    }
}
