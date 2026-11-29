// default package

import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;
    public final /* synthetic */ s67 c;

    public /* synthetic */ fn1(zv1 zv1Var, s67 s67Var, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = s67Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.WebPage webPage;
        int i;
        boolean z;
        byte b = this.a;
        zv1 zv1Var = this.b;
        s67 s67Var = this.c;
        switch (b) {
            case 0:
                s67 s67Var2 = this.c;
                TLRPC.MessageMedia messageMedia = s67Var2.k.media;
                if (messageMedia != null && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                    r02 r02Var = zv1Var.c4;
                    if (r02Var != null) {
                        String str = webPage.url;
                        pb4 pb4Var = r02Var.n;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        if (str == null || !str.equals(pb4Var.a) || uptimeMillis - pb4Var.b >= 1000) {
                            pb4Var.a = str;
                            pb4Var.b = uptimeMillis;
                            r02Var.a(s67Var2, "open_iv", null, null, false);
                        }
                    }
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(s67Var2) == null) {
                        zv1Var.createArticleViewer(false).L(s67Var2, null, null, null);
                        break;
                    }
                }
                break;
            case 1:
                zv1 zv1Var2 = this.b;
                zv1Var2.getClass();
                zv1Var2.tb(s67Var.e1(), 0, true, 0, true, 0, null, null, new go1(zv1Var2, (byte) 6));
                if (zv1Var2.z6.isEmpty()) {
                    zv1Var2.oc(false);
                    break;
                }
                break;
            case 2:
                zv1Var.getMessagesController().M3(zv1Var.e, zv1Var.f, s67Var.e1(), true, false, false);
                zv1Var.P3 = null;
                break;
            case 3:
                int N1 = s67Var.N1();
                TLRPC.Message message = s67Var.k;
                int i2 = message.id;
                long B0 = s67.B0(message);
                zv1 zv1Var3 = this.b;
                zv1Var3.tb(N1, i2, true, B0 == zv1Var3.d7 ? 1 : 0, false, 0, null, ((TLRPC.TL_messageActionPollAppendAnswer) s67Var.k.action).answer.option, null);
                break;
            case 4:
                int N12 = s67Var.N1();
                TLRPC.Message message2 = s67Var.k;
                int i3 = message2.id;
                long B02 = s67.B0(message2);
                zv1 zv1Var4 = this.b;
                zv1Var4.tb(N12, i3, true, B02 == zv1Var4.d7 ? 1 : 0, false, 0, null, null, null);
                break;
            case 5:
                int N13 = s67Var.N1();
                TLRPC.Message message3 = s67Var.k;
                int i4 = message3.id;
                long B03 = s67.B0(message3);
                zv1 zv1Var5 = this.b;
                zv1Var5.J(N13, i4, B03 != zv1Var5.d7 ? 0 : 1, 0, true, false);
                break;
            case 6:
                if (!s67.K4(s67Var.k)) {
                    MediaController.z().V(s67Var);
                    break;
                } else {
                    zv1Var.xa(null, s67Var);
                    break;
                }
            case 7:
                TLRPC.Message message4 = s67Var.k;
                int i5 = message4.ttl;
                if (i5 != Integer.MAX_VALUE) {
                    i = i5;
                    z = true;
                } else {
                    i = 0;
                    z = false;
                }
                message4.destroyTime = zv1Var.getConnectionsManager().getCurrentTime() + i;
                s67Var.k.destroyTimeMillis = zv1Var.getConnectionsManager().getCurrentTimeMillis() + (i * 1000);
                if (zv1Var.h == null) {
                    zv1Var.getMessagesController().z3(zv1Var.l6, s67Var.e1(), null, i, 0L, z);
                    break;
                } else {
                    zv1Var.getMessagesController().y3(zv1Var.l6, i, s67Var.k.random_id);
                    break;
                }
            default:
                d41.b0(zv1Var).c(nd6.M0(2131754481, null)).j();
                zv1Var.ab(s67Var);
                zv1Var.cb(s67Var);
                break;
        }
    }
}
