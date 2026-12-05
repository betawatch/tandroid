// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ov2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv2 b;
    public final /* synthetic */ TLRPC.User c;

    public /* synthetic */ ov2(yv2 yv2Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = yv2Var;
        this.c = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        byte b = this.a;
        TLRPC.User user = this.c;
        yv2 yv2Var = this.b;
        switch (b) {
            case 0:
                if (user != null && yv2Var.N == null && yv2Var.O == null) {
                    if (user.phone == null && (str = yv2Var.M) != null) {
                        user.phone = nd8.i(str, false);
                    }
                    yv2Var.b.setText(user.first_name);
                    cw3 cw3Var = yv2Var.b.d;
                    cw3Var.setSelection(cw3Var.length());
                    yv2Var.c.setText(user.last_name);
                }
                TLRPC.UserFull Y1 = yv2Var.getMessagesController().Y1(yv2Var.I);
                if (Y1 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities = Y1.note;
                    dw3 dw3Var = yv2Var.d;
                    if (tL_textWithEntities != null) {
                        dw3Var.setText(tL_textWithEntities);
                    } else {
                        dw3Var.setText("");
                    }
                }
                if (yv2Var.K) {
                    yv2Var.d.d.requestFocus();
                    pl.G3(yv2Var.d.d);
                    break;
                }
                break;
            default:
                yv2Var.d0(user);
                break;
        }
    }
}
