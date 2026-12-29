// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class lkb implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rlb b;

    public /* synthetic */ lkb(rlb rlbVar, byte b) {
        this.a = b;
        this.b = rlbVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        rlb rlbVar = this.b;
        switch (b) {
            case 0:
                rlbVar.b1.x(3, false);
                rlbVar.u0 = null;
                break;
            default:
                hlb hlbVar = rlbVar.b1;
                if (hlbVar != null) {
                    hlbVar.x(4, false);
                    break;
                }
                break;
        }
    }
}
