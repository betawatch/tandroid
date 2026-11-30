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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class og6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qg6 b;

    public /* synthetic */ og6(qg6 qg6Var, byte b) {
        this.a = b;
        this.b = qg6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final qg6 qg6Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                gl.d3(new Runnable() { // from class: pg6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        qg6 qg6Var2 = qg6Var;
                        byte b4 = 0;
                        switch (b3) {
                            case 0:
                                if (tL_error2 == null) {
                                    qg6Var2.n = (TL_account.Password) tLObject2;
                                    qg6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                vi6 vi6Var = qg6Var2.E;
                                vi6Var.x1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        vi6Var.y1(sc6.M0(2131745790, null), tL_error2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.z(tL_error2.text).intValue();
                                        vi6Var.y1(sc6.M0(2131742483, null), sc6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? sc6.G(intValue, "Seconds", new Object[0]) : sc6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (vi6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vi6Var.getParentActivity());
                                        String str = tL_auth_passwordRecovery.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            hpb hpbVar = new hpb();
                                            hpbVar.a |= 256;
                                            hpbVar.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            hpbVar.c = i2;
                                            valueOf.setSpan(new ipb(hpbVar, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = gl.n0(sc6.M0(2131745799, null), valueOf);
                                        hd hdVar = alertDialog$Builder.a;
                                        hdVar.U = n0;
                                        hdVar.S = sc6.M0(2131745797, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(sc6.M0(2131751728, null), new d44(qg6Var2, tL_auth_passwordRecovery, (byte) 24));
                                        Dialog showDialog = vi6Var.showDialog(hdVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                vi6 vi6Var2 = qg6Var2.E;
                                qg6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) vi6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new og6(qg6Var2, b4), 8);
                                    break;
                                } else if (!(tLObject2 instanceof TLRPC.TL_auth_authorization)) {
                                    vi6Var2.x1(false, true);
                                    if (!tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                            vi6Var2.y1(sc6.M0(2131745790, null), tL_error2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.z(tL_error2.text).intValue();
                                            vi6Var2.y1(sc6.M0(2131745790, null), sc6.a0("FloodWaitTime", null, 2131750638, intValue2 < 60 ? sc6.G(intValue2, "Seconds", new Object[0]) : sc6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (vi6Var2.getParentActivity() != null) {
                                        qg6Var2.a.setText("");
                                        vi6.D1(qg6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    vi6Var2.J1(false, true);
                                    qg6Var2.postDelayed(new c76(qg6Var2, tLObject2, (byte) 13), 150L);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 1;
                gl.d3(new Runnable() { // from class: pg6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        qg6 qg6Var2 = qg6Var;
                        byte b4 = 0;
                        switch (b32) {
                            case 0:
                                if (tL_error2 == null) {
                                    qg6Var2.n = (TL_account.Password) tLObject2;
                                    qg6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                vi6 vi6Var = qg6Var2.E;
                                vi6Var.x1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        vi6Var.y1(sc6.M0(2131745790, null), tL_error2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.z(tL_error2.text).intValue();
                                        vi6Var.y1(sc6.M0(2131742483, null), sc6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? sc6.G(intValue, "Seconds", new Object[0]) : sc6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (vi6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vi6Var.getParentActivity());
                                        String str = tL_auth_passwordRecovery.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            hpb hpbVar = new hpb();
                                            hpbVar.a |= 256;
                                            hpbVar.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            hpbVar.c = i2;
                                            valueOf.setSpan(new ipb(hpbVar, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = gl.n0(sc6.M0(2131745799, null), valueOf);
                                        hd hdVar = alertDialog$Builder.a;
                                        hdVar.U = n0;
                                        hdVar.S = sc6.M0(2131745797, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(sc6.M0(2131751728, null), new d44(qg6Var2, tL_auth_passwordRecovery, (byte) 24));
                                        Dialog showDialog = vi6Var.showDialog(hdVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                vi6 vi6Var2 = qg6Var2.E;
                                qg6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) vi6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new og6(qg6Var2, b4), 8);
                                    break;
                                } else if (!(tLObject2 instanceof TLRPC.TL_auth_authorization)) {
                                    vi6Var2.x1(false, true);
                                    if (!tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                            vi6Var2.y1(sc6.M0(2131745790, null), tL_error2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.z(tL_error2.text).intValue();
                                            vi6Var2.y1(sc6.M0(2131745790, null), sc6.a0("FloodWaitTime", null, 2131750638, intValue2 < 60 ? sc6.G(intValue2, "Seconds", new Object[0]) : sc6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (vi6Var2.getParentActivity() != null) {
                                        qg6Var2.a.setText("");
                                        vi6.D1(qg6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    vi6Var2.J1(false, true);
                                    qg6Var2.postDelayed(new c76(qg6Var2, tLObject2, (byte) 13), 150L);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b4 = 2;
                gl.d3(new Runnable() { // from class: pg6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        qg6 qg6Var2 = qg6Var;
                        byte b42 = 0;
                        switch (b32) {
                            case 0:
                                if (tL_error2 == null) {
                                    qg6Var2.n = (TL_account.Password) tLObject2;
                                    qg6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                vi6 vi6Var = qg6Var2.E;
                                vi6Var.x1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        vi6Var.y1(sc6.M0(2131745790, null), tL_error2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.z(tL_error2.text).intValue();
                                        vi6Var.y1(sc6.M0(2131742483, null), sc6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? sc6.G(intValue, "Seconds", new Object[0]) : sc6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject2;
                                    if (vi6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vi6Var.getParentActivity());
                                        String str = tL_auth_passwordRecovery.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            hpb hpbVar = new hpb();
                                            hpbVar.a |= 256;
                                            hpbVar.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            hpbVar.c = i2;
                                            valueOf.setSpan(new ipb(hpbVar, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = gl.n0(sc6.M0(2131745799, null), valueOf);
                                        hd hdVar = alertDialog$Builder.a;
                                        hdVar.U = n0;
                                        hdVar.S = sc6.M0(2131745797, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(sc6.M0(2131751728, null), new d44(qg6Var2, tL_auth_passwordRecovery, (byte) 24));
                                        Dialog showDialog = vi6Var.showDialog(hdVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                vi6 vi6Var2 = qg6Var2.E;
                                qg6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) vi6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new og6(qg6Var2, b42), 8);
                                    break;
                                } else if (!(tLObject2 instanceof TLRPC.TL_auth_authorization)) {
                                    vi6Var2.x1(false, true);
                                    if (!tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                            vi6Var2.y1(sc6.M0(2131745790, null), tL_error2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.z(tL_error2.text).intValue();
                                            vi6Var2.y1(sc6.M0(2131745790, null), sc6.a0("FloodWaitTime", null, 2131750638, intValue2 < 60 ? sc6.G(intValue2, "Seconds", new Object[0]) : sc6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (vi6Var2.getParentActivity() != null) {
                                        qg6Var2.a.setText("");
                                        vi6.D1(qg6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    vi6Var2.J1(false, true);
                                    qg6Var2.postDelayed(new c76(qg6Var2, tLObject2, (byte) 13), 150L);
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
