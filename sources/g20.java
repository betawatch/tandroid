// default package

import android.os.Bundle;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g20 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p30 b;
    public final /* synthetic */ db7 c;

    public /* synthetic */ g20(p30 p30Var, db7 db7Var, byte b) {
        this.a = b;
        this.b = p30Var;
        this.c = db7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        db7 db7Var = this.c;
        p30 p30Var = this.b;
        switch (b) {
            case 0:
                jj7 jj7Var = p30Var.l2;
                if (jj7Var != null) {
                    TLRPC.Document a = jj7Var.a();
                    jj7Var.c.remove(db7Var);
                    if (jj7Var.a() != a) {
                        jj7Var.e();
                    }
                    if (!p30Var.l2.c.isEmpty()) {
                        uv7.f(p30Var.a).k(uv7.X3, p30Var.l2);
                        break;
                    } else {
                        MediaController.y().j();
                        p30Var.dismiss();
                        break;
                    }
                }
                break;
            default:
                LaunchActivity launchActivity = p30Var.v2;
                int i = ilc.t0;
                int i2 = p30Var.a;
                if (i != i2) {
                    launchActivity.N0(i2);
                }
                Bundle bundle = new Bundle();
                long B0 = db7.B0(db7Var.k);
                if (si3.B(B0)) {
                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                } else if (si3.D(B0)) {
                    bundle.putLong("user_id", B0);
                } else {
                    TLRPC.Chat M0 = oj7.s1(p30Var.a).M0(Long.valueOf(-B0));
                    if (M0 != null && M0.migrated_to != null) {
                        bundle.putLong("migrated_to", B0);
                        B0 = -M0.migrated_to.channel_id;
                    }
                    bundle.putLong("chat_id", -B0);
                }
                bundle.putInt("message_id", db7Var.f1());
                uv7.f(p30Var.a).k(4, new Object[0]);
                launchActivity.u0(new gw1(bundle), false, false);
                p30Var.dismiss();
                break;
        }
    }
}
