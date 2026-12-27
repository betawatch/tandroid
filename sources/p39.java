// default package

import android.app.Dialog;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PrivacySettingsActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p39 implements ve {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PrivacySettingsActivity b;

    public /* synthetic */ p39(PrivacySettingsActivity privacySettingsActivity, byte b) {
        this.a = b;
        this.b = privacySettingsActivity;
    }

    public final void a() {
        int i;
        byte b = this.a;
        PrivacySettingsActivity privacySettingsActivity = this.b;
        switch (b) {
            case 2:
                q39 q39Var = privacySettingsActivity.a;
                if (q39Var != null && (i = privacySettingsActivity.s) >= 0) {
                    q39Var.g(i);
                    break;
                }
                break;
            default:
                privacySettingsActivity.L0();
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ve
    public final void o(df dfVar, int i) {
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
                    lk4.g(e, true);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(privacySettingsActivity.getParentActivity());
                String M02 = oo6.M0(2131746360, "PrivacyPaymentsClearAlertTitle");
                df dfVar2 = alertDialog$Builder.a;
                dfVar2.V = M02;
                dfVar2.X = oo6.M0(2131746362, "PrivacyPaymentsClearAlert");
                alertDialog$Builder.j(oo6.M0(2131752022, "ClearButton"), new p39(privacySettingsActivity, b2));
                alertDialog$Builder.g(oo6.M0(2131752532, "Cancel"), null);
                privacySettingsActivity.showDialog(dfVar2);
                privacySettingsActivity.showDialog(dfVar2);
                TextView textView = (TextView) dfVar2.d(-1);
                if (textView != null) {
                    hrd.X(textView, fqd.k7, null);
                    break;
                }
                break;
            case 1:
                privacySettingsActivity.getClass();
                pbd pbdVar = new pbd();
                boolean[] zArr = privacySettingsActivity.d0;
                pbdVar.credentials = zArr[1];
                pbdVar.info = zArr[0];
                privacySettingsActivity.getUserConfig().y = null;
                privacySettingsActivity.getUserConfig().u(false);
                privacySettingsActivity.getConnectionsManager().sendRequest(pbdVar, new bj2(objArr == true ? 1 : 0));
                if (zArr[0]) {
                    M0 = zArr[1] ? oo6.M0(2131746358, "PrivacyPaymentsPaymentShippingCleared") : oo6.M0(2131746357, "PrivacyPaymentsShippingInfoCleared");
                } else if (zArr[1]) {
                    M0 = oo6.M0(2131746359, "PrivacyPaymentsPaymentInfoCleared");
                }
                w51.b0(privacySettingsActivity).Q(R.raw.chats_infotip, 36, M0).j();
                break;
            case 2:
            case 3:
            default:
                df o = new AlertDialog$Builder(3, null, privacySettingsActivity.getParentActivity()).o();
                privacySettingsActivity.c = o;
                o.m0 = false;
                if (privacySettingsActivity.W != privacySettingsActivity.X) {
                    aee userConfig = privacySettingsActivity.getUserConfig();
                    boolean z = privacySettingsActivity.X;
                    userConfig.Y = z;
                    privacySettingsActivity.W = z;
                    privacySettingsActivity.getUserConfig().u(false);
                }
                a03 contactsController = privacySettingsActivity.getContactsController();
                o39 o39Var = new o39(privacySettingsActivity, b2);
                contactsController.K();
                rzc rzcVar = new rzc();
                int size = contactsController.i0.size();
                for (int i2 = 0; i2 < size; i2++) {
                    rzcVar.id.add(contactsController.getMessagesController().s1(((TLRPC.TL_contact) contactsController.i0.get(i2)).user_id));
                }
                contactsController.getConnectionsManager().sendRequest(rzcVar, new jn(contactsController, o39Var, (byte) 26));
                break;
            case 4:
                privacySettingsActivity.getClass();
                vu6 vu6Var = new vu6();
                o39 o39Var2 = new o39(privacySettingsActivity, (byte) 2);
                vu6Var.J = (byte) 3;
                vu6Var.a = 12;
                vu6Var.j0 = o39Var2;
                privacySettingsActivity.presentFragment(vu6Var);
                break;
        }
    }
}
