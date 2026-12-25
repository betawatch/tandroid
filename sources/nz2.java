// default package

import android.content.ContentValues;
import android.net.Uri;
import org.telegram.messenger.GcmPushListenerService;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.SmsReceiver;
import org.telegram.messenger.a;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class nz2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;

    public /* synthetic */ nz2(omd omdVar, String str) {
        this.a = (byte) 9;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                Uri parse = Uri.parse(this.b);
                ContentValues contentValues = new ContentValues();
                contentValues.put("last_time_contacted", Long.valueOf(System.currentTimeMillis()));
                a.b.getContentResolver().update(parse, contentValues, null, null);
                return;
            case 1:
                si4.h(this.b).e(0L);
                return;
            case 2:
                String str = this.b;
                try {
                    rk4.j().a.write(rk4.j().b.format(System.currentTimeMillis()) + " W/tmessages: " + str + "\n");
                    rk4.j().a.flush();
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            case 3:
                String str2 = this.b;
                try {
                    rk4.j().a.write(rk4.j().b.format(System.currentTimeMillis()) + " E/tmessages: " + str2 + "\n");
                    rk4.j().a.flush();
                    return;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
            case 4:
                String str3 = this.b;
                try {
                    rk4.j().a.write(rk4.j().b.format(System.currentTimeMillis()) + " D/tmessages: " + str3 + "\n");
                    rk4.j().a.flush();
                    return;
                } catch (Exception e3) {
                    e3.printStackTrace();
                    if (cn.H1(e3)) {
                        LaunchActivity.E(1);
                        return;
                    }
                    return;
                }
            case 5:
                String str4 = this.b;
                int i = GcmPushListenerService.n;
                if (e41.a) {
                    rk4.b("Refreshed FCM token: " + str4);
                }
                a.v();
                PushListenerController.sendRegistrationToServer(2, str4);
                return;
            case 6:
                String str5 = this.b;
                qf5 qf5Var = kbf.b;
                if (qf5Var == null || !str5.equals(qf5Var.d)) {
                    return;
                }
                kbf.b.c("STORAGE_CANCELED");
                kbf.b.e();
                return;
            case 7:
                String str6 = this.b;
                int i2 = SmsReceiver.a;
                v28.e().k(v28.p4, str6);
                return;
            case 8:
                cn.g(this.b);
                return;
            default:
                throw null;
        }
    }

    public /* synthetic */ nz2(String str, byte b) {
        this.a = b;
        this.b = str;
    }
}
