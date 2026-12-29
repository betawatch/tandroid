// default package

import android.content.ContentValues;
import android.net.Uri;
import org.telegram.messenger.GcmPushListenerService;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.SmsReceiver;
import org.telegram.messenger.a;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class ow2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;

    public /* synthetic */ ow2(h1g h1gVar, String str) {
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
                ve4.h(this.b).e(0L);
                return;
            case 2:
                String str = this.b;
                try {
                    ug4.j().a.write(ug4.j().b.format(System.currentTimeMillis()) + " W/tmessages: " + str + "\n");
                    ug4.j().a.flush();
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            case 3:
                String str2 = this.b;
                try {
                    ug4.j().a.write(ug4.j().b.format(System.currentTimeMillis()) + " E/tmessages: " + str2 + "\n");
                    ug4.j().a.flush();
                    return;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
            case 4:
                String str3 = this.b;
                try {
                    ug4.j().a.write(ug4.j().b.format(System.currentTimeMillis()) + " D/tmessages: " + str3 + "\n");
                    ug4.j().a.flush();
                    return;
                } catch (Exception e3) {
                    e3.printStackTrace();
                    if (nm.H1(e3)) {
                        LaunchActivity.E(1);
                        return;
                    }
                    return;
                }
            case 5:
                String str4 = this.b;
                int i = GcmPushListenerService.n;
                if (z21.a) {
                    ug4.b("Refreshed FCM token: " + str4);
                }
                a.v();
                PushListenerController.sendRegistrationToServer(2, str4);
                return;
            case 6:
                String str5 = this.b;
                kb5 kb5Var = oqh.b;
                if (kb5Var == null || !str5.equals(kb5Var.d)) {
                    return;
                }
                oqh.b.c("STORAGE_CANCELED");
                oqh.b.e();
                return;
            case 7:
                qi6.j(this.b);
                return;
            case 8:
                String str6 = this.b;
                int i2 = SmsReceiver.a;
                ex7.e().k(ex7.p4, str6);
                return;
            case 9:
                qi6.g(qi6.s(this.b), null);
                return;
            case 10:
                nm.g(this.b);
                return;
            default:
                throw null;
        }
    }

    public /* synthetic */ ow2(String str, byte b) {
        this.a = b;
        this.b = str;
    }
}
