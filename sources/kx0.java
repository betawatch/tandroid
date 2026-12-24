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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kx0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ kx0(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        File R0;
        ffd ffdVar;
        byte b = this.a;
        char c = 1;
        int i = this.b;
        switch (b) {
            case 0:
                uz6.e0(i).I0(false, true, null);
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
                    en7.a0(i).b.executeFast("DELETE FROM search_recent WHERE 1").stepThis().dispose();
                    break;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 5:
                String str = LaunchActivity.G1;
                a.F = true;
                a.H = 0L;
                if (VoIPService.getSharedInstance() == null) {
                    pk7.u1(i).c4 = false;
                    break;
                }
                break;
            case 6:
                xw7.f(i).k(29, new Object[0]);
                break;
            case 7:
                int i2 = NotificationRepeat.a;
                vy7.l0.b(new jy7(vy7.n(i), c == true ? 1 : 0));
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
                    R0 = bm.R0();
                } catch (Throwable th) {
                    zf4.g(th, true);
                }
                if (R0 != null) {
                    Utilities.clearDir(R0.getAbsolutePath(), 0, j, false);
                    SharedPreferences.Editor edit = pk7.e1().edit();
                    edit.putInt("lastLogsCheckTime", hqa.G);
                    edit.apply();
                    break;
                }
                break;
            case 15:
                uz6.e0(i).E(5);
                break;
            case 16:
                boolean z = hqa.a;
                hqa.B0 = i == 1;
                hqa.E0 = i == 2;
                pk7.e1().edit().putBoolean("compactMode", hqa.B0).putBoolean("agentBubbles", hqa.E0).apply();
                p0c.j(false, false);
                xw7.e().k(xw7.H4, new Object[0]);
                break;
            case 17:
                String q = xr1.q(i, "/");
                zed.y(q, zed.b.keySet());
                zed.y(q, zed.c.keySet());
                zed.y(q, zed.d.keySet());
                break;
            default:
                zed.y(i + "/", zed.b.keySet());
                for (wed wedVar : zed.a.values()) {
                    if (wedVar.b == i && wedVar.x.isEmpty() && (ffdVar = wedVar.v) != null) {
                        ffdVar.n();
                        ffdVar.f = null;
                        ffdVar.h = 0;
                        ffdVar.j = 0;
                        ffdVar.k = false;
                    }
                }
                break;
        }
    }
}
