// default package

import android.content.ContentValues;
import android.net.Uri;
import org.telegram.messenger.GcmPushListenerService;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.SmsReceiver;
import org.telegram.messenger.a;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class ix2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;

    public /* synthetic */ ix2(wad wadVar, String str) {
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
                de4.h(this.b).d(0L);
                return;
            case 2:
                String str = this.b;
                try {
                    bg4.j().a.write(bg4.j().b.format(System.currentTimeMillis()) + " W/tmessages: " + str + "\n");
                    bg4.j().a.flush();
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            case 3:
                String str2 = this.b;
                try {
                    bg4.j().a.write(bg4.j().b.format(System.currentTimeMillis()) + " E/tmessages: " + str2 + "\n");
                    bg4.j().a.flush();
                    return;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
            case 4:
                String str3 = this.b;
                try {
                    bg4.j().a.write(bg4.j().b.format(System.currentTimeMillis()) + " D/tmessages: " + str3 + "\n");
                    bg4.j().a.flush();
                    return;
                } catch (Exception e3) {
                    e3.printStackTrace();
                    if (bm.G1(e3)) {
                        LaunchActivity.E(1);
                        return;
                    }
                    return;
                }
            case 5:
                String str4 = this.b;
                int i = GcmPushListenerService.n;
                if (o21.a) {
                    bg4.b("Refreshed FCM token: " + str4);
                }
                a.v();
                PushListenerController.sendRegistrationToServer(2, str4);
                return;
            case 6:
                String str5 = this.b;
                u95 u95Var = ize.b;
                if (u95Var == null || !str5.equals(u95Var.d)) {
                    return;
                }
                ize.b.c("STORAGE_CANCELED");
                ize.b.e();
                return;
            case 7:
                String str6 = this.b;
                int i2 = SmsReceiver.a;
                rv7.e().k(rv7.l4, str6);
                return;
            case 8:
                bm.g(this.b);
                return;
            default:
                throw null;
        }
    }

    public /* synthetic */ ix2(String str, byte b) {
        this.a = b;
        this.b = str;
    }
}
