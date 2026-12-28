// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class g4b implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w7f b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ g4b(byte b, w7f w7fVar, boolean[] zArr) {
        this.a = b;
        this.b = w7fVar;
        this.c = zArr;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        w7f w7fVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    w7fVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
            case 1:
                if (!zArr[0]) {
                    w7fVar.a(0L, Boolean.FALSE);
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    w7fVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
        }
    }
}
