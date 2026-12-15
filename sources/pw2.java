// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class pw2 extends d6 {
    public final /* synthetic */ tw2 a;

    public pw2(tw2 tw2Var) {
        this.a = tw2Var;
    }

    @Override // d6
    public final void b(int i) {
        int i2;
        int i3;
        tw2 tw2Var = this.a;
        if (i == -1) {
            tw2Var.finishFragment();
            return;
        }
        if (i != 1 || tw2Var.b.getText().length() == 0) {
            return;
        }
        TLRPC.User X1 = tw2Var.getMessagesController().X1(Long.valueOf(tw2Var.I));
        TLRPC.UserFull Y1 = tw2Var.getMessagesController().Y1(tw2Var.I);
        X1.first_name = tw2Var.b.getText().toString();
        X1.last_name = tw2Var.c.getText().toString();
        X1.contact = true;
        TLRPC.TL_textWithEntities textWithEntities = tw2Var.d.getTextWithEntities();
        tw2Var.getMessagesController().j4(X1, false, false);
        by2 contactsController = tw2Var.getContactsController();
        boolean z = tw2Var.L && tw2Var.Y;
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
        contactsController.getConnectionsManager().sendRequest(tL_contacts_addContact, new km(contactsController, X1, (byte) 27), 6);
        i2 = ((e) tw2Var).currentAccount;
        lj7.s1(i2).Z3.edit().putInt("dialog_bar_vis3" + tw2Var.I, 3).commit();
        tw2Var.getNotificationCenter().k(2, 1);
        tw2Var.getNotificationCenter().k(rv7.S0, Long.valueOf(tw2Var.I));
        if (Y1 != null) {
            if (textWithEntities == null || textWithEntities.text.length() <= 0) {
                Y1.flags2 &= -4194305;
                Y1.note = null;
            } else {
                Y1.flags2 |= TLObject.FLAG_22;
                Y1.note = textWithEntities;
            }
            i3 = ((e) tw2Var).currentAccount;
            zl7.a0(i3).p2(Y1, true);
            tw2Var.getNotificationCenter().k(rv7.G0, Long.valueOf(Y1.id), Y1);
        }
        tw2Var.finishFragment();
        sw2 sw2Var = tw2Var.P;
        if (sw2Var != null) {
            sw2Var.a();
        }
    }
}
