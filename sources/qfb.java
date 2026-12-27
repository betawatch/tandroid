// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qfb implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jhe b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ qfb(byte b, jhe jheVar, boolean[] zArr) {
        this.a = b;
        this.b = jheVar;
        this.c = zArr;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        jhe jheVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    jheVar.a(0L, Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                if (!zArr[0]) {
                    jheVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    jheVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
        }
    }
}
