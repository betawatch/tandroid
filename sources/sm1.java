// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sm1 implements DialogInterface.OnShowListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;

    public /* synthetic */ sm1(bw1 bw1Var, byte b) {
        this.a = b;
        this.b = bw1Var;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                bw1Var.pc(false);
                break;
            default:
                bw1Var.pc(false);
                break;
        }
    }
}
