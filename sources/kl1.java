// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
        ec2 ec2Var;
        y57 messageObject;
        byte b = this.a;
        boolean z = this.c;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                cv1Var.e = cv1Var.getMessagesController().M0(Long.valueOf(cv1Var.e.id));
                if (cv1Var.Y7()) {
                    TLRPC.Chat chat = cv1Var.e;
                    if (chat.in_news || !fd2.r0(chat)) {
                        cv1Var.tb = false;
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
                        if ((childAt instanceof ec2) && (messageObject = (ec2Var = (ec2) childAt).getMessageObject()) != null && messageObject.T(cv1Var.V3)) {
                            ec2Var.J3(z ? 1 : 0, true, true);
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
