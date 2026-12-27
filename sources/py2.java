// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class py2 extends d6 {
    public final /* synthetic */ ty2 a;

    public py2(ty2 ty2Var) {
        this.a = ty2Var;
    }

    @Override // d6
    public final void b(int i) {
        int i2;
        int i3;
        ty2 ty2Var = this.a;
        if (i == -1) {
            ty2Var.finishFragment();
            return;
        }
        if (i != 1 || ty2Var.b.getText().length() == 0) {
            return;
        }
        TLRPC.User b2 = ty2Var.getMessagesController().b2(Long.valueOf(ty2Var.L));
        TLRPC.UserFull c2 = ty2Var.getMessagesController().c2(ty2Var.L);
        b2.first_name = ty2Var.b.getText().toString();
        b2.last_name = ty2Var.c.getText().toString();
        b2.contact = true;
        TLRPC.TL_textWithEntities textWithEntities = ty2Var.d.getTextWithEntities();
        ty2Var.getMessagesController().p4(b2, false, false);
        b03 contactsController = ty2Var.getContactsController();
        boolean z = ty2Var.O && ty2Var.b0;
        contactsController.getClass();
        w0d w0dVar = new w0d();
        w0dVar.id = contactsController.getMessagesController().u1(b2);
        w0dVar.first_name = b2.first_name;
        w0dVar.last_name = b2.last_name;
        String str = b2.phone;
        w0dVar.phone = str;
        w0dVar.add_phone_privacy_exception = z;
        if (str == null) {
            w0dVar.phone = "";
        } else if (str.length() > 0 && !w0dVar.phone.startsWith("+")) {
            w0dVar.phone = "+" + w0dVar.phone;
        }
        if (textWithEntities != null) {
            w0dVar.note = textWithEntities;
        }
        contactsController.getConnectionsManager().sendRequest(w0dVar, new jn(contactsController, b2, (byte) 27), 6);
        i2 = ((e) ty2Var).currentAccount;
        kq7.w1(i2).c4.edit().putInt("dialog_bar_vis3" + ty2Var.L, 3).commit();
        ty2Var.getNotificationCenter().k(2, 1);
        ty2Var.getNotificationCenter().k(e38.S0, Long.valueOf(ty2Var.L));
        if (c2 != null) {
            if (textWithEntities == null || textWithEntities.text.length() <= 0) {
                c2.flags2 &= -4194305;
                c2.note = null;
            } else {
                c2.flags2 |= TLObject.FLAG_22;
                c2.note = textWithEntities;
            }
            i3 = ((e) ty2Var).currentAccount;
            at7.b0(i3).q2(c2, true);
            ty2Var.getNotificationCenter().k(e38.G0, Long.valueOf(c2.id), c2);
        }
        ty2Var.finishFragment();
        sy2 sy2Var = ty2Var.S;
        if (sy2Var != null) {
            sy2Var.b();
        }
    }
}
