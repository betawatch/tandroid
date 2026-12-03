// default package

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nx1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ zr7 c;

    public /* synthetic */ nx1(zr7 zr7Var, boolean z, byte b) {
        this.a = b;
        this.c = zr7Var;
        this.b = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.b;
        zr7 zr7Var = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) zr7Var;
                int i = ChatActivityEnterView.Y7;
                boolean z2 = mc.b(chatActivityEnterView.R, chatActivityEnterView.l()) != null;
                if (z2 || z) {
                    ol.e3(new xw1(chatActivityEnterView, z2, (byte) 0), 180L);
                    break;
                }
            default:
                nhb nhbVar = (nhb) zr7Var;
                nhbVar.B2 = false;
                nhbVar.Y0.x(7, true);
                if (z) {
                    nhbVar.p(true);
                    break;
                }
                break;
        }
    }
}
