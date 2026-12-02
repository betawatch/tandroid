// default package

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ax1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ kr7 c;

    public /* synthetic */ ax1(kr7 kr7Var, boolean z, byte b) {
        this.a = b;
        this.c = kr7Var;
        this.b = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.b;
        kr7 kr7Var = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) kr7Var;
                int i = ChatActivityEnterView.X7;
                boolean z2 = ec.b(chatActivityEnterView.R, chatActivityEnterView.l()) != null;
                if (z2 || z) {
                    gl.e3(new kw1(chatActivityEnterView, z2, (byte) 0), 180L);
                    break;
                }
            default:
                vgb vgbVar = (vgb) kr7Var;
                vgbVar.B2 = false;
                vgbVar.Y0.x(7, true);
                if (z) {
                    vgbVar.p(true);
                    break;
                }
                break;
        }
    }
}
