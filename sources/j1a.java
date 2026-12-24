// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j1a implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y1a b;

    public /* synthetic */ j1a(y1a y1aVar, byte b) {
        this.a = b;
        this.b = y1aVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        y1a y1aVar = this.b;
        switch (b) {
            case 0:
                y1aVar.K0 = null;
                break;
            default:
                y1aVar.dismiss();
                break;
        }
    }
}
