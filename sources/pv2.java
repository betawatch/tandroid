// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pv2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv2 b;
    public final /* synthetic */ TLRPC.User c;

    public /* synthetic */ pv2(zv2 zv2Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = zv2Var;
        this.c = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        byte b = this.a;
        TLRPC.User user = this.c;
        zv2 zv2Var = this.b;
        switch (b) {
            case 0:
                if (user != null && zv2Var.N == null && zv2Var.O == null) {
                    if (user.phone == null && (str = zv2Var.M) != null) {
                        user.phone = fc8.i(str, false);
                    }
                    zv2Var.b.setText(user.first_name);
                    bw3 bw3Var = zv2Var.b.d;
                    bw3Var.setSelection(bw3Var.length());
                    zv2Var.c.setText(user.last_name);
                }
                TLRPC.UserFull Y1 = zv2Var.getMessagesController().Y1(zv2Var.I);
                if (Y1 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities = Y1.note;
                    cw3 cw3Var = zv2Var.d;
                    if (tL_textWithEntities != null) {
                        cw3Var.setText(tL_textWithEntities);
                    } else {
                        cw3Var.setText("");
                    }
                }
                if (zv2Var.K) {
                    zv2Var.d.d.requestFocus();
                    pl.G3(zv2Var.d.d);
                    break;
                }
                break;
            default:
                zv2Var.d0(user);
                break;
        }
    }
}
