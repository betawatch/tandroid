// default package

import android.app.Dialog;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_contacts_deleteContacts;
import org.telegram.tlgen.TLMethod_payments_clearSavedInfo;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PrivacySettingsActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class u39 implements we {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PrivacySettingsActivity b;

    public /* synthetic */ u39(PrivacySettingsActivity privacySettingsActivity, byte b) {
        this.a = b;
        this.b = privacySettingsActivity;
    }

    public final void a() {
        int i;
        byte b = this.a;
        PrivacySettingsActivity privacySettingsActivity = this.b;
        switch (b) {
            case 2:
                v39 v39Var = privacySettingsActivity.a;
                if (v39Var != null && (i = privacySettingsActivity.s) >= 0) {
                    v39Var.g(i);
                    break;
                }
                break;
            default:
                privacySettingsActivity.L0();
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // we
    public final void y(ef efVar, int i) {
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
                    rk4.g(e, true);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(privacySettingsActivity.getParentActivity());
                String M02 = uo6.M0(2131746360, "PrivacyPaymentsClearAlertTitle");
                ef efVar2 = alertDialog$Builder.a;
                efVar2.V = M02;
                efVar2.X = uo6.M0(2131746362, "PrivacyPaymentsClearAlert");
                alertDialog$Builder.j(uo6.M0(2131752022, "ClearButton"), new u39(privacySettingsActivity, b2));
                alertDialog$Builder.g(uo6.M0(2131752532, "Cancel"), null);
                privacySettingsActivity.showDialog(efVar2);
                privacySettingsActivity.showDialog(efVar2);
                TextView textView = (TextView) efVar2.d(-1);
                if (textView != null) {
                    f8c.X(textView, d7c.k7, null);
                    break;
                }
                break;
            case 1:
                privacySettingsActivity.getClass();
                TLMethod_payments_clearSavedInfo tLMethod_payments_clearSavedInfo = new TLMethod_payments_clearSavedInfo();
                boolean[] zArr = privacySettingsActivity.d0;
                tLMethod_payments_clearSavedInfo.credentials = zArr[1];
                tLMethod_payments_clearSavedInfo.info = zArr[0];
                privacySettingsActivity.getUserConfig().y = null;
                privacySettingsActivity.getUserConfig().u(false);
                privacySettingsActivity.getConnectionsManager().sendRequest(tLMethod_payments_clearSavedInfo, new jj2(objArr == true ? 1 : 0));
                if (zArr[0]) {
                    M0 = zArr[1] ? uo6.M0(2131746358, "PrivacyPaymentsPaymentShippingCleared") : uo6.M0(2131746357, "PrivacyPaymentsShippingInfoCleared");
                } else if (zArr[1]) {
                    M0 = uo6.M0(2131746359, "PrivacyPaymentsPaymentInfoCleared");
                }
                b61.b0(privacySettingsActivity).Q(R.raw.chats_infotip, 36, M0).j();
                break;
            case 2:
            case 3:
            default:
                ef o = new AlertDialog$Builder(3, null, privacySettingsActivity.getParentActivity()).o();
                privacySettingsActivity.c = o;
                o.m0 = false;
                if (privacySettingsActivity.W != privacySettingsActivity.X) {
                    yuc userConfig = privacySettingsActivity.getUserConfig();
                    boolean z = privacySettingsActivity.X;
                    userConfig.Y = z;
                    privacySettingsActivity.W = z;
                    privacySettingsActivity.getUserConfig().u(false);
                }
                h03 contactsController = privacySettingsActivity.getContactsController();
                t39 t39Var = new t39(privacySettingsActivity, b2);
                contactsController.K();
                TLMethod_contacts_deleteContacts tLMethod_contacts_deleteContacts = new TLMethod_contacts_deleteContacts();
                int size = contactsController.i0.size();
                for (int i2 = 0; i2 < size; i2++) {
                    tLMethod_contacts_deleteContacts.id.add(contactsController.getMessagesController().s1(((TLRPC.TL_contact) contactsController.i0.get(i2)).user_id));
                }
                contactsController.getConnectionsManager().sendRequest(tLMethod_contacts_deleteContacts, new ln(contactsController, t39Var, (byte) 26));
                break;
            case 4:
                privacySettingsActivity.getClass();
                bv6 bv6Var = new bv6();
                t39 t39Var2 = new t39(privacySettingsActivity, (byte) 2);
                bv6Var.J = (byte) 3;
                bv6Var.a = 12;
                bv6Var.j0 = t39Var2;
                privacySettingsActivity.presentFragment(bv6Var);
                break;
        }
    }
}
