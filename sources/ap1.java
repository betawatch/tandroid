// default package

import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ap1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qx1 b;
    public final /* synthetic */ hh7 c;

    public /* synthetic */ ap1(qx1 qx1Var, hh7 hh7Var, byte b) {
        this.a = b;
        this.b = qx1Var;
        this.c = hh7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.WebPage webPage;
        int i;
        boolean z;
        byte b = this.a;
        byte b2 = 1;
        qx1 qx1Var = this.b;
        hh7 hh7Var = this.c;
        switch (b) {
            case 0:
                hh7 hh7Var2 = this.c;
                TLRPC.MessageMedia messageMedia = hh7Var2.k.media;
                if (messageMedia != null && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                    q22 q22Var = qx1Var.g4;
                    if (q22Var != null) {
                        String str = webPage.url;
                        vi4 vi4Var = q22Var.n;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        if (str == null || !str.equals(vi4Var.a) || uptimeMillis - vi4Var.b >= 1000) {
                            vi4Var.a = str;
                            vi4Var.b = uptimeMillis;
                            q22Var.a(hh7Var2, "open_iv", null, null, false);
                        }
                    }
                    LaunchActivity launchActivity = LaunchActivity.N1;
                    if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(hh7Var2) == null) {
                        qx1Var.createArticleViewer(false).L(hh7Var2, null, null, null);
                        break;
                    }
                }
                break;
            case 1:
                qx1 qx1Var2 = this.b;
                qx1Var2.getClass();
                qx1Var2.Eb(hh7Var.i1(), 0, true, 0, true, 0, null, null, new aq1(qx1Var2, b2));
                if (qx1Var2.E6.isEmpty()) {
                    qx1Var2.Cc(false);
                    break;
                }
                break;
            case 2:
                qx1Var.getMessagesController().S3(qx1Var.e, qx1Var.f, hh7Var.i1(), true, false, false);
                qx1Var.T3 = null;
                break;
            case 3:
                if (!hh7.X4(hh7Var.k)) {
                    MediaController.x().Q(hh7Var);
                    break;
                } else {
                    qx1Var.Ha(null, hh7Var);
                    break;
                }
            case 4:
                int R1 = hh7Var.R1();
                TLRPC.Message message = hh7Var.k;
                int i2 = message.id;
                long E0 = hh7.E0(message);
                qx1 qx1Var3 = this.b;
                qx1Var3.Eb(R1, i2, true, E0 == qx1Var3.i7 ? 1 : 0, false, 0, null, ((TLRPC.TL_messageActionPollAppendAnswer) hh7Var.k.action).answer.option, null);
                break;
            case 5:
                int R12 = hh7Var.R1();
                TLRPC.Message message2 = hh7Var.k;
                int i3 = message2.id;
                long E02 = hh7.E0(message2);
                qx1 qx1Var4 = this.b;
                qx1Var4.Eb(R12, i3, true, E02 == qx1Var4.i7 ? 1 : 0, false, 0, null, null, null);
                break;
            case 6:
                int R13 = hh7Var.R1();
                TLRPC.Message message3 = hh7Var.k;
                int i4 = message3.id;
                long E03 = hh7.E0(message3);
                qx1 qx1Var5 = this.b;
                qx1Var5.l(R13, i4, true, E03 == qx1Var5.i7 ? 1 : 0, false, 0);
                break;
            case 7:
                TLRPC.Message message4 = hh7Var.k;
                int i5 = message4.ttl;
                if (i5 != Integer.MAX_VALUE) {
                    i = i5;
                    z = true;
                } else {
                    i = 0;
                    z = false;
                }
                message4.destroyTime = qx1Var.getConnectionsManager().getCurrentTime() + i;
                hh7Var.k.destroyTimeMillis = qx1Var.getConnectionsManager().getCurrentTimeMillis() + (i * 1000);
                if (qx1Var.h == null) {
                    qx1Var.getMessagesController().D3(qx1Var.q6, hh7Var.i1(), null, i, 0L, z);
                    break;
                } else {
                    qx1Var.getMessagesController().C3(qx1Var.q6, i, hh7Var.k.random_id);
                    break;
                }
            default:
                w51.b0(qx1Var).c(oo6.M0(2131754481, null)).j();
                qx1Var.lb(hh7Var);
                qx1Var.nb(hh7Var);
                break;
        }
    }
}
