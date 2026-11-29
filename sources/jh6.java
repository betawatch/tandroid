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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jh6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mh6 b;

    public /* synthetic */ jh6(mh6 mh6Var, byte b) {
        this.a = b;
        this.b = mh6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final mh6 mh6Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                hm.c3(new Runnable() { // from class: kh6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        mh6 mh6Var2 = mh6Var;
                        byte b4 = 0;
                        switch (b3) {
                            case 0:
                                if (tL_error2 == null) {
                                    mh6Var2.n = (TL_account.Password) tLObject2;
                                    mh6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                rj6 rj6Var = mh6Var2.E;
                                rj6Var.y1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        rj6Var.z1(nd6.M0(2131745766, null), tL_error2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.z(tL_error2.text).intValue();
                                        rj6Var.z1(nd6.M0(2131742459, null), nd6.a0("FloodWaitTime", null, 2131750614, intValue < 60 ? nd6.G(intValue, "Seconds", new Object[0]) : nd6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (rj6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rj6Var.getParentActivity());
                                        String str = tL_auth_passwordRecovery.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            spb spbVar = new spb();
                                            spbVar.a |= 256;
                                            spbVar.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            spbVar.c = i2;
                                            valueOf.setSpan(new tpb(spbVar, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder m0 = hm.m0(nd6.M0(2131745775, null), valueOf);
                                        ie ieVar = alertDialog$Builder.a;
                                        ieVar.U = m0;
                                        ieVar.S = nd6.M0(2131745773, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(nd6.M0(2131751704, null), new z44(mh6Var2, tL_auth_passwordRecovery, (byte) 24));
                                        Dialog showDialog = rj6Var.showDialog(ieVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                rj6 rj6Var2 = mh6Var2.E;
                                mh6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) rj6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new jh6(mh6Var2, b4), 8);
                                    break;
                                } else if (!(tLObject2 instanceof TLRPC.TL_auth_authorization)) {
                                    rj6Var2.y1(false, true);
                                    if (!tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                            rj6Var2.z1(nd6.M0(2131745766, null), tL_error2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.z(tL_error2.text).intValue();
                                            rj6Var2.z1(nd6.M0(2131745766, null), nd6.a0("FloodWaitTime", null, 2131750614, intValue2 < 60 ? nd6.G(intValue2, "Seconds", new Object[0]) : nd6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (rj6Var2.getParentActivity() != null) {
                                        mh6Var2.a.setText("");
                                        rj6.E1(mh6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    rj6Var2.K1(false, true);
                                    mh6Var2.postDelayed(new x56(mh6Var2, tLObject2, (byte) 14), 150L);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 1;
                hm.c3(new Runnable() { // from class: kh6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        mh6 mh6Var2 = mh6Var;
                        byte b4 = 0;
                        switch (b32) {
                            case 0:
                                if (tL_error2 == null) {
                                    mh6Var2.n = (TL_account.Password) tLObject2;
                                    mh6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                rj6 rj6Var = mh6Var2.E;
                                rj6Var.y1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        rj6Var.z1(nd6.M0(2131745766, null), tL_error2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.z(tL_error2.text).intValue();
                                        rj6Var.z1(nd6.M0(2131742459, null), nd6.a0("FloodWaitTime", null, 2131750614, intValue < 60 ? nd6.G(intValue, "Seconds", new Object[0]) : nd6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (rj6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rj6Var.getParentActivity());
                                        String str = tL_auth_passwordRecovery.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            spb spbVar = new spb();
                                            spbVar.a |= 256;
                                            spbVar.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            spbVar.c = i2;
                                            valueOf.setSpan(new tpb(spbVar, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder m0 = hm.m0(nd6.M0(2131745775, null), valueOf);
                                        ie ieVar = alertDialog$Builder.a;
                                        ieVar.U = m0;
                                        ieVar.S = nd6.M0(2131745773, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(nd6.M0(2131751704, null), new z44(mh6Var2, tL_auth_passwordRecovery, (byte) 24));
                                        Dialog showDialog = rj6Var.showDialog(ieVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                rj6 rj6Var2 = mh6Var2.E;
                                mh6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) rj6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new jh6(mh6Var2, b4), 8);
                                    break;
                                } else if (!(tLObject2 instanceof TLRPC.TL_auth_authorization)) {
                                    rj6Var2.y1(false, true);
                                    if (!tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                            rj6Var2.z1(nd6.M0(2131745766, null), tL_error2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.z(tL_error2.text).intValue();
                                            rj6Var2.z1(nd6.M0(2131745766, null), nd6.a0("FloodWaitTime", null, 2131750614, intValue2 < 60 ? nd6.G(intValue2, "Seconds", new Object[0]) : nd6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (rj6Var2.getParentActivity() != null) {
                                        mh6Var2.a.setText("");
                                        rj6.E1(mh6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    rj6Var2.K1(false, true);
                                    mh6Var2.postDelayed(new x56(mh6Var2, tLObject2, (byte) 14), 150L);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b4 = 2;
                hm.c3(new Runnable() { // from class: kh6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        mh6 mh6Var2 = mh6Var;
                        byte b42 = 0;
                        switch (b32) {
                            case 0:
                                if (tL_error2 == null) {
                                    mh6Var2.n = (TL_account.Password) tLObject2;
                                    mh6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                rj6 rj6Var = mh6Var2.E;
                                rj6Var.y1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        rj6Var.z1(nd6.M0(2131745766, null), tL_error2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.z(tL_error2.text).intValue();
                                        rj6Var.z1(nd6.M0(2131742459, null), nd6.a0("FloodWaitTime", null, 2131750614, intValue < 60 ? nd6.G(intValue, "Seconds", new Object[0]) : nd6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (rj6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rj6Var.getParentActivity());
                                        String str = tL_auth_passwordRecovery.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            spb spbVar = new spb();
                                            spbVar.a |= 256;
                                            spbVar.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            spbVar.c = i2;
                                            valueOf.setSpan(new tpb(spbVar, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder m0 = hm.m0(nd6.M0(2131745775, null), valueOf);
                                        ie ieVar = alertDialog$Builder.a;
                                        ieVar.U = m0;
                                        ieVar.S = nd6.M0(2131745773, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(nd6.M0(2131751704, null), new z44(mh6Var2, tL_auth_passwordRecovery, (byte) 24));
                                        Dialog showDialog = rj6Var.showDialog(ieVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                rj6 rj6Var2 = mh6Var2.E;
                                mh6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) rj6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new jh6(mh6Var2, b42), 8);
                                    break;
                                } else if (!(tLObject2 instanceof TLRPC.TL_auth_authorization)) {
                                    rj6Var2.y1(false, true);
                                    if (!tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                            rj6Var2.z1(nd6.M0(2131745766, null), tL_error2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.z(tL_error2.text).intValue();
                                            rj6Var2.z1(nd6.M0(2131745766, null), nd6.a0("FloodWaitTime", null, 2131750614, intValue2 < 60 ? nd6.G(intValue2, "Seconds", new Object[0]) : nd6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (rj6Var2.getParentActivity() != null) {
                                        mh6Var2.a.setText("");
                                        rj6.E1(mh6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    rj6Var2.K1(false, true);
                                    mh6Var2.postDelayed(new x56(mh6Var2, tLObject2, (byte) 14), 150L);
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
