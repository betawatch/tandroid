// default package

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class nx1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ as7 c;

    public /* synthetic */ nx1(as7 as7Var, boolean z, byte b) {
        this.a = b;
        this.c = as7Var;
        this.b = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.b;
        as7 as7Var = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) as7Var;
                int i = ChatActivityEnterView.Y7;
                boolean z2 = mc.b(chatActivityEnterView.R, chatActivityEnterView.l()) != null;
                if (z2 || z) {
                    ol.e3(new xw1(chatActivityEnterView, z2, (byte) 0), 180L);
                    break;
                }
            default:
                ohb ohbVar = (ohb) as7Var;
                ohbVar.B2 = false;
                ohbVar.Y0.x(7, true);
                if (z) {
                    ohbVar.p(true);
                    break;
                }
                break;
        }
    }
}
