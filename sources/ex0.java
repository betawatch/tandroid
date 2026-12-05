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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class ex0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ ex0(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        File P0;
        z8d z8dVar;
        byte b = this.a;
        byte b2 = 1;
        int i = this.b;
        switch (b) {
            case 0:
                sw6.d0(i).H0(false, true, null);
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
                    ak7.a0(i).b.executeFast("DELETE FROM search_recent WHERE 1").stepThis().dispose();
                    break;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            case 5:
                String str = LaunchActivity.C1;
                a.F = true;
                a.H = 0L;
                if (VoIPService.getSharedInstance() == null) {
                    kh7.s1(i).c4 = false;
                    break;
                }
                break;
            case 6:
                rt7.f(i).k(29, new Object[0]);
                break;
            case 7:
                int i2 = NotificationRepeat.a;
                qv7.l0.b(new dv7(qv7.n(i), b2));
                break;
            case 8:
                OpusDred.lambda$prefetch$5(i);
                break;
            case 9:
                OpusDred.lambda$prefetch$6(i);
                break;
            case 10:
                OpusDred.download(i);
                break;
            case 11:
                OpusDred.lambda$prefetch$3(i);
                break;
            case 12:
                PushListenerController.lambda$processRemoteMessage$3(i);
                break;
            case 13:
                PushListenerController.lambda$processRemoteMessage$4(i);
                break;
            case 14:
                long j = i - 864000;
                try {
                    P0 = pl.P0();
                } catch (Throwable th) {
                    ef4.g(th, true);
                }
                if (P0 != null) {
                    Utilities.clearDir(P0.getAbsolutePath(), 0, j, false);
                    SharedPreferences.Editor edit = kh7.e1().edit();
                    edit.putInt("lastLogsCheckTime", tla.G);
                    edit.apply();
                    break;
                }
                break;
            case 15:
                sw6.d0(i).D(5);
                break;
            case 16:
                String o = cq1.o(i, "/");
                t8d.y(o, t8d.b.keySet());
                t8d.y(o, t8d.c.keySet());
                t8d.y(o, t8d.d.keySet());
                break;
            default:
                t8d.y(i + "/", t8d.b.keySet());
                for (q8d q8dVar : t8d.a.values()) {
                    if (q8dVar.b == i && q8dVar.x.isEmpty() && (z8dVar = q8dVar.v) != null) {
                        z8dVar.n();
                        z8dVar.f = null;
                        z8dVar.h = 0;
                        z8dVar.j = 0;
                        z8dVar.k = false;
                    }
                }
                break;
        }
    }
}
