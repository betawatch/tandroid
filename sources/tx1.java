// default package

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tx1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ ov7 c;

    public /* synthetic */ tx1(ov7 ov7Var, boolean z, byte b) {
        this.a = b;
        this.c = ov7Var;
        this.b = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.b;
        ov7 ov7Var = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) ov7Var;
                int i = ChatActivityEnterView.U7;
                boolean z2 = qc.b(chatActivityEnterView.R, chatActivityEnterView.l()) != null;
                if (z2 || z) {
                    bm.g3(new dx1(chatActivityEnterView, z2, (byte) 0), 180L);
                    break;
                }
            default:
                xlb xlbVar = (xlb) ov7Var;
                xlbVar.B2 = false;
                xlbVar.Y0.x(7, true);
                if (z) {
                    xlbVar.p(true);
                    break;
                }
                break;
        }
    }
}
