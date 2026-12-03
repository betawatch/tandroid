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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mj6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oj6 b;

    public /* synthetic */ mj6(oj6 oj6Var, byte b) {
        this.a = b;
        this.b = oj6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final oj6 oj6Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                pl.e3(new Runnable() { // from class: nj6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        oj6 oj6Var2 = oj6Var;
                        byte b4 = 0;
                        switch (b3) {
                            case 0:
                                if (tL_error2 == null) {
                                    oj6Var2.n = (TL_account.Password) tLObject2;
                                    oj6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                tl6 tl6Var = oj6Var2.E;
                                tl6Var.y1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        tl6Var.z1(qf6.M0(2131745783, null), tL_error2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.z(tL_error2.text).intValue();
                                        tl6Var.z1(qf6.M0(2131742402, null), qf6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? qf6.G(intValue, "Seconds", new Object[0]) : qf6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (tl6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tl6Var.getParentActivity());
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
                                        SpannableStringBuilder n0 = pl.n0(qf6.M0(2131745792, null), valueOf);
                                        qd qdVar = alertDialog$Builder.a;
                                        qdVar.U = n0;
                                        qdVar.S = qf6.M0(2131745790, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(qf6.M0(2131751728, null), new y54(oj6Var2, tL_auth_passwordRecovery, (byte) 24));
                                        Dialog showDialog = tl6Var.showDialog(qdVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                tl6 tl6Var2 = oj6Var2.E;
                                oj6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) tl6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new mj6(oj6Var2, b4), 8);
                                    break;
                                } else if (!(tLObject2 instanceof TLRPC.TL_auth_authorization)) {
                                    tl6Var2.y1(false, true);
                                    if (!tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                            tl6Var2.z1(qf6.M0(2131745783, null), tL_error2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.z(tL_error2.text).intValue();
                                            tl6Var2.z1(qf6.M0(2131745783, null), qf6.a0("FloodWaitTime", null, 2131750638, intValue2 < 60 ? qf6.G(intValue2, "Seconds", new Object[0]) : qf6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (tl6Var2.getParentActivity() != null) {
                                        oj6Var2.a.setText("");
                                        tl6.E1(oj6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    tl6Var2.K1(false, true);
                                    oj6Var2.postDelayed(new y96(oj6Var2, tLObject2, (byte) 13), 150L);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 1;
                pl.e3(new Runnable() { // from class: nj6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        oj6 oj6Var2 = oj6Var;
                        byte b4 = 0;
                        switch (b32) {
                            case 0:
                                if (tL_error2 == null) {
                                    oj6Var2.n = (TL_account.Password) tLObject2;
                                    oj6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                tl6 tl6Var = oj6Var2.E;
                                tl6Var.y1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        tl6Var.z1(qf6.M0(2131745783, null), tL_error2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.z(tL_error2.text).intValue();
                                        tl6Var.z1(qf6.M0(2131742402, null), qf6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? qf6.G(intValue, "Seconds", new Object[0]) : qf6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (tl6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tl6Var.getParentActivity());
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
                                        SpannableStringBuilder n0 = pl.n0(qf6.M0(2131745792, null), valueOf);
                                        qd qdVar = alertDialog$Builder.a;
                                        qdVar.U = n0;
                                        qdVar.S = qf6.M0(2131745790, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(qf6.M0(2131751728, null), new y54(oj6Var2, tL_auth_passwordRecovery, (byte) 24));
                                        Dialog showDialog = tl6Var.showDialog(qdVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                tl6 tl6Var2 = oj6Var2.E;
                                oj6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) tl6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new mj6(oj6Var2, b4), 8);
                                    break;
                                } else if (!(tLObject2 instanceof TLRPC.TL_auth_authorization)) {
                                    tl6Var2.y1(false, true);
                                    if (!tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                            tl6Var2.z1(qf6.M0(2131745783, null), tL_error2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.z(tL_error2.text).intValue();
                                            tl6Var2.z1(qf6.M0(2131745783, null), qf6.a0("FloodWaitTime", null, 2131750638, intValue2 < 60 ? qf6.G(intValue2, "Seconds", new Object[0]) : qf6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (tl6Var2.getParentActivity() != null) {
                                        oj6Var2.a.setText("");
                                        tl6.E1(oj6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    tl6Var2.K1(false, true);
                                    oj6Var2.postDelayed(new y96(oj6Var2, tLObject2, (byte) 13), 150L);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b4 = 2;
                pl.e3(new Runnable() { // from class: nj6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        oj6 oj6Var2 = oj6Var;
                        byte b42 = 0;
                        switch (b32) {
                            case 0:
                                if (tL_error2 == null) {
                                    oj6Var2.n = (TL_account.Password) tLObject2;
                                    oj6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                tl6 tl6Var = oj6Var2.E;
                                tl6Var.y1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        tl6Var.z1(qf6.M0(2131745783, null), tL_error2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.z(tL_error2.text).intValue();
                                        tl6Var.z1(qf6.M0(2131742402, null), qf6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? qf6.G(intValue, "Seconds", new Object[0]) : qf6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (tl6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tl6Var.getParentActivity());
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
                                        SpannableStringBuilder n0 = pl.n0(qf6.M0(2131745792, null), valueOf);
                                        qd qdVar = alertDialog$Builder.a;
                                        qdVar.U = n0;
                                        qdVar.S = qf6.M0(2131745790, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(qf6.M0(2131751728, null), new y54(oj6Var2, tL_auth_passwordRecovery, (byte) 24));
                                        Dialog showDialog = tl6Var.showDialog(qdVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                tl6 tl6Var2 = oj6Var2.E;
                                oj6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) tl6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new mj6(oj6Var2, b42), 8);
                                    break;
                                } else if (!(tLObject2 instanceof TLRPC.TL_auth_authorization)) {
                                    tl6Var2.y1(false, true);
                                    if (!tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                            tl6Var2.z1(qf6.M0(2131745783, null), tL_error2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.z(tL_error2.text).intValue();
                                            tl6Var2.z1(qf6.M0(2131745783, null), qf6.a0("FloodWaitTime", null, 2131750638, intValue2 < 60 ? qf6.G(intValue2, "Seconds", new Object[0]) : qf6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (tl6Var2.getParentActivity() != null) {
                                        oj6Var2.a.setText("");
                                        tl6.E1(oj6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    tl6Var2.K1(false, true);
                                    oj6Var2.postDelayed(new y96(oj6Var2, tLObject2, (byte) 13), 150L);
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
