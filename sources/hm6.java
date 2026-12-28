// default package

import android.app.Dialog;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hm6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jm6 b;

    public /* synthetic */ hm6(jm6 jm6Var, byte b) {
        this.a = b;
        this.b = jm6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final jm6 jm6Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                nm.h3(new Runnable() { // from class: im6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        jm6 jm6Var2 = jm6Var;
                        byte b4 = 0;
                        switch (b3) {
                            case 0:
                                if (tL_error2 == null) {
                                    jm6Var2.n = (p3d) tLObject2;
                                    jm6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                po6 po6Var = jm6Var2.H;
                                po6Var.O1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        po6Var.P1(ki6.M0(2131745632, null), tL_error2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.A(tL_error2.text).intValue();
                                        po6Var.P1(ki6.M0(2131742206, null), ki6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? ki6.G(intValue, "Seconds", new Object[0]) : ki6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    q5d q5dVar = (q5d) tLObject2;
                                    if (po6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(po6Var.getParentActivity());
                                        String str = q5dVar.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            she sheVar = new she();
                                            sheVar.a |= 256;
                                            sheVar.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            sheVar.c = i2;
                                            valueOf.setSpan(new the(sheVar, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = nm.n0(ki6.M0(2131745641, null), valueOf);
                                        ze zeVar = alertDialog$Builder.a;
                                        zeVar.X = n0;
                                        zeVar.V = ki6.M0(2131745639, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(ki6.M0(2131751694, null), new ix3(jm6Var2, q5dVar, (byte) 28));
                                        Dialog showDialog = po6Var.showDialog(zeVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                po6 po6Var2 = jm6Var2.H;
                                jm6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    wkd wkdVar = new wkd();
                                    i = ((e) po6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(wkdVar, new hm6(jm6Var2, b4), 8);
                                    break;
                                } else if (!(tLObject2 instanceof j5d)) {
                                    po6Var2.O1(false, true);
                                    if (!tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                            po6Var2.P1(ki6.M0(2131745632, null), tL_error2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.A(tL_error2.text).intValue();
                                            po6Var2.P1(ki6.M0(2131745632, null), ki6.a0("FloodWaitTime", null, 2131750604, intValue2 < 60 ? ki6.G(intValue2, "Seconds", new Object[0]) : ki6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (po6Var2.getParentActivity() != null) {
                                        jm6Var2.a.setText("");
                                        po6.U1(jm6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    po6Var2.b2(false, true);
                                    jm6Var2.postDelayed(new j66(jm6Var2, tLObject2, (byte) 27), 150L);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 1;
                nm.h3(new Runnable() { // from class: im6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        jm6 jm6Var2 = jm6Var;
                        byte b4 = 0;
                        switch (b32) {
                            case 0:
                                if (tL_error2 == null) {
                                    jm6Var2.n = (p3d) tLObject2;
                                    jm6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                po6 po6Var = jm6Var2.H;
                                po6Var.O1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        po6Var.P1(ki6.M0(2131745632, null), tL_error2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.A(tL_error2.text).intValue();
                                        po6Var.P1(ki6.M0(2131742206, null), ki6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? ki6.G(intValue, "Seconds", new Object[0]) : ki6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    q5d q5dVar = (q5d) tLObject2;
                                    if (po6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(po6Var.getParentActivity());
                                        String str = q5dVar.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            she sheVar = new she();
                                            sheVar.a |= 256;
                                            sheVar.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            sheVar.c = i2;
                                            valueOf.setSpan(new the(sheVar, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = nm.n0(ki6.M0(2131745641, null), valueOf);
                                        ze zeVar = alertDialog$Builder.a;
                                        zeVar.X = n0;
                                        zeVar.V = ki6.M0(2131745639, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(ki6.M0(2131751694, null), new ix3(jm6Var2, q5dVar, (byte) 28));
                                        Dialog showDialog = po6Var.showDialog(zeVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                po6 po6Var2 = jm6Var2.H;
                                jm6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    wkd wkdVar = new wkd();
                                    i = ((e) po6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(wkdVar, new hm6(jm6Var2, b4), 8);
                                    break;
                                } else if (!(tLObject2 instanceof j5d)) {
                                    po6Var2.O1(false, true);
                                    if (!tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                            po6Var2.P1(ki6.M0(2131745632, null), tL_error2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.A(tL_error2.text).intValue();
                                            po6Var2.P1(ki6.M0(2131745632, null), ki6.a0("FloodWaitTime", null, 2131750604, intValue2 < 60 ? ki6.G(intValue2, "Seconds", new Object[0]) : ki6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (po6Var2.getParentActivity() != null) {
                                        jm6Var2.a.setText("");
                                        po6.U1(jm6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    po6Var2.b2(false, true);
                                    jm6Var2.postDelayed(new j66(jm6Var2, tLObject2, (byte) 27), 150L);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b4 = 2;
                nm.h3(new Runnable() { // from class: im6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        jm6 jm6Var2 = jm6Var;
                        byte b42 = 0;
                        switch (b32) {
                            case 0:
                                if (tL_error2 == null) {
                                    jm6Var2.n = (p3d) tLObject2;
                                    jm6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                po6 po6Var = jm6Var2.H;
                                po6Var.O1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        po6Var.P1(ki6.M0(2131745632, null), tL_error2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.A(tL_error2.text).intValue();
                                        po6Var.P1(ki6.M0(2131742206, null), ki6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? ki6.G(intValue, "Seconds", new Object[0]) : ki6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    q5d q5dVar = (q5d) tLObject2;
                                    if (po6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(po6Var.getParentActivity());
                                        String str = q5dVar.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            she sheVar = new she();
                                            sheVar.a |= 256;
                                            sheVar.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            sheVar.c = i2;
                                            valueOf.setSpan(new the(sheVar, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = nm.n0(ki6.M0(2131745641, null), valueOf);
                                        ze zeVar = alertDialog$Builder.a;
                                        zeVar.X = n0;
                                        zeVar.V = ki6.M0(2131745639, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(ki6.M0(2131751694, null), new ix3(jm6Var2, q5dVar, (byte) 28));
                                        Dialog showDialog = po6Var.showDialog(zeVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                po6 po6Var2 = jm6Var2.H;
                                jm6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    wkd wkdVar = new wkd();
                                    i = ((e) po6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(wkdVar, new hm6(jm6Var2, b42), 8);
                                    break;
                                } else if (!(tLObject2 instanceof j5d)) {
                                    po6Var2.O1(false, true);
                                    if (!tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                            po6Var2.P1(ki6.M0(2131745632, null), tL_error2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.A(tL_error2.text).intValue();
                                            po6Var2.P1(ki6.M0(2131745632, null), ki6.a0("FloodWaitTime", null, 2131750604, intValue2 < 60 ? ki6.G(intValue2, "Seconds", new Object[0]) : ki6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (po6Var2.getParentActivity() != null) {
                                        jm6Var2.a.setText("");
                                        po6.U1(jm6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    po6Var2.b2(false, true);
                                    jm6Var2.postDelayed(new j66(jm6Var2, tLObject2, (byte) 27), 150L);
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
