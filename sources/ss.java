// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
                    uf4.K.b(new vkc((byte) 17, uf4.H(i), p));
                }
                break;
            case 1:
                we6.h(intent);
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
                        zf4.b("screen off");
                    }
                    ConnectionsManager.getInstance(wkc.t0).setAppPaused(true, true);
                    a.w = false;
                } else if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
                    if (o21.a) {
                        zf4.b("screen on");
                    }
                    ConnectionsManager.getInstance(wkc.t0).setAppPaused(false, true);
                    a.w = true;
                }
                ov7.e().k(ov7.P4, new Object[0]);
                break;
            default:
                Utilities.d.b(new in6((byte) 29));
                break;
        }
    }
}
