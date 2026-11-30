// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ucb implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jeb b;

    public /* synthetic */ ucb(jeb jebVar, byte b) {
        this.a = b;
        this.b = jebVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        jeb jebVar = this.b;
        switch (b) {
            case 0:
                ydb ydbVar = jebVar.Y0;
                if (ydbVar != null) {
                    ydbVar.x(4, false);
                    break;
                }
                break;
            default:
                jebVar.Y0.x(3, false);
                jebVar.r0 = null;
                break;
        }
    }
}
