// default package

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class sx1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ nu7 c;

    public /* synthetic */ sx1(nu7 nu7Var, boolean z, byte b) {
        this.a = b;
        this.c = nu7Var;
        this.b = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.b;
        nu7 nu7Var = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) nu7Var;
                int i = ChatActivityEnterView.W7;
                boolean z2 = pc.b(chatActivityEnterView.R, chatActivityEnterView.l()) != null;
                if (z2 || z) {
                    am.g3(new dx1(chatActivityEnterView, z2, (byte) 0), 180L);
                    break;
                }
            default:
                bkb bkbVar = (bkb) nu7Var;
                bkbVar.B2 = false;
                bkbVar.Y0.x(7, true);
                if (z) {
                    bkbVar.p(true);
                    break;
                }
                break;
        }
    }
}
