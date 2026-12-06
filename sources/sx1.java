// default package

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class sx1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ ut7 c;

    public /* synthetic */ sx1(ut7 ut7Var, boolean z, byte b) {
        this.a = b;
        this.c = ut7Var;
        this.b = z;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.b;
        ut7 ut7Var = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) ut7Var;
                int i = ChatActivityEnterView.W7;
                boolean z2 = pc.b(chatActivityEnterView.R, chatActivityEnterView.l()) != null;
                if (z2 || z) {
                    ul.f3(new cx1(chatActivityEnterView, z2, (byte) 0), 180L);
                    break;
                }
            default:
                kjb kjbVar = (kjb) ut7Var;
                kjbVar.B2 = false;
                kjbVar.Y0.x(7, true);
                if (z) {
                    kjbVar.p(true);
                    break;
                }
                break;
        }
    }
}
