// default package

import android.content.ContentValues;
import android.net.Uri;
import org.telegram.messenger.GcmPushListenerService;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.SmsReceiver;
import org.telegram.messenger.a;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class nw2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;

    public /* synthetic */ nw2(k6d k6dVar, String str) {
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
                vc4.h(this.b).d(0L);
                return;
            case 2:
                String str = this.b;
                try {
                    ue4.j().a.write(ue4.j().b.format(System.currentTimeMillis()) + " W/tmessages: " + str + "\n");
                    ue4.j().a.flush();
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            case 3:
                String str2 = this.b;
                try {
                    ue4.j().a.write(ue4.j().b.format(System.currentTimeMillis()) + " E/tmessages: " + str2 + "\n");
                    ue4.j().a.flush();
                    return;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
            case 4:
                String str3 = this.b;
                try {
                    ue4.j().a.write(ue4.j().b.format(System.currentTimeMillis()) + " D/tmessages: " + str3 + "\n");
                    ue4.j().a.flush();
                    return;
                } catch (Exception e3) {
                    e3.printStackTrace();
                    if (ol.E1(e3)) {
                        LaunchActivity.E(1);
                        return;
                    }
                    return;
                }
            case 5:
                String str4 = this.b;
                int i = GcmPushListenerService.n;
                if (d21.a) {
                    ue4.b("Refreshed FCM token: " + str4);
                }
                a.v();
                PushListenerController.sendRegistrationToServer(2, str4);
                return;
            case 6:
                String str5 = this.b;
                h75 h75Var = xue.b;
                if (h75Var == null || !str5.equals(h75Var.d)) {
                    return;
                }
                xue.b.c("STORAGE_CANCELED");
                xue.b.e();
                return;
            case 7:
                String str6 = this.b;
                int i2 = SmsReceiver.a;
                ds7.e().k(ds7.j4, str6);
                return;
            case 8:
                ol.g(this.b);
                return;
            default:
                throw null;
        }
    }

    public /* synthetic */ nw2(String str, byte b) {
        this.a = b;
        this.b = str;
    }
}
