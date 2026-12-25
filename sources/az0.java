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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class az0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ az0(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        File R0;
        mnd mndVar;
        byte b = this.a;
        char c = 1;
        int i = this.b;
        switch (b) {
            case 0:
                i57.e0(i).I0(false, true, null);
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
                    qs7.a0(i).b.executeFast("DELETE FROM search_recent WHERE 1").stepThis().dispose();
                    break;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            case 5:
                String str = LaunchActivity.I1;
                a.I = true;
                a.K = 0L;
                if (VoIPService.getSharedInstance() == null) {
                    cq7.w1(i).f4 = false;
                    break;
                }
                break;
            case 6:
                v28.f(i).k(29, new Object[0]);
                break;
            case 7:
                int i2 = NotificationRepeat.a;
                t48.o0.b(new h48(t48.n(i), c == true ? 1 : 0));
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
                    R0 = cn.R0();
                } catch (Throwable th) {
                    rk4.g(th, true);
                }
                if (R0 != null) {
                    Utilities.clearDir(R0.getAbsolutePath(), 0, j, false);
                    SharedPreferences.Editor edit = cq7.g1().edit();
                    edit.putInt("lastLogsCheckTime", xwa.G);
                    edit.apply();
                    break;
                }
                break;
            case 15:
                i57.e0(i).E(5);
                break;
            case 16:
                boolean z = xwa.a;
                xwa.B0 = i == 1;
                cq7.g1().edit().putBoolean("compactMode", xwa.B0).apply();
                d7c.j(false, false);
                v28.e().k(v28.I4, new Object[0]);
                break;
            case 17:
                String o = bs1.o(i, "/");
                gnd.y(o, gnd.b.keySet());
                gnd.y(o, gnd.c.keySet());
                gnd.y(o, gnd.d.keySet());
                break;
            default:
                gnd.y(i + "/", gnd.b.keySet());
                for (dnd dndVar : gnd.a.values()) {
                    if (dndVar.b == i && dndVar.x.isEmpty() && (mndVar = dndVar.v) != null) {
                        mndVar.n();
                        mndVar.f = null;
                        mndVar.h = 0;
                        mndVar.j = 0;
                        mndVar.k = false;
                    }
                }
                break;
        }
    }
}
