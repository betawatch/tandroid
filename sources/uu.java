// default package

import android.content.DialogInterface;
import org.telegram.ui.l;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uu implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l b;

    public /* synthetic */ uu(l lVar, byte b) {
        this.a = b;
        this.b = lVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.o0 = null;
                break;
            default:
                lVar.c.e(true);
                break;
        }
    }
}
