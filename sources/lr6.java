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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lr6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nr6 b;

    public /* synthetic */ lr6(nr6 nr6Var, byte b) {
        this.a = b;
        this.b = nr6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final nr6 nr6Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                cm.f3(new Runnable() { // from class: mr6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        nr6 nr6Var2 = nr6Var;
                        byte b4 = 0;
                        switch (b3) {
                            case 0:
                                if (tL_error2 == null) {
                                    nr6Var2.n = (TL_account.Password) tLObject2;
                                    nr6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                ut6 ut6Var = nr6Var2.H;
                                ut6Var.G1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        ut6Var.H1(on6.M0(2131745674, null), tL_error2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.z(tL_error2.text).intValue();
                                        ut6Var.H1(on6.M0(2131742279, null), on6.a0("FloodWaitTime", null, 2131750640, intValue < 60 ? on6.G(intValue, "Seconds", new Object[0]) : on6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (ut6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ut6Var.getParentActivity());
                                        String str = tL_auth_passwordRecovery.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            a5c a5cVar = new a5c();
                                            a5cVar.a |= 256;
                                            a5cVar.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            a5cVar.c = i2;
                                            valueOf.setSpan(new b5c(a5cVar, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = cm.n0(on6.M0(2131745683, null), valueOf);
                                        ee eeVar = alertDialog$Builder.a;
                                        eeVar.X = n0;
                                        eeVar.V = on6.M0(2131745681, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(on6.M0(2131751730, null), new p34(nr6Var2, tL_auth_passwordRecovery, (byte) 27));
                                        Dialog showDialog = ut6Var.showDialog(eeVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                ut6 ut6Var2 = nr6Var2.H;
                                nr6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) ut6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new lr6(nr6Var2, b4), 8);
                                    break;
                                } else if (!(tLObject2 instanceof TLRPC.TL_auth_authorization)) {
                                    ut6Var2.G1(false, true);
                                    if (!tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                            ut6Var2.H1(on6.M0(2131745674, null), tL_error2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.z(tL_error2.text).intValue();
                                            ut6Var2.H1(on6.M0(2131745674, null), on6.a0("FloodWaitTime", null, 2131750640, intValue2 < 60 ? on6.G(intValue2, "Seconds", new Object[0]) : on6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (ut6Var2.getParentActivity() != null) {
                                        nr6Var2.a.setText("");
                                        ut6.M1(nr6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    ut6Var2.T1(false, true);
                                    nr6Var2.postDelayed(new xb6(nr6Var2, tLObject2, (byte) 25), 150L);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 1;
                cm.f3(new Runnable() { // from class: mr6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        nr6 nr6Var2 = nr6Var;
                        byte b4 = 0;
                        switch (b32) {
                            case 0:
                                if (tL_error2 == null) {
                                    nr6Var2.n = (TL_account.Password) tLObject2;
                                    nr6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                ut6 ut6Var = nr6Var2.H;
                                ut6Var.G1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        ut6Var.H1(on6.M0(2131745674, null), tL_error2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.z(tL_error2.text).intValue();
                                        ut6Var.H1(on6.M0(2131742279, null), on6.a0("FloodWaitTime", null, 2131750640, intValue < 60 ? on6.G(intValue, "Seconds", new Object[0]) : on6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (ut6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ut6Var.getParentActivity());
                                        String str = tL_auth_passwordRecovery.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            a5c a5cVar = new a5c();
                                            a5cVar.a |= 256;
                                            a5cVar.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            a5cVar.c = i2;
                                            valueOf.setSpan(new b5c(a5cVar, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = cm.n0(on6.M0(2131745683, null), valueOf);
                                        ee eeVar = alertDialog$Builder.a;
                                        eeVar.X = n0;
                                        eeVar.V = on6.M0(2131745681, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(on6.M0(2131751730, null), new p34(nr6Var2, tL_auth_passwordRecovery, (byte) 27));
                                        Dialog showDialog = ut6Var.showDialog(eeVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                ut6 ut6Var2 = nr6Var2.H;
                                nr6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) ut6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new lr6(nr6Var2, b4), 8);
                                    break;
                                } else if (!(tLObject2 instanceof TLRPC.TL_auth_authorization)) {
                                    ut6Var2.G1(false, true);
                                    if (!tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                            ut6Var2.H1(on6.M0(2131745674, null), tL_error2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.z(tL_error2.text).intValue();
                                            ut6Var2.H1(on6.M0(2131745674, null), on6.a0("FloodWaitTime", null, 2131750640, intValue2 < 60 ? on6.G(intValue2, "Seconds", new Object[0]) : on6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (ut6Var2.getParentActivity() != null) {
                                        nr6Var2.a.setText("");
                                        ut6.M1(nr6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    ut6Var2.T1(false, true);
                                    nr6Var2.postDelayed(new xb6(nr6Var2, tLObject2, (byte) 25), 150L);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b4 = 2;
                cm.f3(new Runnable() { // from class: mr6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        nr6 nr6Var2 = nr6Var;
                        byte b42 = 0;
                        switch (b32) {
                            case 0:
                                if (tL_error2 == null) {
                                    nr6Var2.n = (TL_account.Password) tLObject2;
                                    nr6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                ut6 ut6Var = nr6Var2.H;
                                ut6Var.G1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        ut6Var.H1(on6.M0(2131745674, null), tL_error2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.z(tL_error2.text).intValue();
                                        ut6Var.H1(on6.M0(2131742279, null), on6.a0("FloodWaitTime", null, 2131750640, intValue < 60 ? on6.G(intValue, "Seconds", new Object[0]) : on6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (ut6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ut6Var.getParentActivity());
                                        String str = tL_auth_passwordRecovery.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            a5c a5cVar = new a5c();
                                            a5cVar.a |= 256;
                                            a5cVar.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            a5cVar.c = i2;
                                            valueOf.setSpan(new b5c(a5cVar, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = cm.n0(on6.M0(2131745683, null), valueOf);
                                        ee eeVar = alertDialog$Builder.a;
                                        eeVar.X = n0;
                                        eeVar.V = on6.M0(2131745681, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(on6.M0(2131751730, null), new p34(nr6Var2, tL_auth_passwordRecovery, (byte) 27));
                                        Dialog showDialog = ut6Var.showDialog(eeVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                ut6 ut6Var2 = nr6Var2.H;
                                nr6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) ut6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new lr6(nr6Var2, b42), 8);
                                    break;
                                } else if (!(tLObject2 instanceof TLRPC.TL_auth_authorization)) {
                                    ut6Var2.G1(false, true);
                                    if (!tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                            ut6Var2.H1(on6.M0(2131745674, null), tL_error2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.z(tL_error2.text).intValue();
                                            ut6Var2.H1(on6.M0(2131745674, null), on6.a0("FloodWaitTime", null, 2131750640, intValue2 < 60 ? on6.G(intValue2, "Seconds", new Object[0]) : on6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (ut6Var2.getParentActivity() != null) {
                                        nr6Var2.a.setText("");
                                        ut6.M1(nr6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    ut6Var2.T1(false, true);
                                    nr6Var2.postDelayed(new xb6(nr6Var2, tLObject2, (byte) 25), 150L);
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
