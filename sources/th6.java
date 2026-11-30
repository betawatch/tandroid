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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class th6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vh6 b;

    public /* synthetic */ th6(vh6 vh6Var, byte b) {
        this.a = b;
        this.b = vh6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final vh6 vh6Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                hl.d3(new Runnable() { // from class: uh6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        vh6 vh6Var2 = vh6Var;
                        byte b4 = 0;
                        switch (b3) {
                            case 0:
                                if (tL_error2 == null) {
                                    vh6Var2.n = (TL_account.Password) tLObject2;
                                    vh6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                ak6 ak6Var = vh6Var2.E;
                                ak6Var.x1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        ak6Var.y1(xd6.M0(2131745790, null), tL_error2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.z(tL_error2.text).intValue();
                                        ak6Var.y1(xd6.M0(2131742410, null), xd6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? xd6.G(intValue, "Seconds", new Object[0]) : xd6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (ak6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ak6Var.getParentActivity());
                                        String str = tL_auth_passwordRecovery.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            pqb pqbVar = new pqb();
                                            pqbVar.a |= 256;
                                            pqbVar.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            pqbVar.c = i2;
                                            valueOf.setSpan(new qqb(pqbVar, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = hl.n0(xd6.M0(2131745799, null), valueOf);
                                        id idVar = alertDialog$Builder.a;
                                        idVar.U = n0;
                                        idVar.S = xd6.M0(2131745797, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(xd6.M0(2131751728, null), new g44(vh6Var2, tL_auth_passwordRecovery, (byte) 24));
                                        Dialog showDialog = ak6Var.showDialog(idVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                ak6 ak6Var2 = vh6Var2.E;
                                vh6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) ak6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new th6(vh6Var2, b4), 8);
                                    break;
                                } else if (!(tLObject2 instanceof TLRPC.TL_auth_authorization)) {
                                    ak6Var2.x1(false, true);
                                    if (!tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                            ak6Var2.y1(xd6.M0(2131745790, null), tL_error2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.z(tL_error2.text).intValue();
                                            ak6Var2.y1(xd6.M0(2131745790, null), xd6.a0("FloodWaitTime", null, 2131750638, intValue2 < 60 ? xd6.G(intValue2, "Seconds", new Object[0]) : xd6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (ak6Var2.getParentActivity() != null) {
                                        vh6Var2.a.setText("");
                                        ak6.D1(vh6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    ak6Var2.J1(false, true);
                                    vh6Var2.postDelayed(new f66(vh6Var2, tLObject2, (byte) 14), 150L);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 1;
                hl.d3(new Runnable() { // from class: uh6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        vh6 vh6Var2 = vh6Var;
                        byte b4 = 0;
                        switch (b32) {
                            case 0:
                                if (tL_error2 == null) {
                                    vh6Var2.n = (TL_account.Password) tLObject2;
                                    vh6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                ak6 ak6Var = vh6Var2.E;
                                ak6Var.x1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        ak6Var.y1(xd6.M0(2131745790, null), tL_error2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.z(tL_error2.text).intValue();
                                        ak6Var.y1(xd6.M0(2131742410, null), xd6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? xd6.G(intValue, "Seconds", new Object[0]) : xd6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (ak6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ak6Var.getParentActivity());
                                        String str = tL_auth_passwordRecovery.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            pqb pqbVar = new pqb();
                                            pqbVar.a |= 256;
                                            pqbVar.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            pqbVar.c = i2;
                                            valueOf.setSpan(new qqb(pqbVar, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = hl.n0(xd6.M0(2131745799, null), valueOf);
                                        id idVar = alertDialog$Builder.a;
                                        idVar.U = n0;
                                        idVar.S = xd6.M0(2131745797, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(xd6.M0(2131751728, null), new g44(vh6Var2, tL_auth_passwordRecovery, (byte) 24));
                                        Dialog showDialog = ak6Var.showDialog(idVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                ak6 ak6Var2 = vh6Var2.E;
                                vh6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) ak6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new th6(vh6Var2, b4), 8);
                                    break;
                                } else if (!(tLObject2 instanceof TLRPC.TL_auth_authorization)) {
                                    ak6Var2.x1(false, true);
                                    if (!tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                            ak6Var2.y1(xd6.M0(2131745790, null), tL_error2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.z(tL_error2.text).intValue();
                                            ak6Var2.y1(xd6.M0(2131745790, null), xd6.a0("FloodWaitTime", null, 2131750638, intValue2 < 60 ? xd6.G(intValue2, "Seconds", new Object[0]) : xd6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (ak6Var2.getParentActivity() != null) {
                                        vh6Var2.a.setText("");
                                        ak6.D1(vh6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    ak6Var2.J1(false, true);
                                    vh6Var2.postDelayed(new f66(vh6Var2, tLObject2, (byte) 14), 150L);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b4 = 2;
                hl.d3(new Runnable() { // from class: uh6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        vh6 vh6Var2 = vh6Var;
                        byte b42 = 0;
                        switch (b32) {
                            case 0:
                                if (tL_error2 == null) {
                                    vh6Var2.n = (TL_account.Password) tLObject2;
                                    vh6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                ak6 ak6Var = vh6Var2.E;
                                ak6Var.x1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        ak6Var.y1(xd6.M0(2131745790, null), tL_error2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.z(tL_error2.text).intValue();
                                        ak6Var.y1(xd6.M0(2131742410, null), xd6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? xd6.G(intValue, "Seconds", new Object[0]) : xd6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (ak6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ak6Var.getParentActivity());
                                        String str = tL_auth_passwordRecovery.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            pqb pqbVar = new pqb();
                                            pqbVar.a |= 256;
                                            pqbVar.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            pqbVar.c = i2;
                                            valueOf.setSpan(new qqb(pqbVar, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = hl.n0(xd6.M0(2131745799, null), valueOf);
                                        id idVar = alertDialog$Builder.a;
                                        idVar.U = n0;
                                        idVar.S = xd6.M0(2131745797, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(xd6.M0(2131751728, null), new g44(vh6Var2, tL_auth_passwordRecovery, (byte) 24));
                                        Dialog showDialog = ak6Var.showDialog(idVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                ak6 ak6Var2 = vh6Var2.E;
                                vh6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) ak6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new th6(vh6Var2, b42), 8);
                                    break;
                                } else if (!(tLObject2 instanceof TLRPC.TL_auth_authorization)) {
                                    ak6Var2.x1(false, true);
                                    if (!tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                            ak6Var2.y1(xd6.M0(2131745790, null), tL_error2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.z(tL_error2.text).intValue();
                                            ak6Var2.y1(xd6.M0(2131745790, null), xd6.a0("FloodWaitTime", null, 2131750638, intValue2 < 60 ? xd6.G(intValue2, "Seconds", new Object[0]) : xd6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (ak6Var2.getParentActivity() != null) {
                                        vh6Var2.a.setText("");
                                        ak6.D1(vh6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    ak6Var2.J1(false, true);
                                    vh6Var2.postDelayed(new f66(vh6Var2, tLObject2, (byte) 14), 150L);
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
