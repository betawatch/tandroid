// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jy2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ty2 b;
    public final /* synthetic */ TLRPC.User c;

    public /* synthetic */ jy2(ty2 ty2Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = ty2Var;
        this.c = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        byte b = this.a;
        TLRPC.User user = this.c;
        ty2 ty2Var = this.b;
        switch (b) {
            case 0:
                if (user != null && ty2Var.Q == null && ty2Var.R == null) {
                    if (user.phone == null && (str = ty2Var.P) != null) {
                        user.phone = wn8.i(str, false);
                    }
                    ty2Var.b.setText(user.first_name);
                    p04 p04Var = ty2Var.b.d;
                    p04Var.setSelection(p04Var.length());
                    ty2Var.c.setText(user.last_name);
                }
                TLRPC.UserFull c2 = ty2Var.getMessagesController().c2(ty2Var.L);
                if (c2 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities = c2.note;
                    q04 q04Var = ty2Var.d;
                    if (tL_textWithEntities != null) {
                        q04Var.setText(tL_textWithEntities);
                    } else {
                        q04Var.setText("");
                    }
                }
                if (ty2Var.N) {
                    ty2Var.d.d.requestFocus();
                    an.J3(ty2Var.d.d);
                    break;
                }
                break;
            default:
                ty2Var.l0(user);
                break;
        }
    }
}
