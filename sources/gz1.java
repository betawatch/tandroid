// default package

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gz1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ m28 c;

    public /* synthetic */ gz1(m28 m28Var, boolean z, byte b) {
        this.a = b;
        this.c = m28Var;
        this.b = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.b;
        m28 m28Var = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) m28Var;
                float f = ChatActivityEnterView.s9;
                boolean z2 = sd.b(chatActivityEnterView.U, chatActivityEnterView.n()) != null;
                if (z2 || z) {
                    an.i3(new oy1(chatActivityEnterView, z2, (byte) 0), 180L);
                    break;
                }
            default:
                nub nubVar = (nub) m28Var;
                nubVar.E2 = false;
                nubVar.b1.x(7, true);
                if (z) {
                    nubVar.p(true);
                    break;
                }
                break;
        }
    }
}
