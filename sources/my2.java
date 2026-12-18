// default package

import android.content.ContentValues;
import android.net.Uri;
import org.telegram.messenger.GcmPushListenerService;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.SmsReceiver;
import org.telegram.messenger.a;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class my2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;

    public /* synthetic */ my2(hld hldVar, String str) {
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
                qh4.h(this.b).d(0L);
                return;
            case 2:
                String str = this.b;
                try {
                    pj4.j().a.write(pj4.j().b.format(System.currentTimeMillis()) + " W/tmessages: " + str + "\n");
                    pj4.j().a.flush();
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            case 3:
                String str2 = this.b;
                try {
                    pj4.j().a.write(pj4.j().b.format(System.currentTimeMillis()) + " E/tmessages: " + str2 + "\n");
                    pj4.j().a.flush();
                    return;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
            case 4:
                String str3 = this.b;
                try {
                    pj4.j().a.write(pj4.j().b.format(System.currentTimeMillis()) + " D/tmessages: " + str3 + "\n");
                    pj4.j().a.flush();
                    return;
                } catch (Exception e3) {
                    e3.printStackTrace();
                    if (cm.G1(e3)) {
                        LaunchActivity.E(1);
                        return;
                    }
                    return;
                }
            case 5:
                String str4 = this.b;
                int i = GcmPushListenerService.n;
                if (g31.a) {
                    pj4.b("Refreshed FCM token: " + str4);
                }
                a.v();
                PushListenerController.sendRegistrationToServer(2, str4);
                return;
            case 6:
                String str5 = this.b;
                le5 le5Var = faf.b;
                if (le5Var == null || !str5.equals(le5Var.d)) {
                    return;
                }
                faf.b.c("STORAGE_CANCELED");
                faf.b.e();
                return;
            case 7:
                String str6 = this.b;
                int i2 = SmsReceiver.a;
                v18.e().k(v18.l4, str6);
                return;
            case 8:
                cm.g(this.b);
                return;
            default:
                throw null;
        }
    }

    public /* synthetic */ my2(String str, byte b) {
        this.a = b;
        this.b = str;
    }
}
