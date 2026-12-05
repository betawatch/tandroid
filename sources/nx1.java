// default package

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nx1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ nt7 c;

    public /* synthetic */ nx1(nt7 nt7Var, boolean z, byte b) {
        this.a = b;
        this.c = nt7Var;
        this.b = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.b;
        nt7 nt7Var = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) nt7Var;
                int i = ChatActivityEnterView.Y7;
                boolean z2 = nc.b(chatActivityEnterView.R, chatActivityEnterView.l()) != null;
                if (z2 || z) {
                    pl.f3(new xw1(chatActivityEnterView, z2, (byte) 0), 180L);
                    break;
                }
            default:
                bjb bjbVar = (bjb) nt7Var;
                bjbVar.B2 = false;
                bjbVar.Y0.x(7, true);
                if (z) {
                    bjbVar.p(true);
                    break;
                }
                break;
        }
    }
}
