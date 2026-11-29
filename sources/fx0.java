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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fx0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ fx0(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        File O0;
        y3d y3dVar;
        byte b = this.a;
        byte b2 = 1;
        int i = this.b;
        switch (b) {
            case 0:
                iu6.d0(i).H0(false, true, null);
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
                    nh7.a0(i).b.executeFast("DELETE FROM search_recent WHERE 1").stepThis().dispose();
                    break;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            case 5:
                String str = LaunchActivity.C1;
                a.F = true;
                a.H = 0L;
                if (VoIPService.getSharedInstance() == null) {
                    ye7.t1(i).a4 = false;
                    break;
                }
                break;
            case 6:
                int i2 = NotificationRepeat.a;
                nr7.l0.c(new ar7(nr7.n(i), b2));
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
                    O0 = hm.O0();
                } catch (Throwable th) {
                    fd4.g(th, true);
                }
                if (O0 != null) {
                    Utilities.clearDir(O0.getAbsolutePath(), 0, j, false);
                    SharedPreferences.Editor edit = ye7.f1().edit();
                    edit.putInt("lastLogsCheckTime", rha.H);
                    edit.apply();
                    break;
                }
                break;
            case 14:
                iu6.d0(i).D(5);
                break;
            case 15:
                String n = bq1.n(i, "/");
                r3d.y(n, r3d.b.keySet());
                r3d.y(n, r3d.c.keySet());
                r3d.y(n, r3d.d.keySet());
                break;
            default:
                r3d.y(i + "/", r3d.b.keySet());
                for (o3d o3dVar : r3d.a.values()) {
                    if (o3dVar.b == i && o3dVar.x.isEmpty() && (y3dVar = o3dVar.v) != null) {
                        y3dVar.n();
                        y3dVar.f = null;
                        y3dVar.h = 0;
                        y3dVar.j = 0;
                        y3dVar.k = false;
                    }
                }
                break;
        }
    }
}
