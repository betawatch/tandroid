// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class sr extends BroadcastReceiver {
    public final /* synthetic */ byte a;

    public /* synthetic */ sr(byte b) {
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
                    ud4.K.c(new cgc((byte) 17, ud4.H(i), p));
                }
                break;
            case 1:
                mb6.h(intent);
                break;
            case 2:
                if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                    MediaController.z().U(MediaController.z().v0, true);
                    break;
                }
                break;
            default:
                if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
                    if (r11.a) {
                        zd4.b("screen off");
                    }
                    ConnectionsManager.getInstance(dgc.t0).setAppPaused(true, true);
                    a.w = false;
                } else if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
                    if (r11.a) {
                        zd4.b("screen on");
                    }
                    ConnectionsManager.getInstance(dgc.t0).setAppPaused(false, true);
                    a.w = true;
                }
                or7.e().k(or7.N4, new Object[0]);
                break;
        }
    }
}
