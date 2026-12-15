// default package

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tx1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ nv7 c;

    public /* synthetic */ tx1(nv7 nv7Var, boolean z, byte b) {
        this.a = b;
        this.c = nv7Var;
        this.b = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.b;
        nv7 nv7Var = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) nv7Var;
                int i = ChatActivityEnterView.U7;
                boolean z2 = qc.b(chatActivityEnterView.R, chatActivityEnterView.l()) != null;
                if (z2 || z) {
                    bm.g3(new dx1(chatActivityEnterView, z2, (byte) 0), 180L);
                    break;
                }
            default:
                ulb ulbVar = (ulb) nv7Var;
                ulbVar.B2 = false;
                ulbVar.Y0.x(7, true);
                if (z) {
                    ulbVar.p(true);
                    break;
                }
                break;
        }
    }
}
