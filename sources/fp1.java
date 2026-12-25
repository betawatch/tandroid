// default package

import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class fp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wx1 b;
    public final /* synthetic */ qh7 c;

    public /* synthetic */ fp1(wx1 wx1Var, qh7 qh7Var, byte b) {
        this.a = b;
        this.b = wx1Var;
        this.c = qh7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.WebPage webPage;
        int i;
        boolean z;
        byte b = this.a;
        byte b2 = 1;
        wx1 wx1Var = this.b;
        qh7 qh7Var = this.c;
        switch (b) {
            case 0:
                qh7 qh7Var2 = this.c;
                TLRPC.MessageMedia messageMedia = qh7Var2.k.media;
                if (messageMedia != null && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                    w22 w22Var = wx1Var.g4;
                    if (w22Var != null) {
                        String str = webPage.url;
                        bj4 bj4Var = w22Var.n;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        if (str == null || !str.equals(bj4Var.a) || uptimeMillis - bj4Var.b >= 1000) {
                            bj4Var.a = str;
                            bj4Var.b = uptimeMillis;
                            w22Var.a(qh7Var2, "open_iv", null, null, false);
                        }
                    }
                    LaunchActivity launchActivity = LaunchActivity.N1;
                    if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(qh7Var2) == null) {
                        wx1Var.createArticleViewer(false).L(qh7Var2, null, null, null);
                        break;
                    }
                }
                break;
            case 1:
                wx1 wx1Var2 = this.b;
                wx1Var2.getClass();
                wx1Var2.Bb(qh7Var.i1(), 0, true, 0, true, 0, null, null, new fq1(wx1Var2, b2));
                if (wx1Var2.D6.isEmpty()) {
                    wx1Var2.zc(false);
                    break;
                }
                break;
            case 2:
                wx1Var.getMessagesController().R3(wx1Var.e, wx1Var.f, qh7Var.i1(), true, false, false);
                wx1Var.T3 = null;
                break;
            case 3:
                if (!qh7.X4(qh7Var.k)) {
                    MediaController.x().Q(qh7Var);
                    break;
                } else {
                    wx1Var.Ea(null, qh7Var);
                    break;
                }
            case 4:
                int R1 = qh7Var.R1();
                TLRPC.Message message = qh7Var.k;
                int i2 = message.id;
                long E0 = qh7.E0(message);
                wx1 wx1Var3 = this.b;
                wx1Var3.Bb(R1, i2, true, E0 == wx1Var3.h7 ? 1 : 0, false, 0, null, ((TLRPC.TL_messageActionPollAppendAnswer) qh7Var.k.action).answer.option, null);
                break;
            case 5:
                int R12 = qh7Var.R1();
                TLRPC.Message message2 = qh7Var.k;
                int i3 = message2.id;
                long E02 = qh7.E0(message2);
                wx1 wx1Var4 = this.b;
                wx1Var4.Bb(R12, i3, true, E02 == wx1Var4.h7 ? 1 : 0, false, 0, null, null, null);
                break;
            case 6:
                int R13 = qh7Var.R1();
                TLRPC.Message message3 = qh7Var.k;
                int i4 = message3.id;
                long E03 = qh7.E0(message3);
                wx1 wx1Var5 = this.b;
                wx1Var5.l(R13, i4, true, E03 == wx1Var5.h7 ? 1 : 0, false, 0);
                break;
            case 7:
                TLRPC.Message message4 = qh7Var.k;
                int i5 = message4.ttl;
                if (i5 != Integer.MAX_VALUE) {
                    i = i5;
                    z = true;
                } else {
                    i = 0;
                    z = false;
                }
                message4.destroyTime = wx1Var.getConnectionsManager().getCurrentTime() + i;
                qh7Var.k.destroyTimeMillis = wx1Var.getConnectionsManager().getCurrentTimeMillis() + (i * 1000);
                if (wx1Var.h == null) {
                    wx1Var.getMessagesController().D3(wx1Var.p6, qh7Var.i1(), null, i, 0L, z);
                    break;
                } else {
                    wx1Var.getMessagesController().C3(wx1Var.p6, i, qh7Var.k.random_id);
                    break;
                }
            default:
                b61.b0(wx1Var).c(uo6.M0(2131754481, null)).j();
                wx1Var.ib(qh7Var);
                wx1Var.kb(qh7Var);
                break;
        }
    }
}
