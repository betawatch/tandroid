// default package

import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;
    public final /* synthetic */ xa7 c;

    public /* synthetic */ nn1(gw1 gw1Var, xa7 xa7Var, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = xa7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.WebPage webPage;
        int i;
        boolean z;
        byte b = this.a;
        gw1 gw1Var = this.b;
        byte b2 = 0;
        xa7 xa7Var = this.c;
        switch (b) {
            case 0:
                xa7 xa7Var2 = this.c;
                TLRPC.MessageMedia messageMedia = xa7Var2.k.media;
                if (messageMedia != null && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                    z02 z02Var = gw1Var.c4;
                    if (z02Var != null) {
                        String str = webPage.url;
                        je4 je4Var = z02Var.n;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        if (str == null || !str.equals(je4Var.a) || uptimeMillis - je4Var.b >= 1000) {
                            je4Var.a = str;
                            je4Var.b = uptimeMillis;
                            z02Var.a(xa7Var2, "open_iv", null, null, false);
                        }
                    }
                    LaunchActivity launchActivity = LaunchActivity.I1;
                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.I1.O().k(xa7Var2) == null) {
                        gw1Var.createArticleViewer(false).L(xa7Var2, null, null, null);
                        break;
                    }
                }
                break;
            case 1:
                gw1 gw1Var2 = this.b;
                gw1Var2.getClass();
                gw1Var2.qb(xa7Var.f1(), 0, true, 0, true, 0, null, null, new oo1(gw1Var2, b2));
                if (gw1Var2.z6.isEmpty()) {
                    gw1Var2.mc(false);
                    break;
                }
                break;
            case 2:
                gw1Var.getMessagesController().M3(gw1Var.e, gw1Var.f, xa7Var.f1(), true, false, false);
                gw1Var.P3 = null;
                break;
            case 3:
                if (!xa7.N4(xa7Var.k)) {
                    MediaController.y().Q(xa7Var);
                    break;
                } else {
                    gw1Var.ta(null, xa7Var);
                    break;
                }
            case 4:
                int O1 = xa7Var.O1();
                TLRPC.Message message = xa7Var.k;
                int i2 = message.id;
                long B0 = xa7.B0(message);
                gw1 gw1Var3 = this.b;
                gw1Var3.qb(O1, i2, true, B0 == gw1Var3.d7 ? 1 : 0, false, 0, null, ((TLRPC.TL_messageActionPollAppendAnswer) xa7Var.k.action).answer.option, null);
                break;
            case 5:
                int O12 = xa7Var.O1();
                TLRPC.Message message2 = xa7Var.k;
                int i3 = message2.id;
                long B02 = xa7.B0(message2);
                gw1 gw1Var4 = this.b;
                gw1Var4.qb(O12, i3, true, B02 == gw1Var4.d7 ? 1 : 0, false, 0, null, null, null);
                break;
            case 6:
                int O13 = xa7Var.O1();
                TLRPC.Message message3 = xa7Var.k;
                int i4 = message3.id;
                long B03 = xa7.B0(message3);
                gw1 gw1Var5 = this.b;
                gw1Var5.k(O13, i4, true, B03 != gw1Var5.d7 ? 0 : 1, false, 0);
                break;
            case 7:
                TLRPC.Message message4 = xa7Var.k;
                int i5 = message4.ttl;
                if (i5 != Integer.MAX_VALUE) {
                    i = i5;
                    z = true;
                } else {
                    i = 0;
                    z = false;
                }
                message4.destroyTime = gw1Var.getConnectionsManager().getCurrentTime() + i;
                xa7Var.k.destroyTimeMillis = gw1Var.getConnectionsManager().getCurrentTimeMillis() + (i * 1000);
                if (gw1Var.h == null) {
                    gw1Var.getMessagesController().y3(gw1Var.l6, xa7Var.f1(), null, i, 0L, z);
                    break;
                } else {
                    gw1Var.getMessagesController().x3(gw1Var.l6, i, xa7Var.k.random_id);
                    break;
                }
            default:
                m41.b0(gw1Var).c(fi6.M0(2131754481, null)).j();
                gw1Var.Xa(xa7Var);
                gw1Var.Za(xa7Var);
                break;
        }
    }
}
