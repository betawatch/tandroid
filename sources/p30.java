// default package

import android.os.Bundle;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y40 b;
    public final /* synthetic */ hh7 c;

    public /* synthetic */ p30(y40 y40Var, hh7 hh7Var, byte b) {
        this.a = b;
        this.b = y40Var;
        this.c = hh7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hh7 hh7Var = this.c;
        y40 y40Var = this.b;
        switch (b) {
            case 0:
                rp7 rp7Var = y40Var.o2;
                if (rp7Var != null) {
                    TLRPC.Document a = rp7Var.a();
                    rp7Var.c.remove(hh7Var);
                    if (rp7Var.a() != a) {
                        rp7Var.e();
                    }
                    if (!y40Var.o2.c.isEmpty()) {
                        q28.f(y40Var.a).k(q28.a4, y40Var.o2);
                        break;
                    } else {
                        MediaController.x().j();
                        y40Var.dismiss();
                        break;
                    }
                }
                break;
            default:
                LaunchActivity launchActivity = y40Var.y2;
                int i = aee.w0;
                int i2 = y40Var.a;
                if (i != i2) {
                    launchActivity.P0(i2);
                }
                Bundle bundle = new Bundle();
                long E0 = hh7.E0(hh7Var.k);
                if (cm3.B(E0)) {
                    bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                } else if (cm3.D(E0)) {
                    bundle.putLong("user_id", E0);
                } else {
                    TLRPC.Chat O0 = wp7.w1(y40Var.a).O0(Long.valueOf(-E0));
                    if (O0 != null && O0.migrated_to != null) {
                        bundle.putLong("migrated_to", E0);
                        E0 = -O0.migrated_to.channel_id;
                    }
                    bundle.putLong("chat_id", -E0);
                }
                bundle.putInt("message_id", hh7Var.i1());
                q28.f(y40Var.a).k(4, new Object[0]);
                launchActivity.v0(new qx1(bundle), false, false);
                y40Var.dismiss();
                break;
        }
    }
}
