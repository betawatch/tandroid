// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cz0 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ glc b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ cz0(glc glcVar, boolean[] zArr) {
        this.b = glcVar;
        this.c = zArr;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        glc glcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    glcVar.a(Boolean.FALSE);
                    zArr[0] = true;
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    glcVar.a(Boolean.FALSE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ cz0(boolean[] zArr, glc glcVar) {
        this.c = zArr;
        this.b = glcVar;
    }
}
