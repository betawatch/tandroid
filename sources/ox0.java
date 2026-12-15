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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
        kbd kbdVar;
        byte b = this.a;
        char c = 1;
        int i = this.b;
        switch (b) {
            case 0:
                my6.d0(i).H0(false, true, null);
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
                    wl7.a0(i).b.executeFast("DELETE FROM search_recent WHERE 1").stepThis().dispose();
                    break;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 5:
                String str = LaunchActivity.D1;
                a.F = true;
                a.H = 0L;
                if (VoIPService.getSharedInstance() == null) {
                    ij7.s1(i).c4 = false;
                    break;
                }
                break;
            case 6:
                ov7.f(i).k(29, new Object[0]);
                break;
            case 7:
                int i2 = NotificationRepeat.a;
                mx7.l0.b(new ax7(mx7.n(i), c == true ? 1 : 0));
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
                    zf4.g(th, true);
                }
                if (Q0 != null) {
                    Utilities.clearDir(Q0.getAbsolutePath(), 0, j, false);
                    SharedPreferences.Editor edit = ij7.e1().edit();
                    edit.putInt("lastLogsCheckTime", doa.H);
                    edit.apply();
                    break;
                }
                break;
            case 15:
                my6.d0(i).D(5);
                break;
            case 16:
                boolean z = doa.a;
                doa.C0 = i == 1;
                doa.D0 = i == 2;
                ij7.e1().edit().putBoolean("compactMode", doa.C0).putBoolean("agentBubbles", doa.D0).apply();
                vxb.j(false, false);
                ov7.e().k(ov7.E4, new Object[0]);
                break;
            case 17:
                String q = ds1.q(i, "/");
                ebd.y(q, ebd.b.keySet());
                ebd.y(q, ebd.c.keySet());
                ebd.y(q, ebd.d.keySet());
                break;
            default:
                ebd.y(i + "/", ebd.b.keySet());
                for (bbd bbdVar : ebd.a.values()) {
                    if (bbdVar.b == i && bbdVar.x.isEmpty() && (kbdVar = bbdVar.v) != null) {
                        kbdVar.n();
                        kbdVar.f = null;
                        kbdVar.h = 0;
                        kbdVar.j = 0;
                        kbdVar.k = false;
                    }
                }
                break;
        }
    }
}
