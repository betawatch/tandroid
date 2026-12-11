// default package

import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class on1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hw1 b;
    public final /* synthetic */ ca7 c;

    public /* synthetic */ on1(hw1 hw1Var, ca7 ca7Var, byte b) {
        this.a = b;
        this.b = hw1Var;
        this.c = ca7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.WebPage webPage;
        int i;
        boolean z;
        byte b = this.a;
        hw1 hw1Var = this.b;
        byte b2 = 0;
        ca7 ca7Var = this.c;
        switch (b) {
            case 0:
                ca7 ca7Var2 = this.c;
                TLRPC.MessageMedia messageMedia = ca7Var2.k.media;
                if (messageMedia != null && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                    z02 z02Var = hw1Var.c4;
                    if (z02Var != null) {
                        String str = webPage.url;
                        vd4 vd4Var = z02Var.n;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        if (str == null || !str.equals(vd4Var.a) || uptimeMillis - vd4Var.b >= 1000) {
                            vd4Var.a = str;
                            vd4Var.b = uptimeMillis;
                            z02Var.a(ca7Var2, "open_iv", null, null, false);
                        }
                    }
                    LaunchActivity launchActivity = LaunchActivity.I1;
                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.I1.O().k(ca7Var2) == null) {
                        hw1Var.createArticleViewer(false).L(ca7Var2, null, null, null);
                        break;
                    }
                }
                break;
            case 1:
                hw1 hw1Var2 = this.b;
                hw1Var2.getClass();
                hw1Var2.ub(ca7Var.f1(), 0, true, 0, true, 0, null, null, new po1(hw1Var2, b2));
                if (hw1Var2.z6.isEmpty()) {
                    hw1Var2.pc(false);
                    break;
                }
                break;
            case 2:
                hw1Var.getMessagesController().M3(hw1Var.e, hw1Var.f, ca7Var.f1(), true, false, false);
                hw1Var.P3 = null;
                break;
            case 3:
                if (!ca7.L4(ca7Var.k)) {
                    MediaController.y().R(ca7Var);
                    break;
                } else {
                    hw1Var.xa(null, ca7Var);
                    break;
                }
            case 4:
                int O1 = ca7Var.O1();
                TLRPC.Message message = ca7Var.k;
                int i2 = message.id;
                long B0 = ca7.B0(message);
                hw1 hw1Var3 = this.b;
                hw1Var3.ub(O1, i2, true, B0 == hw1Var3.d7 ? 1 : 0, false, 0, null, ((TLRPC.TL_messageActionPollAppendAnswer) ca7Var.k.action).answer.option, null);
                break;
            case 5:
                int O12 = ca7Var.O1();
                TLRPC.Message message2 = ca7Var.k;
                int i3 = message2.id;
                long B02 = ca7.B0(message2);
                hw1 hw1Var4 = this.b;
                hw1Var4.ub(O12, i3, true, B02 == hw1Var4.d7 ? 1 : 0, false, 0, null, null, null);
                break;
            case 6:
                int O13 = ca7Var.O1();
                TLRPC.Message message3 = ca7Var.k;
                int i4 = message3.id;
                long B03 = ca7.B0(message3);
                hw1 hw1Var5 = this.b;
                hw1Var5.k(O13, i4, true, B03 != hw1Var5.d7 ? 0 : 1, false, 0);
                break;
            case 7:
                TLRPC.Message message4 = ca7Var.k;
                int i5 = message4.ttl;
                if (i5 != Integer.MAX_VALUE) {
                    i = i5;
                    z = true;
                } else {
                    i = 0;
                    z = false;
                }
                message4.destroyTime = hw1Var.getConnectionsManager().getCurrentTime() + i;
                ca7Var.k.destroyTimeMillis = hw1Var.getConnectionsManager().getCurrentTimeMillis() + (i * 1000);
                if (hw1Var.h == null) {
                    hw1Var.getMessagesController().y3(hw1Var.l6, ca7Var.f1(), null, i, 0L, z);
                    break;
                } else {
                    hw1Var.getMessagesController().x3(hw1Var.l6, i, ca7Var.k.random_id);
                    break;
                }
            default:
                m41.b0(hw1Var).c(jh6.M0(2131754481, null)).j();
                hw1Var.bb(ca7Var);
                hw1Var.db(ca7Var);
                break;
        }
    }
}
