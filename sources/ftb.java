// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ftb implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nub b;

    public /* synthetic */ ftb(nub nubVar, byte b) {
        this.a = b;
        this.b = nubVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        nub nubVar = this.b;
        switch (b) {
            case 0:
                nubVar.b1.x(3, false);
                nubVar.u0 = null;
                break;
            default:
                cub cubVar = nubVar.b1;
                if (cubVar != null) {
                    cubVar.x(4, false);
                    break;
                }
                break;
        }
    }
}
