// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class fs extends BroadcastReceiver {
    public final /* synthetic */ byte a;

    public /* synthetic */ fs(byte b) {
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
                    pe4.K.c(new wgc((byte) 17, pe4.H(i), p));
                }
                break;
            case 1:
                fc6.h(intent);
                break;
            case 2:
                if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                    MediaController.y().T(MediaController.y().v0, true);
                    break;
                }
                break;
            default:
                if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
                    if (d21.a) {
                        ue4.b("screen off");
                    }
                    ConnectionsManager.getInstance(xgc.t0).setAppPaused(true, true);
                    a.w = false;
                } else if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
                    if (d21.a) {
                        ue4.b("screen on");
                    }
                    ConnectionsManager.getInstance(xgc.t0).setAppPaused(false, true);
                    a.w = true;
                }
                ds7.e().k(ds7.N4, new Object[0]);
                break;
        }
    }
}
