// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ry2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bz2 b;
    public final /* synthetic */ TLRPC.User c;

    public /* synthetic */ ry2(bz2 bz2Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = bz2Var;
        this.c = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        byte b = this.a;
        TLRPC.User user = this.c;
        bz2 bz2Var = this.b;
        switch (b) {
            case 0:
                if (user != null && bz2Var.Q == null && bz2Var.R == null) {
                    if (user.phone == null && (str = bz2Var.P) != null) {
                        user.phone = ao8.i(str, false);
                    }
                    bz2Var.b.setText(user.first_name);
                    u04 u04Var = bz2Var.b.d;
                    u04Var.setSelection(u04Var.length());
                    bz2Var.c.setText(user.last_name);
                }
                TLRPC.UserFull b2 = bz2Var.getMessagesController().b2(bz2Var.L);
                if (b2 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities = b2.note;
                    v04 v04Var = bz2Var.d;
                    if (tL_textWithEntities != null) {
                        v04Var.setText(tL_textWithEntities);
                    } else {
                        v04Var.setText("");
                    }
                }
                if (bz2Var.N) {
                    bz2Var.d.d.requestFocus();
                    cn.I3(bz2Var.d.d);
                    break;
                }
                break;
            default:
                bz2Var.k0(user);
                break;
        }
    }
}
