// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eo1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qx1 b;
    public final /* synthetic */ boolean c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ eo1(qx1 qx1Var, int i) {
        this.a = (byte) 3;
        this.b = qx1Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vf2 vf2Var;
        hh7 messageObject;
        byte b = this.a;
        boolean z = this.c;
        qx1 qx1Var = this.b;
        switch (b) {
            case 0:
                qx1Var.e = qx1Var.getMessagesController().O0(Long.valueOf(qx1Var.e.id));
                if (qx1Var.h8()) {
                    TLRPC.Chat chat = qx1Var.e;
                    if (chat.in_news || !xg2.r0(chat)) {
                        qx1Var.Eb = false;
                        if (z && !qx1Var.e.in_news) {
                            qx1Var.W4(true, false, true);
                            break;
                        } else {
                            qx1Var.nc(qx1Var.e.in_news ? 2131752458 : 2131752460);
                            if (z && qx1Var.e.in_news) {
                                qo1 qo1Var = qx1Var.Jb;
                                if (qx1Var.h8() && !qx1Var.isFinishing()) {
                                    qx1Var.Fb = true;
                                    an.r(qo1Var);
                                    an.i3(qo1Var, 3000L);
                                }
                            }
                        }
                    }
                }
                qx1Var.fd(qx1Var.Fb);
                break;
            case 1:
                qx1Var.getNotificationsController().G(qx1Var.q6, 0L, !z);
                qx1Var.fd(false);
                qx1Var.nc(z ? 2131752269 : 2131752347);
                break;
            case 2:
                qx1Var.getMessagesController().b(!z ? 1 : 0, 0, qx1Var.q6);
                qx1Var.nc(z ? 2131752199 : 2131752395);
                break;
            case 3:
                ot1 ot1Var = qx1Var.E0;
                if (ot1Var != null) {
                    int childCount = ot1Var.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = qx1Var.E0.getChildAt(i);
                        if ((childAt instanceof vf2) && (messageObject = (vf2Var = (vf2) childAt).getMessageObject()) != null && messageObject.U(qx1Var.Z3)) {
                            vf2Var.a4(z ? 1 : 0, true, true);
                        }
                    }
                }
                qx1Var.Z3 = null;
                break;
            default:
                qx1Var.zd(0, z);
                break;
        }
    }

    public /* synthetic */ eo1(qx1 qx1Var, boolean z, byte b) {
        this.a = b;
        this.b = qx1Var;
        this.c = z;
    }
}
