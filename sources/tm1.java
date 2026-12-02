// default package

import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tm1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov1 b;
    public final /* synthetic */ z77 c;

    public /* synthetic */ tm1(ov1 ov1Var, z77 z77Var, byte b) {
        this.a = b;
        this.b = ov1Var;
        this.c = z77Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.WebPage webPage;
        int i;
        boolean z;
        byte b = this.a;
        ov1 ov1Var = this.b;
        z77 z77Var = this.c;
        switch (b) {
            case 0:
                z77 z77Var2 = this.c;
                TLRPC.MessageMedia messageMedia = z77Var2.k.media;
                if (messageMedia != null && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                    g02 g02Var = ov1Var.c4;
                    if (g02Var != null) {
                        String str = webPage.url;
                        jc4 jc4Var = g02Var.n;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        if (str == null || !str.equals(jc4Var.a) || uptimeMillis - jc4Var.b >= 1000) {
                            jc4Var.a = str;
                            jc4Var.b = uptimeMillis;
                            g02Var.a(z77Var2, "open_iv", null, null, false);
                        }
                    }
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(z77Var2) == null) {
                        ov1Var.createArticleViewer(false).L(z77Var2, null, null, null);
                        break;
                    }
                }
                break;
            case 1:
                ov1 ov1Var2 = this.b;
                ov1Var2.getClass();
                ov1Var2.tb(z77Var.e1(), 0, true, 0, true, 0, null, null, new un1(ov1Var2, (byte) 6));
                if (ov1Var2.z6.isEmpty()) {
                    ov1Var2.mc(false);
                    break;
                }
                break;
            case 2:
                ov1Var.getMessagesController().L3(ov1Var.e, ov1Var.f, z77Var.e1(), true, false, false);
                ov1Var.P3 = null;
                break;
            case 3:
                int N1 = z77Var.N1();
                TLRPC.Message message = z77Var.k;
                int i2 = message.id;
                long B0 = z77.B0(message);
                ov1 ov1Var3 = this.b;
                ov1Var3.tb(N1, i2, true, B0 == ov1Var3.d7 ? 1 : 0, false, 0, null, ((TLRPC.TL_messageActionPollAppendAnswer) z77Var.k.action).answer.option, null);
                break;
            case 4:
                int N12 = z77Var.N1();
                TLRPC.Message message2 = z77Var.k;
                int i3 = message2.id;
                long B02 = z77.B0(message2);
                ov1 ov1Var4 = this.b;
                ov1Var4.tb(N12, i3, true, B02 == ov1Var4.d7 ? 1 : 0, false, 0, null, null, null);
                break;
            case 5:
                int N13 = z77Var.N1();
                TLRPC.Message message3 = z77Var.k;
                int i4 = message3.id;
                long B03 = z77.B0(message3);
                ov1 ov1Var5 = this.b;
                ov1Var5.K(N13, i4, B03 != ov1Var5.d7 ? 0 : 1, 0, true, false);
                break;
            case 6:
                if (!z77.K4(z77Var.k)) {
                    MediaController.z().V(z77Var);
                    break;
                } else {
                    ov1Var.wa(null, z77Var);
                    break;
                }
            case 7:
                TLRPC.Message message4 = z77Var.k;
                int i5 = message4.ttl;
                if (i5 != Integer.MAX_VALUE) {
                    i = i5;
                    z = true;
                } else {
                    i = 0;
                    z = false;
                }
                message4.destroyTime = ov1Var.getConnectionsManager().getCurrentTime() + i;
                z77Var.k.destroyTimeMillis = ov1Var.getConnectionsManager().getCurrentTimeMillis() + (i * 1000);
                if (ov1Var.h == null) {
                    ov1Var.getMessagesController().y3(ov1Var.l6, z77Var.e1(), null, i, 0L, z);
                    break;
                } else {
                    ov1Var.getMessagesController().x3(ov1Var.l6, i, z77Var.k.random_id);
                    break;
                }
            default:
                p31.b0(ov1Var).c(ue6.M0(2131754481, null)).j();
                ov1Var.ab(z77Var);
                ov1Var.cb(z77Var);
                break;
        }
    }
}
