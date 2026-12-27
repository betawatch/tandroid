// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class oy2 extends d6 {
    public final /* synthetic */ sy2 a;

    public oy2(sy2 sy2Var) {
        this.a = sy2Var;
    }

    @Override // d6
    public final void b(int i) {
        int i2;
        int i3;
        sy2 sy2Var = this.a;
        if (i == -1) {
            sy2Var.finishFragment();
            return;
        }
        if (i != 1 || sy2Var.b.getText().length() == 0) {
            return;
        }
        TLRPC.User b2 = sy2Var.getMessagesController().b2(Long.valueOf(sy2Var.L));
        TLRPC.UserFull c2 = sy2Var.getMessagesController().c2(sy2Var.L);
        b2.first_name = sy2Var.b.getText().toString();
        b2.last_name = sy2Var.c.getText().toString();
        b2.contact = true;
        TLRPC.TL_textWithEntities textWithEntities = sy2Var.d.getTextWithEntities();
        sy2Var.getMessagesController().p4(b2, false, false);
        a03 contactsController = sy2Var.getContactsController();
        boolean z = sy2Var.O && sy2Var.b0;
        contactsController.getClass();
        ozc ozcVar = new ozc();
        ozcVar.id = contactsController.getMessagesController().u1(b2);
        ozcVar.first_name = b2.first_name;
        ozcVar.last_name = b2.last_name;
        String str = b2.phone;
        ozcVar.phone = str;
        ozcVar.add_phone_privacy_exception = z;
        if (str == null) {
            ozcVar.phone = "";
        } else if (str.length() > 0 && !ozcVar.phone.startsWith("+")) {
            ozcVar.phone = "+" + ozcVar.phone;
        }
        if (textWithEntities != null) {
            ozcVar.note = textWithEntities;
        }
        contactsController.getConnectionsManager().sendRequest(ozcVar, new jn(contactsController, b2, (byte) 27), 6);
        i2 = ((e) sy2Var).currentAccount;
        wp7.w1(i2).c4.edit().putInt("dialog_bar_vis3" + sy2Var.L, 3).commit();
        sy2Var.getNotificationCenter().k(2, 1);
        sy2Var.getNotificationCenter().k(q28.S0, Long.valueOf(sy2Var.L));
        if (c2 != null) {
            if (textWithEntities == null || textWithEntities.text.length() <= 0) {
                c2.flags2 &= -4194305;
                c2.note = null;
            } else {
                c2.flags2 |= TLObject.FLAG_22;
                c2.note = textWithEntities;
            }
            i3 = ((e) sy2Var).currentAccount;
            ms7.b0(i3).q2(c2, true);
            sy2Var.getNotificationCenter().k(q28.G0, Long.valueOf(c2.id), c2);
        }
        sy2Var.finishFragment();
        ry2 ry2Var = sy2Var.S;
        if (ry2Var != null) {
            ry2Var.b();
        }
    }
}
