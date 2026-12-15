// default package

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tx1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ qv7 c;

    public /* synthetic */ tx1(qv7 qv7Var, boolean z, byte b) {
        this.a = b;
        this.c = qv7Var;
        this.b = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.b;
        qv7 qv7Var = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) qv7Var;
                int i = ChatActivityEnterView.U7;
                boolean z2 = qc.b(chatActivityEnterView.R, chatActivityEnterView.l()) != null;
                if (z2 || z) {
                    bm.g3(new dx1(chatActivityEnterView, z2, (byte) 0), 180L);
                    break;
                }
            default:
                zlb zlbVar = (zlb) qv7Var;
                zlbVar.B2 = false;
                zlbVar.Y0.x(7, true);
                if (z) {
                    zlbVar.p(true);
                    break;
                }
                break;
        }
    }
}
