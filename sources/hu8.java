// default package

import android.app.Dialog;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PrivacySettingsActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hu8 implements nd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PrivacySettingsActivity b;

    public /* synthetic */ hu8(PrivacySettingsActivity privacySettingsActivity, byte b) {
        this.a = b;
        this.b = privacySettingsActivity;
    }

    public final void a() {
        int i;
        byte b = this.a;
        PrivacySettingsActivity privacySettingsActivity = this.b;
        switch (b) {
            case 2:
                iu8 iu8Var = privacySettingsActivity.a;
                if (iu8Var != null && (i = privacySettingsActivity.s) >= 0) {
                    iu8Var.g(i);
                    break;
                }
                break;
            default:
                privacySettingsActivity.D0();
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nd
    public final void n(qd qdVar, int i) {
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
                    ef4.g(e, true);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(privacySettingsActivity.getParentActivity());
                String M02 = ag6.M0(2131746470, "PrivacyPaymentsClearAlertTitle");
                qd qdVar2 = alertDialog$Builder.a;
                qdVar2.S = M02;
                qdVar2.U = ag6.M0(2131746472, "PrivacyPaymentsClearAlert");
                alertDialog$Builder.j(ag6.M0(2131752056, "ClearButton"), new hu8(privacySettingsActivity, b2));
                alertDialog$Builder.g(ag6.M0(2131752562, "Cancel"), null);
                privacySettingsActivity.showDialog(qdVar2);
                privacySettingsActivity.showDialog(qdVar2);
                TextView textView = (TextView) qdVar2.c(-1);
                if (textView != null) {
                    jwb.X(textView, lvb.q7, null);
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
                privacySettingsActivity.getConnectionsManager().sendRequest(tL_payments_clearSavedInfo, new ng2(objArr == true ? 1 : 0));
                if (zArr[0]) {
                    M0 = zArr[1] ? ag6.M0(2131746468, "PrivacyPaymentsPaymentShippingCleared") : ag6.M0(2131746467, "PrivacyPaymentsShippingInfoCleared");
                } else if (zArr[1]) {
                    M0 = ag6.M0(2131746469, "PrivacyPaymentsPaymentInfoCleared");
                }
                c41.b0(privacySettingsActivity).Q(R.raw.chats_infotip, 36, M0).j();
                break;
            case 2:
            case 3:
            default:
                qd o = new AlertDialog$Builder(3, null, privacySettingsActivity.getParentActivity()).o();
                privacySettingsActivity.c = o;
                o.j0 = false;
                if (privacySettingsActivity.T != privacySettingsActivity.U) {
                    nic userConfig = privacySettingsActivity.getUserConfig();
                    boolean z = privacySettingsActivity.U;
                    userConfig.V = z;
                    privacySettingsActivity.T = z;
                    privacySettingsActivity.getUserConfig().u(false);
                }
                ix2 contactsController = privacySettingsActivity.getContactsController();
                gu8 gu8Var = new gu8(privacySettingsActivity, b2);
                contactsController.K();
                TLRPC.TL_contacts_deleteContacts tL_contacts_deleteContacts = new TLRPC.TL_contacts_deleteContacts();
                int size = contactsController.f0.size();
                for (int i2 = 0; i2 < size; i2++) {
                    tL_contacts_deleteContacts.id.add(contactsController.getMessagesController().o1(((TLRPC.TL_contact) contactsController.f0.get(i2)).user_id));
                }
                contactsController.getConnectionsManager().sendRequest(tL_contacts_deleteContacts, new yl(contactsController, gu8Var, (byte) 26));
                break;
            case 4:
                privacySettingsActivity.getClass();
                dm6 dm6Var = new dm6();
                gu8 gu8Var2 = new gu8(privacySettingsActivity, (byte) 2);
                dm6Var.G = (byte) 3;
                dm6Var.a = 12;
                dm6Var.e0 = gu8Var2;
                privacySettingsActivity.presentFragment(dm6Var);
                break;
        }
    }
}
