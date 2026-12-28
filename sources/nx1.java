// default package

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nx1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ uv7 c;

    public /* synthetic */ nx1(uv7 uv7Var, boolean z, byte b) {
        this.a = b;
        this.c = uv7Var;
        this.b = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.b;
        uv7 uv7Var = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) uv7Var;
                float f = ChatActivityEnterView.s9;
                boolean z2 = od.b(chatActivityEnterView.U, chatActivityEnterView.n()) != null;
                if (z2 || z) {
                    nm.i3(new vw1(chatActivityEnterView, z2, (byte) 0), 180L);
                    break;
                }
            default:
                xjb xjbVar = (xjb) uv7Var;
                xjbVar.E2 = false;
                xjbVar.b1.x(7, true);
                if (z) {
                    xjbVar.p(true);
                    break;
                }
                break;
        }
    }
}
