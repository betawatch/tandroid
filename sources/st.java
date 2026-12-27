// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
                    hk4.N.b(new lfe((byte) 17, hk4.I(i), p));
                }
                break;
            case 1:
                il6.h(intent);
                break;
            case 2:
                if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                    MediaController.x().P(MediaController.x().y0, true);
                    break;
                }
                break;
            case 3:
                if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
                    if (a41.a) {
                        mk4.b("screen off");
                    }
                    ConnectionsManager.getInstance(mfe.w0).setAppPaused(true, true);
                    a.w = false;
                } else if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
                    if (a41.a) {
                        mk4.b("screen on");
                    }
                    ConnectionsManager.getInstance(mfe.w0).setAppPaused(false, true);
                    a.w = true;
                }
                e38.e().k(e38.T4, new Object[0]);
                break;
            default:
                Utilities.d.b(new w07((byte) 27));
                break;
        }
    }
}
