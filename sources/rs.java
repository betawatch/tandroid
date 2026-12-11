// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class rs extends BroadcastReceiver {
    public final /* synthetic */ byte a;

    public /* synthetic */ rs(byte b) {
        this.a = b;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        switch (this.a) {
            case 0:
                try {
                    a.c = a.e.getActiveNetworkInfo();
                } catch (Throwable unused) {
                }
                boolean p = a.p();
                for (int i = 0; i < 4; i++) {
                    ConnectionsManager.getInstance(i).checkConnection();
                    gf4.K.b(new cjc((byte) 17, gf4.H(i), p));
                }
                break;
            case 1:
                ae6.h(intent);
                break;
            case 2:
                if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                    MediaController.y().Q(MediaController.y().v0, true);
                    break;
                }
                break;
            case 3:
                if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
                    if (o21.a) {
                        lf4.b("screen off");
                    }
                    ConnectionsManager.getInstance(djc.t0).setAppPaused(true, true);
                    a.w = false;
                } else if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
                    if (o21.a) {
                        lf4.b("screen on");
                    }
                    ConnectionsManager.getInstance(djc.t0).setAppPaused(false, true);
                    a.w = true;
                }
                ru7.e().k(ru7.P4, new Object[0]);
                break;
            default:
                Utilities.d.b(new fta((byte) 0));
                break;
        }
    }
}
