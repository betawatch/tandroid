// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qz9 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f0a b;

    public /* synthetic */ qz9(f0a f0aVar, byte b) {
        this.a = b;
        this.b = f0aVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        f0a f0aVar = this.b;
        switch (b) {
            case 0:
                f0aVar.K0 = null;
                break;
            default:
                f0aVar.dismiss();
                break;
        }
    }
}
