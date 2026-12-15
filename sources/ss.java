// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
                    xf4.K.b(new elc((byte) 17, xf4.H(i), p));
                }
                break;
            case 1:
                ze6.h(intent);
                break;
            case 2:
                if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                    MediaController.y().P(MediaController.y().v0, true);
                    break;
                }
                break;
            case 3:
                if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
                    if (o21.a) {
                        cg4.b("screen off");
                    }
                    ConnectionsManager.getInstance(glc.t0).setAppPaused(true, true);
                    a.w = false;
                } else if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
                    if (o21.a) {
                        cg4.b("screen on");
                    }
                    ConnectionsManager.getInstance(glc.t0).setAppPaused(false, true);
                    a.w = true;
                }
                sv7.e().k(sv7.P4, new Object[0]);
                break;
            default:
                Utilities.d.b(new ln6((byte) 29));
                break;
        }
    }
}
