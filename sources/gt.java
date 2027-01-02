// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class gt extends BroadcastReceiver {
    public final /* synthetic */ byte a;

    public /* synthetic */ gt(byte b) {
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
                    sc4.N.b(new xhf(sc4.I(i), p, (byte) 17));
                }
                break;
            case 1:
                a3i.h(intent);
                break;
            case 2:
                if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                    MediaController.x().P(MediaController.x().y0, true);
                    break;
                }
                break;
            case 3:
                if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
                    if (i21.a) {
                        xc4.b("screen off");
                    }
                    ConnectionsManager.getInstance(yhf.w0).setAppPaused(true, true);
                    a.w = false;
                } else if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
                    if (i21.a) {
                        xc4.b("screen on");
                    }
                    ConnectionsManager.getInstance(yhf.w0).setAppPaused(false, true);
                    a.w = true;
                }
                jq7.e().k(jq7.T4, new Object[0]);
                break;
            default:
                Utilities.d.b(new hja((byte) 1));
                break;
        }
    }
}
