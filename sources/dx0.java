// default package

import android.content.SharedPreferences;
import java.io.File;
import org.telegram.messenger.NotificationRepeat;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.OpusDred;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dx0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ dx0(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        File P0;
        i7d i7dVar;
        byte b = this.a;
        byte b2 = 1;
        int i = this.b;
        switch (b) {
            case 0:
                gw6.d0(i).H0(false, true, null);
                break;
            case 1:
                ConnectionsManager.lambda$onUpdate$13(i);
                break;
            case 2:
                ConnectionsManager.lambda$onSessionCreated$14(i);
                break;
            case 3:
                ConnectionsManager.lambda$onLogout$16(i);
                break;
            case 4:
                try {
                    oj7.a0(i).b.executeFast("DELETE FROM search_recent WHERE 1").stepThis().dispose();
                    break;
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
            case 5:
                String str = LaunchActivity.C1;
                a.F = true;
                a.H = 0L;
                if (VoIPService.getSharedInstance() == null) {
                    yg7.s1(i).a4 = false;
                    break;
                }
                break;
            case 6:
                int i2 = NotificationRepeat.a;
                eu7.l0.c(new rt7(eu7.n(i), b2));
                break;
            case 7:
                OpusDred.lambda$prefetch$5(i);
                break;
            case 8:
                OpusDred.lambda$prefetch$6(i);
                break;
            case 9:
                OpusDred.download(i);
                break;
            case 10:
                OpusDred.lambda$prefetch$3(i);
                break;
            case 11:
                PushListenerController.lambda$processRemoteMessage$3(i);
                break;
            case 12:
                PushListenerController.lambda$processRemoteMessage$4(i);
                break;
            case 13:
                long j = i - 864000;
                try {
                    P0 = ol.P0();
                } catch (Throwable th) {
                    ue4.g(th, true);
                }
                if (P0 != null) {
                    Utilities.clearDir(P0.getAbsolutePath(), 0, j, false);
                    SharedPreferences.Editor edit = yg7.e1().edit();
                    edit.putInt("lastLogsCheckTime", lka.G);
                    edit.apply();
                    break;
                }
                break;
            case 14:
                gw6.d0(i).D(5);
                break;
            case 15:
                String n = cq1.n(i, "/");
                b7d.y(n, b7d.b.keySet());
                b7d.y(n, b7d.c.keySet());
                b7d.y(n, b7d.d.keySet());
                break;
            default:
                b7d.y(i + "/", b7d.b.keySet());
                for (x6d x6dVar : b7d.a.values()) {
                    if (x6dVar.b == i && x6dVar.x.isEmpty() && (i7dVar = x6dVar.v) != null) {
                        i7dVar.n();
                        i7dVar.f = null;
                        i7dVar.h = 0;
                        i7dVar.j = 0;
                        i7dVar.k = false;
                    }
                }
                break;
        }
    }
}
