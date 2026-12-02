// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rx5 implements k8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cy5 b;

    public /* synthetic */ rx5(cy5 cy5Var, byte b) {
        this.a = b;
        this.b = cy5Var;
    }

    @Override // k8
    public final void j(KeyEvent keyEvent) {
        wx5 wx5Var;
        wx5 wx5Var2;
        byte b = this.a;
        cy5 cy5Var = this.b;
        switch (b) {
            case 0:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (wx5Var = cy5Var.m) != null && wx5Var.isShowing()) {
                    cy5Var.v();
                    break;
                }
                break;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (wx5Var2 = cy5Var.m) != null && wx5Var2.isShowing()) {
                    cy5Var.v();
                    break;
                }
                break;
        }
    }
}
