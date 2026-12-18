// default package

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oy1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ r18 c;

    public /* synthetic */ oy1(r18 r18Var, boolean z, byte b) {
        this.a = b;
        this.c = r18Var;
        this.b = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.b;
        r18 r18Var = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) r18Var;
                float f = ChatActivityEnterView.j9;
                boolean z2 = qc.b(chatActivityEnterView.U, chatActivityEnterView.m()) != null;
                if (z2 || z) {
                    cm.g3(new xx1(chatActivityEnterView, z2, (byte) 0), 180L);
                    break;
                }
            default:
                qtb qtbVar = (qtb) r18Var;
                qtbVar.E2 = false;
                qtbVar.b1.x(7, true);
                if (z) {
                    qtbVar.p(true);
                    break;
                }
                break;
        }
    }
}
