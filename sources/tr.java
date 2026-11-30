// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class tr extends BroadcastReceiver {
    public final /* synthetic */ byte a;

    public /* synthetic */ tr(byte b) {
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
                    tc4.K.c(new odc((byte) 17, tc4.H(i), p));
                }
                break;
            case 1:
                l96.h(intent);
                break;
            case 2:
                if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                    MediaController.z().V(MediaController.z().v0, true);
                    break;
                }
                break;
            default:
                if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
                    if (g11.a) {
                        yc4.b("screen off");
                    }
                    ConnectionsManager.getInstance(pdc.t0).setAppPaused(true, true);
                    a.w = false;
                } else if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
                    if (g11.a) {
                        yc4.b("screen on");
                    }
                    ConnectionsManager.getInstance(pdc.t0).setAppPaused(false, true);
                    a.w = true;
                }
                ep7.e().k(ep7.N4, new Object[0]);
                break;
        }
    }
}
