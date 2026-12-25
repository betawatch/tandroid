// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class py2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zy2 b;
    public final /* synthetic */ TLRPC.User c;

    public /* synthetic */ py2(zy2 zy2Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = zy2Var;
        this.c = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        byte b = this.a;
        TLRPC.User user = this.c;
        zy2 zy2Var = this.b;
        switch (b) {
            case 0:
                if (user != null && zy2Var.Q == null && zy2Var.R == null) {
                    if (user.phone == null && (str = zy2Var.P) != null) {
                        user.phone = an8.i(str, false);
                    }
                    zy2Var.b.setText(user.first_name);
                    s04 s04Var = zy2Var.b.d;
                    s04Var.setSelection(s04Var.length());
                    zy2Var.c.setText(user.last_name);
                }
                TLRPC.UserFull c2 = zy2Var.getMessagesController().c2(zy2Var.L);
                if (c2 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities = c2.note;
                    t04 t04Var = zy2Var.d;
                    if (tL_textWithEntities != null) {
                        t04Var.setText(tL_textWithEntities);
                    } else {
                        t04Var.setText("");
                    }
                }
                if (zy2Var.N) {
                    zy2Var.d.d.requestFocus();
                    cn.I3(zy2Var.d.d);
                    break;
                }
                break;
            default:
                zy2Var.k0(user);
                break;
        }
    }
}
