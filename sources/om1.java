// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class om1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;
    public final /* synthetic */ boolean c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ om1(zv1 zv1Var, int i) {
        this.a = (byte) 3;
        this.b = zv1Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yd2 yd2Var;
        fc7 messageObject;
        byte b = this.a;
        boolean z = this.c;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                zv1Var.e = zv1Var.getMessagesController().M0(Long.valueOf(zv1Var.e.id));
                if (zv1Var.W7()) {
                    TLRPC.Chat chat = zv1Var.e;
                    if (chat.in_news || !bf2.r0(chat)) {
                        zv1Var.zb = false;
                        if (z && !zv1Var.e.in_news) {
                            zv1Var.O4(true, false, true);
                            break;
                        } else {
                            zv1Var.ac(zv1Var.e.in_news ? 2131752490 : 2131752492);
                            if (z && zv1Var.e.in_news) {
                                an1 an1Var = zv1Var.Eb;
                                if (zv1Var.W7() && !zv1Var.isFinishing()) {
                                    zv1Var.Ab = true;
                                    bm.r(an1Var);
                                    bm.h3(an1Var, 3000L);
                                }
                            }
                        }
                    }
                }
                zv1Var.Sc(zv1Var.Ab);
                break;
            case 1:
                zv1Var.getNotificationsController().G(zv1Var.m6, 0L, !z);
                zv1Var.Sc(false);
                zv1Var.ac(z ? 2131752301 : 2131752379);
                break;
            case 2:
                zv1Var.getMessagesController().b(!z ? 1 : 0, 0, zv1Var.m6);
                zv1Var.ac(z ? 2131752231 : 2131752427);
                break;
            case 3:
                yr1 yr1Var = zv1Var.B0;
                if (yr1Var != null) {
                    int childCount = yr1Var.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = zv1Var.B0.getChildAt(i);
                        if ((childAt instanceof yd2) && (messageObject = (yd2Var = (yd2) childAt).getMessageObject()) != null && messageObject.U(zv1Var.W3)) {
                            yd2Var.Y3(z ? 1 : 0, true, true);
                        }
                    }
                }
                zv1Var.W3 = null;
                break;
            default:
                zv1Var.ld(0, z);
                break;
        }
    }

    public /* synthetic */ om1(zv1 zv1Var, boolean z, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = z;
    }
}
