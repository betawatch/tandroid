// default package

import android.content.ContentValues;
import android.net.Uri;
import org.telegram.messenger.GcmPushListenerService;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.SmsReceiver;
import org.telegram.messenger.a;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class ix2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;

    public /* synthetic */ ix2(nad nadVar, String str) {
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
                be4.h(this.b).d(0L);
                return;
            case 2:
                String str = this.b;
                try {
                    zf4.j().a.write(zf4.j().b.format(System.currentTimeMillis()) + " W/tmessages: " + str + "\n");
                    zf4.j().a.flush();
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            case 3:
                String str2 = this.b;
                try {
                    zf4.j().a.write(zf4.j().b.format(System.currentTimeMillis()) + " E/tmessages: " + str2 + "\n");
                    zf4.j().a.flush();
                    return;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
            case 4:
                String str3 = this.b;
                try {
                    zf4.j().a.write(zf4.j().b.format(System.currentTimeMillis()) + " D/tmessages: " + str3 + "\n");
                    zf4.j().a.flush();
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
                    zf4.b("Refreshed FCM token: " + str4);
                }
                a.v();
                PushListenerController.sendRegistrationToServer(2, str4);
                return;
            case 6:
                String str5 = this.b;
                s95 s95Var = yye.b;
                if (s95Var == null || !str5.equals(s95Var.d)) {
                    return;
                }
                yye.b.c("STORAGE_CANCELED");
                yye.b.e();
                return;
            case 7:
                String str6 = this.b;
                int i2 = SmsReceiver.a;
                ov7.e().k(ov7.l4, str6);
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
