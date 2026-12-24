// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ut extends BroadcastReceiver {
    public final /* synthetic */ byte a;

    public /* synthetic */ ut(byte b) {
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
                    ok4.N.b(new gwc((byte) 17, ok4.I(i), p));
                }
                break;
            case 1:
                ol6.h(intent);
                break;
            case 2:
                if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                    MediaController.x().P(MediaController.x().y0, true);
                    break;
                }
                break;
            case 3:
                if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
                    if (g41.a) {
                        tk4.b("screen off");
                    }
                    ConnectionsManager.getInstance(hwc.w0).setAppPaused(true, true);
                    a.w = false;
                } else if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
                    if (g41.a) {
                        tk4.b("screen on");
                    }
                    ConnectionsManager.getInstance(hwc.w0).setAppPaused(false, true);
                    a.w = true;
                }
                j38.e().k(j38.T4, new Object[0]);
                break;
            default:
                Utilities.d.b(new hz6((byte) 27));
                break;
        }
    }
}
