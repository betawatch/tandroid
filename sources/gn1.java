// default package

import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;
    public final /* synthetic */ e97 c;

    public /* synthetic */ gn1(bw1 bw1Var, e97 e97Var, byte b) {
        this.a = b;
        this.b = bw1Var;
        this.c = e97Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.WebPage webPage;
        int i;
        boolean z;
        byte b = this.a;
        bw1 bw1Var = this.b;
        byte b2 = 0;
        e97 e97Var = this.c;
        switch (b) {
            case 0:
                e97 e97Var2 = this.c;
                TLRPC.MessageMedia messageMedia = e97Var2.k.media;
                if (messageMedia != null && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                    t02 t02Var = bw1Var.c4;
                    if (t02Var != null) {
                        String str = webPage.url;
                        od4 od4Var = t02Var.n;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        if (str == null || !str.equals(od4Var.a) || uptimeMillis - od4Var.b >= 1000) {
                            od4Var.a = str;
                            od4Var.b = uptimeMillis;
                            t02Var.a(e97Var2, "open_iv", null, null, false);
                        }
                    }
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(e97Var2) == null) {
                        bw1Var.createArticleViewer(false).L(e97Var2, null, null, null);
                        break;
                    }
                }
                break;
            case 1:
                bw1 bw1Var2 = this.b;
                bw1Var2.getClass();
                bw1Var2.tb(e97Var.f1(), 0, true, 0, true, 0, null, null, new ho1(bw1Var2, b2));
                if (bw1Var2.z6.isEmpty()) {
                    bw1Var2.nc(false);
                    break;
                }
                break;
            case 2:
                bw1Var.getMessagesController().M3(bw1Var.e, bw1Var.f, e97Var.f1(), true, false, false);
                bw1Var.P3 = null;
                break;
            case 3:
                if (!e97.L4(e97Var.k)) {
                    MediaController.z().V(e97Var);
                    break;
                } else {
                    bw1Var.wa(null, e97Var);
                    break;
                }
            case 4:
                int O1 = e97Var.O1();
                TLRPC.Message message = e97Var.k;
                int i2 = message.id;
                long B0 = e97.B0(message);
                bw1 bw1Var3 = this.b;
                bw1Var3.tb(O1, i2, true, B0 == bw1Var3.d7 ? 1 : 0, false, 0, null, ((TLRPC.TL_messageActionPollAppendAnswer) e97Var.k.action).answer.option, null);
                break;
            case 5:
                int O12 = e97Var.O1();
                TLRPC.Message message2 = e97Var.k;
                int i3 = message2.id;
                long B02 = e97.B0(message2);
                bw1 bw1Var4 = this.b;
                bw1Var4.tb(O12, i3, true, B02 == bw1Var4.d7 ? 1 : 0, false, 0, null, null, null);
                break;
            case 6:
                int O13 = e97Var.O1();
                TLRPC.Message message3 = e97Var.k;
                int i4 = message3.id;
                long B03 = e97.B0(message3);
                bw1 bw1Var5 = this.b;
                bw1Var5.k(O13, i4, true, B03 != bw1Var5.d7 ? 0 : 1, false, 0);
                break;
            case 7:
                TLRPC.Message message4 = e97Var.k;
                int i5 = message4.ttl;
                if (i5 != Integer.MAX_VALUE) {
                    i = i5;
                    z = true;
                } else {
                    i = 0;
                    z = false;
                }
                message4.destroyTime = bw1Var.getConnectionsManager().getCurrentTime() + i;
                e97Var.k.destroyTimeMillis = bw1Var.getConnectionsManager().getCurrentTimeMillis() + (i * 1000);
                if (bw1Var.h == null) {
                    bw1Var.getMessagesController().y3(bw1Var.l6, e97Var.f1(), null, i, 0L, z);
                    break;
                } else {
                    bw1Var.getMessagesController().x3(bw1Var.l6, i, e97Var.k.random_id);
                    break;
                }
            default:
                c41.b0(bw1Var).c(ag6.M0(2131754481, null)).j();
                bw1Var.ab(e97Var);
                bw1Var.cb(e97Var);
                break;
        }
    }
}
