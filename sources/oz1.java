// default package

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oz1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ f38 c;

    public /* synthetic */ oz1(f38 f38Var, boolean z, byte b) {
        this.a = b;
        this.c = f38Var;
        this.b = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.b;
        f38 f38Var = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) f38Var;
                float f = ChatActivityEnterView.s9;
                boolean z2 = sd.b(chatActivityEnterView.U, chatActivityEnterView.n()) != null;
                if (z2 || z) {
                    cn.h3(new wy1(chatActivityEnterView, z2, (byte) 0), 180L);
                    break;
                }
            default:
                svb svbVar = (svb) f38Var;
                svbVar.E2 = false;
                svbVar.b1.x(7, true);
                if (z) {
                    svbVar.p(true);
                    break;
                }
                break;
        }
    }
}
