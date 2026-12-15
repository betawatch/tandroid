// default package

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sx1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ kv7 c;

    public /* synthetic */ sx1(kv7 kv7Var, boolean z, byte b) {
        this.a = b;
        this.c = kv7Var;
        this.b = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.b;
        kv7 kv7Var = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) kv7Var;
                int i = ChatActivityEnterView.U7;
                boolean z2 = qc.b(chatActivityEnterView.R, chatActivityEnterView.l()) != null;
                if (z2 || z) {
                    bm.g3(new dx1(chatActivityEnterView, z2, (byte) 0), 180L);
                    break;
                }
            default:
                nlb nlbVar = (nlb) kv7Var;
                nlbVar.B2 = false;
                nlbVar.Y0.x(7, true);
                if (z) {
                    nlbVar.p(true);
                    break;
                }
                break;
        }
    }
}
