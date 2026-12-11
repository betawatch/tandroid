// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class pz4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rz4 b;

    public /* synthetic */ pz4(rz4 rz4Var, byte b) {
        this.a = b;
        this.b = rz4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rz4 rz4Var = this.b;
        switch (b) {
            case 0:
                rz4Var.E();
                break;
            default:
                String str = "https://t.me/giftcode/" + rz4Var.h;
                am3 am3Var = new am3(ah4.j(3, "onlySelect", "dialogsType", true));
                am3Var.E2 = new e64(rz4Var, str, (byte) 4);
                rz4Var.e.presentFragment(am3Var);
                ((sz4) rz4Var).r.dismiss();
                break;
        }
    }
}
