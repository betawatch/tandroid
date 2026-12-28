// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jz0 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ d8f b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ jz0(d8f d8fVar, boolean[] zArr) {
        this.b = d8fVar;
        this.c = zArr;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        d8f d8fVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    d8fVar.a(Boolean.FALSE);
                    zArr[0] = true;
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    d8fVar.a(Boolean.FALSE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ jz0(boolean[] zArr, d8f d8fVar) {
        this.c = zArr;
        this.b = d8fVar;
    }
}
