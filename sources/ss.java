// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ss extends BroadcastReceiver {
    public final /* synthetic */ byte a;

    public /* synthetic */ ss(byte b) {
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
                    uf4.K.b(new ync((byte) 17, uf4.I(i), p));
                }
                break;
            case 1:
                nf6.h(intent);
                break;
            case 2:
                if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                    MediaController.y().P(MediaController.y().v0, true);
                    break;
                }
                break;
            case 3:
                if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
                    if (l21.a) {
                        zf4.b("screen off");
                    }
                    ConnectionsManager.getInstance(znc.t0).setAppPaused(true, true);
                    a.w = false;
                } else if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
                    if (l21.a) {
                        zf4.b("screen on");
                    }
                    ConnectionsManager.getInstance(znc.t0).setAppPaused(false, true);
                    a.w = true;
                }
                xw7.e().k(xw7.S4, new Object[0]);
                break;
            default:
                Utilities.d.b(new ft6((byte) 27));
                break;
        }
    }
}
