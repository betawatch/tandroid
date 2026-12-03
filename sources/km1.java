// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class km1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cw1 b;
    public final /* synthetic */ boolean c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ km1(cw1 cw1Var, int i) {
        this.a = (byte) 4;
        this.b = cw1Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        md2 md2Var;
        u87 messageObject;
        byte b = this.a;
        boolean z = this.c;
        cw1 cw1Var = this.b;
        switch (b) {
            case 0:
                cw1Var.e = cw1Var.getMessagesController().M0(Long.valueOf(cw1Var.e.id));
                if (cw1Var.Y7()) {
                    TLRPC.Chat chat = cw1Var.e;
                    if (chat.in_news || !oe2.r0(chat)) {
                        cw1Var.ub = false;
                        if (z && !cw1Var.e.in_news) {
                            cw1Var.P4(true, false, true);
                            break;
                        } else {
                            cw1Var.Yb(cw1Var.e.in_news ? 2131752488 : 2131752490);
                        }
                    }
                }
                cw1Var.Oc(false);
                break;
            case 1:
                cw1Var.presentFragment(new PremiumPreviewFragment(0, z ? "upload_speed" : "download_speed"));
                break;
            case 2:
                cw1Var.getNotificationsController().G(cw1Var.l6, 0L, !z);
                cw1Var.Oc(false);
                cw1Var.Yb(z ? 2131752302 : 2131752380);
                break;
            case 3:
                cw1Var.getMessagesController().b(!z ? 1 : 0, 0, cw1Var.l6);
                cw1Var.Yb(z ? 2131752232 : 2131752425);
                break;
            case 4:
                xr1 xr1Var = cw1Var.A0;
                if (xr1Var != null) {
                    int childCount = xr1Var.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = cw1Var.A0.getChildAt(i);
                        if ((childAt instanceof md2) && (messageObject = (md2Var = (md2) childAt).getMessageObject()) != null && messageObject.T(cw1Var.V3)) {
                            md2Var.K3(z ? 1 : 0, true, true);
                        }
                    }
                }
                cw1Var.V3 = null;
                break;
            default:
                cw1Var.gd(0, z);
                break;
        }
    }

    public /* synthetic */ km1(cw1 cw1Var, boolean z, byte b) {
        this.a = b;
        this.b = cw1Var;
        this.c = z;
    }
}
