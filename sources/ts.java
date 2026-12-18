// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ts extends BroadcastReceiver {
    public final /* synthetic */ byte a;

    public /* synthetic */ ts(byte b) {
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
                    kj4.N.b(new ytc((byte) 17, kj4.H(i), p));
                }
                break;
            case 1:
                fk6.h(intent);
                break;
            case 2:
                if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                    MediaController.x().P(MediaController.x().y0, true);
                    break;
                }
                break;
            case 3:
                if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
                    if (g31.a) {
                        pj4.b("screen off");
                    }
                    ConnectionsManager.getInstance(ztc.w0).setAppPaused(true, true);
                    a.w = false;
                } else if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
                    if (g31.a) {
                        pj4.b("screen on");
                    }
                    ConnectionsManager.getInstance(ztc.w0).setAppPaused(false, true);
                    a.w = true;
                }
                v18.e().k(v18.P4, new Object[0]);
                break;
            default:
                Utilities.d.b(new us6((byte) 29));
                break;
        }
    }
}
