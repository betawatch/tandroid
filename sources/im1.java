// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class im1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;
    public final /* synthetic */ boolean c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ im1(zv1 zv1Var, int i) {
        this.a = (byte) 4;
        this.b = zv1Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        bd2 bd2Var;
        s67 messageObject;
        byte b = this.a;
        boolean z = this.c;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                zv1Var.e = zv1Var.getMessagesController().N0(Long.valueOf(zv1Var.e.id));
                if (zv1Var.Z7()) {
                    TLRPC.Chat chat = zv1Var.e;
                    if (chat.in_news || !de2.r0(chat)) {
                        zv1Var.tb = false;
                        if (z && !zv1Var.e.in_news) {
                            zv1Var.P4(true, false, true);
                            break;
                        } else {
                            zv1Var.Zb(zv1Var.e.in_news ? 2131752464 : 2131752466);
                        }
                    }
                }
                zv1Var.Qc(false);
                break;
            case 1:
                zv1Var.presentFragment(new PremiumPreviewFragment(0, z ? "upload_speed" : "download_speed"));
                break;
            case 2:
                zv1Var.getNotificationsController().G(zv1Var.l6, 0L, !z);
                zv1Var.Qc(false);
                zv1Var.Zb(z ? 2131752278 : 2131752356);
                break;
            case 3:
                zv1Var.getMessagesController().b(!z ? 1 : 0, 0, zv1Var.l6);
                zv1Var.Zb(z ? 2131752208 : 2131752401);
                break;
            case 4:
                wr1 wr1Var = zv1Var.A0;
                if (wr1Var != null) {
                    int childCount = wr1Var.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = zv1Var.A0.getChildAt(i);
                        if ((childAt instanceof bd2) && (messageObject = (bd2Var = (bd2) childAt).getMessageObject()) != null && messageObject.T(zv1Var.V3)) {
                            bd2Var.J3(z ? 1 : 0, true, true);
                        }
                    }
                }
                zv1Var.V3 = null;
                break;
            default:
                zv1Var.hd(0, z);
                break;
        }
    }

    public /* synthetic */ im1(zv1 zv1Var, boolean z, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = z;
    }
}
