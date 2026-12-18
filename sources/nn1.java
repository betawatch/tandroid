// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zw1 b;
    public final /* synthetic */ boolean c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ nn1(zw1 zw1Var, int i) {
        this.a = (byte) 4;
        this.b = zw1Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        bf2 bf2Var;
        ug7 messageObject;
        byte b = this.a;
        boolean z = this.c;
        zw1 zw1Var = this.b;
        switch (b) {
            case 0:
                zw1Var.e = zw1Var.getMessagesController().M0(Long.valueOf(zw1Var.e.id));
                if (zw1Var.c8()) {
                    TLRPC.Chat chat = zw1Var.e;
                    if (chat.in_news || !dg2.r0(chat)) {
                        zw1Var.Bb = false;
                        if (z && !zw1Var.e.in_news) {
                            zw1Var.V4(true, false, true);
                            break;
                        } else {
                            zw1Var.fc(zw1Var.e.in_news ? 2131752490 : 2131752492);
                            if (z && zw1Var.e.in_news) {
                                ko1 ko1Var = zw1Var.Gb;
                                if (zw1Var.c8() && !zw1Var.isFinishing()) {
                                    zw1Var.Cb = true;
                                    cm.r(ko1Var);
                                    cm.g3(ko1Var, 3000L);
                                }
                            }
                        }
                    }
                }
                zw1Var.Vc(zw1Var.Cb);
                break;
            case 1:
                zw1Var.presentFragment(new PremiumPreviewFragment(0, z ? "upload_speed" : "download_speed"));
                break;
            case 2:
                zw1Var.getNotificationsController().G(zw1Var.o6, 0L, !z);
                zw1Var.Vc(false);
                zw1Var.fc(z ? 2131752304 : 2131752382);
                break;
            case 3:
                zw1Var.getMessagesController().b(!z ? 1 : 0, 0, zw1Var.o6);
                zw1Var.fc(z ? 2131752234 : 2131752427);
                break;
            case 4:
                xs1 xs1Var = zw1Var.D0;
                if (xs1Var != null) {
                    int childCount = xs1Var.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = zw1Var.D0.getChildAt(i);
                        if ((childAt instanceof bf2) && (messageObject = (bf2Var = (bf2) childAt).getMessageObject()) != null && messageObject.T(zw1Var.Y3)) {
                            bf2Var.Q3(z ? 1 : 0, true, true);
                        }
                    }
                }
                zw1Var.Y3 = null;
                break;
            default:
                zw1Var.od(0, z);
                break;
        }
    }

    public /* synthetic */ nn1(zw1 zw1Var, boolean z, byte b) {
        this.a = b;
        this.b = zw1Var;
        this.c = z;
    }
}
