// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class uv2 extends d6 {
    public final /* synthetic */ yv2 a;

    public uv2(yv2 yv2Var) {
        this.a = yv2Var;
    }

    @Override // d6
    public final void b(int i) {
        int i2;
        int i3;
        yv2 yv2Var = this.a;
        if (i == -1) {
            yv2Var.finishFragment();
            return;
        }
        if (i != 1 || yv2Var.b.getText().length() == 0) {
            return;
        }
        TLRPC.User X1 = yv2Var.getMessagesController().X1(Long.valueOf(yv2Var.I));
        TLRPC.UserFull Y1 = yv2Var.getMessagesController().Y1(yv2Var.I);
        X1.first_name = yv2Var.b.getText().toString();
        X1.last_name = yv2Var.c.getText().toString();
        X1.contact = true;
        TLRPC.TL_textWithEntities textWithEntities = yv2Var.d.getTextWithEntities();
        yv2Var.getMessagesController().h4(X1, false, false);
        ix2 contactsController = yv2Var.getContactsController();
        boolean z = yv2Var.L && yv2Var.Y;
        contactsController.getClass();
        TLRPC.TL_contacts_addContact tL_contacts_addContact = new TLRPC.TL_contacts_addContact();
        tL_contacts_addContact.id = contactsController.getMessagesController().q1(X1);
        tL_contacts_addContact.first_name = X1.first_name;
        tL_contacts_addContact.last_name = X1.last_name;
        String str = X1.phone;
        tL_contacts_addContact.phone = str;
        tL_contacts_addContact.add_phone_privacy_exception = z;
        if (str == null) {
            tL_contacts_addContact.phone = "";
        } else if (str.length() > 0 && !tL_contacts_addContact.phone.startsWith("+")) {
            tL_contacts_addContact.phone = "+" + tL_contacts_addContact.phone;
        }
        if (textWithEntities != null) {
            tL_contacts_addContact.flags |= 2;
            tL_contacts_addContact.note = textWithEntities;
        }
        contactsController.getConnectionsManager().sendRequest(tL_contacts_addContact, new xl(contactsController, X1, (byte) 27), 6);
        i2 = ((e) yv2Var).currentAccount;
        yg7.s1(i2).X3.edit().putInt("dialog_bar_vis3" + yv2Var.I, 3).commit();
        yv2Var.getNotificationCenter().k(2, 1);
        yv2Var.getNotificationCenter().k(ds7.Q0, Long.valueOf(yv2Var.I));
        if (Y1 != null) {
            if (textWithEntities == null || textWithEntities.text.length() <= 0) {
                Y1.flags2 &= -4194305;
                Y1.note = null;
            } else {
                Y1.flags2 |= TLObject.FLAG_22;
                Y1.note = textWithEntities;
            }
            i3 = ((e) yv2Var).currentAccount;
            oj7.a0(i3).l2(Y1, true);
            yv2Var.getNotificationCenter().k(ds7.E0, Long.valueOf(Y1.id), Y1);
        }
        yv2Var.finishFragment();
        xv2 xv2Var = yv2Var.P;
        if (xv2Var != null) {
            xv2Var.a();
        }
    }
}
