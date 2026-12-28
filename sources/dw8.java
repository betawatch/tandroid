// default package

import android.app.Dialog;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PrivacySettingsActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dw8 implements re {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PrivacySettingsActivity b;

    public /* synthetic */ dw8(PrivacySettingsActivity privacySettingsActivity, byte b) {
        this.a = b;
        this.b = privacySettingsActivity;
    }

    public final void a() {
        int i;
        byte b = this.a;
        PrivacySettingsActivity privacySettingsActivity = this.b;
        switch (b) {
            case 2:
                m82 m82Var = privacySettingsActivity.a;
                if (m82Var != null && (i = privacySettingsActivity.s) >= 0) {
                    m82Var.g(i);
                    break;
                }
                break;
            default:
                privacySettingsActivity.L0();
                break;
        }
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        String M0;
        byte b = this.a;
        byte b2 = 2;
        PrivacySettingsActivity privacySettingsActivity = this.b;
        byte b3 = 1;
        switch (b) {
            case 0:
                privacySettingsActivity.getClass();
                try {
                    Dialog dialog = privacySettingsActivity.visibleDialog;
                    if (dialog != null) {
                        dialog.dismiss();
                    }
                } catch (Exception e) {
                    tg4.g(e, true);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(privacySettingsActivity.getParentActivity());
                String M02 = ki6.M0(2131746360, "PrivacyPaymentsClearAlertTitle");
                ze zeVar2 = alertDialog$Builder.a;
                zeVar2.V = M02;
                zeVar2.X = ki6.M0(2131746362, "PrivacyPaymentsClearAlert");
                alertDialog$Builder.j(ki6.M0(2131752022, "ClearButton"), new dw8(privacySettingsActivity, b3));
                alertDialog$Builder.g(ki6.M0(2131752532, "Cancel"), null);
                privacySettingsActivity.showDialog(zeVar2);
                privacySettingsActivity.showDialog(zeVar2);
                TextView textView = (TextView) zeVar2.d(-1);
                if (textView != null) {
                    cke.X(textView, aje.k7, null);
                    break;
                }
                break;
            case 1:
                privacySettingsActivity.getClass();
                x4e x4eVar = new x4e();
                boolean[] zArr = privacySettingsActivity.d0;
                x4eVar.credentials = zArr[1];
                x4eVar.info = zArr[0];
                privacySettingsActivity.getUserConfig().y = null;
                privacySettingsActivity.getUserConfig().u(false);
                privacySettingsActivity.getConnectionsManager().sendRequest(x4eVar, new ag1(b2));
                if (zArr[0]) {
                    M0 = zArr[1] ? ki6.M0(2131746358, "PrivacyPaymentsPaymentShippingCleared") : ki6.M0(2131746357, "PrivacyPaymentsShippingInfoCleared");
                } else if (zArr[1]) {
                    M0 = ki6.M0(2131746359, "PrivacyPaymentsPaymentInfoCleared");
                }
                u41.b0(privacySettingsActivity).Q(R.raw.chats_infotip, 36, M0).j();
                break;
            case 2:
            case 3:
            default:
                ze o = new AlertDialog$Builder(3, null, privacySettingsActivity.getParentActivity()).o();
                privacySettingsActivity.c = o;
                o.m0 = false;
                if (privacySettingsActivity.W != privacySettingsActivity.X) {
                    b6f userConfig = privacySettingsActivity.getUserConfig();
                    boolean z = privacySettingsActivity.X;
                    userConfig.Y = z;
                    privacySettingsActivity.W = z;
                    privacySettingsActivity.getUserConfig().u(false);
                }
                hx2 contactsController = privacySettingsActivity.getContactsController();
                cw8 cw8Var = new cw8(privacySettingsActivity, b3);
                contactsController.K();
                ctd ctdVar = new ctd();
                int size = contactsController.i0.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ctdVar.id.add(contactsController.getMessagesController().s1(((rxb) contactsController.i0.get(i2)).user_id));
                }
                contactsController.getConnectionsManager().sendRequest(ctdVar, new wm(contactsController, cw8Var, (byte) 26));
                break;
            case 4:
                privacySettingsActivity.getClass();
                po6 po6Var = new po6();
                cw8 cw8Var2 = new cw8(privacySettingsActivity, b2);
                po6Var.J = (byte) 3;
                po6Var.a = 12;
                po6Var.j0 = cw8Var2;
                privacySettingsActivity.presentFragment(po6Var);
                break;
        }
    }
}
