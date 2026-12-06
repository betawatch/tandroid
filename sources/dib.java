// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class dib implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kjb b;

    public /* synthetic */ dib(kjb kjbVar, byte b) {
        this.a = b;
        this.b = kjbVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        kjb kjbVar = this.b;
        switch (b) {
            case 0:
                kjbVar.Y0.x(3, false);
                kjbVar.r0 = null;
                break;
            default:
                zib zibVar = kjbVar.Y0;
                if (zibVar != null) {
                    zibVar.x(4, false);
                    break;
                }
                break;
        }
    }
}
