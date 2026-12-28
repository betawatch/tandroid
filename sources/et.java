// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class et extends BroadcastReceiver {
    public final /* synthetic */ byte a;

    public /* synthetic */ et(byte b) {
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
                    og4.N.b(new a6f(og4.I(i), p, (byte) 17));
                }
                break;
            case 1:
                crh.h(intent);
                break;
            case 2:
                if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                    MediaController.x().P(MediaController.x().y0, true);
                    break;
                }
                break;
            case 3:
                if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
                    if (y21.a) {
                        tg4.b("screen off");
                    }
                    ConnectionsManager.getInstance(b6f.w0).setAppPaused(true, true);
                    a.w = false;
                } else if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
                    if (y21.a) {
                        tg4.b("screen on");
                    }
                    ConnectionsManager.getInstance(b6f.w0).setAppPaused(false, true);
                    a.w = true;
                }
                yv7.e().k(yv7.T4, new Object[0]);
                break;
            default:
                Utilities.d.b(new yt6((byte) 27));
                break;
        }
    }
}
