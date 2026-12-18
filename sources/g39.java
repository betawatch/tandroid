// default package

import android.app.Dialog;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PrivacySettingsActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g39 implements wd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PrivacySettingsActivity b;

    public /* synthetic */ g39(PrivacySettingsActivity privacySettingsActivity, byte b) {
        this.a = b;
        this.b = privacySettingsActivity;
    }

    public final void a() {
        int i;
        byte b = this.a;
        PrivacySettingsActivity privacySettingsActivity = this.b;
        switch (b) {
            case 2:
                i39 i39Var = privacySettingsActivity.a;
                if (i39Var != null && (i = privacySettingsActivity.s) >= 0) {
                    i39Var.g(i);
                    break;
                }
                break;
            default:
                privacySettingsActivity.L0();
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // wd
    public final void p(ee eeVar, int i) {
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
                    pj4.g(e, true);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(privacySettingsActivity.getParentActivity());
                String M02 = on6.M0(2131746402, "PrivacyPaymentsClearAlertTitle");
                ee eeVar2 = alertDialog$Builder.a;
                eeVar2.V = M02;
                eeVar2.X = on6.M0(2131746404, "PrivacyPaymentsClearAlert");
                alertDialog$Builder.j(on6.M0(2131752058, "ClearButton"), new g39(privacySettingsActivity, b2));
                alertDialog$Builder.g(on6.M0(2131752564, "Cancel"), null);
                privacySettingsActivity.showDialog(eeVar2);
                privacySettingsActivity.showDialog(eeVar2);
                TextView textView = (TextView) eeVar2.d(-1);
                if (textView != null) {
                    m7c.X(textView, j6c.k7, null);
                    break;
                }
                break;
            case 1:
                privacySettingsActivity.getClass();
                TLRPC.TL_payments_clearSavedInfo tL_payments_clearSavedInfo = new TLRPC.TL_payments_clearSavedInfo();
                boolean[] zArr = privacySettingsActivity.d0;
                tL_payments_clearSavedInfo.credentials = zArr[1];
                tL_payments_clearSavedInfo.info = zArr[0];
                privacySettingsActivity.getUserConfig().y = null;
                privacySettingsActivity.getUserConfig().u(false);
                privacySettingsActivity.getConnectionsManager().sendRequest(tL_payments_clearSavedInfo, new hi2(objArr == true ? 1 : 0));
                if (zArr[0]) {
                    M0 = zArr[1] ? on6.M0(2131746400, "PrivacyPaymentsPaymentShippingCleared") : on6.M0(2131746399, "PrivacyPaymentsShippingInfoCleared");
                } else if (zArr[1]) {
                    M0 = on6.M0(2131746401, "PrivacyPaymentsPaymentInfoCleared");
                }
                d51.b0(privacySettingsActivity).Q(R.raw.chats_infotip, 36, M0).j();
                break;
            case 2:
            case 3:
            default:
                ee o = new AlertDialog$Builder(3, null, privacySettingsActivity.getParentActivity()).o();
                privacySettingsActivity.c = o;
                o.m0 = false;
                if (privacySettingsActivity.W != privacySettingsActivity.X) {
                    ztc userConfig = privacySettingsActivity.getUserConfig();
                    boolean z = privacySettingsActivity.X;
                    userConfig.Y = z;
                    privacySettingsActivity.W = z;
                    privacySettingsActivity.getUserConfig().u(false);
                }
                gz2 contactsController = privacySettingsActivity.getContactsController();
                f39 f39Var = new f39(privacySettingsActivity, b2);
                contactsController.K();
                TLRPC.TL_contacts_deleteContacts tL_contacts_deleteContacts = new TLRPC.TL_contacts_deleteContacts();
                int size = contactsController.i0.size();
                for (int i2 = 0; i2 < size; i2++) {
                    tL_contacts_deleteContacts.id.add(contactsController.getMessagesController().o1(((TLRPC.TL_contact) contactsController.i0.get(i2)).user_id));
                }
                contactsController.getConnectionsManager().sendRequest(tL_contacts_deleteContacts, new lm(contactsController, f39Var, (byte) 26));
                break;
            case 4:
                privacySettingsActivity.getClass();
                ut6 ut6Var = new ut6();
                f39 f39Var2 = new f39(privacySettingsActivity, (byte) 2);
                ut6Var.J = (byte) 3;
                ut6Var.a = 12;
                ut6Var.j0 = f39Var2;
                privacySettingsActivity.presentFragment(ut6Var);
                break;
        }
    }
}
