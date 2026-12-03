// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class gs extends BroadcastReceiver {
    public final /* synthetic */ byte a;

    public /* synthetic */ gs(byte b) {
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
                    qe4.K.b(new xgc((byte) 17, qe4.H(i), p));
                }
                break;
            case 1:
                hc6.h(intent);
                break;
            case 2:
                if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                    MediaController.z().U(MediaController.z().v0, true);
                    break;
                }
                break;
            default:
                if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
                    if (e21.a) {
                        ve4.b("screen off");
                    }
                    ConnectionsManager.getInstance(ygc.t0).setAppPaused(true, true);
                    a.w = false;
                } else if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
                    if (e21.a) {
                        ve4.b("screen on");
                    }
                    ConnectionsManager.getInstance(ygc.t0).setAppPaused(false, true);
                    a.w = true;
                }
                es7.e().k(es7.N4, new Object[0]);
                break;
        }
    }
}
