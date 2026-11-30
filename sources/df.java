// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class df implements DialogInterface.OnShowListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ij b;

    public /* synthetic */ df(ij ijVar, byte b) {
        this.a = b;
        this.b = ijVar;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        ij ijVar = this.b;
        switch (b) {
            case 0:
                ijVar.requestFocus();
                hl.F3(ijVar);
                break;
            case 1:
                ijVar.requestFocus();
                hl.F3(ijVar);
                break;
            default:
                hl.d3(new c1(ijVar, (byte) 10));
                break;
        }
    }
}
