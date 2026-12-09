// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rz4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tz4 b;

    public /* synthetic */ rz4(tz4 tz4Var, byte b) {
        this.a = b;
        this.b = tz4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tz4 tz4Var = this.b;
        switch (b) {
            case 0:
                tz4Var.E();
                break;
            default:
                String str = "https://t.me/giftcode/" + tz4Var.h;
                bm3 bm3Var = new bm3(bh4.j(3, "onlySelect", "dialogsType", true));
                bm3Var.E2 = new g64(tz4Var, str, (byte) 4);
                tz4Var.e.presentFragment(bm3Var);
                ((uz4) tz4Var).r.dismiss();
                break;
        }
    }
}
