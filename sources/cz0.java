// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class cz0 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ xkc b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ cz0(xkc xkcVar, boolean[] zArr) {
        this.b = xkcVar;
        this.c = zArr;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        xkc xkcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    xkcVar.a(Boolean.FALSE);
                    zArr[0] = true;
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    xkcVar.a(Boolean.FALSE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ cz0(boolean[] zArr, xkc xkcVar) {
        this.c = zArr;
        this.b = xkcVar;
    }
}
