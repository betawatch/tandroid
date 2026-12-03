// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
