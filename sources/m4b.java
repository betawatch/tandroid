// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class m4b implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qkc b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ m4b(byte b, qkc qkcVar, boolean[] zArr) {
        this.a = b;
        this.b = qkcVar;
        this.c = zArr;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        qkc qkcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    qkcVar.a(0L, Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                if (!zArr[0]) {
                    qkcVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    qkcVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
        }
    }
}
