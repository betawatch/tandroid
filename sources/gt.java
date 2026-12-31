// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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
                    le4.N.b(new yhf(le4.I(i), p, (byte) 17));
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
                    if (n21.a) {
                        qe4.b("screen off");
                    }
                    ConnectionsManager.getInstance(zhf.w0).setAppPaused(true, true);
                    a.w = false;
                } else if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
                    if (n21.a) {
                        qe4.b("screen on");
                    }
                    ConnectionsManager.getInstance(zhf.w0).setAppPaused(false, true);
                    a.w = true;
                }
                ws7.e().k(ws7.T4, new Object[0]);
                break;
            default:
                Utilities.d.b(new doa((byte) 1));
                break;
        }
    }
}
