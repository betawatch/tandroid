// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j8a implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y8a b;

    public /* synthetic */ j8a(y8a y8aVar, byte b) {
        this.a = b;
        this.b = y8aVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        y8a y8aVar = this.b;
        switch (b) {
            case 0:
                y8aVar.N0 = null;
                break;
            default:
                y8aVar.dismiss();
                break;
        }
    }
}
