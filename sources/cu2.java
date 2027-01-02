// default package

import android.content.ContentValues;
import android.net.Uri;
import org.telegram.messenger.GcmPushListenerService;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.SmsReceiver;
import org.telegram.messenger.a;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class cu2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;

    public /* synthetic */ cu2(t8g t8gVar, String str) {
        this.a = (byte) 11;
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
                ab4.h(this.b).e(0L);
                return;
            case 2:
                String str = this.b;
                try {
                    xc4.j().a.write(xc4.j().b.format(System.currentTimeMillis()) + " W/tmessages: " + str + "\n");
                    xc4.j().a.flush();
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            case 3:
                String str2 = this.b;
                try {
                    xc4.j().a.write(xc4.j().b.format(System.currentTimeMillis()) + " E/tmessages: " + str2 + "\n");
                    xc4.j().a.flush();
                    return;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
            case 4:
                String str3 = this.b;
                try {
                    xc4.j().a.write(xc4.j().b.format(System.currentTimeMillis()) + " D/tmessages: " + str3 + "\n");
                    xc4.j().a.flush();
                    return;
                } catch (Exception e3) {
                    e3.printStackTrace();
                    if (pm.H1(e3)) {
                        LaunchActivity.E(1);
                        return;
                    }
                    return;
                }
            case 5:
                String str4 = this.b;
                int i = GcmPushListenerService.n;
                if (i21.a) {
                    xc4.b("Refreshed FCM token: " + str4);
                }
                a.v();
                PushListenerController.sendRegistrationToServer(2, str4);
                return;
            case 6:
                String str5 = this.b;
                u65 u65Var = ryh.b;
                if (u65Var == null || !str5.equals(u65Var.d)) {
                    return;
                }
                ryh.b.c("STORAGE_CANCELED");
                ryh.b.e();
                return;
            case 7:
                xc6.j(this.b);
                return;
            case 8:
                String str6 = this.b;
                int i2 = SmsReceiver.a;
                jq7.e().k(jq7.p4, str6);
                return;
            case 9:
                xc6.g(xc6.s(this.b), null);
                return;
            case 10:
                pm.g(this.b);
                return;
            default:
                throw null;
        }
    }

    public /* synthetic */ cu2(String str, byte b) {
        this.a = b;
        this.b = str;
    }
}
