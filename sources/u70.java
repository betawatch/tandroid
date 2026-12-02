// default package

import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u70 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mo8 b;

    public /* synthetic */ u70(mo8 mo8Var, byte b) {
        this.a = b;
        this.b = mo8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        mo8 mo8Var = this.b;
        switch (b) {
            case 0:
                mo8Var.b(true);
                break;
            case 1:
                mo8Var.b(true);
                break;
            case 2:
                mo8Var.b(true);
                break;
            default:
                mo8Var.b(true);
                break;
        }
    }
}
