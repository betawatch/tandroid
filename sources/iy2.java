// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iy2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sy2 b;
    public final /* synthetic */ TLRPC.User c;

    public /* synthetic */ iy2(sy2 sy2Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = sy2Var;
        this.c = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        byte b = this.a;
        TLRPC.User user = this.c;
        sy2 sy2Var = this.b;
        switch (b) {
            case 0:
                if (user != null && sy2Var.Q == null && sy2Var.R == null) {
                    if (user.phone == null && (str = sy2Var.P) != null) {
                        user.phone = wm8.i(str, false);
                    }
                    sy2Var.b.setText(user.first_name);
                    o04 o04Var = sy2Var.b.d;
                    o04Var.setSelection(o04Var.length());
                    sy2Var.c.setText(user.last_name);
                }
                TLRPC.UserFull c2 = sy2Var.getMessagesController().c2(sy2Var.L);
                if (c2 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities = c2.note;
                    p04 p04Var = sy2Var.d;
                    if (tL_textWithEntities != null) {
                        p04Var.setText(tL_textWithEntities);
                    } else {
                        p04Var.setText("");
                    }
                }
                if (sy2Var.N) {
                    sy2Var.d.d.requestFocus();
                    an.J3(sy2Var.d.d);
                    break;
                }
                break;
            default:
                sy2Var.l0(user);
                break;
        }
    }
}
