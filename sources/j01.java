// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class j01 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ qhe b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ j01(qhe qheVar, boolean[] zArr) {
        this.b = qheVar;
        this.c = zArr;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        qhe qheVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    qheVar.a(Boolean.FALSE);
                    zArr[0] = true;
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    qheVar.a(Boolean.FALSE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ j01(boolean[] zArr, qhe qheVar) {
        this.c = zArr;
        this.b = qheVar;
    }
}
