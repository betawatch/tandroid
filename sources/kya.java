// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kya implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p0b b;

    public /* synthetic */ kya(p0b p0bVar, byte b) {
        this.a = b;
        this.b = p0bVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        p0b p0bVar = this.b;
        switch (b) {
            case 0:
                p0bVar.b2.setLoading(false);
                break;
            default:
                p0bVar.b2.setLoading(false);
                break;
        }
    }
}
