// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class st extends BroadcastReceiver {
    public final /* synthetic */ byte a;

    public /* synthetic */ st(byte b) {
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
                    gk4.N.b(new zde((byte) 17, gk4.I(i), p));
                }
                break;
            case 1:
                gl6.h(intent);
                break;
            case 2:
                if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                    MediaController.x().P(MediaController.x().y0, true);
                    break;
                }
                break;
            case 3:
                if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
                    if (z31.a) {
                        lk4.b("screen off");
                    }
                    ConnectionsManager.getInstance(aee.w0).setAppPaused(true, true);
                    a.w = false;
                } else if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
                    if (z31.a) {
                        lk4.b("screen on");
                    }
                    ConnectionsManager.getInstance(aee.w0).setAppPaused(false, true);
                    a.w = true;
                }
                q28.e().k(q28.T4, new Object[0]);
                break;
            default:
                Utilities.d.b(new i07((byte) 27));
                break;
        }
    }
}
