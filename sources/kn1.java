// default package

import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;
    public final /* synthetic */ fc7 c;

    public /* synthetic */ kn1(zv1 zv1Var, fc7 fc7Var, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = fc7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.WebPage webPage;
        int i;
        boolean z;
        byte b = this.a;
        byte b2 = 1;
        zv1 zv1Var = this.b;
        fc7 fc7Var = this.c;
        switch (b) {
            case 0:
                fc7 fc7Var2 = this.c;
                TLRPC.MessageMedia messageMedia = fc7Var2.k.media;
                if (messageMedia != null && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                    s02 s02Var = zv1Var.d4;
                    if (s02Var != null) {
                        String str = webPage.url;
                        je4 je4Var = s02Var.n;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        if (str == null || !str.equals(je4Var.a) || uptimeMillis - je4Var.b >= 1000) {
                            je4Var.a = str;
                            je4Var.b = uptimeMillis;
                            s02Var.a(fc7Var2, "open_iv", null, null, false);
                        }
                    }
                    LaunchActivity launchActivity = LaunchActivity.L1;
                    if (launchActivity == null || launchActivity.P() == null || LaunchActivity.L1.P().k(fc7Var2) == null) {
                        zv1Var.createArticleViewer(false).L(fc7Var2, null, null, null);
                        break;
                    }
                }
                break;
            case 1:
                zv1 zv1Var2 = this.b;
                zv1Var2.getClass();
                zv1Var2.sb(fc7Var.i1(), 0, true, 0, true, 0, null, null, new ko1(zv1Var2, b2));
                if (zv1Var2.A6.isEmpty()) {
                    zv1Var2.pc(false);
                    break;
                }
                break;
            case 2:
                zv1Var.getMessagesController().O3(zv1Var.e, zv1Var.f, fc7Var.i1(), true, false, false);
                zv1Var.Q3 = null;
                break;
            case 3:
                if (!fc7.V4(fc7Var.k)) {
                    MediaController.y().Q(fc7Var);
                    break;
                } else {
                    zv1Var.va(null, fc7Var);
                    break;
                }
            case 4:
                int R1 = fc7Var.R1();
                TLRPC.Message message = fc7Var.k;
                int i2 = message.id;
                long E0 = fc7.E0(message);
                zv1 zv1Var3 = this.b;
                zv1Var3.sb(R1, i2, true, E0 == zv1Var3.e7 ? 1 : 0, false, 0, null, ((TLRPC.TL_messageActionPollAppendAnswer) fc7Var.k.action).answer.option, null);
                break;
            case 5:
                int R12 = fc7Var.R1();
                TLRPC.Message message2 = fc7Var.k;
                int i3 = message2.id;
                long E02 = fc7.E0(message2);
                zv1 zv1Var4 = this.b;
                zv1Var4.sb(R12, i3, true, E02 == zv1Var4.e7 ? 1 : 0, false, 0, null, null, null);
                break;
            case 6:
                int R13 = fc7Var.R1();
                TLRPC.Message message3 = fc7Var.k;
                int i4 = message3.id;
                long E03 = fc7.E0(message3);
                zv1 zv1Var5 = this.b;
                zv1Var5.k(R13, i4, true, E03 == zv1Var5.e7 ? 1 : 0, false, 0);
                break;
            case 7:
                TLRPC.Message message4 = fc7Var.k;
                int i5 = message4.ttl;
                if (i5 != Integer.MAX_VALUE) {
                    i = i5;
                    z = true;
                } else {
                    i = 0;
                    z = false;
                }
                message4.destroyTime = zv1Var.getConnectionsManager().getCurrentTime() + i;
                fc7Var.k.destroyTimeMillis = zv1Var.getConnectionsManager().getCurrentTimeMillis() + (i * 1000);
                if (zv1Var.h == null) {
                    zv1Var.getMessagesController().A3(zv1Var.m6, fc7Var.i1(), null, i, 0L, z);
                    break;
                } else {
                    zv1Var.getMessagesController().z3(zv1Var.m6, i, fc7Var.k.random_id);
                    break;
                }
            default:
                j41.b0(zv1Var).c(wi6.M0(2131754481, null)).j();
                zv1Var.Za(fc7Var);
                zv1Var.bb(fc7Var);
                break;
        }
    }
}
