// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hz4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jz4 b;

    public /* synthetic */ hz4(jz4 jz4Var, byte b) {
        this.a = b;
        this.b = jz4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jz4 jz4Var = this.b;
        switch (b) {
            case 0:
                jz4Var.E();
                break;
            default:
                String str = "https://t.me/giftcode/" + jz4Var.h;
                rl3 rl3Var = new rl3(tg4.j(3, "onlySelect", "dialogsType", true));
                rl3Var.E2 = new y54(jz4Var, str, (byte) 4);
                jz4Var.e.presentFragment(rl3Var);
                ((kz4) jz4Var).r.dismiss();
                break;
        }
    }
}
