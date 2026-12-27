// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fo1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rx1 b;
    public final /* synthetic */ boolean c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ fo1(rx1 rx1Var, int i) {
        this.a = (byte) 3;
        this.b = rx1Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        wf2 wf2Var;
        vh7 messageObject;
        byte b = this.a;
        boolean z = this.c;
        rx1 rx1Var = this.b;
        switch (b) {
            case 0:
                rx1Var.e = rx1Var.getMessagesController().O0(Long.valueOf(rx1Var.e.id));
                if (rx1Var.h8()) {
                    TLRPC.Chat chat = rx1Var.e;
                    if (chat.in_news || !yg2.r0(chat)) {
                        rx1Var.Eb = false;
                        if (z && !rx1Var.e.in_news) {
                            rx1Var.W4(true, false, true);
                            break;
                        } else {
                            rx1Var.nc(rx1Var.e.in_news ? 2131752458 : 2131752460);
                            if (z && rx1Var.e.in_news) {
                                ro1 ro1Var = rx1Var.Jb;
                                if (rx1Var.h8() && !rx1Var.isFinishing()) {
                                    rx1Var.Fb = true;
                                    an.r(ro1Var);
                                    an.i3(ro1Var, 3000L);
                                }
                            }
                        }
                    }
                }
                rx1Var.fd(rx1Var.Fb);
                break;
            case 1:
                rx1Var.getNotificationsController().G(rx1Var.q6, 0L, !z);
                rx1Var.fd(false);
                rx1Var.nc(z ? 2131752269 : 2131752347);
                break;
            case 2:
                rx1Var.getMessagesController().b(!z ? 1 : 0, 0, rx1Var.q6);
                rx1Var.nc(z ? 2131752199 : 2131752395);
                break;
            case 3:
                pt1 pt1Var = rx1Var.E0;
                if (pt1Var != null) {
                    int childCount = pt1Var.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = rx1Var.E0.getChildAt(i);
                        if ((childAt instanceof wf2) && (messageObject = (wf2Var = (wf2) childAt).getMessageObject()) != null && messageObject.U(rx1Var.Z3)) {
                            wf2Var.a4(z ? 1 : 0, true, true);
                        }
                    }
                }
                rx1Var.Z3 = null;
                break;
            default:
                rx1Var.zd(0, z);
                break;
        }
    }

    public /* synthetic */ fo1(rx1 rx1Var, boolean z, byte b) {
        this.a = b;
        this.b = rx1Var;
        this.c = z;
    }
}
