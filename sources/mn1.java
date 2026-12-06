// default package

import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class mn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;
    public final /* synthetic */ k97 c;

    public /* synthetic */ mn1(gw1 gw1Var, k97 k97Var, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = k97Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.WebPage webPage;
        int i;
        boolean z;
        byte b = this.a;
        gw1 gw1Var = this.b;
        byte b2 = 0;
        k97 k97Var = this.c;
        switch (b) {
            case 0:
                k97 k97Var2 = this.c;
                TLRPC.MessageMedia messageMedia = k97Var2.k.media;
                if (messageMedia != null && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                    y02 y02Var = gw1Var.c4;
                    if (y02Var != null) {
                        String str = webPage.url;
                        sd4 sd4Var = y02Var.n;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        if (str == null || !str.equals(sd4Var.a) || uptimeMillis - sd4Var.b >= 1000) {
                            sd4Var.a = str;
                            sd4Var.b = uptimeMillis;
                            y02Var.a(k97Var2, "open_iv", null, null, false);
                        }
                    }
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(k97Var2) == null) {
                        gw1Var.createArticleViewer(false).L(k97Var2, null, null, null);
                        break;
                    }
                }
                break;
            case 1:
                gw1 gw1Var2 = this.b;
                gw1Var2.getClass();
                gw1Var2.tb(k97Var.f1(), 0, true, 0, true, 0, null, null, new no1(gw1Var2, b2));
                if (gw1Var2.z6.isEmpty()) {
                    gw1Var2.oc(false);
                    break;
                }
                break;
            case 2:
                gw1Var.getMessagesController().M3(gw1Var.e, gw1Var.f, k97Var.f1(), true, false, false);
                gw1Var.P3 = null;
                break;
            case 3:
                if (!k97.L4(k97Var.k)) {
                    MediaController.z().V(k97Var);
                    break;
                } else {
                    gw1Var.wa(null, k97Var);
                    break;
                }
            case 4:
                int O1 = k97Var.O1();
                TLRPC.Message message = k97Var.k;
                int i2 = message.id;
                long B0 = k97.B0(message);
                gw1 gw1Var3 = this.b;
                gw1Var3.tb(O1, i2, true, B0 == gw1Var3.d7 ? 1 : 0, false, 0, null, ((TLRPC.TL_messageActionPollAppendAnswer) k97Var.k.action).answer.option, null);
                break;
            case 5:
                int O12 = k97Var.O1();
                TLRPC.Message message2 = k97Var.k;
                int i3 = message2.id;
                long B02 = k97.B0(message2);
                gw1 gw1Var4 = this.b;
                gw1Var4.tb(O12, i3, true, B02 == gw1Var4.d7 ? 1 : 0, false, 0, null, null, null);
                break;
            case 6:
                int O13 = k97Var.O1();
                TLRPC.Message message3 = k97Var.k;
                int i4 = message3.id;
                long B03 = k97.B0(message3);
                gw1 gw1Var5 = this.b;
                gw1Var5.k(O13, i4, true, B03 != gw1Var5.d7 ? 0 : 1, false, 0);
                break;
            case 7:
                TLRPC.Message message4 = k97Var.k;
                int i5 = message4.ttl;
                if (i5 != Integer.MAX_VALUE) {
                    i = i5;
                    z = true;
                } else {
                    i = 0;
                    z = false;
                }
                message4.destroyTime = gw1Var.getConnectionsManager().getCurrentTime() + i;
                k97Var.k.destroyTimeMillis = gw1Var.getConnectionsManager().getCurrentTimeMillis() + (i * 1000);
                if (gw1Var.h == null) {
                    gw1Var.getMessagesController().y3(gw1Var.l6, k97Var.f1(), null, i, 0L, z);
                    break;
                } else {
                    gw1Var.getMessagesController().x3(gw1Var.l6, i, k97Var.k.random_id);
                    break;
                }
            default:
                h41.b0(gw1Var).c(fg6.M0(2131754481, null)).j();
                gw1Var.ab(k97Var);
                gw1Var.cb(k97Var);
                break;
        }
    }
}
