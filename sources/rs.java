// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class rs extends BroadcastReceiver {
    public final /* synthetic */ byte a;

    public /* synthetic */ rs(byte b) {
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
                    hf4.K.b(new mjc((byte) 17, hf4.H(i), p));
                }
                break;
            case 1:
                be6.h(intent);
                break;
            case 2:
                if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                    MediaController.z().U(MediaController.z().v0, true);
                    break;
                }
                break;
            case 3:
                if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
                    if (o21.a) {
                        mf4.b("screen off");
                    }
                    ConnectionsManager.getInstance(njc.t0).setAppPaused(true, true);
                    a.w = false;
                } else if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
                    if (o21.a) {
                        mf4.b("screen on");
                    }
                    ConnectionsManager.getInstance(njc.t0).setAppPaused(false, true);
                    a.w = true;
                }
                dv7.e().k(dv7.P4, new Object[0]);
                break;
            default:
                Utilities.d.b(new mta((byte) 0));
                break;
        }
    }
}
