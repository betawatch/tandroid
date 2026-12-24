// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lub implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ svb b;

    public /* synthetic */ lub(svb svbVar, byte b) {
        this.a = b;
        this.b = svbVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        svb svbVar = this.b;
        switch (b) {
            case 0:
                svbVar.b1.x(3, false);
                svbVar.u0 = null;
                break;
            default:
                ivb ivbVar = svbVar.b1;
                if (ivbVar != null) {
                    ivbVar.x(4, false);
                    break;
                }
                break;
        }
    }
}
