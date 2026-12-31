// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ju2 extends e6 {
    public final /* synthetic */ nu2 a;

    public ju2(nu2 nu2Var) {
        this.a = nu2Var;
    }

    @Override // e6
    public final void b(int i) {
        int i2;
        int i3;
        nu2 nu2Var = this.a;
        if (i == -1) {
            nu2Var.finishFragment();
            return;
        }
        if (i != 1 || nu2Var.b.getText().length() == 0) {
            return;
        }
        s8d b2 = nu2Var.getMessagesController().b2(Long.valueOf(nu2Var.L));
        t8d c2 = nu2Var.getMessagesController().c2(nu2Var.L);
        b2.first_name = nu2Var.b.getText().toString();
        b2.last_name = nu2Var.c.getText().toString();
        b2.contact = true;
        TLRPC.TL_textWithEntities textWithEntities = nu2Var.d.getTextWithEntities();
        nu2Var.getMessagesController().n4(b2, false, false);
        uv2 contactsController = nu2Var.getContactsController();
        boolean z = nu2Var.O && nu2Var.b0;
        contactsController.getClass();
        w4e w4eVar = new w4e();
        w4eVar.id = contactsController.getMessagesController().u1(b2);
        w4eVar.first_name = b2.first_name;
        w4eVar.last_name = b2.last_name;
        String str = b2.phone;
        w4eVar.phone = str;
        w4eVar.add_phone_privacy_exception = z;
        if (str == null) {
            w4eVar.phone = "";
        } else if (str.length() > 0 && !w4eVar.phone.startsWith("+")) {
            w4eVar.phone = "+" + w4eVar.phone;
        }
        if (textWithEntities != null) {
            w4eVar.note = textWithEntities;
        }
        contactsController.getConnectionsManager().sendRequest(w4eVar, new ym(contactsController, b2, (byte) 27), 6);
        i2 = ((e) nu2Var).currentAccount;
        gg7.w1(i2).c4.edit().putInt("dialog_bar_vis3" + nu2Var.L, 3).commit();
        nu2Var.getNotificationCenter().k(2, 1);
        nu2Var.getNotificationCenter().k(ws7.S0, Long.valueOf(nu2Var.L));
        if (c2 != null) {
            if (textWithEntities == null || textWithEntities.text.length() <= 0) {
                c2.flags2 &= -4194305;
                c2.note = null;
            } else {
                c2.flags2 |= TLObject.FLAG_22;
                c2.note = textWithEntities;
            }
            i3 = ((e) nu2Var).currentAccount;
            wi7.c0(i3).r2(c2, true);
            nu2Var.getNotificationCenter().k(ws7.G0, Long.valueOf(c2.id), c2);
        }
        nu2Var.finishFragment();
        mu2 mu2Var = nu2Var.S;
        if (mu2Var != null) {
            mu2Var.b();
        }
    }
}
