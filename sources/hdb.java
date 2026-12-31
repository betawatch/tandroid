// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class hdb implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ neb b;

    public /* synthetic */ hdb(neb nebVar, byte b) {
        this.a = b;
        this.b = nebVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        neb nebVar = this.b;
        switch (b) {
            case 0:
                nebVar.b1.x(3, false);
                nebVar.u0 = null;
                break;
            default:
                deb debVar = nebVar.b1;
                if (debVar != null) {
                    debVar.x(4, false);
                    break;
                }
                break;
        }
    }
}
