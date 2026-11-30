// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nwa implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sya b;

    public /* synthetic */ nwa(sya syaVar, byte b) {
        this.a = b;
        this.b = syaVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        sya syaVar = this.b;
        switch (b) {
            case 0:
                syaVar.f2.setLoading(false);
                break;
            default:
                syaVar.f2.setLoading(false);
                break;
        }
    }
}
