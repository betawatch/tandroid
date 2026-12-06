// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class rm1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;
    public final /* synthetic */ boolean c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ rm1(gw1 gw1Var, int i) {
        this.a = (byte) 4;
        this.b = gw1Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        qd2 qd2Var;
        k97 messageObject;
        byte b = this.a;
        boolean z = this.c;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                gw1Var.e = gw1Var.getMessagesController().M0(Long.valueOf(gw1Var.e.id));
                if (gw1Var.Y7()) {
                    TLRPC.Chat chat = gw1Var.e;
                    if (chat.in_news || !se2.r0(chat)) {
                        gw1Var.ub = false;
                        if (z && !gw1Var.e.in_news) {
                            gw1Var.P4(true, false, true);
                            break;
                        } else {
                            gw1Var.Zb(gw1Var.e.in_news ? 2131752489 : 2131752491);
                            if (z && gw1Var.e.in_news) {
                                nn1 nn1Var = gw1Var.zb;
                                if (gw1Var.Y7() && !gw1Var.isFinishing()) {
                                    gw1Var.vb = true;
                                    ul.r(nn1Var);
                                    ul.f3(nn1Var, 3000L);
                                }
                            }
                        }
                    }
                }
                gw1Var.Qc(gw1Var.vb);
                break;
            case 1:
                gw1Var.presentFragment(new PremiumPreviewFragment(0, z ? "upload_speed" : "download_speed"));
                break;
            case 2:
                gw1Var.getNotificationsController().G(gw1Var.l6, 0L, !z);
                gw1Var.Qc(false);
                gw1Var.Zb(z ? 2131752303 : 2131752381);
                break;
            case 3:
                gw1Var.getMessagesController().b(!z ? 1 : 0, 0, gw1Var.l6);
                gw1Var.Zb(z ? 2131752233 : 2131752426);
                break;
            case 4:
                cs1 cs1Var = gw1Var.A0;
                if (cs1Var != null) {
                    int childCount = cs1Var.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = gw1Var.A0.getChildAt(i);
                        if ((childAt instanceof qd2) && (messageObject = (qd2Var = (qd2) childAt).getMessageObject()) != null && messageObject.T(gw1Var.V3)) {
                            qd2Var.H3(z ? 1 : 0, true, true);
                        }
                    }
                }
                gw1Var.V3 = null;
                break;
            default:
                gw1Var.id(0, z);
                break;
        }
    }

    public /* synthetic */ rm1(gw1 gw1Var, boolean z, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = z;
    }
}
