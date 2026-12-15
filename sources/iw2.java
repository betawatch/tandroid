// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
                        user.phone = sf8.i(str, false);
                    }
                    tw2Var.b.setText(user.first_name);
                    ww3 ww3Var = tw2Var.b.d;
                    ww3Var.setSelection(ww3Var.length());
                    tw2Var.c.setText(user.last_name);
                }
                TLRPC.UserFull Y1 = tw2Var.getMessagesController().Y1(tw2Var.I);
                if (Y1 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities = Y1.note;
                    xw3 xw3Var = tw2Var.d;
                    if (tL_textWithEntities != null) {
                        xw3Var.setText(tL_textWithEntities);
                    } else {
                        xw3Var.setText("");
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
