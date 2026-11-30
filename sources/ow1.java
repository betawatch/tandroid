// default package

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ow1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ hq7 c;

    public /* synthetic */ ow1(hq7 hq7Var, boolean z, byte b) {
        this.a = b;
        this.c = hq7Var;
        this.b = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.b;
        hq7 hq7Var = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) hq7Var;
                int i = ChatActivityEnterView.X7;
                boolean z2 = fc.b(chatActivityEnterView.R, chatActivityEnterView.l()) != null;
                if (z2 || z) {
                    hl.e3(new yv1(chatActivityEnterView, z2, (byte) 0), 180L);
                    break;
                }
            default:
                qfb qfbVar = (qfb) hq7Var;
                qfbVar.B2 = false;
                qfbVar.Y0.x(7, true);
                if (z) {
                    qfbVar.p(true);
                    break;
                }
                break;
        }
    }
}
