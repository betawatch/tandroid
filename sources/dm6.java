// default package

import android.app.Dialog;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dm6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fm6 b;

    public /* synthetic */ dm6(fm6 fm6Var, byte b) {
        this.a = b;
        this.b = fm6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final fm6 fm6Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                bm.f3(new Runnable() { // from class: em6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        fm6 fm6Var2 = fm6Var;
                        byte b4 = 0;
                        switch (b3) {
                            case 0:
                                if (tL_error2 == null) {
                                    fm6Var2.n = (TL_account.Password) tLObject2;
                                    fm6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                ko6 ko6Var = fm6Var2.E;
                                ko6Var.z1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        ko6Var.A1(hi6.M0(2131745710, null), tL_error2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.z(tL_error2.text).intValue();
                                        ko6Var.A1(hi6.M0(2131742317, null), hi6.a0("FloodWaitTime", null, 2131750640, intValue < 60 ? hi6.G(intValue, "Seconds", new Object[0]) : hi6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (ko6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ko6Var.getParentActivity());
                                        String str = tL_auth_passwordRecovery.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            vwb vwbVar = new vwb();
                                            vwbVar.a |= 256;
                                            vwbVar.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            vwbVar.c = i2;
                                            valueOf.setSpan(new wwb(vwbVar, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = bm.n0(hi6.M0(2131745719, null), valueOf);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.U = n0;
                                        deVar.S = hi6.M0(2131745717, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(hi6.M0(2131751730, null), new u64(fm6Var2, tL_auth_passwordRecovery, (byte) 25));
                                        Dialog showDialog = ko6Var.showDialog(deVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                ko6 ko6Var2 = fm6Var2.E;
                                fm6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) ko6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new dm6(fm6Var2, b4), 8);
                                    break;
                                } else if (!(tLObject2 instanceof TLRPC.TL_auth_authorization)) {
                                    ko6Var2.z1(false, true);
                                    if (!tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                            ko6Var2.A1(hi6.M0(2131745710, null), tL_error2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.z(tL_error2.text).intValue();
                                            ko6Var2.A1(hi6.M0(2131745710, null), hi6.a0("FloodWaitTime", null, 2131750640, intValue2 < 60 ? hi6.G(intValue2, "Seconds", new Object[0]) : hi6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (ko6Var2.getParentActivity() != null) {
                                        fm6Var2.a.setText("");
                                        ko6.F1(fm6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    ko6Var2.M1(false, true);
                                    fm6Var2.postDelayed(new z76(fm6Var2, tLObject2, (byte) 18), 150L);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 1;
                bm.f3(new Runnable() { // from class: em6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        fm6 fm6Var2 = fm6Var;
                        byte b4 = 0;
                        switch (b32) {
                            case 0:
                                if (tL_error2 == null) {
                                    fm6Var2.n = (TL_account.Password) tLObject2;
                                    fm6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                ko6 ko6Var = fm6Var2.E;
                                ko6Var.z1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        ko6Var.A1(hi6.M0(2131745710, null), tL_error2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.z(tL_error2.text).intValue();
                                        ko6Var.A1(hi6.M0(2131742317, null), hi6.a0("FloodWaitTime", null, 2131750640, intValue < 60 ? hi6.G(intValue, "Seconds", new Object[0]) : hi6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (ko6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ko6Var.getParentActivity());
                                        String str = tL_auth_passwordRecovery.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            vwb vwbVar = new vwb();
                                            vwbVar.a |= 256;
                                            vwbVar.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            vwbVar.c = i2;
                                            valueOf.setSpan(new wwb(vwbVar, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = bm.n0(hi6.M0(2131745719, null), valueOf);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.U = n0;
                                        deVar.S = hi6.M0(2131745717, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(hi6.M0(2131751730, null), new u64(fm6Var2, tL_auth_passwordRecovery, (byte) 25));
                                        Dialog showDialog = ko6Var.showDialog(deVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                ko6 ko6Var2 = fm6Var2.E;
                                fm6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) ko6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new dm6(fm6Var2, b4), 8);
                                    break;
                                } else if (!(tLObject2 instanceof TLRPC.TL_auth_authorization)) {
                                    ko6Var2.z1(false, true);
                                    if (!tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                            ko6Var2.A1(hi6.M0(2131745710, null), tL_error2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.z(tL_error2.text).intValue();
                                            ko6Var2.A1(hi6.M0(2131745710, null), hi6.a0("FloodWaitTime", null, 2131750640, intValue2 < 60 ? hi6.G(intValue2, "Seconds", new Object[0]) : hi6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (ko6Var2.getParentActivity() != null) {
                                        fm6Var2.a.setText("");
                                        ko6.F1(fm6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    ko6Var2.M1(false, true);
                                    fm6Var2.postDelayed(new z76(fm6Var2, tLObject2, (byte) 18), 150L);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b4 = 2;
                bm.f3(new Runnable() { // from class: em6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        fm6 fm6Var2 = fm6Var;
                        byte b42 = 0;
                        switch (b32) {
                            case 0:
                                if (tL_error2 == null) {
                                    fm6Var2.n = (TL_account.Password) tLObject2;
                                    fm6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                ko6 ko6Var = fm6Var2.E;
                                ko6Var.z1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        ko6Var.A1(hi6.M0(2131745710, null), tL_error2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.z(tL_error2.text).intValue();
                                        ko6Var.A1(hi6.M0(2131742317, null), hi6.a0("FloodWaitTime", null, 2131750640, intValue < 60 ? hi6.G(intValue, "Seconds", new Object[0]) : hi6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (ko6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ko6Var.getParentActivity());
                                        String str = tL_auth_passwordRecovery.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            vwb vwbVar = new vwb();
                                            vwbVar.a |= 256;
                                            vwbVar.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            vwbVar.c = i2;
                                            valueOf.setSpan(new wwb(vwbVar, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = bm.n0(hi6.M0(2131745719, null), valueOf);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.U = n0;
                                        deVar.S = hi6.M0(2131745717, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(hi6.M0(2131751730, null), new u64(fm6Var2, tL_auth_passwordRecovery, (byte) 25));
                                        Dialog showDialog = ko6Var.showDialog(deVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                ko6 ko6Var2 = fm6Var2.E;
                                fm6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) ko6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new dm6(fm6Var2, b42), 8);
                                    break;
                                } else if (!(tLObject2 instanceof TLRPC.TL_auth_authorization)) {
                                    ko6Var2.z1(false, true);
                                    if (!tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                            ko6Var2.A1(hi6.M0(2131745710, null), tL_error2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.z(tL_error2.text).intValue();
                                            ko6Var2.A1(hi6.M0(2131745710, null), hi6.a0("FloodWaitTime", null, 2131750640, intValue2 < 60 ? hi6.G(intValue2, "Seconds", new Object[0]) : hi6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (ko6Var2.getParentActivity() != null) {
                                        fm6Var2.a.setText("");
                                        ko6.F1(fm6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    ko6Var2.M1(false, true);
                                    fm6Var2.postDelayed(new z76(fm6Var2, tLObject2, (byte) 18), 150L);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
        }
    }
}
