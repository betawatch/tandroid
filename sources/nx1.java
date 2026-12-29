// default package

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class nx1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ ax7 c;

    public /* synthetic */ nx1(ax7 ax7Var, boolean z, byte b) {
        this.a = b;
        this.c = ax7Var;
        this.b = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.b;
        ax7 ax7Var = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) ax7Var;
                float f = ChatActivityEnterView.s9;
                boolean z2 = od.b(chatActivityEnterView.U, chatActivityEnterView.n()) != null;
                if (z2 || z) {
                    nm.i3(new vw1(chatActivityEnterView, z2, (byte) 0), 180L);
                    break;
                }
            default:
                rlb rlbVar = (rlb) ax7Var;
                rlbVar.E2 = false;
                rlbVar.b1.x(7, true);
                if (z) {
                    rlbVar.p(true);
                    break;
                }
                break;
        }
    }
}
