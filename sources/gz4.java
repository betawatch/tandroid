// default package

import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gz4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iz4 b;

    public /* synthetic */ gz4(iz4 iz4Var, byte b) {
        this.a = b;
        this.b = iz4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        iz4 iz4Var = this.b;
        switch (b) {
            case 0:
                iz4Var.c(null);
                break;
            default:
                iz4Var.d();
                break;
        }
    }
}
