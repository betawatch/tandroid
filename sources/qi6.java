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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qi6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ si6 b;

    public /* synthetic */ qi6(si6 si6Var, byte b) {
        this.a = b;
        this.b = si6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final si6 si6Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                gl.d3(new Runnable() { // from class: ri6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        si6 si6Var2 = si6Var;
                        byte b4 = 0;
                        switch (b3) {
                            case 0:
                                if (tL_error2 == null) {
                                    si6Var2.n = (TL_account.Password) tLObject2;
                                    si6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                xk6 xk6Var = si6Var2.E;
                                xk6Var.y1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        xk6Var.z1(ue6.M0(2131745788, null), tL_error2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.z(tL_error2.text).intValue();
                                        xk6Var.z1(ue6.M0(2131742408, null), ue6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? ue6.G(intValue, "Seconds", new Object[0]) : ue6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (xk6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xk6Var.getParentActivity());
                                        String str = tL_auth_passwordRecovery.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            wrb wrbVar = new wrb();
                                            wrbVar.a |= 256;
                                            wrbVar.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            wrbVar.c = i2;
                                            valueOf.setSpan(new xrb(wrbVar, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = gl.n0(ue6.M0(2131745797, null), valueOf);
                                        hd hdVar = alertDialog$Builder.a;
                                        hdVar.U = n0;
                                        hdVar.S = ue6.M0(2131745795, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(ue6.M0(2131751728, null), new c54(si6Var2, tL_auth_passwordRecovery, (byte) 24));
                                        Dialog showDialog = xk6Var.showDialog(hdVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                xk6 xk6Var2 = si6Var2.E;
                                si6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) xk6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new qi6(si6Var2, b4), 8);
                                    break;
                                } else if (!(tLObject2 instanceof TLRPC.TL_auth_authorization)) {
                                    xk6Var2.y1(false, true);
                                    if (!tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                            xk6Var2.z1(ue6.M0(2131745788, null), tL_error2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.z(tL_error2.text).intValue();
                                            xk6Var2.z1(ue6.M0(2131745788, null), ue6.a0("FloodWaitTime", null, 2131750638, intValue2 < 60 ? ue6.G(intValue2, "Seconds", new Object[0]) : ue6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (xk6Var2.getParentActivity() != null) {
                                        si6Var2.a.setText("");
                                        xk6.E1(si6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    xk6Var2.K1(false, true);
                                    si6Var2.postDelayed(new c96(si6Var2, tLObject2, (byte) 13), 150L);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 1;
                gl.d3(new Runnable() { // from class: ri6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        si6 si6Var2 = si6Var;
                        byte b4 = 0;
                        switch (b32) {
                            case 0:
                                if (tL_error2 == null) {
                                    si6Var2.n = (TL_account.Password) tLObject2;
                                    si6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                xk6 xk6Var = si6Var2.E;
                                xk6Var.y1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        xk6Var.z1(ue6.M0(2131745788, null), tL_error2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.z(tL_error2.text).intValue();
                                        xk6Var.z1(ue6.M0(2131742408, null), ue6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? ue6.G(intValue, "Seconds", new Object[0]) : ue6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (xk6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xk6Var.getParentActivity());
                                        String str = tL_auth_passwordRecovery.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            wrb wrbVar = new wrb();
                                            wrbVar.a |= 256;
                                            wrbVar.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            wrbVar.c = i2;
                                            valueOf.setSpan(new xrb(wrbVar, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = gl.n0(ue6.M0(2131745797, null), valueOf);
                                        hd hdVar = alertDialog$Builder.a;
                                        hdVar.U = n0;
                                        hdVar.S = ue6.M0(2131745795, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(ue6.M0(2131751728, null), new c54(si6Var2, tL_auth_passwordRecovery, (byte) 24));
                                        Dialog showDialog = xk6Var.showDialog(hdVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                xk6 xk6Var2 = si6Var2.E;
                                si6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) xk6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new qi6(si6Var2, b4), 8);
                                    break;
                                } else if (!(tLObject2 instanceof TLRPC.TL_auth_authorization)) {
                                    xk6Var2.y1(false, true);
                                    if (!tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                            xk6Var2.z1(ue6.M0(2131745788, null), tL_error2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.z(tL_error2.text).intValue();
                                            xk6Var2.z1(ue6.M0(2131745788, null), ue6.a0("FloodWaitTime", null, 2131750638, intValue2 < 60 ? ue6.G(intValue2, "Seconds", new Object[0]) : ue6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (xk6Var2.getParentActivity() != null) {
                                        si6Var2.a.setText("");
                                        xk6.E1(si6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    xk6Var2.K1(false, true);
                                    si6Var2.postDelayed(new c96(si6Var2, tLObject2, (byte) 13), 150L);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b4 = 2;
                gl.d3(new Runnable() { // from class: ri6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        si6 si6Var2 = si6Var;
                        byte b42 = 0;
                        switch (b32) {
                            case 0:
                                if (tL_error2 == null) {
                                    si6Var2.n = (TL_account.Password) tLObject2;
                                    si6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                xk6 xk6Var = si6Var2.E;
                                xk6Var.y1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        xk6Var.z1(ue6.M0(2131745788, null), tL_error2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.z(tL_error2.text).intValue();
                                        xk6Var.z1(ue6.M0(2131742408, null), ue6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? ue6.G(intValue, "Seconds", new Object[0]) : ue6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (xk6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xk6Var.getParentActivity());
                                        String str = tL_auth_passwordRecovery.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            wrb wrbVar = new wrb();
                                            wrbVar.a |= 256;
                                            wrbVar.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            wrbVar.c = i2;
                                            valueOf.setSpan(new xrb(wrbVar, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = gl.n0(ue6.M0(2131745797, null), valueOf);
                                        hd hdVar = alertDialog$Builder.a;
                                        hdVar.U = n0;
                                        hdVar.S = ue6.M0(2131745795, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(ue6.M0(2131751728, null), new c54(si6Var2, tL_auth_passwordRecovery, (byte) 24));
                                        Dialog showDialog = xk6Var.showDialog(hdVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                xk6 xk6Var2 = si6Var2.E;
                                si6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) xk6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new qi6(si6Var2, b42), 8);
                                    break;
                                } else if (!(tLObject2 instanceof TLRPC.TL_auth_authorization)) {
                                    xk6Var2.y1(false, true);
                                    if (!tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                            xk6Var2.z1(ue6.M0(2131745788, null), tL_error2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.z(tL_error2.text).intValue();
                                            xk6Var2.z1(ue6.M0(2131745788, null), ue6.a0("FloodWaitTime", null, 2131750638, intValue2 < 60 ? ue6.G(intValue2, "Seconds", new Object[0]) : ue6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (xk6Var2.getParentActivity() != null) {
                                        si6Var2.a.setText("");
                                        xk6.E1(si6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    xk6Var2.K1(false, true);
                                    si6Var2.postDelayed(new c96(si6Var2, tLObject2, (byte) 13), 150L);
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
