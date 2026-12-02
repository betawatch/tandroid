// default package

import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class so4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cp4 b;

    public /* synthetic */ so4(cp4 cp4Var, byte b) {
        this.a = b;
        this.b = cp4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        cp4 cp4Var = this.b;
        switch (b) {
            case 0:
                cp4Var.f();
                break;
            case 1:
                cp4Var.f();
                break;
            default:
                cp4Var.f();
                break;
        }
    }
}
