// default package

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ax1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ jr7 c;

    public /* synthetic */ ax1(jr7 jr7Var, boolean z, byte b) {
        this.a = b;
        this.c = jr7Var;
        this.b = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.b;
        jr7 jr7Var = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) jr7Var;
                int i = ChatActivityEnterView.X7;
                boolean z2 = ec.b(chatActivityEnterView.R, chatActivityEnterView.l()) != null;
                if (z2 || z) {
                    gl.e3(new kw1(chatActivityEnterView, z2, (byte) 0), 180L);
                    break;
                }
            default:
                ugb ugbVar = (ugb) jr7Var;
                ugbVar.B2 = false;
                ugbVar.Y0.x(7, true);
                if (z) {
                    ugbVar.p(true);
                    break;
                }
                break;
        }
    }
}
