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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lj6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nj6 b;

    public /* synthetic */ lj6(nj6 nj6Var, byte b) {
        this.a = b;
        this.b = nj6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final nj6 nj6Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                ol.d3(new Runnable() { // from class: mj6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        nj6 nj6Var2 = nj6Var;
                        byte b4 = 0;
                        switch (b3) {
                            case 0:
                                if (tL_error2 == null) {
                                    nj6Var2.n = (TL_account.Password) tLObject2;
                                    nj6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                sl6 sl6Var = nj6Var2.E;
                                sl6Var.y1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        sl6Var.z1(pf6.M0(2131745785, null), tL_error2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.z(tL_error2.text).intValue();
                                        sl6Var.z1(pf6.M0(2131742404, null), pf6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? pf6.G(intValue, "Seconds", new Object[0]) : pf6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (sl6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(sl6Var.getParentActivity());
                                        String str = tL_auth_passwordRecovery.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            psb psbVar = new psb();
                                            psbVar.a |= 256;
                                            psbVar.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            psbVar.c = i2;
                                            valueOf.setSpan(new qsb(psbVar, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = ol.n0(pf6.M0(2131745794, null), valueOf);
                                        pd pdVar = alertDialog$Builder.a;
                                        pdVar.U = n0;
                                        pdVar.S = pf6.M0(2131745792, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(pf6.M0(2131751728, null), new x54(nj6Var2, tL_auth_passwordRecovery, (byte) 24));
                                        Dialog showDialog = sl6Var.showDialog(pdVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                sl6 sl6Var2 = nj6Var2.E;
                                nj6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) sl6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new lj6(nj6Var2, b4), 8);
                                    break;
                                } else if (!(tLObject2 instanceof TLRPC.TL_auth_authorization)) {
                                    sl6Var2.y1(false, true);
                                    if (!tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                            sl6Var2.z1(pf6.M0(2131745785, null), tL_error2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.z(tL_error2.text).intValue();
                                            sl6Var2.z1(pf6.M0(2131745785, null), pf6.a0("FloodWaitTime", null, 2131750638, intValue2 < 60 ? pf6.G(intValue2, "Seconds", new Object[0]) : pf6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (sl6Var2.getParentActivity() != null) {
                                        nj6Var2.a.setText("");
                                        sl6.E1(nj6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    sl6Var2.K1(false, true);
                                    nj6Var2.postDelayed(new x96(nj6Var2, tLObject2, (byte) 13), 150L);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 1;
                ol.d3(new Runnable() { // from class: mj6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        nj6 nj6Var2 = nj6Var;
                        byte b4 = 0;
                        switch (b32) {
                            case 0:
                                if (tL_error2 == null) {
                                    nj6Var2.n = (TL_account.Password) tLObject2;
                                    nj6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                sl6 sl6Var = nj6Var2.E;
                                sl6Var.y1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        sl6Var.z1(pf6.M0(2131745785, null), tL_error2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.z(tL_error2.text).intValue();
                                        sl6Var.z1(pf6.M0(2131742404, null), pf6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? pf6.G(intValue, "Seconds", new Object[0]) : pf6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (sl6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(sl6Var.getParentActivity());
                                        String str = tL_auth_passwordRecovery.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            psb psbVar = new psb();
                                            psbVar.a |= 256;
                                            psbVar.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            psbVar.c = i2;
                                            valueOf.setSpan(new qsb(psbVar, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = ol.n0(pf6.M0(2131745794, null), valueOf);
                                        pd pdVar = alertDialog$Builder.a;
                                        pdVar.U = n0;
                                        pdVar.S = pf6.M0(2131745792, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(pf6.M0(2131751728, null), new x54(nj6Var2, tL_auth_passwordRecovery, (byte) 24));
                                        Dialog showDialog = sl6Var.showDialog(pdVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                sl6 sl6Var2 = nj6Var2.E;
                                nj6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) sl6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new lj6(nj6Var2, b4), 8);
                                    break;
                                } else if (!(tLObject2 instanceof TLRPC.TL_auth_authorization)) {
                                    sl6Var2.y1(false, true);
                                    if (!tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                            sl6Var2.z1(pf6.M0(2131745785, null), tL_error2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.z(tL_error2.text).intValue();
                                            sl6Var2.z1(pf6.M0(2131745785, null), pf6.a0("FloodWaitTime", null, 2131750638, intValue2 < 60 ? pf6.G(intValue2, "Seconds", new Object[0]) : pf6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (sl6Var2.getParentActivity() != null) {
                                        nj6Var2.a.setText("");
                                        sl6.E1(nj6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    sl6Var2.K1(false, true);
                                    nj6Var2.postDelayed(new x96(nj6Var2, tLObject2, (byte) 13), 150L);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b4 = 2;
                ol.d3(new Runnable() { // from class: mj6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        nj6 nj6Var2 = nj6Var;
                        byte b42 = 0;
                        switch (b32) {
                            case 0:
                                if (tL_error2 == null) {
                                    nj6Var2.n = (TL_account.Password) tLObject2;
                                    nj6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                sl6 sl6Var = nj6Var2.E;
                                sl6Var.y1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        sl6Var.z1(pf6.M0(2131745785, null), tL_error2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.z(tL_error2.text).intValue();
                                        sl6Var.z1(pf6.M0(2131742404, null), pf6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? pf6.G(intValue, "Seconds", new Object[0]) : pf6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (sl6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(sl6Var.getParentActivity());
                                        String str = tL_auth_passwordRecovery.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            psb psbVar = new psb();
                                            psbVar.a |= 256;
                                            psbVar.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            psbVar.c = i2;
                                            valueOf.setSpan(new qsb(psbVar, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = ol.n0(pf6.M0(2131745794, null), valueOf);
                                        pd pdVar = alertDialog$Builder.a;
                                        pdVar.U = n0;
                                        pdVar.S = pf6.M0(2131745792, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(pf6.M0(2131751728, null), new x54(nj6Var2, tL_auth_passwordRecovery, (byte) 24));
                                        Dialog showDialog = sl6Var.showDialog(pdVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                sl6 sl6Var2 = nj6Var2.E;
                                nj6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) sl6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new lj6(nj6Var2, b42), 8);
                                    break;
                                } else if (!(tLObject2 instanceof TLRPC.TL_auth_authorization)) {
                                    sl6Var2.y1(false, true);
                                    if (!tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                            sl6Var2.z1(pf6.M0(2131745785, null), tL_error2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.z(tL_error2.text).intValue();
                                            sl6Var2.z1(pf6.M0(2131745785, null), pf6.a0("FloodWaitTime", null, 2131750638, intValue2 < 60 ? pf6.G(intValue2, "Seconds", new Object[0]) : pf6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (sl6Var2.getParentActivity() != null) {
                                        nj6Var2.a.setText("");
                                        sl6.E1(nj6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    sl6Var2.K1(false, true);
                                    nj6Var2.postDelayed(new x96(nj6Var2, tLObject2, (byte) 13), 150L);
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
