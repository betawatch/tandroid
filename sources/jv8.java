// default package

import android.app.Dialog;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PrivacySettingsActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jv8 implements ud {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PrivacySettingsActivity b;

    public /* synthetic */ jv8(PrivacySettingsActivity privacySettingsActivity, byte b) {
        this.a = b;
        this.b = privacySettingsActivity;
    }

    public final void a() {
        int i;
        byte b = this.a;
        PrivacySettingsActivity privacySettingsActivity = this.b;
        switch (b) {
            case 2:
                kv8 kv8Var = privacySettingsActivity.a;
                if (kv8Var != null && (i = privacySettingsActivity.s) >= 0) {
                    kv8Var.g(i);
                    break;
                }
                break;
            default:
                privacySettingsActivity.E0();
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ud
    public final void p(ce ceVar, int i) {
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
                    lf4.g(e, true);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(privacySettingsActivity.getParentActivity());
                String M02 = jh6.M0(2131746454, "PrivacyPaymentsClearAlertTitle");
                ce ceVar2 = alertDialog$Builder.a;
                ceVar2.S = M02;
                ceVar2.U = jh6.M0(2131746456, "PrivacyPaymentsClearAlert");
                alertDialog$Builder.j(jh6.M0(2131752058, "ClearButton"), new jv8(privacySettingsActivity, b2));
                alertDialog$Builder.g(jh6.M0(2131752564, "Cancel"), null);
                privacySettingsActivity.showDialog(ceVar2);
                privacySettingsActivity.showDialog(ceVar2);
                TextView textView = (TextView) ceVar2.d(-1);
                if (textView != null) {
                    hxb.X(textView, jwb.q7, null);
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
                privacySettingsActivity.getConnectionsManager().sendRequest(tL_payments_clearSavedInfo, new vg2(objArr == true ? 1 : 0));
                if (zArr[0]) {
                    M0 = zArr[1] ? jh6.M0(2131746452, "PrivacyPaymentsPaymentShippingCleared") : jh6.M0(2131746451, "PrivacyPaymentsShippingInfoCleared");
                } else if (zArr[1]) {
                    M0 = jh6.M0(2131746453, "PrivacyPaymentsPaymentInfoCleared");
                }
                m41.b0(privacySettingsActivity).Q(R.raw.chats_infotip, 36, M0).j();
                break;
            case 2:
            case 3:
            default:
                ce o = new AlertDialog$Builder(3, null, privacySettingsActivity.getParentActivity()).o();
                privacySettingsActivity.c = o;
                o.j0 = false;
                if (privacySettingsActivity.T != privacySettingsActivity.U) {
                    djc userConfig = privacySettingsActivity.getUserConfig();
                    boolean z = privacySettingsActivity.U;
                    userConfig.V = z;
                    privacySettingsActivity.T = z;
                    privacySettingsActivity.getUserConfig().u(false);
                }
                px2 contactsController = privacySettingsActivity.getContactsController();
                iv8 iv8Var = new iv8(privacySettingsActivity, b2);
                contactsController.K();
                TLRPC.TL_contacts_deleteContacts tL_contacts_deleteContacts = new TLRPC.TL_contacts_deleteContacts();
                int size = contactsController.f0.size();
                for (int i2 = 0; i2 < size; i2++) {
                    tL_contacts_deleteContacts.id.add(contactsController.getMessagesController().o1(((TLRPC.TL_contact) contactsController.f0.get(i2)).user_id));
                }
                contactsController.getConnectionsManager().sendRequest(tL_contacts_deleteContacts, new jm(contactsController, iv8Var, (byte) 26));
                break;
            case 4:
                privacySettingsActivity.getClass();
                nn6 nn6Var = new nn6();
                iv8 iv8Var2 = new iv8(privacySettingsActivity, (byte) 2);
                nn6Var.G = (byte) 3;
                nn6Var.a = 12;
                nn6Var.g0 = iv8Var2;
                privacySettingsActivity.presentFragment(nn6Var);
                break;
        }
    }
}
