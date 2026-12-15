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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ox0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ ox0(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        File Q0;
        vbd vbdVar;
        byte b = this.a;
        char c = 1;
        int i = this.b;
        switch (b) {
            case 0:
                qy6.d0(i).H0(false, true, null);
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
                    am7.a0(i).b.executeFast("DELETE FROM search_recent WHERE 1").stepThis().dispose();
                    break;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 5:
                String str = LaunchActivity.D1;
                a.F = true;
                a.H = 0L;
                if (VoIPService.getSharedInstance() == null) {
                    mj7.s1(i).c4 = false;
                    break;
                }
                break;
            case 6:
                sv7.f(i).k(29, new Object[0]);
                break;
            case 7:
                int i2 = NotificationRepeat.a;
                qx7.l0.b(new ex7(qx7.n(i), c == true ? 1 : 0));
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
                    Q0 = bm.Q0();
                } catch (Throwable th) {
                    cg4.g(th, true);
                }
                if (Q0 != null) {
                    Utilities.clearDir(Q0.getAbsolutePath(), 0, j, false);
                    SharedPreferences.Editor edit = mj7.e1().edit();
                    edit.putInt("lastLogsCheckTime", hoa.H);
                    edit.apply();
                    break;
                }
                break;
            case 15:
                qy6.d0(i).D(5);
                break;
            case 16:
                boolean z = hoa.a;
                hoa.C0 = i == 1;
                hoa.D0 = i == 2;
                mj7.e1().edit().putBoolean("compactMode", hoa.C0).putBoolean("agentBubbles", hoa.D0).apply();
                eyb.j(false, false);
                sv7.e().k(sv7.E4, new Object[0]);
                break;
            case 17:
                String q = ds1.q(i, "/");
                pbd.y(q, pbd.b.keySet());
                pbd.y(q, pbd.c.keySet());
                pbd.y(q, pbd.d.keySet());
                break;
            default:
                pbd.y(i + "/", pbd.b.keySet());
                for (mbd mbdVar : pbd.a.values()) {
                    if (mbdVar.b == i && mbdVar.x.isEmpty() && (vbdVar = mbdVar.v) != null) {
                        vbdVar.n();
                        vbdVar.f = null;
                        vbdVar.h = 0;
                        vbdVar.j = 0;
                        vbdVar.k = false;
                    }
                }
                break;
        }
    }
}
