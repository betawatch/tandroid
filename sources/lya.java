// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class lya implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q0b b;

    public /* synthetic */ lya(q0b q0bVar, byte b) {
        this.a = b;
        this.b = q0bVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        q0b q0bVar = this.b;
        switch (b) {
            case 0:
                q0bVar.b2.setLoading(false);
                break;
            default:
                q0bVar.b2.setLoading(false);
                break;
        }
    }
}
