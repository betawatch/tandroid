// default package

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hz1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ a38 c;

    public /* synthetic */ hz1(a38 a38Var, boolean z, byte b) {
        this.a = b;
        this.c = a38Var;
        this.b = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.b;
        a38 a38Var = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) a38Var;
                float f = ChatActivityEnterView.s9;
                boolean z2 = sd.b(chatActivityEnterView.U, chatActivityEnterView.n()) != null;
                if (z2 || z) {
                    an.i3(new py1(chatActivityEnterView, z2, (byte) 0), 180L);
                    break;
                }
            default:
                lvb lvbVar = (lvb) a38Var;
                lvbVar.E2 = false;
                lvbVar.b1.x(7, true);
                if (z) {
                    lvbVar.p(true);
                    break;
                }
                break;
        }
    }
}
