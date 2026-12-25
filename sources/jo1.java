// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class jo1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wx1 b;
    public final /* synthetic */ boolean c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ jo1(wx1 wx1Var, int i) {
        this.a = (byte) 3;
        this.b = wx1Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        dg2 dg2Var;
        qh7 messageObject;
        byte b = this.a;
        boolean z = this.c;
        wx1 wx1Var = this.b;
        switch (b) {
            case 0:
                wx1Var.e = wx1Var.getMessagesController().O0(Long.valueOf(wx1Var.e.id));
                if (wx1Var.e8()) {
                    TLRPC.Chat chat = wx1Var.e;
                    if (chat.in_news || !fh2.r0(chat)) {
                        wx1Var.Db = false;
                        if (z && !wx1Var.e.in_news) {
                            wx1Var.V4(true, false, true);
                            break;
                        } else {
                            wx1Var.kc(wx1Var.e.in_news ? 2131752458 : 2131752460);
                            if (z && wx1Var.e.in_news) {
                                vo1 vo1Var = wx1Var.Ib;
                                if (wx1Var.e8() && !wx1Var.isFinishing()) {
                                    wx1Var.Eb = true;
                                    cn.r(vo1Var);
                                    cn.h3(vo1Var, 3000L);
                                }
                            }
                        }
                    }
                }
                wx1Var.cd(wx1Var.Eb);
                break;
            case 1:
                wx1Var.getNotificationsController().G(wx1Var.p6, 0L, !z);
                wx1Var.cd(false);
                wx1Var.kc(z ? 2131752269 : 2131752347);
                break;
            case 2:
                wx1Var.getMessagesController().b(!z ? 1 : 0, 0, wx1Var.p6);
                wx1Var.kc(z ? 2131752199 : 2131752395);
                break;
            case 3:
                tt1 tt1Var = wx1Var.E0;
                if (tt1Var != null) {
                    int childCount = tt1Var.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = wx1Var.E0.getChildAt(i);
                        if ((childAt instanceof dg2) && (messageObject = (dg2Var = (dg2) childAt).getMessageObject()) != null && messageObject.U(wx1Var.Z3)) {
                            dg2Var.Z3(z ? 1 : 0, true, true);
                        }
                    }
                }
                wx1Var.Z3 = null;
                break;
            default:
                wx1Var.vd(0, z);
                break;
        }
    }

    public /* synthetic */ jo1(wx1 wx1Var, boolean z, byte b) {
        this.a = b;
        this.b = wx1Var;
        this.c = z;
    }
}
