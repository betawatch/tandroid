// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sx5 implements k8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dy5 b;

    public /* synthetic */ sx5(dy5 dy5Var, byte b) {
        this.a = b;
        this.b = dy5Var;
    }

    @Override // k8
    public final void j(KeyEvent keyEvent) {
        xx5 xx5Var;
        xx5 xx5Var2;
        byte b = this.a;
        dy5 dy5Var = this.b;
        switch (b) {
            case 0:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (xx5Var = dy5Var.m) != null && xx5Var.isShowing()) {
                    dy5Var.v();
                    break;
                }
                break;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (xx5Var2 = dy5Var.m) != null && xx5Var2.isShowing()) {
                    dy5Var.v();
                    break;
                }
                break;
        }
    }
}
