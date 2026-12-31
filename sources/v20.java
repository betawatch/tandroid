// default package

import android.os.Bundle;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class v20 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e40 b;
    public final /* synthetic */ z77 c;

    public /* synthetic */ v20(e40 e40Var, z77 z77Var, byte b) {
        this.a = b;
        this.b = e40Var;
        this.c = z77Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z77 z77Var = this.c;
        e40 e40Var = this.b;
        switch (b) {
            case 0:
                bg7 bg7Var = e40Var.o2;
                if (bg7Var != null) {
                    TLRPC.Document a = bg7Var.a();
                    bg7Var.c.remove(z77Var);
                    if (bg7Var.a() != a) {
                        bg7Var.e();
                    }
                    if (!e40Var.o2.c.isEmpty()) {
                        ws7.f(e40Var.a).k(ws7.a4, e40Var.o2);
                        break;
                    } else {
                        MediaController.x().j();
                        e40Var.dismiss();
                        break;
                    }
                }
                break;
            default:
                LaunchActivity launchActivity = e40Var.y2;
                int i = zhf.w0;
                int i2 = e40Var.a;
                if (i != i2) {
                    launchActivity.P0(i2);
                }
                Bundle bundle = new Bundle();
                long E0 = z77.E0(z77Var.k);
                if (nth.B(E0)) {
                    bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                } else if (nth.D(E0)) {
                    bundle.putLong("user_id", E0);
                } else {
                    iqb O0 = gg7.w1(e40Var.a).O0(Long.valueOf(-E0));
                    if (O0 != null && O0.migrated_to != null) {
                        bundle.putLong("migrated_to", E0);
                        E0 = -O0.migrated_to.channel_id;
                    }
                    bundle.putLong("chat_id", -E0);
                }
                bundle.putInt("message_id", z77Var.j1());
                ws7.f(e40Var.a).k(4, new Object[0]);
                launchActivity.v0(new wu1(bundle), false, false);
                e40Var.dismiss();
                break;
        }
    }
}
