// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
