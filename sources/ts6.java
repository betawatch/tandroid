// default package

import android.app.Dialog;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ts6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vs6 b;

    public /* synthetic */ ts6(vs6 vs6Var, byte b) {
        this.a = b;
        this.b = vs6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final vs6 vs6Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                cn.g3(new Runnable() { // from class: us6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        vs6 vs6Var2 = vs6Var;
                        byte b4 = 0;
                        switch (b3) {
                            case 0:
                                if (tL_error2 == null) {
                                    vs6Var2.n = (TL_account.Password) tLObject2;
                                    vs6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                bv6 bv6Var = vs6Var2.H;
                                bv6Var.O1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        bv6Var.P1(uo6.M0(2131745632, null), tL_error2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.z(tL_error2.text).intValue();
                                        bv6Var.P1(uo6.M0(2131742206, null), uo6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? uo6.G(intValue, "Seconds", new Object[0]) : uo6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (bv6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bv6Var.getParentActivity());
                                        String str = tL_auth_passwordRecovery.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            v5c v5cVar = new v5c();
                                            v5cVar.a |= 256;
                                            v5cVar.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            v5cVar.c = i2;
                                            valueOf.setSpan(new w5c(v5cVar, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = cn.n0(uo6.M0(2131745641, null), valueOf);
                                        ef efVar = alertDialog$Builder.a;
                                        efVar.X = n0;
                                        efVar.V = uo6.M0(2131745639, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(uo6.M0(2131751694, null), new v44(vs6Var2, tL_auth_passwordRecovery, (byte) 27));
                                        Dialog showDialog = bv6Var.showDialog(efVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                bv6 bv6Var2 = vs6Var2.H;
                                vs6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                                    i = ((e) bv6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getPassword, new ts6(vs6Var2, b4), 8);
                                    break;
                                } else if (!(tLObject2 instanceof TLRPC.TL_auth_authorization)) {
                                    bv6Var2.O1(false, true);
                                    if (!tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                            bv6Var2.P1(uo6.M0(2131745632, null), tL_error2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.z(tL_error2.text).intValue();
                                            bv6Var2.P1(uo6.M0(2131745632, null), uo6.a0("FloodWaitTime", null, 2131750604, intValue2 < 60 ? uo6.G(intValue2, "Seconds", new Object[0]) : uo6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (bv6Var2.getParentActivity() != null) {
                                        vs6Var2.a.setText("");
                                        bv6.U1(vs6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    bv6Var2.b2(false, true);
                                    vs6Var2.postDelayed(new mc6(vs6Var2, tLObject2, (byte) 27), 150L);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 1;
                cn.g3(new Runnable() { // from class: us6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        vs6 vs6Var2 = vs6Var;
                        byte b4 = 0;
                        switch (b32) {
                            case 0:
                                if (tL_error2 == null) {
                                    vs6Var2.n = (TL_account.Password) tLObject2;
                                    vs6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                bv6 bv6Var = vs6Var2.H;
                                bv6Var.O1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        bv6Var.P1(uo6.M0(2131745632, null), tL_error2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.z(tL_error2.text).intValue();
                                        bv6Var.P1(uo6.M0(2131742206, null), uo6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? uo6.G(intValue, "Seconds", new Object[0]) : uo6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (bv6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bv6Var.getParentActivity());
                                        String str = tL_auth_passwordRecovery.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            v5c v5cVar = new v5c();
                                            v5cVar.a |= 256;
                                            v5cVar.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            v5cVar.c = i2;
                                            valueOf.setSpan(new w5c(v5cVar, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = cn.n0(uo6.M0(2131745641, null), valueOf);
                                        ef efVar = alertDialog$Builder.a;
                                        efVar.X = n0;
                                        efVar.V = uo6.M0(2131745639, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(uo6.M0(2131751694, null), new v44(vs6Var2, tL_auth_passwordRecovery, (byte) 27));
                                        Dialog showDialog = bv6Var.showDialog(efVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                bv6 bv6Var2 = vs6Var2.H;
                                vs6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                                    i = ((e) bv6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getPassword, new ts6(vs6Var2, b4), 8);
                                    break;
                                } else if (!(tLObject2 instanceof TLRPC.TL_auth_authorization)) {
                                    bv6Var2.O1(false, true);
                                    if (!tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                            bv6Var2.P1(uo6.M0(2131745632, null), tL_error2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.z(tL_error2.text).intValue();
                                            bv6Var2.P1(uo6.M0(2131745632, null), uo6.a0("FloodWaitTime", null, 2131750604, intValue2 < 60 ? uo6.G(intValue2, "Seconds", new Object[0]) : uo6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (bv6Var2.getParentActivity() != null) {
                                        vs6Var2.a.setText("");
                                        bv6.U1(vs6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    bv6Var2.b2(false, true);
                                    vs6Var2.postDelayed(new mc6(vs6Var2, tLObject2, (byte) 27), 150L);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b4 = 2;
                cn.g3(new Runnable() { // from class: us6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        vs6 vs6Var2 = vs6Var;
                        byte b42 = 0;
                        switch (b32) {
                            case 0:
                                if (tL_error2 == null) {
                                    vs6Var2.n = (TL_account.Password) tLObject2;
                                    vs6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                bv6 bv6Var = vs6Var2.H;
                                bv6Var.O1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        bv6Var.P1(uo6.M0(2131745632, null), tL_error2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.z(tL_error2.text).intValue();
                                        bv6Var.P1(uo6.M0(2131742206, null), uo6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? uo6.G(intValue, "Seconds", new Object[0]) : uo6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (bv6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bv6Var.getParentActivity());
                                        String str = tL_auth_passwordRecovery.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            v5c v5cVar = new v5c();
                                            v5cVar.a |= 256;
                                            v5cVar.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            v5cVar.c = i2;
                                            valueOf.setSpan(new w5c(v5cVar, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = cn.n0(uo6.M0(2131745641, null), valueOf);
                                        ef efVar = alertDialog$Builder.a;
                                        efVar.X = n0;
                                        efVar.V = uo6.M0(2131745639, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(uo6.M0(2131751694, null), new v44(vs6Var2, tL_auth_passwordRecovery, (byte) 27));
                                        Dialog showDialog = bv6Var.showDialog(efVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                bv6 bv6Var2 = vs6Var2.H;
                                vs6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                                    i = ((e) bv6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getPassword, new ts6(vs6Var2, b42), 8);
                                    break;
                                } else if (!(tLObject2 instanceof TLRPC.TL_auth_authorization)) {
                                    bv6Var2.O1(false, true);
                                    if (!tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                            bv6Var2.P1(uo6.M0(2131745632, null), tL_error2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.z(tL_error2.text).intValue();
                                            bv6Var2.P1(uo6.M0(2131745632, null), uo6.a0("FloodWaitTime", null, 2131750604, intValue2 < 60 ? uo6.G(intValue2, "Seconds", new Object[0]) : uo6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (bv6Var2.getParentActivity() != null) {
                                        vs6Var2.a.setText("");
                                        bv6.U1(vs6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    bv6Var2.b2(false, true);
                                    vs6Var2.postDelayed(new mc6(vs6Var2, tLObject2, (byte) 27), 150L);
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
