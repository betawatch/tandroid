// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lm1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;
    public final /* synthetic */ boolean c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ lm1(bw1 bw1Var, int i) {
        this.a = (byte) 4;
        this.b = bw1Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ld2 ld2Var;
        e97 messageObject;
        byte b = this.a;
        boolean z = this.c;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                bw1Var.e = bw1Var.getMessagesController().M0(Long.valueOf(bw1Var.e.id));
                if (bw1Var.Y7()) {
                    TLRPC.Chat chat = bw1Var.e;
                    if (chat.in_news || !ne2.r0(chat)) {
                        bw1Var.ub = false;
                        if (z && !bw1Var.e.in_news) {
                            bw1Var.P4(true, false, true);
                            break;
                        } else {
                            bw1Var.Zb(bw1Var.e.in_news ? 2131752488 : 2131752490);
                            if (z && bw1Var.e.in_news) {
                                hn1 hn1Var = bw1Var.zb;
                                if (bw1Var.Y7() && !bw1Var.isFinishing()) {
                                    bw1Var.vb = true;
                                    pl.r(hn1Var);
                                    pl.f3(hn1Var, 3000L);
                                }
                            }
                        }
                    }
                }
                bw1Var.Pc(bw1Var.vb);
                break;
            case 1:
                bw1Var.presentFragment(new PremiumPreviewFragment(0, z ? "upload_speed" : "download_speed"));
                break;
            case 2:
                bw1Var.getNotificationsController().G(bw1Var.l6, 0L, !z);
                bw1Var.Pc(false);
                bw1Var.Zb(z ? 2131752302 : 2131752380);
                break;
            case 3:
                bw1Var.getMessagesController().b(!z ? 1 : 0, 0, bw1Var.l6);
                bw1Var.Zb(z ? 2131752232 : 2131752425);
                break;
            case 4:
                wr1 wr1Var = bw1Var.A0;
                if (wr1Var != null) {
                    int childCount = wr1Var.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = bw1Var.A0.getChildAt(i);
                        if ((childAt instanceof ld2) && (messageObject = (ld2Var = (ld2) childAt).getMessageObject()) != null && messageObject.T(bw1Var.V3)) {
                            ld2Var.K3(z ? 1 : 0, true, true);
                        }
                    }
                }
                bw1Var.V3 = null;
                break;
            default:
                bw1Var.hd(0, z);
                break;
        }
    }

    public /* synthetic */ lm1(bw1 bw1Var, boolean z, byte b) {
        this.a = b;
        this.b = bw1Var;
        this.c = z;
    }
}
