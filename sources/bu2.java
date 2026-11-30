// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bu2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lu2 b;
    public final /* synthetic */ TLRPC.User c;

    public /* synthetic */ bu2(lu2 lu2Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = lu2Var;
        this.c = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        byte b = this.a;
        TLRPC.User user = this.c;
        lu2 lu2Var = this.b;
        switch (b) {
            case 0:
                if (user != null && lu2Var.N == null && lu2Var.O == null) {
                    if (user.phone == null && (str = lu2Var.M) != null) {
                        user.phone = d98.h(str, false);
                    }
                    lu2Var.b.setText(user.first_name);
                    iu3 iu3Var = lu2Var.b.d;
                    iu3Var.setSelection(iu3Var.length());
                    lu2Var.c.setText(user.last_name);
                }
                TLRPC.UserFull Y1 = lu2Var.getMessagesController().Y1(lu2Var.I);
                if (Y1 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities = Y1.note;
                    ju3 ju3Var = lu2Var.d;
                    if (tL_textWithEntities != null) {
                        ju3Var.setText(tL_textWithEntities);
                    } else {
                        ju3Var.setText("");
                    }
                }
                if (lu2Var.K) {
                    lu2Var.d.d.requestFocus();
                    gl.F3(lu2Var.d.d);
                    break;
                }
                break;
            default:
                lu2Var.b0(user);
                break;
        }
    }
}
