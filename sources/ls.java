// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ls extends BroadcastReceiver {
    public final /* synthetic */ byte a;

    public /* synthetic */ ls(byte b) {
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
                    df4.K.b(new tic((byte) 17, df4.H(i), p));
                }
                break;
            case 1:
                wc6.h(intent);
                break;
            case 2:
                if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                    MediaController.z().U(MediaController.z().v0, true);
                    break;
                }
                break;
            case 3:
                if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
                    if (j21.a) {
                        if4.b("screen off");
                    }
                    ConnectionsManager.getInstance(uic.t0).setAppPaused(true, true);
                    a.w = false;
                } else if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
                    if (j21.a) {
                        if4.b("screen on");
                    }
                    ConnectionsManager.getInstance(uic.t0).setAppPaused(false, true);
                    a.w = true;
                }
                yt7.e().k(yt7.P4, new Object[0]);
                break;
            default:
                Utilities.d.b(new hl6((byte) 29));
                break;
        }
    }
}
