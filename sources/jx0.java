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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class jx0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ jx0(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        File P0;
        f9d f9dVar;
        byte b = this.a;
        byte b2 = 1;
        int i = this.b;
        switch (b) {
            case 0:
                yw6.d0(i).H0(false, true, null);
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
                    gk7.a0(i).b.executeFast("DELETE FROM search_recent WHERE 1").stepThis().dispose();
                    break;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            case 5:
                String str = LaunchActivity.C1;
                a.F = true;
                a.H = 0L;
                if (VoIPService.getSharedInstance() == null) {
                    qh7.s1(i).c4 = false;
                    break;
                }
                break;
            case 6:
                yt7.f(i).k(29, new Object[0]);
                break;
            case 7:
                int i2 = NotificationRepeat.a;
                xv7.l0.b(new kv7(xv7.n(i), b2));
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
                    P0 = ul.P0();
                } catch (Throwable th) {
                    if4.g(th, true);
                }
                if (P0 != null) {
                    Utilities.clearDir(P0.getAbsolutePath(), 0, j, false);
                    SharedPreferences.Editor edit = qh7.e1().edit();
                    edit.putInt("lastLogsCheckTime", fma.H);
                    edit.apply();
                    break;
                }
                break;
            case 15:
                yw6.d0(i).D(5);
                break;
            case 16:
                String p = iq1.p(i, "/");
                z8d.y(p, z8d.b.keySet());
                z8d.y(p, z8d.c.keySet());
                z8d.y(p, z8d.d.keySet());
                break;
            default:
                z8d.y(i + "/", z8d.b.keySet());
                for (w8d w8dVar : z8d.a.values()) {
                    if (w8dVar.b == i && w8dVar.x.isEmpty() && (f9dVar = w8dVar.v) != null) {
                        f9dVar.n();
                        f9dVar.f = null;
                        f9dVar.h = 0;
                        f9dVar.j = 0;
                        f9dVar.k = false;
                    }
                }
                break;
        }
    }
}
