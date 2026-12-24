// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lo1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yx1 b;
    public final /* synthetic */ boolean c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ lo1(yx1 yx1Var, int i) {
        this.a = (byte) 3;
        this.b = yx1Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        eg2 eg2Var;
        fi7 messageObject;
        byte b = this.a;
        boolean z = this.c;
        yx1 yx1Var = this.b;
        switch (b) {
            case 0:
                yx1Var.e = yx1Var.getMessagesController().N0(Long.valueOf(yx1Var.e.id));
                if (yx1Var.d8()) {
                    TLRPC.Chat chat = yx1Var.e;
                    if (chat.in_news || !hh2.r0(chat)) {
                        yx1Var.Db = false;
                        if (z && !yx1Var.e.in_news) {
                            yx1Var.V4(true, false, true);
                            break;
                        } else {
                            yx1Var.jc(yx1Var.e.in_news ? 2131752458 : 2131752460);
                            if (z && yx1Var.e.in_news) {
                                xo1 xo1Var = yx1Var.Ib;
                                if (yx1Var.d8() && !yx1Var.isFinishing()) {
                                    yx1Var.Eb = true;
                                    cn.r(xo1Var);
                                    cn.h3(xo1Var, 3000L);
                                }
                            }
                        }
                    }
                }
                yx1Var.bd(yx1Var.Eb);
                break;
            case 1:
                yx1Var.getNotificationsController().G(yx1Var.p6, 0L, !z);
                yx1Var.bd(false);
                yx1Var.jc(z ? 2131752269 : 2131752347);
                break;
            case 2:
                yx1Var.getMessagesController().b(!z ? 1 : 0, 0, yx1Var.p6);
                yx1Var.jc(z ? 2131752199 : 2131752395);
                break;
            case 3:
                vt1 vt1Var = yx1Var.E0;
                if (vt1Var != null) {
                    int childCount = vt1Var.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = yx1Var.E0.getChildAt(i);
                        if ((childAt instanceof eg2) && (messageObject = (eg2Var = (eg2) childAt).getMessageObject()) != null && messageObject.U(yx1Var.Z3)) {
                            eg2Var.Z3(z ? 1 : 0, true, true);
                        }
                    }
                }
                yx1Var.Z3 = null;
                break;
            default:
                yx1Var.ud(0, z);
                break;
        }
    }

    public /* synthetic */ lo1(yx1 yx1Var, boolean z, byte b) {
        this.a = b;
        this.b = yx1Var;
        this.c = z;
    }
}
