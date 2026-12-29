// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
                    pg4.N.b(new s9f(pg4.I(i), p, (byte) 17));
                }
                break;
            case 1:
                tuh.h(intent);
                break;
            case 2:
                if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                    MediaController.x().P(MediaController.x().y0, true);
                    break;
                }
                break;
            case 3:
                if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
                    if (z21.a) {
                        ug4.b("screen off");
                    }
                    ConnectionsManager.getInstance(t9f.w0).setAppPaused(true, true);
                    a.w = false;
                } else if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
                    if (z21.a) {
                        ug4.b("screen on");
                    }
                    ConnectionsManager.getInstance(t9f.w0).setAppPaused(false, true);
                    a.w = true;
                }
                ex7.e().k(ex7.T4, new Object[0]);
                break;
            default:
                Utilities.d.b(new uua((byte) 1));
                break;
        }
    }
}
