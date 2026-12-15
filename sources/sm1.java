// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sm1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;
    public final /* synthetic */ boolean c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ sm1(gw1 gw1Var, int i) {
        this.a = (byte) 4;
        this.b = gw1Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yd2 yd2Var;
        bb7 messageObject;
        byte b = this.a;
        boolean z = this.c;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                gw1Var.e = gw1Var.getMessagesController().M0(Long.valueOf(gw1Var.e.id));
                if (gw1Var.V7()) {
                    TLRPC.Chat chat = gw1Var.e;
                    if (chat.in_news || !bf2.r0(chat)) {
                        gw1Var.xb = false;
                        if (z && !gw1Var.e.in_news) {
                            gw1Var.O4(true, false, true);
                            break;
                        } else {
                            gw1Var.Xb(gw1Var.e.in_news ? 2131752490 : 2131752492);
                            if (z && gw1Var.e.in_news) {
                                on1 on1Var = gw1Var.Cb;
                                if (gw1Var.V7() && !gw1Var.isFinishing()) {
                                    gw1Var.yb = true;
                                    bm.r(on1Var);
                                    bm.g3(on1Var, 3000L);
                                }
                            }
                        }
                    }
                }
                gw1Var.Oc(gw1Var.yb);
                break;
            case 1:
                gw1Var.presentFragment(new PremiumPreviewFragment(0, z ? "upload_speed" : "download_speed"));
                break;
            case 2:
                gw1Var.getNotificationsController().G(gw1Var.l6, 0L, !z);
                gw1Var.Oc(false);
                gw1Var.Xb(z ? 2131752304 : 2131752382);
                break;
            case 3:
                gw1Var.getMessagesController().b(!z ? 1 : 0, 0, gw1Var.l6);
                gw1Var.Xb(z ? 2131752234 : 2131752427);
                break;
            case 4:
                es1 es1Var = gw1Var.A0;
                if (es1Var != null) {
                    int childCount = es1Var.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = gw1Var.A0.getChildAt(i);
                        if ((childAt instanceof yd2) && (messageObject = (yd2Var = (yd2) childAt).getMessageObject()) != null && messageObject.T(gw1Var.V3)) {
                            yd2Var.O3(z ? 1 : 0, true, true);
                        }
                    }
                }
                gw1Var.V3 = null;
                break;
            default:
                gw1Var.hd(0, z);
                break;
        }
    }

    public /* synthetic */ sm1(gw1 gw1Var, boolean z, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = z;
    }
}
