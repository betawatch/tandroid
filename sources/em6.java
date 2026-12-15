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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class em6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gm6 b;

    public /* synthetic */ em6(gm6 gm6Var, byte b) {
        this.a = b;
        this.b = gm6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final gm6 gm6Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                bm.f3(new Runnable() { // from class: fm6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        gm6 gm6Var2 = gm6Var;
                        byte b4 = 0;
                        switch (b3) {
                            case 0:
                                if (tL_error2 == null) {
                                    gm6Var2.n = (TL_account.Password) tLObject2;
                                    gm6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                lo6 lo6Var = gm6Var2.E;
                                lo6Var.z1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        lo6Var.A1(ii6.M0(2131745710, null), tL_error2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.z(tL_error2.text).intValue();
                                        lo6Var.A1(ii6.M0(2131742317, null), ii6.a0("FloodWaitTime", null, 2131750640, intValue < 60 ? ii6.G(intValue, "Seconds", new Object[0]) : ii6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (lo6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lo6Var.getParentActivity());
                                        String str = tL_auth_passwordRecovery.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            xwb xwbVar = new xwb();
                                            xwbVar.a |= 256;
                                            xwbVar.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            xwbVar.c = i2;
                                            valueOf.setSpan(new ywb(xwbVar, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = bm.n0(ii6.M0(2131745719, null), valueOf);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.U = n0;
                                        deVar.S = ii6.M0(2131745717, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(ii6.M0(2131751730, null), new v64(gm6Var2, tL_auth_passwordRecovery, (byte) 25));
                                        Dialog showDialog = lo6Var.showDialog(deVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                lo6 lo6Var2 = gm6Var2.E;
                                gm6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) lo6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new em6(gm6Var2, b4), 8);
                                    break;
                                } else if (!(tLObject2 instanceof TLRPC.TL_auth_authorization)) {
                                    lo6Var2.z1(false, true);
                                    if (!tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                            lo6Var2.A1(ii6.M0(2131745710, null), tL_error2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.z(tL_error2.text).intValue();
                                            lo6Var2.A1(ii6.M0(2131745710, null), ii6.a0("FloodWaitTime", null, 2131750640, intValue2 < 60 ? ii6.G(intValue2, "Seconds", new Object[0]) : ii6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (lo6Var2.getParentActivity() != null) {
                                        gm6Var2.a.setText("");
                                        lo6.F1(gm6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    lo6Var2.M1(false, true);
                                    gm6Var2.postDelayed(new a86(gm6Var2, tLObject2, (byte) 18), 150L);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 1;
                bm.f3(new Runnable() { // from class: fm6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        gm6 gm6Var2 = gm6Var;
                        byte b4 = 0;
                        switch (b32) {
                            case 0:
                                if (tL_error2 == null) {
                                    gm6Var2.n = (TL_account.Password) tLObject2;
                                    gm6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                lo6 lo6Var = gm6Var2.E;
                                lo6Var.z1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        lo6Var.A1(ii6.M0(2131745710, null), tL_error2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.z(tL_error2.text).intValue();
                                        lo6Var.A1(ii6.M0(2131742317, null), ii6.a0("FloodWaitTime", null, 2131750640, intValue < 60 ? ii6.G(intValue, "Seconds", new Object[0]) : ii6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (lo6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lo6Var.getParentActivity());
                                        String str = tL_auth_passwordRecovery.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            xwb xwbVar = new xwb();
                                            xwbVar.a |= 256;
                                            xwbVar.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            xwbVar.c = i2;
                                            valueOf.setSpan(new ywb(xwbVar, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = bm.n0(ii6.M0(2131745719, null), valueOf);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.U = n0;
                                        deVar.S = ii6.M0(2131745717, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(ii6.M0(2131751730, null), new v64(gm6Var2, tL_auth_passwordRecovery, (byte) 25));
                                        Dialog showDialog = lo6Var.showDialog(deVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                lo6 lo6Var2 = gm6Var2.E;
                                gm6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) lo6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new em6(gm6Var2, b4), 8);
                                    break;
                                } else if (!(tLObject2 instanceof TLRPC.TL_auth_authorization)) {
                                    lo6Var2.z1(false, true);
                                    if (!tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                            lo6Var2.A1(ii6.M0(2131745710, null), tL_error2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.z(tL_error2.text).intValue();
                                            lo6Var2.A1(ii6.M0(2131745710, null), ii6.a0("FloodWaitTime", null, 2131750640, intValue2 < 60 ? ii6.G(intValue2, "Seconds", new Object[0]) : ii6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (lo6Var2.getParentActivity() != null) {
                                        gm6Var2.a.setText("");
                                        lo6.F1(gm6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    lo6Var2.M1(false, true);
                                    gm6Var2.postDelayed(new a86(gm6Var2, tLObject2, (byte) 18), 150L);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b4 = 2;
                bm.f3(new Runnable() { // from class: fm6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        gm6 gm6Var2 = gm6Var;
                        byte b42 = 0;
                        switch (b32) {
                            case 0:
                                if (tL_error2 == null) {
                                    gm6Var2.n = (TL_account.Password) tLObject2;
                                    gm6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                lo6 lo6Var = gm6Var2.E;
                                lo6Var.z1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        lo6Var.A1(ii6.M0(2131745710, null), tL_error2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.z(tL_error2.text).intValue();
                                        lo6Var.A1(ii6.M0(2131742317, null), ii6.a0("FloodWaitTime", null, 2131750640, intValue < 60 ? ii6.G(intValue, "Seconds", new Object[0]) : ii6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (lo6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lo6Var.getParentActivity());
                                        String str = tL_auth_passwordRecovery.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            xwb xwbVar = new xwb();
                                            xwbVar.a |= 256;
                                            xwbVar.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            xwbVar.c = i2;
                                            valueOf.setSpan(new ywb(xwbVar, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = bm.n0(ii6.M0(2131745719, null), valueOf);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.U = n0;
                                        deVar.S = ii6.M0(2131745717, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(ii6.M0(2131751730, null), new v64(gm6Var2, tL_auth_passwordRecovery, (byte) 25));
                                        Dialog showDialog = lo6Var.showDialog(deVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                lo6 lo6Var2 = gm6Var2.E;
                                gm6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) lo6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new em6(gm6Var2, b42), 8);
                                    break;
                                } else if (!(tLObject2 instanceof TLRPC.TL_auth_authorization)) {
                                    lo6Var2.z1(false, true);
                                    if (!tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                            lo6Var2.A1(ii6.M0(2131745710, null), tL_error2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.z(tL_error2.text).intValue();
                                            lo6Var2.A1(ii6.M0(2131745710, null), ii6.a0("FloodWaitTime", null, 2131750640, intValue2 < 60 ? ii6.G(intValue2, "Seconds", new Object[0]) : ii6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (lo6Var2.getParentActivity() != null) {
                                        gm6Var2.a.setText("");
                                        lo6.F1(gm6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    lo6Var2.M1(false, true);
                                    gm6Var2.postDelayed(new a86(gm6Var2, tLObject2, (byte) 18), 150L);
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
