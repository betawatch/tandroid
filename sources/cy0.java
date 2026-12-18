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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cy0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ cy0(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        File Q0;
        hmd hmdVar;
        byte b = this.a;
        char c = 1;
        int i = this.b;
        switch (b) {
            case 0:
                l47.d0(i).H0(false, true, null);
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
                    sr7.a0(i).b.executeFast("DELETE FROM search_recent WHERE 1").stepThis().dispose();
                    break;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            case 5:
                String str = LaunchActivity.G1;
                a.I = true;
                a.K = 0L;
                if (VoIPService.getSharedInstance() == null) {
                    ep7.s1(i).f4 = false;
                    break;
                }
                break;
            case 6:
                v18.f(i).k(29, new Object[0]);
                break;
            case 7:
                int i2 = NotificationRepeat.a;
                t38.o0.b(new h38(t38.n(i), c == true ? 1 : 0));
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
                    Q0 = cm.Q0();
                } catch (Throwable th) {
                    pj4.g(th, true);
                }
                if (Q0 != null) {
                    Utilities.clearDir(Q0.getAbsolutePath(), 0, j, false);
                    SharedPreferences.Editor edit = ep7.e1().edit();
                    edit.putInt("lastLogsCheckTime", hwa.H);
                    edit.apply();
                    break;
                }
                break;
            case 15:
                l47.d0(i).D(5);
                break;
            case 16:
                boolean z = hwa.a;
                hwa.C0 = i == 1;
                hwa.D0 = i == 2;
                ep7.e1().edit().putBoolean("compactMode", hwa.C0).putBoolean("agentBubbles", hwa.D0).apply();
                j6c.j(false, false);
                v18.e().k(v18.E4, new Object[0]);
                break;
            case 17:
                String o = fr1.o(i, "/");
                amd.y(o, amd.b.keySet());
                amd.y(o, amd.c.keySet());
                amd.y(o, amd.d.keySet());
                break;
            default:
                amd.y(i + "/", amd.b.keySet());
                for (xld xldVar : amd.a.values()) {
                    if (xldVar.b == i && xldVar.x.isEmpty() && (hmdVar = xldVar.v) != null) {
                        hmdVar.n();
                        hmdVar.f = null;
                        hmdVar.h = 0;
                        hmdVar.j = 0;
                        hmdVar.k = false;
                    }
                }
                break;
        }
    }
}
