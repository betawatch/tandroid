// default package

import android.app.Dialog;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PrivacySettingsActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class sp8 implements te {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PrivacySettingsActivity b;

    public /* synthetic */ sp8(PrivacySettingsActivity privacySettingsActivity, byte b) {
        this.a = b;
        this.b = privacySettingsActivity;
    }

    public final void a() {
        int i;
        byte b = this.a;
        PrivacySettingsActivity privacySettingsActivity = this.b;
        switch (b) {
            case 2:
                st stVar = privacySettingsActivity.a;
                if (stVar != null && (i = privacySettingsActivity.s) >= 0) {
                    stVar.g(i);
                    break;
                }
                break;
            default:
                privacySettingsActivity.L0();
                break;
        }
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        String M0;
        byte b = this.a;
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
                    xc4.g(e, true);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(privacySettingsActivity.getParentActivity());
                String M02 = md6.M0(2131746327, "PrivacyPaymentsClearAlertTitle");
                bf bfVar2 = alertDialog$Builder.a;
                bfVar2.V = M02;
                bfVar2.X = md6.M0(2131746329, "PrivacyPaymentsClearAlert");
                alertDialog$Builder.j(md6.M0(2131752022, "ClearButton"), new sp8(privacySettingsActivity, b2));
                alertDialog$Builder.g(md6.M0(2131752532, "Cancel"), null);
                privacySettingsActivity.showDialog(bfVar2);
                privacySettingsActivity.showDialog(bfVar2);
                TextView textView = (TextView) bfVar2.d(-1);
                if (textView != null) {
                    fwe.X(textView, eve.k7, null);
                    break;
                }
                break;
            case 1:
                privacySettingsActivity.getClass();
                dhe dheVar = new dhe();
                boolean[] zArr = privacySettingsActivity.d0;
                dheVar.credentials = zArr[1];
                dheVar.info = zArr[0];
                privacySettingsActivity.getUserConfig().y = null;
                privacySettingsActivity.getUserConfig().u(false);
                privacySettingsActivity.getConnectionsManager().sendRequest(dheVar, new gf1((byte) 2));
                if (zArr[0]) {
                    M0 = zArr[1] ? md6.M0(2131746325, "PrivacyPaymentsPaymentShippingCleared") : md6.M0(2131746324, "PrivacyPaymentsShippingInfoCleared");
                } else if (zArr[1]) {
                    M0 = md6.M0(2131746326, "PrivacyPaymentsPaymentInfoCleared");
                }
                d41.b0(privacySettingsActivity).Q(R.raw.chats_infotip, 36, M0).j();
                break;
            case 2:
            case 3:
            default:
                bf o = new AlertDialog$Builder(3, null, privacySettingsActivity.getParentActivity()).o();
                privacySettingsActivity.c = o;
                o.m0 = false;
                if (privacySettingsActivity.W != privacySettingsActivity.X) {
                    yhf userConfig = privacySettingsActivity.getUserConfig();
                    boolean z = privacySettingsActivity.X;
                    userConfig.Y = z;
                    privacySettingsActivity.W = z;
                    privacySettingsActivity.getUserConfig().u(false);
                }
                wu2 contactsController = privacySettingsActivity.getContactsController();
                rp8 rp8Var = new rp8(privacySettingsActivity, (byte) 1);
                contactsController.K();
                e5e e5eVar = new e5e();
                int size = contactsController.i0.size();
                for (int i2 = 0; i2 < size; i2++) {
                    e5eVar.id.add(contactsController.getMessagesController().s1(((ppb) contactsController.i0.get(i2)).user_id));
                }
                contactsController.getConnectionsManager().sendRequest(e5eVar, new ym(contactsController, rp8Var, (byte) 26));
                break;
            case 4:
                privacySettingsActivity.getClass();
                pj6 pj6Var = new pj6();
                rp8 rp8Var2 = new rp8(privacySettingsActivity, (byte) 2);
                pj6Var.J = (byte) 3;
                pj6Var.a = 12;
                pj6Var.j0 = rp8Var2;
                privacySettingsActivity.presentFragment(pj6Var);
                break;
        }
    }
}
