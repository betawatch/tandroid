// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b0b implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ggc b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ b0b(byte b, ggc ggcVar, boolean[] zArr) {
        this.a = b;
        this.b = ggcVar;
        this.c = zArr;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        ggc ggcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    ggcVar.a(0L, Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                if (!zArr[0]) {
                    ggcVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    ggcVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
        }
    }
}
