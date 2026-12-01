// default package

import android.app.Dialog;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PrivacySettingsActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class js8 implements ed {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PrivacySettingsActivity b;

    public /* synthetic */ js8(PrivacySettingsActivity privacySettingsActivity, byte b) {
        this.a = b;
        this.b = privacySettingsActivity;
    }

    public final void a() {
        int i;
        byte b = this.a;
        PrivacySettingsActivity privacySettingsActivity = this.b;
        switch (b) {
            case 2:
                ks8 ks8Var = privacySettingsActivity.a;
                if (ks8Var != null && (i = privacySettingsActivity.s) >= 0) {
                    ks8Var.g(i);
                    break;
                }
                break;
            default:
                privacySettingsActivity.D0();
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ed
    public final void r(hd hdVar, int i) {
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
                    zd4.g(e, true);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(privacySettingsActivity.getParentActivity());
                String M02 = ue6.M0(2131746513, "PrivacyPaymentsClearAlertTitle");
                hd hdVar2 = alertDialog$Builder.a;
                hdVar2.S = M02;
                hdVar2.U = ue6.M0(2131746515, "PrivacyPaymentsClearAlert");
                alertDialog$Builder.j(ue6.M0(2131752056, "ClearButton"), new js8(privacySettingsActivity, b2));
                alertDialog$Builder.g(ue6.M0(2131752562, "Cancel"), null);
                privacySettingsActivity.showDialog(hdVar2);
                privacySettingsActivity.showDialog(hdVar2);
                TextView textView = (TextView) hdVar2.c(-1);
                if (textView != null) {
                    cub.X(textView, etb.q7, null);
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
                privacySettingsActivity.getConnectionsManager().sendRequest(tL_payments_clearSavedInfo, new ag2(objArr == true ? 1 : 0));
                if (zArr[0]) {
                    M0 = zArr[1] ? ue6.M0(2131746511, "PrivacyPaymentsPaymentShippingCleared") : ue6.M0(2131746510, "PrivacyPaymentsShippingInfoCleared");
                } else if (zArr[1]) {
                    M0 = ue6.M0(2131746512, "PrivacyPaymentsPaymentInfoCleared");
                }
                p31.b0(privacySettingsActivity).Q(R.raw.chats_infotip, 36, M0).j();
                break;
            case 2:
            case 3:
            default:
                hd o = new AlertDialog$Builder(3, null, privacySettingsActivity.getParentActivity()).o();
                privacySettingsActivity.c = o;
                o.j0 = false;
                if (privacySettingsActivity.T != privacySettingsActivity.U) {
                    dgc userConfig = privacySettingsActivity.getUserConfig();
                    boolean z = privacySettingsActivity.U;
                    userConfig.V = z;
                    privacySettingsActivity.T = z;
                    privacySettingsActivity.getUserConfig().u(false);
                }
                pw2 contactsController = privacySettingsActivity.getContactsController();
                hs8 hs8Var = new hs8(privacySettingsActivity, b2);
                contactsController.K();
                TLRPC.TL_contacts_deleteContacts tL_contacts_deleteContacts = new TLRPC.TL_contacts_deleteContacts();
                int size = contactsController.f0.size();
                for (int i2 = 0; i2 < size; i2++) {
                    tL_contacts_deleteContacts.id.add(contactsController.getMessagesController().o1(((TLRPC.TL_contact) contactsController.f0.get(i2)).user_id));
                }
                contactsController.getConnectionsManager().sendRequest(tL_contacts_deleteContacts, new pl(contactsController, hs8Var, (byte) 26));
                break;
            case 4:
                privacySettingsActivity.getClass();
                xk6 xk6Var = new xk6();
                hs8 hs8Var2 = new hs8(privacySettingsActivity, (byte) 2);
                xk6Var.G = (byte) 3;
                xk6Var.a = 12;
                xk6Var.e0 = hs8Var2;
                privacySettingsActivity.presentFragment(xk6Var);
                break;
        }
    }
}
