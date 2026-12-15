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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gm6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ im6 b;

    public /* synthetic */ gm6(im6 im6Var, byte b) {
        this.a = b;
        this.b = im6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final im6 im6Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                bm.f3(new Runnable() { // from class: hm6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        im6 im6Var2 = im6Var;
                        byte b4 = 0;
                        switch (b3) {
                            case 0:
                                if (tL_error2 == null) {
                                    im6Var2.n = (TL_account.Password) tLObject2;
                                    im6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                no6 no6Var = im6Var2.E;
                                no6Var.z1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        no6Var.A1(ki6.M0(2131745710, null), tL_error2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.z(tL_error2.text).intValue();
                                        no6Var.A1(ki6.M0(2131742317, null), ki6.a0("FloodWaitTime", null, 2131750640, intValue < 60 ? ki6.G(intValue, "Seconds", new Object[0]) : ki6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (no6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(no6Var.getParentActivity());
                                        String str = tL_auth_passwordRecovery.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            zwb zwbVar = new zwb();
                                            zwbVar.a |= 256;
                                            zwbVar.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            zwbVar.c = i2;
                                            valueOf.setSpan(new axb(zwbVar, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = bm.n0(ki6.M0(2131745719, null), valueOf);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.U = n0;
                                        deVar.S = ki6.M0(2131745717, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(ki6.M0(2131751730, null), new v64(im6Var2, tL_auth_passwordRecovery, (byte) 25));
                                        Dialog showDialog = no6Var.showDialog(deVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                no6 no6Var2 = im6Var2.E;
                                im6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) no6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new gm6(im6Var2, b4), 8);
                                    break;
                                } else if (!(tLObject2 instanceof TLRPC.TL_auth_authorization)) {
                                    no6Var2.z1(false, true);
                                    if (!tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                            no6Var2.A1(ki6.M0(2131745710, null), tL_error2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.z(tL_error2.text).intValue();
                                            no6Var2.A1(ki6.M0(2131745710, null), ki6.a0("FloodWaitTime", null, 2131750640, intValue2 < 60 ? ki6.G(intValue2, "Seconds", new Object[0]) : ki6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (no6Var2.getParentActivity() != null) {
                                        im6Var2.a.setText("");
                                        no6.F1(im6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    no6Var2.M1(false, true);
                                    im6Var2.postDelayed(new d86(im6Var2, tLObject2, (byte) 18), 150L);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 1;
                bm.f3(new Runnable() { // from class: hm6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        im6 im6Var2 = im6Var;
                        byte b4 = 0;
                        switch (b32) {
                            case 0:
                                if (tL_error2 == null) {
                                    im6Var2.n = (TL_account.Password) tLObject2;
                                    im6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                no6 no6Var = im6Var2.E;
                                no6Var.z1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        no6Var.A1(ki6.M0(2131745710, null), tL_error2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.z(tL_error2.text).intValue();
                                        no6Var.A1(ki6.M0(2131742317, null), ki6.a0("FloodWaitTime", null, 2131750640, intValue < 60 ? ki6.G(intValue, "Seconds", new Object[0]) : ki6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (no6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(no6Var.getParentActivity());
                                        String str = tL_auth_passwordRecovery.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            zwb zwbVar = new zwb();
                                            zwbVar.a |= 256;
                                            zwbVar.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            zwbVar.c = i2;
                                            valueOf.setSpan(new axb(zwbVar, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = bm.n0(ki6.M0(2131745719, null), valueOf);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.U = n0;
                                        deVar.S = ki6.M0(2131745717, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(ki6.M0(2131751730, null), new v64(im6Var2, tL_auth_passwordRecovery, (byte) 25));
                                        Dialog showDialog = no6Var.showDialog(deVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                no6 no6Var2 = im6Var2.E;
                                im6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) no6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new gm6(im6Var2, b4), 8);
                                    break;
                                } else if (!(tLObject2 instanceof TLRPC.TL_auth_authorization)) {
                                    no6Var2.z1(false, true);
                                    if (!tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                            no6Var2.A1(ki6.M0(2131745710, null), tL_error2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.z(tL_error2.text).intValue();
                                            no6Var2.A1(ki6.M0(2131745710, null), ki6.a0("FloodWaitTime", null, 2131750640, intValue2 < 60 ? ki6.G(intValue2, "Seconds", new Object[0]) : ki6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (no6Var2.getParentActivity() != null) {
                                        im6Var2.a.setText("");
                                        no6.F1(im6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    no6Var2.M1(false, true);
                                    im6Var2.postDelayed(new d86(im6Var2, tLObject2, (byte) 18), 150L);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b4 = 2;
                bm.f3(new Runnable() { // from class: hm6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        im6 im6Var2 = im6Var;
                        byte b42 = 0;
                        switch (b32) {
                            case 0:
                                if (tL_error2 == null) {
                                    im6Var2.n = (TL_account.Password) tLObject2;
                                    im6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                no6 no6Var = im6Var2.E;
                                no6Var.z1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        no6Var.A1(ki6.M0(2131745710, null), tL_error2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.z(tL_error2.text).intValue();
                                        no6Var.A1(ki6.M0(2131742317, null), ki6.a0("FloodWaitTime", null, 2131750640, intValue < 60 ? ki6.G(intValue, "Seconds", new Object[0]) : ki6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (no6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(no6Var.getParentActivity());
                                        String str = tL_auth_passwordRecovery.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            zwb zwbVar = new zwb();
                                            zwbVar.a |= 256;
                                            zwbVar.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            zwbVar.c = i2;
                                            valueOf.setSpan(new axb(zwbVar, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = bm.n0(ki6.M0(2131745719, null), valueOf);
                                        de deVar = alertDialog$Builder.a;
                                        deVar.U = n0;
                                        deVar.S = ki6.M0(2131745717, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(ki6.M0(2131751730, null), new v64(im6Var2, tL_auth_passwordRecovery, (byte) 25));
                                        Dialog showDialog = no6Var.showDialog(deVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                no6 no6Var2 = im6Var2.E;
                                im6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) no6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new gm6(im6Var2, b42), 8);
                                    break;
                                } else if (!(tLObject2 instanceof TLRPC.TL_auth_authorization)) {
                                    no6Var2.z1(false, true);
                                    if (!tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                            no6Var2.A1(ki6.M0(2131745710, null), tL_error2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.z(tL_error2.text).intValue();
                                            no6Var2.A1(ki6.M0(2131745710, null), ki6.a0("FloodWaitTime", null, 2131750640, intValue2 < 60 ? ki6.G(intValue2, "Seconds", new Object[0]) : ki6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (no6Var2.getParentActivity() != null) {
                                        im6Var2.a.setText("");
                                        no6.F1(im6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    no6Var2.M1(false, true);
                                    im6Var2.postDelayed(new d86(im6Var2, tLObject2, (byte) 18), 150L);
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
