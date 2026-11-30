// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kl1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv1 b;
    public final /* synthetic */ boolean c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ kl1(cv1 cv1Var, int i) {
        this.a = (byte) 4;
        this.b = cv1Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fc2 fc2Var;
        a77 messageObject;
        byte b = this.a;
        boolean z = this.c;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                cv1Var.e = cv1Var.getMessagesController().M0(Long.valueOf(cv1Var.e.id));
                if (cv1Var.X7()) {
                    TLRPC.Chat chat = cv1Var.e;
                    if (chat.in_news || !gd2.r0(chat)) {
                        cv1Var.ub = false;
                        if (z && !cv1Var.e.in_news) {
                            cv1Var.O4(true, false, true);
                            break;
                        } else {
                            cv1Var.Xb(cv1Var.e.in_news ? 2131752488 : 2131752490);
                        }
                    }
                }
                cv1Var.Oc(false);
                break;
            case 1:
                cv1Var.presentFragment(new PremiumPreviewFragment(0, z ? "upload_speed" : "download_speed"));
                break;
            case 2:
                cv1Var.getNotificationsController().G(cv1Var.l6, 0L, !z);
                cv1Var.Oc(false);
                cv1Var.Xb(z ? 2131752302 : 2131752380);
                break;
            case 3:
                cv1Var.getMessagesController().b(!z ? 1 : 0, 0, cv1Var.l6);
                cv1Var.Xb(z ? 2131752232 : 2131752425);
                break;
            case 4:
                yq1 yq1Var = cv1Var.A0;
                if (yq1Var != null) {
                    int childCount = yq1Var.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = cv1Var.A0.getChildAt(i);
                        if ((childAt instanceof fc2) && (messageObject = (fc2Var = (fc2) childAt).getMessageObject()) != null && messageObject.T(cv1Var.V3)) {
                            fc2Var.J3(z ? 1 : 0, true, true);
                        }
                    }
                }
                cv1Var.V3 = null;
                break;
            default:
                cv1Var.fd(0, z);
                break;
        }
    }

    public /* synthetic */ kl1(cv1 cv1Var, boolean z, byte b) {
        this.a = b;
        this.b = cv1Var;
        this.c = z;
    }
}
