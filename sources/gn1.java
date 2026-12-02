// default package

import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;
    public final /* synthetic */ t87 c;

    public /* synthetic */ gn1(bw1 bw1Var, t87 t87Var, byte b) {
        this.a = b;
        this.b = bw1Var;
        this.c = t87Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.WebPage webPage;
        int i;
        boolean z;
        byte b = this.a;
        bw1 bw1Var = this.b;
        t87 t87Var = this.c;
        switch (b) {
            case 0:
                t87 t87Var2 = this.c;
                TLRPC.MessageMedia messageMedia = t87Var2.k.media;
                if (messageMedia != null && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                    t02 t02Var = bw1Var.c4;
                    if (t02Var != null) {
                        String str = webPage.url;
                        ed4 ed4Var = t02Var.n;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        if (str == null || !str.equals(ed4Var.a) || uptimeMillis - ed4Var.b >= 1000) {
                            ed4Var.a = str;
                            ed4Var.b = uptimeMillis;
                            t02Var.a(t87Var2, "open_iv", null, null, false);
                        }
                    }
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(t87Var2) == null) {
                        bw1Var.createArticleViewer(false).L(t87Var2, null, null, null);
                        break;
                    }
                }
                break;
            case 1:
                bw1 bw1Var2 = this.b;
                bw1Var2.getClass();
                bw1Var2.tb(t87Var.e1(), 0, true, 0, true, 0, null, null, new ho1(bw1Var2, (byte) 6));
                if (bw1Var2.z6.isEmpty()) {
                    bw1Var2.nc(false);
                    break;
                }
                break;
            case 2:
                bw1Var.getMessagesController().K3(bw1Var.e, bw1Var.f, t87Var.e1(), true, false, false);
                bw1Var.P3 = null;
                break;
            case 3:
                int N1 = t87Var.N1();
                TLRPC.Message message = t87Var.k;
                int i2 = message.id;
                long B0 = t87.B0(message);
                bw1 bw1Var3 = this.b;
                bw1Var3.tb(N1, i2, true, B0 == bw1Var3.d7 ? 1 : 0, false, 0, null, ((TLRPC.TL_messageActionPollAppendAnswer) t87Var.k.action).answer.option, null);
                break;
            case 4:
                int N12 = t87Var.N1();
                TLRPC.Message message2 = t87Var.k;
                int i3 = message2.id;
                long B02 = t87.B0(message2);
                bw1 bw1Var4 = this.b;
                bw1Var4.tb(N12, i3, true, B02 == bw1Var4.d7 ? 1 : 0, false, 0, null, null, null);
                break;
            case 5:
                int N13 = t87Var.N1();
                TLRPC.Message message3 = t87Var.k;
                int i4 = message3.id;
                long B03 = t87.B0(message3);
                bw1 bw1Var5 = this.b;
                bw1Var5.k(N13, i4, true, B03 == bw1Var5.d7 ? 1 : 0, false, 0);
                break;
            case 6:
                if (!t87.K4(t87Var.k)) {
                    MediaController.y().U(t87Var);
                    break;
                } else {
                    bw1Var.wa(null, t87Var);
                    break;
                }
            case 7:
                TLRPC.Message message4 = t87Var.k;
                int i5 = message4.ttl;
                if (i5 != Integer.MAX_VALUE) {
                    i = i5;
                    z = true;
                } else {
                    i = 0;
                    z = false;
                }
                message4.destroyTime = bw1Var.getConnectionsManager().getCurrentTime() + i;
                t87Var.k.destroyTimeMillis = bw1Var.getConnectionsManager().getCurrentTimeMillis() + (i * 1000);
                if (bw1Var.h == null) {
                    bw1Var.getMessagesController().x3(bw1Var.l6, t87Var.e1(), null, i, 0L, z);
                    break;
                } else {
                    bw1Var.getMessagesController().w3(bw1Var.l6, i, t87Var.k.random_id);
                    break;
                }
            default:
                b41.b0(bw1Var).c(pf6.M0(2131754481, null)).j();
                bw1Var.ab(t87Var);
                bw1Var.cb(t87Var);
                break;
        }
    }
}
