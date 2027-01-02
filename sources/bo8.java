// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class bo8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ do8 b;

    public /* synthetic */ bo8(do8 do8Var, byte b) {
        this.a = b;
        this.b = do8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        do8 do8Var = this.b;
        switch (b) {
            case 0:
                String str = "https://t.me/giftcode/" + do8Var.L2;
                dk3 dk3Var = new dk3(vd4.l(3, "onlySelect", "dialogsType", true));
                dk3Var.H2 = new n78(do8Var, str, (byte) 14);
                do8Var.q1.presentFragment(dk3Var);
                do8Var.dismiss();
                break;
            default:
                sn8 sn8Var = new sn8(do8Var.q1, yhf.w0, null, null, null, do8Var.K0);
                sn8Var.D2 = true;
                sn8Var.E2 = true;
                sn8Var.W1 = true;
                do8Var.q1.showDialog(sn8Var);
                break;
        }
    }
}
