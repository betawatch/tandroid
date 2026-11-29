// default package

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nx1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ kp7 c;

    public /* synthetic */ nx1(kp7 kp7Var, boolean z, byte b) {
        this.a = b;
        this.c = kp7Var;
        this.b = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.b;
        kp7 kp7Var = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) kp7Var;
                int i = ChatActivityEnterView.f8;
                boolean z2 = gd.b(chatActivityEnterView.R, chatActivityEnterView.l()) != null;
                if (z2 || z) {
                    hm.d3(new vw1(chatActivityEnterView, z2, (byte) 0), 180L);
                    break;
                }
            default:
                seb sebVar = (seb) kp7Var;
                sebVar.B2 = false;
                sebVar.Y0.x(7, true);
                if (z) {
                    sebVar.p(true);
                    break;
                }
                break;
        }
    }
}
