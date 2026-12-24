// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class h4b implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o6b b;

    public /* synthetic */ h4b(o6b o6bVar, byte b) {
        this.a = b;
        this.b = o6bVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        o6b o6bVar = this.b;
        switch (b) {
            case 0:
                o6bVar.b2.setLoading(false);
                break;
            default:
                o6bVar.b2.setLoading(false);
                break;
        }
    }
}
