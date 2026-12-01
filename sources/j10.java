// default package

import android.os.Bundle;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j10 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s20 b;
    public final /* synthetic */ z77 c;

    public /* synthetic */ j10(s20 s20Var, z77 z77Var, byte b) {
        this.a = b;
        this.b = s20Var;
        this.c = z77Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z77 z77Var = this.c;
        s20 s20Var = this.b;
        switch (b) {
            case 0:
                ag7 ag7Var = s20Var.l2;
                if (ag7Var != null) {
                    TLRPC.Document a = ag7Var.a();
                    ag7Var.c.remove(z77Var);
                    if (ag7Var.a() != a) {
                        ag7Var.e();
                    }
                    if (!s20Var.l2.c.isEmpty()) {
                        or7.f(s20Var.a).k(or7.V3, s20Var.l2);
                        break;
                    } else {
                        MediaController.z().k();
                        s20Var.dismiss();
                        break;
                    }
                }
                break;
            default:
                LaunchActivity launchActivity = s20Var.v2;
                int i = dgc.t0;
                int i2 = s20Var.a;
                if (i != i2) {
                    launchActivity.N0(i2);
                }
                Bundle bundle = new Bundle();
                long B0 = z77.B0(z77Var.k);
                if (bh3.B(B0)) {
                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                } else if (bh3.D(B0)) {
                    bundle.putLong("user_id", B0);
                } else {
                    TLRPC.Chat M0 = fg7.s1(s20Var.a).M0(Long.valueOf(-B0));
                    if (M0 != null && M0.migrated_to != null) {
                        bundle.putLong("migrated_to", B0);
                        B0 = -M0.migrated_to.channel_id;
                    }
                    bundle.putLong("chat_id", -B0);
                }
                bundle.putInt("message_id", z77Var.e1());
                or7.f(s20Var.a).k(4, new Object[0]);
                launchActivity.u0(new ov1(bundle), false, false);
                s20Var.dismiss();
                break;
        }
    }
}
