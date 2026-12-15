// default package

import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;
    public final /* synthetic */ bb7 c;

    public /* synthetic */ nn1(gw1 gw1Var, bb7 bb7Var, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = bb7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.WebPage webPage;
        int i;
        boolean z;
        byte b = this.a;
        gw1 gw1Var = this.b;
        byte b2 = 0;
        bb7 bb7Var = this.c;
        switch (b) {
            case 0:
                bb7 bb7Var2 = this.c;
                TLRPC.MessageMedia messageMedia = bb7Var2.k.media;
                if (messageMedia != null && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                    z02 z02Var = gw1Var.c4;
                    if (z02Var != null) {
                        String str = webPage.url;
                        me4 me4Var = z02Var.n;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        if (str == null || !str.equals(me4Var.a) || uptimeMillis - me4Var.b >= 1000) {
                            me4Var.a = str;
                            me4Var.b = uptimeMillis;
                            z02Var.a(bb7Var2, "open_iv", null, null, false);
                        }
                    }
                    LaunchActivity launchActivity = LaunchActivity.I1;
                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.I1.O().k(bb7Var2) == null) {
                        gw1Var.createArticleViewer(false).L(bb7Var2, null, null, null);
                        break;
                    }
                }
                break;
            case 1:
                gw1 gw1Var2 = this.b;
                gw1Var2.getClass();
                gw1Var2.qb(bb7Var.f1(), 0, true, 0, true, 0, null, null, new oo1(gw1Var2, b2));
                if (gw1Var2.z6.isEmpty()) {
                    gw1Var2.mc(false);
                    break;
                }
                break;
            case 2:
                gw1Var.getMessagesController().M3(gw1Var.e, gw1Var.f, bb7Var.f1(), true, false, false);
                gw1Var.P3 = null;
                break;
            case 3:
                if (!bb7.N4(bb7Var.k)) {
                    MediaController.y().Q(bb7Var);
                    break;
                } else {
                    gw1Var.ta(null, bb7Var);
                    break;
                }
            case 4:
                int O1 = bb7Var.O1();
                TLRPC.Message message = bb7Var.k;
                int i2 = message.id;
                long B0 = bb7.B0(message);
                gw1 gw1Var3 = this.b;
                gw1Var3.qb(O1, i2, true, B0 == gw1Var3.d7 ? 1 : 0, false, 0, null, ((TLRPC.TL_messageActionPollAppendAnswer) bb7Var.k.action).answer.option, null);
                break;
            case 5:
                int O12 = bb7Var.O1();
                TLRPC.Message message2 = bb7Var.k;
                int i3 = message2.id;
                long B02 = bb7.B0(message2);
                gw1 gw1Var4 = this.b;
                gw1Var4.qb(O12, i3, true, B02 == gw1Var4.d7 ? 1 : 0, false, 0, null, null, null);
                break;
            case 6:
                int O13 = bb7Var.O1();
                TLRPC.Message message3 = bb7Var.k;
                int i4 = message3.id;
                long B03 = bb7.B0(message3);
                gw1 gw1Var5 = this.b;
                gw1Var5.k(O13, i4, true, B03 != gw1Var5.d7 ? 0 : 1, false, 0);
                break;
            case 7:
                TLRPC.Message message4 = bb7Var.k;
                int i5 = message4.ttl;
                if (i5 != Integer.MAX_VALUE) {
                    i = i5;
                    z = true;
                } else {
                    i = 0;
                    z = false;
                }
                message4.destroyTime = gw1Var.getConnectionsManager().getCurrentTime() + i;
                bb7Var.k.destroyTimeMillis = gw1Var.getConnectionsManager().getCurrentTimeMillis() + (i * 1000);
                if (gw1Var.h == null) {
                    gw1Var.getMessagesController().y3(gw1Var.l6, bb7Var.f1(), null, i, 0L, z);
                    break;
                } else {
                    gw1Var.getMessagesController().x3(gw1Var.l6, i, bb7Var.k.random_id);
                    break;
                }
            default:
                m41.b0(gw1Var).c(ii6.M0(2131754481, null)).j();
                gw1Var.Xa(bb7Var);
                gw1Var.Za(bb7Var);
                break;
        }
    }
}
