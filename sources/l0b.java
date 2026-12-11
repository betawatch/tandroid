// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class l0b implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d3b b;

    public /* synthetic */ l0b(d3b d3bVar, byte b) {
        this.a = b;
        this.b = d3bVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        d3b d3bVar = this.b;
        switch (b) {
            case 0:
                d3bVar.b2.setLoading(false);
                break;
            default:
                d3bVar.b2.setLoading(false);
                break;
        }
    }
}
