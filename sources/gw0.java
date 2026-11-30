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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gw0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ gw0(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        File P0;
        f5d f5dVar;
        byte b = this.a;
        byte b2 = 1;
        int i = this.b;
        switch (b) {
            case 0:
                qu6.d0(i).H0(false, true, null);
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
                    uh7.a0(i).b.executeFast("DELETE FROM search_recent WHERE 1").stepThis().dispose();
                    break;
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            case 5:
                String str = LaunchActivity.C1;
                a.F = true;
                a.H = 0L;
                if (VoIPService.getSharedInstance() == null) {
                    ef7.s1(i).a4 = false;
                    break;
                }
                break;
            case 6:
                int i2 = NotificationRepeat.a;
                ls7.l0.c(new yr7(ls7.n(i), b2));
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
                    P0 = hl.P0();
                } catch (Throwable th) {
                    ed4.g(th, true);
                }
                if (P0 != null) {
                    Utilities.clearDir(P0.getAbsolutePath(), 0, j, false);
                    SharedPreferences.Editor edit = ef7.e1().edit();
                    edit.putInt("lastLogsCheckTime", qia.H);
                    edit.apply();
                    break;
                }
                break;
            case 14:
                qu6.d0(i).D(5);
                break;
            case 15:
                String n = dp1.n(i, "/");
                z4d.y(n, z4d.b.keySet());
                z4d.y(n, z4d.c.keySet());
                z4d.y(n, z4d.d.keySet());
                break;
            default:
                z4d.y(i + "/", z4d.b.keySet());
                for (w4d w4dVar : z4d.a.values()) {
                    if (w4dVar.b == i && w4dVar.x.isEmpty() && (f5dVar = w4dVar.v) != null) {
                        f5dVar.n();
                        f5dVar.f = null;
                        f5dVar.h = 0;
                        f5dVar.j = 0;
                        f5dVar.k = false;
                    }
                }
                break;
        }
    }
}
