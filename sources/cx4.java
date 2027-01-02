// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class cx4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ex4 b;

    public /* synthetic */ cx4(ex4 ex4Var, byte b) {
        this.a = b;
        this.b = ex4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ex4 ex4Var = this.b;
        switch (b) {
            case 0:
                fx4 fx4Var = ex4Var.r;
                String str = fx4Var.U1;
                new d41(fx4Var.c, fx4Var.K0).Q(R.raw.chats_infotip, 36, ((str == null || str.isEmpty()) && fx4Var.R1.to_id == -1) ? md6.M0(2131753289, null) : md6.M0(2131753288, null)).k(true);
                break;
            case 1:
                String str2 = "https://t.me/giftcode/" + ex4Var.h;
                dk3 dk3Var = new dk3(vd4.l(3, "onlySelect", "dialogsType", true));
                dk3Var.H2 = new ju3(ex4Var, str2, (byte) 7);
                ex4Var.e.presentFragment(dk3Var);
                ex4Var.r.dismiss();
                break;
            default:
                fx4 fx4Var2 = ex4Var.r;
                sn8 sn8Var = new sn8(fx4Var2.q1, fx4Var2.a, null, null, null, fx4Var2.K0);
                sn8Var.D2 = true;
                sn8Var.W1 = true;
                fx4Var2.q1.showDialog(sn8Var);
                break;
        }
    }
}
