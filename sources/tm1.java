// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class tm1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hw1 b;
    public final /* synthetic */ boolean c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ tm1(hw1 hw1Var, int i) {
        this.a = (byte) 4;
        this.b = hw1Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        td2 td2Var;
        ca7 messageObject;
        byte b = this.a;
        boolean z = this.c;
        hw1 hw1Var = this.b;
        switch (b) {
            case 0:
                hw1Var.e = hw1Var.getMessagesController().M0(Long.valueOf(hw1Var.e.id));
                if (hw1Var.Z7()) {
                    TLRPC.Chat chat = hw1Var.e;
                    if (chat.in_news || !ve2.r0(chat)) {
                        hw1Var.yb = false;
                        if (z && !hw1Var.e.in_news) {
                            hw1Var.Q4(true, false, true);
                            break;
                        } else {
                            hw1Var.ac(hw1Var.e.in_news ? 2131752490 : 2131752492);
                            if (z && hw1Var.e.in_news) {
                                pn1 pn1Var = hw1Var.Db;
                                if (hw1Var.Z7() && !hw1Var.isFinishing()) {
                                    hw1Var.zb = true;
                                    am.r(pn1Var);
                                    am.g3(pn1Var, 3000L);
                                }
                            }
                        }
                    }
                }
                hw1Var.Rc(hw1Var.zb);
                break;
            case 1:
                hw1Var.presentFragment(new PremiumPreviewFragment(0, z ? "upload_speed" : "download_speed"));
                break;
            case 2:
                hw1Var.getNotificationsController().G(hw1Var.l6, 0L, !z);
                hw1Var.Rc(false);
                hw1Var.ac(z ? 2131752304 : 2131752382);
                break;
            case 3:
                hw1Var.getMessagesController().b(!z ? 1 : 0, 0, hw1Var.l6);
                hw1Var.ac(z ? 2131752234 : 2131752427);
                break;
            case 4:
                fs1 fs1Var = hw1Var.A0;
                if (fs1Var != null) {
                    int childCount = fs1Var.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = hw1Var.A0.getChildAt(i);
                        if ((childAt instanceof td2) && (messageObject = (td2Var = (td2) childAt).getMessageObject()) != null && messageObject.T(hw1Var.V3)) {
                            td2Var.L3(z ? 1 : 0, true, true);
                        }
                    }
                }
                hw1Var.V3 = null;
                break;
            default:
                hw1Var.jd(0, z);
                break;
        }
    }

    public /* synthetic */ tm1(hw1 hw1Var, boolean z, byte b) {
        this.a = b;
        this.b = hw1Var;
        this.c = z;
    }
}
