// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class t0b implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c3b b;

    public /* synthetic */ t0b(c3b c3bVar, byte b) {
        this.a = b;
        this.b = c3bVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        c3b c3bVar = this.b;
        switch (b) {
            case 0:
                c3bVar.e2.setLoading(false);
                break;
            default:
                c3bVar.e2.setLoading(false);
                break;
        }
    }
}
