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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class hx0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ hx0(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        File R0;
        r9g r9gVar;
        byte b = this.a;
        char c = 1;
        int i = this.b;
        switch (b) {
            case 0:
                ut6.e0(i).I0(false, true, null);
                break;
            case 1:
                ConnectionsManager.lambda$onUpdate$12(i);
                break;
            case 2:
                ConnectionsManager.lambda$onSessionCreated$13(i);
                break;
            case 3:
                ConnectionsManager.lambda$onLogout$15(i);
                break;
            case 4:
                try {
                    hg7.c0(i).b.executeFast("DELETE FROM search_recent WHERE 1").stepThis().dispose();
                    break;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            case 5:
                String str = LaunchActivity.I1;
                a.I = true;
                a.K = 0L;
                if (VoIPService.getSharedInstance() == null) {
                    rd7.w1(i).f4 = false;
                    break;
                }
                break;
            case 6:
                jq7.f(i).k(29, new Object[0]);
                break;
            case 7:
                int i2 = NotificationRepeat.a;
                is7.o0.b(new wr7(is7.o(i), c == true ? 1 : 0));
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
                    R0 = pm.R0();
                } catch (Throwable th) {
                    xc4.g(th, true);
                }
                if (R0 != null) {
                    Utilities.clearDir(R0.getAbsolutePath(), 0, j, false);
                    SharedPreferences.Editor edit = rd7.g1().edit();
                    edit.putInt("lastLogsCheckTime", yda.G);
                    edit.apply();
                    break;
                }
                break;
            case 15:
                ut6.e0(i).E(5);
                break;
            case 16:
                boolean z = yda.a;
                yda.B0 = i == 1;
                rd7.g1().edit().putBoolean("compactMode", yda.B0).apply();
                eve.j(false, false);
                jq7.e().k(jq7.I4, new Object[0]);
                break;
            case 17:
                String o = op1.o(i, "/");
                l9g.y(o, l9g.b.keySet());
                l9g.y(o, l9g.c.keySet());
                l9g.y(o, l9g.d.keySet());
                break;
            default:
                l9g.y(i + "/", l9g.b.keySet());
                for (i9g i9gVar : l9g.a.values()) {
                    if (i9gVar.b == i && i9gVar.x.isEmpty() && (r9gVar = i9gVar.v) != null) {
                        r9gVar.n();
                        r9gVar.f = null;
                        r9gVar.h = 0;
                        r9gVar.j = 0;
                        r9gVar.k = false;
                    }
                }
                break;
        }
    }
}
