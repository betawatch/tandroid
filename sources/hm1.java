// default package

import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hm1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv1 b;
    public final /* synthetic */ y57 c;

    public /* synthetic */ hm1(cv1 cv1Var, y57 y57Var, byte b) {
        this.a = b;
        this.b = cv1Var;
        this.c = y57Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.WebPage webPage;
        int i;
        boolean z;
        byte b = this.a;
        cv1 cv1Var = this.b;
        y57 y57Var = this.c;
        switch (b) {
            case 0:
                y57 y57Var2 = this.c;
                TLRPC.MessageMedia messageMedia = y57Var2.k.media;
                if (messageMedia != null && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                    vz1 vz1Var = cv1Var.c4;
                    if (vz1Var != null) {
                        String str = webPage.url;
                        hh2 hh2Var = vz1Var.n;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        if (str == null || !str.equals((String) hh2Var.c) || uptimeMillis - hh2Var.b >= 1000) {
                            hh2Var.c = str;
                            hh2Var.b = uptimeMillis;
                            vz1Var.a(y57Var2, "open_iv", null, null, false);
                        }
                    }
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(y57Var2) == null) {
                        cv1Var.createArticleViewer(false).L(y57Var2, null, null, null);
                        break;
                    }
                }
                break;
            case 1:
                cv1 cv1Var2 = this.b;
                cv1Var2.getClass();
                cv1Var2.sb(y57Var.e1(), 0, true, 0, true, 0, null, null, new in1(cv1Var2, (byte) 6));
                if (cv1Var2.z6.isEmpty()) {
                    cv1Var2.mc(false);
                    break;
                }
                break;
            case 2:
                cv1Var.getMessagesController().L3(cv1Var.e, cv1Var.f, y57Var.e1(), true, false, false);
                cv1Var.P3 = null;
                break;
            case 3:
                int N1 = y57Var.N1();
                TLRPC.Message message = y57Var.k;
                int i2 = message.id;
                long B0 = y57.B0(message);
                cv1 cv1Var3 = this.b;
                cv1Var3.sb(N1, i2, true, B0 == cv1Var3.d7 ? 1 : 0, false, 0, null, ((TLRPC.TL_messageActionPollAppendAnswer) y57Var.k.action).answer.option, null);
                break;
            case 4:
                int N12 = y57Var.N1();
                TLRPC.Message message2 = y57Var.k;
                int i3 = message2.id;
                long B02 = y57.B0(message2);
                cv1 cv1Var4 = this.b;
                cv1Var4.sb(N12, i3, true, B02 == cv1Var4.d7 ? 1 : 0, false, 0, null, null, null);
                break;
            case 5:
                int N13 = y57Var.N1();
                TLRPC.Message message3 = y57Var.k;
                int i4 = message3.id;
                long B03 = y57.B0(message3);
                cv1 cv1Var5 = this.b;
                cv1Var5.I(N13, i4, B03 != cv1Var5.d7 ? 0 : 1, 0, true, false);
                break;
            case 6:
                if (!y57.K4(y57Var.k)) {
                    MediaController.z().W(y57Var);
                    break;
                } else {
                    cv1Var.wa(null, y57Var);
                    break;
                }
            case 7:
                TLRPC.Message message4 = y57Var.k;
                int i5 = message4.ttl;
                if (i5 != Integer.MAX_VALUE) {
                    i = i5;
                    z = true;
                } else {
                    i = 0;
                    z = false;
                }
                message4.destroyTime = cv1Var.getConnectionsManager().getCurrentTime() + i;
                y57Var.k.destroyTimeMillis = cv1Var.getConnectionsManager().getCurrentTimeMillis() + (i * 1000);
                if (cv1Var.h == null) {
                    cv1Var.getMessagesController().y3(cv1Var.l6, y57Var.e1(), null, i, 0L, z);
                    break;
                } else {
                    cv1Var.getMessagesController().x3(cv1Var.l6, i, y57Var.k.random_id);
                    break;
                }
            default:
                e31.b0(cv1Var).c(sc6.M0(2131754481, null)).j();
                cv1Var.Za(y57Var);
                cv1Var.bb(y57Var);
                break;
        }
    }
}
