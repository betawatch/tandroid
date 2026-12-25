// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
                    mk4.N.b(new xuc((byte) 17, mk4.I(i), p));
                }
                break;
            case 1:
                ml6.h(intent);
                break;
            case 2:
                if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                    MediaController.x().P(MediaController.x().y0, true);
                    break;
                }
                break;
            case 3:
                if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
                    if (e41.a) {
                        rk4.b("screen off");
                    }
                    ConnectionsManager.getInstance(yuc.w0).setAppPaused(true, true);
                    a.w = false;
                } else if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
                    if (e41.a) {
                        rk4.b("screen on");
                    }
                    ConnectionsManager.getInstance(yuc.w0).setAppPaused(false, true);
                    a.w = true;
                }
                v28.e().k(v28.T4, new Object[0]);
                break;
            default:
                Utilities.d.b(new sy6((byte) 27));
                break;
        }
    }
}
