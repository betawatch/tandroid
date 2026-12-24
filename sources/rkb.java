// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_messages_getWebPagePreview;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rkb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vkb b;

    public /* synthetic */ rkb(vkb vkbVar, byte b) {
        this.a = b;
        this.b = vkbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vkb vkbVar = this.b;
        switch (b) {
            case 0:
                TLMethod_messages_getWebPagePreview tLMethod_messages_getWebPagePreview = new TLMethod_messages_getWebPagePreview();
                tLMethod_messages_getWebPagePreview.message = vkbVar.P1.d.getText().toString();
                vkbVar.Z1 = ConnectionsManager.getInstance(vkbVar.a).sendRequest(tLMethod_messages_getWebPagePreview, new mca(vkbVar, (byte) 12));
                break;
            case 1:
                vkbVar.Y0();
                break;
            default:
                bx3 bx3Var = vkbVar.P1;
                if (vkbVar.isShowing()) {
                    bx3Var.d.requestFocus();
                    bm.I3(bx3Var.d);
                    break;
                }
                break;
        }
    }
}
