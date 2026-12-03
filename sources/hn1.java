// default package

import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cw1 b;
    public final /* synthetic */ u87 c;

    public /* synthetic */ hn1(cw1 cw1Var, u87 u87Var, byte b) {
        this.a = b;
        this.b = cw1Var;
        this.c = u87Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.WebPage webPage;
        int i;
        boolean z;
        byte b = this.a;
        cw1 cw1Var = this.b;
        u87 u87Var = this.c;
        switch (b) {
            case 0:
                u87 u87Var2 = this.c;
                TLRPC.MessageMedia messageMedia = u87Var2.k.media;
                if (messageMedia != null && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                    u02 u02Var = cw1Var.c4;
                    if (u02Var != null) {
                        String str = webPage.url;
                        ed4 ed4Var = u02Var.n;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        if (str == null || !str.equals(ed4Var.a) || uptimeMillis - ed4Var.b >= 1000) {
                            ed4Var.a = str;
                            ed4Var.b = uptimeMillis;
                            u02Var.a(u87Var2, "open_iv", null, null, false);
                        }
                    }
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(u87Var2) == null) {
                        cw1Var.createArticleViewer(false).L(u87Var2, null, null, null);
                        break;
                    }
                }
                break;
            case 1:
                cw1 cw1Var2 = this.b;
                cw1Var2.getClass();
                cw1Var2.tb(u87Var.f1(), 0, true, 0, true, 0, null, null, new no1(cw1Var2, (byte) 4));
                if (cw1Var2.z6.isEmpty()) {
                    cw1Var2.mc(false);
                    break;
                }
                break;
            case 2:
                cw1Var.getMessagesController().M3(cw1Var.e, cw1Var.f, u87Var.f1(), true, false, false);
                cw1Var.P3 = null;
                break;
            case 3:
                int O1 = u87Var.O1();
                TLRPC.Message message = u87Var.k;
                int i2 = message.id;
                long B0 = u87.B0(message);
                cw1 cw1Var3 = this.b;
                cw1Var3.tb(O1, i2, true, B0 == cw1Var3.d7 ? 1 : 0, false, 0, null, ((TLRPC.TL_messageActionPollAppendAnswer) u87Var.k.action).answer.option, null);
                break;
            case 4:
                int O12 = u87Var.O1();
                TLRPC.Message message2 = u87Var.k;
                int i3 = message2.id;
                long B02 = u87.B0(message2);
                cw1 cw1Var4 = this.b;
                cw1Var4.tb(O12, i3, true, B02 == cw1Var4.d7 ? 1 : 0, false, 0, null, null, null);
                break;
            case 5:
                int O13 = u87Var.O1();
                TLRPC.Message message3 = u87Var.k;
                int i4 = message3.id;
                long B03 = u87.B0(message3);
                cw1 cw1Var5 = this.b;
                cw1Var5.k(O13, i4, true, B03 == cw1Var5.d7 ? 1 : 0, false, 0);
                break;
            case 6:
                if (!u87.L4(u87Var.k)) {
                    MediaController.z().V(u87Var);
                    break;
                } else {
                    cw1Var.wa(null, u87Var);
                    break;
                }
            case 7:
                TLRPC.Message message4 = u87Var.k;
                int i5 = message4.ttl;
                if (i5 != Integer.MAX_VALUE) {
                    i = i5;
                    z = true;
                } else {
                    i = 0;
                    z = false;
                }
                message4.destroyTime = cw1Var.getConnectionsManager().getCurrentTime() + i;
                u87Var.k.destroyTimeMillis = cw1Var.getConnectionsManager().getCurrentTimeMillis() + (i * 1000);
                if (cw1Var.h == null) {
                    cw1Var.getMessagesController().y3(cw1Var.l6, u87Var.f1(), null, i, 0L, z);
                    break;
                } else {
                    cw1Var.getMessagesController().x3(cw1Var.l6, i, u87Var.k.random_id);
                    break;
                }
            default:
                c41.b0(cw1Var).c(qf6.M0(2131754481, null)).j();
                cw1Var.ab(u87Var);
                cw1Var.cb(u87Var);
                break;
        }
    }
}
