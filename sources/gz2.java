// default package

import android.content.ContentValues;
import android.net.Uri;
import org.telegram.messenger.GcmPushListenerService;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.SmsReceiver;
import org.telegram.messenger.a;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class gz2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;

    public /* synthetic */ gz2(n5f n5fVar, String str) {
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
                mi4.h(this.b).e(0L);
                return;
            case 2:
                String str = this.b;
                try {
                    lk4.j().a.write(lk4.j().b.format(System.currentTimeMillis()) + " W/tmessages: " + str + "\n");
                    lk4.j().a.flush();
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            case 3:
                String str2 = this.b;
                try {
                    lk4.j().a.write(lk4.j().b.format(System.currentTimeMillis()) + " E/tmessages: " + str2 + "\n");
                    lk4.j().a.flush();
                    return;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
            case 4:
                String str3 = this.b;
                try {
                    lk4.j().a.write(lk4.j().b.format(System.currentTimeMillis()) + " D/tmessages: " + str3 + "\n");
                    lk4.j().a.flush();
                    return;
                } catch (Exception e3) {
                    e3.printStackTrace();
                    if (an.H1(e3)) {
                        LaunchActivity.E(1);
                        return;
                    }
                    return;
                }
            case 5:
                String str4 = this.b;
                int i = GcmPushListenerService.n;
                if (z31.a) {
                    lk4.b("Refreshed FCM token: " + str4);
                }
                a.v();
                PushListenerController.sendRegistrationToServer(2, str4);
                return;
            case 6:
                String str5 = this.b;
                kf5 kf5Var = lug.b;
                if (kf5Var == null || !str5.equals(kf5Var.d)) {
                    return;
                }
                lug.b.c("STORAGE_CANCELED");
                lug.b.e();
                return;
            case 7:
                String str6 = this.b;
                int i2 = SmsReceiver.a;
                q28.e().k(q28.p4, str6);
                return;
            case 8:
                an.g(this.b);
                return;
            default:
                throw null;
        }
    }

    public /* synthetic */ gz2(String str, byte b) {
        this.a = b;
        this.b = str;
    }
}
