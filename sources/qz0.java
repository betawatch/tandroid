// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qz0 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ yvc b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ qz0(yvc yvcVar, boolean[] zArr) {
        this.b = yvcVar;
        this.c = zArr;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        yvc yvcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    yvcVar.a(Boolean.FALSE);
                    zArr[0] = true;
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    yvcVar.a(Boolean.FALSE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ qz0(boolean[] zArr, yvc yvcVar) {
        this.c = zArr;
        this.b = yvcVar;
    }
}
