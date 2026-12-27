// default package

import android.content.ContentValues;
import android.net.Uri;
import org.telegram.messenger.GcmPushListenerService;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.SmsReceiver;
import org.telegram.messenger.a;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class hz2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;

    public /* synthetic */ hz2(c7f c7fVar, String str) {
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
                ni4.h(this.b).e(0L);
                return;
            case 2:
                String str = this.b;
                try {
                    mk4.j().a.write(mk4.j().b.format(System.currentTimeMillis()) + " W/tmessages: " + str + "\n");
                    mk4.j().a.flush();
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            case 3:
                String str2 = this.b;
                try {
                    mk4.j().a.write(mk4.j().b.format(System.currentTimeMillis()) + " E/tmessages: " + str2 + "\n");
                    mk4.j().a.flush();
                    return;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
            case 4:
                String str3 = this.b;
                try {
                    mk4.j().a.write(mk4.j().b.format(System.currentTimeMillis()) + " D/tmessages: " + str3 + "\n");
                    mk4.j().a.flush();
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
                if (a41.a) {
                    mk4.b("Refreshed FCM token: " + str4);
                }
                a.v();
                PushListenerController.sendRegistrationToServer(2, str4);
                return;
            case 6:
                String str5 = this.b;
                mf5 mf5Var = zvg.b;
                if (mf5Var == null || !str5.equals(mf5Var.d)) {
                    return;
                }
                zvg.b.c("STORAGE_CANCELED");
                zvg.b.e();
                return;
            case 7:
                String str6 = this.b;
                int i2 = SmsReceiver.a;
                e38.e().k(e38.p4, str6);
                return;
            case 8:
                an.g(this.b);
                return;
            default:
                throw null;
        }
    }

    public /* synthetic */ hz2(String str, byte b) {
        this.a = b;
        this.b = str;
    }
}
