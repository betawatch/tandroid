// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class uib implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bkb b;

    public /* synthetic */ uib(bkb bkbVar, byte b) {
        this.a = b;
        this.b = bkbVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        bkb bkbVar = this.b;
        switch (b) {
            case 0:
                bkbVar.Y0.x(3, false);
                bkbVar.r0 = null;
                break;
            default:
                qjb qjbVar = bkbVar.Y0;
                if (qjbVar != null) {
                    qjbVar.x(4, false);
                    break;
                }
                break;
        }
    }
}
