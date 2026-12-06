// default package

import android.app.Dialog;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PrivacySettingsActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class nu8 implements td {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PrivacySettingsActivity b;

    public /* synthetic */ nu8(PrivacySettingsActivity privacySettingsActivity, byte b) {
        this.a = b;
        this.b = privacySettingsActivity;
    }

    public final void a() {
        int i;
        byte b = this.a;
        PrivacySettingsActivity privacySettingsActivity = this.b;
        switch (b) {
            case 2:
                ou8 ou8Var = privacySettingsActivity.a;
                if (ou8Var != null && (i = privacySettingsActivity.s) >= 0) {
                    ou8Var.g(i);
                    break;
                }
                break;
            default:
                privacySettingsActivity.D0();
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // td
    public final void r(wd wdVar, int i) {
        String M0;
        byte b = this.a;
        Object[] objArr = 0;
        PrivacySettingsActivity privacySettingsActivity = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                privacySettingsActivity.getClass();
                try {
                    Dialog dialog = privacySettingsActivity.visibleDialog;
                    if (dialog != null) {
                        dialog.dismiss();
                    }
                } catch (Exception e) {
                    if4.g(e, true);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(privacySettingsActivity.getParentActivity());
                String M02 = fg6.M0(2131746471, "PrivacyPaymentsClearAlertTitle");
                wd wdVar2 = alertDialog$Builder.a;
                wdVar2.S = M02;
                wdVar2.U = fg6.M0(2131746473, "PrivacyPaymentsClearAlert");
                alertDialog$Builder.j(fg6.M0(2131752057, "ClearButton"), new nu8(privacySettingsActivity, b2));
                alertDialog$Builder.g(fg6.M0(2131752563, "Cancel"), null);
                privacySettingsActivity.showDialog(wdVar2);
                privacySettingsActivity.showDialog(wdVar2);
                TextView textView = (TextView) wdVar2.f(-1);
                if (textView != null) {
                    qwb.X(textView, svb.q7, null);
                    break;
                }
                break;
            case 1:
                privacySettingsActivity.getClass();
                TLRPC.TL_payments_clearSavedInfo tL_payments_clearSavedInfo = new TLRPC.TL_payments_clearSavedInfo();
                boolean[] zArr = privacySettingsActivity.a0;
                tL_payments_clearSavedInfo.credentials = zArr[1];
                tL_payments_clearSavedInfo.info = zArr[0];
                privacySettingsActivity.getUserConfig().y = null;
                privacySettingsActivity.getUserConfig().u(false);
                privacySettingsActivity.getConnectionsManager().sendRequest(tL_payments_clearSavedInfo, new sg2(objArr == true ? 1 : 0));
                if (zArr[0]) {
                    M0 = zArr[1] ? fg6.M0(2131746469, "PrivacyPaymentsPaymentShippingCleared") : fg6.M0(2131746468, "PrivacyPaymentsShippingInfoCleared");
                } else if (zArr[1]) {
                    M0 = fg6.M0(2131746470, "PrivacyPaymentsPaymentInfoCleared");
                }
                h41.b0(privacySettingsActivity).Q(R.raw.chats_infotip, 36, M0).j();
                break;
            case 2:
            case 3:
            default:
                wd o = new AlertDialog$Builder(3, null, privacySettingsActivity.getParentActivity()).o();
                privacySettingsActivity.c = o;
                o.j0 = false;
                if (privacySettingsActivity.T != privacySettingsActivity.U) {
                    uic userConfig = privacySettingsActivity.getUserConfig();
                    boolean z = privacySettingsActivity.U;
                    userConfig.V = z;
                    privacySettingsActivity.T = z;
                    privacySettingsActivity.getUserConfig().u(false);
                }
                nx2 contactsController = privacySettingsActivity.getContactsController();
                mu8 mu8Var = new mu8(privacySettingsActivity, b2);
                contactsController.K();
                TLRPC.TL_contacts_deleteContacts tL_contacts_deleteContacts = new TLRPC.TL_contacts_deleteContacts();
                int size = contactsController.f0.size();
                for (int i2 = 0; i2 < size; i2++) {
                    tL_contacts_deleteContacts.id.add(contactsController.getMessagesController().o1(((TLRPC.TL_contact) contactsController.f0.get(i2)).user_id));
                }
                contactsController.getConnectionsManager().sendRequest(tL_contacts_deleteContacts, new dm(contactsController, mu8Var, (byte) 26));
                break;
            case 4:
                privacySettingsActivity.getClass();
                im6 im6Var = new im6();
                mu8 mu8Var2 = new mu8(privacySettingsActivity, (byte) 2);
                im6Var.G = (byte) 3;
                im6Var.a = 12;
                im6Var.e0 = mu8Var2;
                privacySettingsActivity.presentFragment(im6Var);
                break;
        }
    }
}
