// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iw2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tw2 b;
    public final /* synthetic */ TLRPC.User c;

    public /* synthetic */ iw2(tw2 tw2Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = tw2Var;
        this.c = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        byte b = this.a;
        TLRPC.User user = this.c;
        tw2 tw2Var = this.b;
        switch (b) {
            case 0:
                if (user != null && tw2Var.N == null && tw2Var.O == null) {
                    if (user.phone == null && (str = tw2Var.M) != null) {
                        user.phone = vf8.i(str, false);
                    }
                    tw2Var.b.setText(user.first_name);
                    yw3 yw3Var = tw2Var.b.d;
                    yw3Var.setSelection(yw3Var.length());
                    tw2Var.c.setText(user.last_name);
                }
                TLRPC.UserFull Y1 = tw2Var.getMessagesController().Y1(tw2Var.I);
                if (Y1 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities = Y1.note;
                    zw3 zw3Var = tw2Var.d;
                    if (tL_textWithEntities != null) {
                        zw3Var.setText(tL_textWithEntities);
                    } else {
                        zw3Var.setText("");
                    }
                }
                if (tw2Var.K) {
                    tw2Var.d.d.requestFocus();
                    bm.H3(tw2Var.d.d);
                    break;
                }
                break;
            default:
                tw2Var.e0(user);
                break;
        }
    }
}
