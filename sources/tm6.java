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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tm6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vm6 b;

    public /* synthetic */ tm6(vm6 vm6Var, byte b) {
        this.a = b;
        this.b = vm6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final vm6 vm6Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                bm.g3(new Runnable() { // from class: um6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        vm6 vm6Var2 = vm6Var;
                        byte b4 = 0;
                        switch (b3) {
                            case 0:
                                if (tL_error2 == null) {
                                    vm6Var2.n = (TL_account.Password) tLObject2;
                                    vm6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                cp6 cp6Var = vm6Var2.E;
                                cp6Var.H1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        cp6Var.I1(wi6.M0(2131745660, null), tL_error2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.z(tL_error2.text).intValue();
                                        cp6Var.I1(wi6.M0(2131742234, null), wi6.a0("FloodWaitTime", null, 2131750637, intValue < 60 ? wi6.G(intValue, "Seconds", new Object[0]) : wi6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (cp6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(cp6Var.getParentActivity());
                                        String str = tL_auth_passwordRecovery.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            gzb gzbVar = new gzb();
                                            gzbVar.a |= 256;
                                            gzbVar.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            gzbVar.c = i2;
                                            valueOf.setSpan(new hzb(gzbVar, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = bm.n0(wi6.M0(2131745669, null), valueOf);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.U = n0;
                                        deVar.S = wi6.M0(2131745667, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(wi6.M0(2131751727, null), new t64(vm6Var2, tL_auth_passwordRecovery, (byte) 25));
                                        Dialog showDialog = cp6Var.showDialog(deVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                cp6 cp6Var2 = vm6Var2.E;
                                vm6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                                    i = ((e) cp6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getPassword, new tm6(vm6Var2, b4), 8);
                                    break;
                                } else if (!(tLObject2 instanceof TLRPC.TL_auth_authorization)) {
                                    cp6Var2.H1(false, true);
                                    if (!tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                            cp6Var2.I1(wi6.M0(2131745660, null), tL_error2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.z(tL_error2.text).intValue();
                                            cp6Var2.I1(wi6.M0(2131745660, null), wi6.a0("FloodWaitTime", null, 2131750637, intValue2 < 60 ? wi6.G(intValue2, "Seconds", new Object[0]) : wi6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (cp6Var2.getParentActivity() != null) {
                                        vm6Var2.a.setText("");
                                        cp6.N1(vm6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    cp6Var2.U1(false, true);
                                    vm6Var2.postDelayed(new n86(vm6Var2, tLObject2, (byte) 19), 150L);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 1;
                bm.g3(new Runnable() { // from class: um6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        vm6 vm6Var2 = vm6Var;
                        byte b4 = 0;
                        switch (b32) {
                            case 0:
                                if (tL_error2 == null) {
                                    vm6Var2.n = (TL_account.Password) tLObject2;
                                    vm6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                cp6 cp6Var = vm6Var2.E;
                                cp6Var.H1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        cp6Var.I1(wi6.M0(2131745660, null), tL_error2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.z(tL_error2.text).intValue();
                                        cp6Var.I1(wi6.M0(2131742234, null), wi6.a0("FloodWaitTime", null, 2131750637, intValue < 60 ? wi6.G(intValue, "Seconds", new Object[0]) : wi6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (cp6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(cp6Var.getParentActivity());
                                        String str = tL_auth_passwordRecovery.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            gzb gzbVar = new gzb();
                                            gzbVar.a |= 256;
                                            gzbVar.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            gzbVar.c = i2;
                                            valueOf.setSpan(new hzb(gzbVar, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = bm.n0(wi6.M0(2131745669, null), valueOf);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.U = n0;
                                        deVar.S = wi6.M0(2131745667, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(wi6.M0(2131751727, null), new t64(vm6Var2, tL_auth_passwordRecovery, (byte) 25));
                                        Dialog showDialog = cp6Var.showDialog(deVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                cp6 cp6Var2 = vm6Var2.E;
                                vm6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                                    i = ((e) cp6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getPassword, new tm6(vm6Var2, b4), 8);
                                    break;
                                } else if (!(tLObject2 instanceof TLRPC.TL_auth_authorization)) {
                                    cp6Var2.H1(false, true);
                                    if (!tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                            cp6Var2.I1(wi6.M0(2131745660, null), tL_error2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.z(tL_error2.text).intValue();
                                            cp6Var2.I1(wi6.M0(2131745660, null), wi6.a0("FloodWaitTime", null, 2131750637, intValue2 < 60 ? wi6.G(intValue2, "Seconds", new Object[0]) : wi6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (cp6Var2.getParentActivity() != null) {
                                        vm6Var2.a.setText("");
                                        cp6.N1(vm6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    cp6Var2.U1(false, true);
                                    vm6Var2.postDelayed(new n86(vm6Var2, tLObject2, (byte) 19), 150L);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b4 = 2;
                bm.g3(new Runnable() { // from class: um6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        vm6 vm6Var2 = vm6Var;
                        byte b42 = 0;
                        switch (b32) {
                            case 0:
                                if (tL_error2 == null) {
                                    vm6Var2.n = (TL_account.Password) tLObject2;
                                    vm6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                cp6 cp6Var = vm6Var2.E;
                                cp6Var.H1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        cp6Var.I1(wi6.M0(2131745660, null), tL_error2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.z(tL_error2.text).intValue();
                                        cp6Var.I1(wi6.M0(2131742234, null), wi6.a0("FloodWaitTime", null, 2131750637, intValue < 60 ? wi6.G(intValue, "Seconds", new Object[0]) : wi6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (cp6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(cp6Var.getParentActivity());
                                        String str = tL_auth_passwordRecovery.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            gzb gzbVar = new gzb();
                                            gzbVar.a |= 256;
                                            gzbVar.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            gzbVar.c = i2;
                                            valueOf.setSpan(new hzb(gzbVar, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = bm.n0(wi6.M0(2131745669, null), valueOf);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.U = n0;
                                        deVar.S = wi6.M0(2131745667, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(wi6.M0(2131751727, null), new t64(vm6Var2, tL_auth_passwordRecovery, (byte) 25));
                                        Dialog showDialog = cp6Var.showDialog(deVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                cp6 cp6Var2 = vm6Var2.E;
                                vm6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                                    i = ((e) cp6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getPassword, new tm6(vm6Var2, b42), 8);
                                    break;
                                } else if (!(tLObject2 instanceof TLRPC.TL_auth_authorization)) {
                                    cp6Var2.H1(false, true);
                                    if (!tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                            cp6Var2.I1(wi6.M0(2131745660, null), tL_error2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.z(tL_error2.text).intValue();
                                            cp6Var2.I1(wi6.M0(2131745660, null), wi6.a0("FloodWaitTime", null, 2131750637, intValue2 < 60 ? wi6.G(intValue2, "Seconds", new Object[0]) : wi6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (cp6Var2.getParentActivity() != null) {
                                        vm6Var2.a.setText("");
                                        cp6.N1(vm6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    cp6Var2.U1(false, true);
                                    vm6Var2.postDelayed(new n86(vm6Var2, tLObject2, (byte) 19), 150L);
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
