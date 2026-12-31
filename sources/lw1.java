// default package

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class lw1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ ss7 c;

    public /* synthetic */ lw1(ss7 ss7Var, boolean z, byte b) {
        this.a = b;
        this.c = ss7Var;
        this.b = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.b;
        ss7 ss7Var = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) ss7Var;
                float f = ChatActivityEnterView.s9;
                boolean z2 = qd.b(chatActivityEnterView.U, chatActivityEnterView.n()) != null;
                if (z2 || z) {
                    pm.i3(new tv1(chatActivityEnterView, z2, (byte) 0), 180L);
                    break;
                }
            default:
                neb nebVar = (neb) ss7Var;
                nebVar.E2 = false;
                nebVar.b1.x(7, true);
                if (z) {
                    nebVar.p(true);
                    break;
                }
                break;
        }
    }
}
