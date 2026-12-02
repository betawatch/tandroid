// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cf implements DialogInterface.OnShowListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hj b;

    public /* synthetic */ cf(hj hjVar, byte b) {
        this.a = b;
        this.b = hjVar;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        hj hjVar = this.b;
        switch (b) {
            case 0:
                hjVar.requestFocus();
                gl.F3(hjVar);
                break;
            case 1:
                hjVar.requestFocus();
                gl.F3(hjVar);
                break;
            default:
                gl.d3(new c1(hjVar, (byte) 10));
                break;
        }
    }
}
