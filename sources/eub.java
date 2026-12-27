// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class eub implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lvb b;

    public /* synthetic */ eub(lvb lvbVar, byte b) {
        this.a = b;
        this.b = lvbVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        lvb lvbVar = this.b;
        switch (b) {
            case 0:
                lvbVar.b1.x(3, false);
                lvbVar.u0 = null;
                break;
            default:
                bvb bvbVar = lvbVar.b1;
                if (bvbVar != null) {
                    bvbVar.x(4, false);
                    break;
                }
                break;
        }
    }
}
