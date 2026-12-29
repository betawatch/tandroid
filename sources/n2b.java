// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class n2b implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v4b b;

    public /* synthetic */ n2b(v4b v4bVar, byte b) {
        this.a = b;
        this.b = v4bVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        v4b v4bVar = this.b;
        switch (b) {
            case 0:
                v4bVar.e2.setLoading(false);
                break;
            default:
                v4bVar.e2.setLoading(false);
                break;
        }
    }
}
