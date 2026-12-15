// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jf5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kf5 b;

    public /* synthetic */ jf5(kf5 kf5Var, byte b) {
        this.a = b;
        this.b = kf5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kf5 kf5Var = this.b;
        switch (b) {
            case 0:
                wb wbVar = kf5Var.b;
                if (wbVar != null) {
                    wbVar.setVisibility(0);
                }
                bm.g3(new jf5(kf5Var, (byte) 2), 16L);
                break;
            case 1:
                wb wbVar2 = kf5Var.b;
                if (wbVar2 != null) {
                    wbVar2.setVisibility(4);
                    break;
                }
                break;
            default:
                kf5Var.b();
                break;
        }
    }
}
