// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class iy7 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ az7 b;

    public /* synthetic */ iy7(az7 az7Var, byte b) {
        this.a = b;
        this.b = az7Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        az7 az7Var = this.b;
        switch (b) {
            case 0:
                az7Var.y0(false);
                break;
            default:
                az7Var.y0(false);
                break;
        }
    }
}
