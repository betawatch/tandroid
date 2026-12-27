// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class reb implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xfe b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ reb(byte b, xfe xfeVar, boolean[] zArr) {
        this.a = b;
        this.b = xfeVar;
        this.c = zArr;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        xfe xfeVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    xfeVar.a(0L, Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                if (!zArr[0]) {
                    xfeVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    xfeVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
        }
    }
}
