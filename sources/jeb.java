// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jeb implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qfb b;

    public /* synthetic */ jeb(qfb qfbVar, byte b) {
        this.a = b;
        this.b = qfbVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        qfb qfbVar = this.b;
        switch (b) {
            case 0:
                qfbVar.Y0.x(3, false);
                qfbVar.r0 = null;
                break;
            default:
                ffb ffbVar = qfbVar.Y0;
                if (ffbVar != null) {
                    ffbVar.x(4, false);
                    break;
                }
                break;
        }
    }
}
