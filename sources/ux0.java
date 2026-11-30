// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ux0 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ngc b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ ux0(ngc ngcVar, boolean[] zArr) {
        this.b = ngcVar;
        this.c = zArr;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        ngc ngcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    ngcVar.a(Boolean.FALSE);
                    zArr[0] = true;
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    ngcVar.a(Boolean.FALSE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ux0(boolean[] zArr, ngc ngcVar) {
        this.c = zArr;
        this.b = ngcVar;
    }
}
