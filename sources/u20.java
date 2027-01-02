// default package

import android.os.Bundle;
import org.telegram.messenger.MediaController;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class u20 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d40 b;
    public final /* synthetic */ n57 c;

    public /* synthetic */ u20(d40 d40Var, n57 n57Var, byte b) {
        this.a = b;
        this.b = d40Var;
        this.c = n57Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n57 n57Var = this.c;
        d40 d40Var = this.b;
        switch (b) {
            case 0:
                md7 md7Var = d40Var.o2;
                if (md7Var != null) {
                    dsb a = md7Var.a();
                    md7Var.c.remove(n57Var);
                    if (md7Var.a() != a) {
                        md7Var.e();
                    }
                    if (!d40Var.o2.c.isEmpty()) {
                        jq7.f(d40Var.a).k(jq7.a4, d40Var.o2);
                        break;
                    } else {
                        MediaController.x().j();
                        d40Var.dismiss();
                        break;
                    }
                }
                break;
            default:
                LaunchActivity launchActivity = d40Var.y2;
                int i = yhf.w0;
                int i2 = d40Var.a;
                if (i != i2) {
                    launchActivity.P0(i2);
                }
                Bundle bundle = new Bundle();
                long E0 = n57.E0(n57Var.k);
                if (pth.B(E0)) {
                    bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                } else if (pth.D(E0)) {
                    bundle.putLong("user_id", E0);
                } else {
                    jlb O0 = rd7.w1(d40Var.a).O0(Long.valueOf(-E0));
                    if (O0 != null && O0.migrated_to != null) {
                        bundle.putLong("migrated_to", E0);
                        E0 = -O0.migrated_to.channel_id;
                    }
                    bundle.putLong("chat_id", -E0);
                }
                bundle.putInt("message_id", n57Var.j1());
                jq7.f(d40Var.a).k(4, new Object[0]);
                launchActivity.v0(new ku1(bundle), false, false);
                d40Var.dismiss();
                break;
        }
    }
}
