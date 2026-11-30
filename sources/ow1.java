// default package

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ow1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ ap7 c;

    public /* synthetic */ ow1(ap7 ap7Var, boolean z, byte b) {
        this.a = b;
        this.c = ap7Var;
        this.b = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.b;
        ap7 ap7Var = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) ap7Var;
                int i = ChatActivityEnterView.X7;
                boolean z2 = ec.b(chatActivityEnterView.R, chatActivityEnterView.l()) != null;
                if (z2 || z) {
                    gl.e3(new yv1(chatActivityEnterView, z2, (byte) 0), 180L);
                    break;
                }
            default:
                jeb jebVar = (jeb) ap7Var;
                jebVar.A2 = false;
                jebVar.Y0.x(7, true);
                if (z) {
                    jebVar.p(true);
                    break;
                }
                break;
        }
    }
}
