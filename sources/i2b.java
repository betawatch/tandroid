// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i2b implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s4b b;

    public /* synthetic */ i2b(s4b s4bVar, byte b) {
        this.a = b;
        this.b = s4bVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        s4b s4bVar = this.b;
        switch (b) {
            case 0:
                s4bVar.b2.setLoading(false);
                break;
            default:
                s4bVar.b2.setLoading(false);
                break;
        }
    }
}
