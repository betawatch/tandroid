// default package

import android.app.Dialog;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PrivacySettingsActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mw8 implements vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PrivacySettingsActivity b;

    public /* synthetic */ mw8(PrivacySettingsActivity privacySettingsActivity, byte b) {
        this.a = b;
        this.b = privacySettingsActivity;
    }

    public final void a() {
        int i;
        byte b = this.a;
        PrivacySettingsActivity privacySettingsActivity = this.b;
        switch (b) {
            case 2:
                nw8 nw8Var = privacySettingsActivity.a;
                if (nw8Var != null && (i = privacySettingsActivity.s) >= 0) {
                    nw8Var.g(i);
                    break;
                }
                break;
            default:
                privacySettingsActivity.E0();
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vd
    public final void o(de deVar, int i) {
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
                    cg4.g(e, true);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(privacySettingsActivity.getParentActivity());
                String M02 = ii6.M0(2131746438, "PrivacyPaymentsClearAlertTitle");
                de deVar2 = alertDialog$Builder.a;
                deVar2.S = M02;
                deVar2.U = ii6.M0(2131746440, "PrivacyPaymentsClearAlert");
                alertDialog$Builder.j(ii6.M0(2131752058, "ClearButton"), new mw8(privacySettingsActivity, b2));
                alertDialog$Builder.g(ii6.M0(2131752564, "Cancel"), null);
                privacySettingsActivity.showDialog(deVar2);
                privacySettingsActivity.showDialog(deVar2);
                TextView textView = (TextView) deVar2.d(-1);
                if (textView != null) {
                    gzb.X(textView, eyb.k7, null);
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
                privacySettingsActivity.getConnectionsManager().sendRequest(tL_payments_clearSavedInfo, new eh2(objArr == true ? 1 : 0));
                if (zArr[0]) {
                    M0 = zArr[1] ? ii6.M0(2131746436, "PrivacyPaymentsPaymentShippingCleared") : ii6.M0(2131746435, "PrivacyPaymentsShippingInfoCleared");
                } else if (zArr[1]) {
                    M0 = ii6.M0(2131746437, "PrivacyPaymentsPaymentInfoCleared");
                }
                m41.b0(privacySettingsActivity).Q(R.raw.chats_infotip, 36, M0).j();
                break;
            case 2:
            case 3:
            default:
                de o = new AlertDialog$Builder(3, null, privacySettingsActivity.getParentActivity()).o();
                privacySettingsActivity.c = o;
                o.j0 = false;
                if (privacySettingsActivity.T != privacySettingsActivity.U) {
                    glc userConfig = privacySettingsActivity.getUserConfig();
                    boolean z = privacySettingsActivity.U;
                    userConfig.V = z;
                    privacySettingsActivity.T = z;
                    privacySettingsActivity.getUserConfig().u(false);
                }
                by2 contactsController = privacySettingsActivity.getContactsController();
                lw8 lw8Var = new lw8(privacySettingsActivity, b2);
                contactsController.K();
                TLRPC.TL_contacts_deleteContacts tL_contacts_deleteContacts = new TLRPC.TL_contacts_deleteContacts();
                int size = contactsController.f0.size();
                for (int i2 = 0; i2 < size; i2++) {
                    tL_contacts_deleteContacts.id.add(contactsController.getMessagesController().o1(((TLRPC.TL_contact) contactsController.f0.get(i2)).user_id));
                }
                contactsController.getConnectionsManager().sendRequest(tL_contacts_deleteContacts, new km(contactsController, lw8Var, (byte) 26));
                break;
            case 4:
                privacySettingsActivity.getClass();
                lo6 lo6Var = new lo6();
                lw8 lw8Var2 = new lw8(privacySettingsActivity, (byte) 2);
                lo6Var.G = (byte) 3;
                lo6Var.a = 12;
                lo6Var.g0 = lw8Var2;
                privacySettingsActivity.presentFragment(lo6Var);
                break;
        }
    }
}
