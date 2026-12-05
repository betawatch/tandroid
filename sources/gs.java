// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class gs extends BroadcastReceiver {
    public final /* synthetic */ byte a;

    public /* synthetic */ gs(byte b) {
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
                    ze4.K.b(new mic((byte) 17, ze4.H(i), p));
                }
                break;
            case 1:
                rc6.h(intent);
                break;
            case 2:
                if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                    MediaController.z().U(MediaController.z().v0, true);
                    break;
                }
                break;
            case 3:
                if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
                    if (e21.a) {
                        ef4.b("screen off");
                    }
                    ConnectionsManager.getInstance(nic.t0).setAppPaused(true, true);
                    a.w = false;
                } else if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
                    if (e21.a) {
                        ef4.b("screen on");
                    }
                    ConnectionsManager.getInstance(nic.t0).setAppPaused(false, true);
                    a.w = true;
                }
                rt7.e().k(rt7.P4, new Object[0]);
                break;
            default:
                Utilities.d.b(new cl6((byte) 29));
                break;
        }
    }
}
