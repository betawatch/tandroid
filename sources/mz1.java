// default package

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class mz1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ r28 c;

    public /* synthetic */ mz1(r28 r28Var, boolean z, byte b) {
        this.a = b;
        this.c = r28Var;
        this.b = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.b;
        r28 r28Var = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) r28Var;
                float f = ChatActivityEnterView.s9;
                boolean z2 = sd.b(chatActivityEnterView.U, chatActivityEnterView.n()) != null;
                if (z2 || z) {
                    cn.h3(new uy1(chatActivityEnterView, z2, (byte) 0), 180L);
                    break;
                }
            default:
                uub uubVar = (uub) r28Var;
                uubVar.E2 = false;
                uubVar.b1.x(7, true);
                if (z) {
                    uubVar.p(true);
                    break;
                }
                break;
        }
    }
}
