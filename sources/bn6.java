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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class bn6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ en6 b;

    public /* synthetic */ bn6(en6 en6Var, byte b) {
        this.a = b;
        this.b = en6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final en6 en6Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                nm.h3(new Runnable() { // from class: cn6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        en6 en6Var2 = en6Var;
                        byte b4 = 0;
                        switch (b3) {
                            case 0:
                                if (tL_error2 == null) {
                                    en6Var2.n = (j6d) tLObject2;
                                    en6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                kp6 kp6Var = en6Var2.H;
                                kp6Var.O1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        kp6Var.P1(fj6.M0(2131745599, null), tL_error2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.A(tL_error2.text).intValue();
                                        kp6Var.P1(fj6.M0(2131742171, null), fj6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? fj6.G(intValue, "Seconds", new Object[0]) : fj6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    k8d k8dVar = (k8d) tLObject2;
                                    if (kp6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kp6Var.getParentActivity());
                                        String str = k8dVar.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            oke okeVar = new oke();
                                            okeVar.a |= 256;
                                            okeVar.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            okeVar.c = i2;
                                            valueOf.setSpan(new pke(okeVar, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = nm.n0(fj6.M0(2131745608, null), valueOf);
                                        ze zeVar = alertDialog$Builder.a;
                                        zeVar.X = n0;
                                        zeVar.V = fj6.M0(2131745606, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(fj6.M0(2131751694, null), new jx3(en6Var2, k8dVar, (byte) 29));
                                        Dialog showDialog = kp6Var.showDialog(zeVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                kp6 kp6Var2 = en6Var2.H;
                                en6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    rnd rndVar = new rnd();
                                    i = ((e) kp6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(rndVar, new bn6(en6Var2, b4), 8);
                                    break;
                                } else if (!(tLObject2 instanceof d8d)) {
                                    kp6Var2.O1(false, true);
                                    if (!tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                            kp6Var2.P1(fj6.M0(2131745599, null), tL_error2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.A(tL_error2.text).intValue();
                                            kp6Var2.P1(fj6.M0(2131745599, null), fj6.a0("FloodWaitTime", null, 2131750604, intValue2 < 60 ? fj6.G(intValue2, "Seconds", new Object[0]) : fj6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (kp6Var2.getParentActivity() != null) {
                                        en6Var2.a.setText("");
                                        kp6.U1(en6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    kp6Var2.b2(false, true);
                                    en6Var2.postDelayed(new m66(en6Var2, tLObject2, (byte) 29), 150L);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 1;
                nm.h3(new Runnable() { // from class: cn6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        en6 en6Var2 = en6Var;
                        byte b4 = 0;
                        switch (b32) {
                            case 0:
                                if (tL_error2 == null) {
                                    en6Var2.n = (j6d) tLObject2;
                                    en6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                kp6 kp6Var = en6Var2.H;
                                kp6Var.O1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        kp6Var.P1(fj6.M0(2131745599, null), tL_error2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.A(tL_error2.text).intValue();
                                        kp6Var.P1(fj6.M0(2131742171, null), fj6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? fj6.G(intValue, "Seconds", new Object[0]) : fj6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    k8d k8dVar = (k8d) tLObject2;
                                    if (kp6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kp6Var.getParentActivity());
                                        String str = k8dVar.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            oke okeVar = new oke();
                                            okeVar.a |= 256;
                                            okeVar.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            okeVar.c = i2;
                                            valueOf.setSpan(new pke(okeVar, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = nm.n0(fj6.M0(2131745608, null), valueOf);
                                        ze zeVar = alertDialog$Builder.a;
                                        zeVar.X = n0;
                                        zeVar.V = fj6.M0(2131745606, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(fj6.M0(2131751694, null), new jx3(en6Var2, k8dVar, (byte) 29));
                                        Dialog showDialog = kp6Var.showDialog(zeVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                kp6 kp6Var2 = en6Var2.H;
                                en6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    rnd rndVar = new rnd();
                                    i = ((e) kp6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(rndVar, new bn6(en6Var2, b4), 8);
                                    break;
                                } else if (!(tLObject2 instanceof d8d)) {
                                    kp6Var2.O1(false, true);
                                    if (!tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                            kp6Var2.P1(fj6.M0(2131745599, null), tL_error2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.A(tL_error2.text).intValue();
                                            kp6Var2.P1(fj6.M0(2131745599, null), fj6.a0("FloodWaitTime", null, 2131750604, intValue2 < 60 ? fj6.G(intValue2, "Seconds", new Object[0]) : fj6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (kp6Var2.getParentActivity() != null) {
                                        en6Var2.a.setText("");
                                        kp6.U1(en6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    kp6Var2.b2(false, true);
                                    en6Var2.postDelayed(new m66(en6Var2, tLObject2, (byte) 29), 150L);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b4 = 2;
                nm.h3(new Runnable() { // from class: cn6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        en6 en6Var2 = en6Var;
                        byte b42 = 0;
                        switch (b32) {
                            case 0:
                                if (tL_error2 == null) {
                                    en6Var2.n = (j6d) tLObject2;
                                    en6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                kp6 kp6Var = en6Var2.H;
                                kp6Var.O1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                        kp6Var.P1(fj6.M0(2131745599, null), tL_error2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.A(tL_error2.text).intValue();
                                        kp6Var.P1(fj6.M0(2131742171, null), fj6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? fj6.G(intValue, "Seconds", new Object[0]) : fj6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    k8d k8dVar = (k8d) tLObject2;
                                    if (kp6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kp6Var.getParentActivity());
                                        String str = k8dVar.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            oke okeVar = new oke();
                                            okeVar.a |= 256;
                                            okeVar.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            okeVar.c = i2;
                                            valueOf.setSpan(new pke(okeVar, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = nm.n0(fj6.M0(2131745608, null), valueOf);
                                        ze zeVar = alertDialog$Builder.a;
                                        zeVar.X = n0;
                                        zeVar.V = fj6.M0(2131745606, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(fj6.M0(2131751694, null), new jx3(en6Var2, k8dVar, (byte) 29));
                                        Dialog showDialog = kp6Var.showDialog(zeVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                kp6 kp6Var2 = en6Var2.H;
                                en6Var2.h = false;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    rnd rndVar = new rnd();
                                    i = ((e) kp6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(rndVar, new bn6(en6Var2, b42), 8);
                                    break;
                                } else if (!(tLObject2 instanceof d8d)) {
                                    kp6Var2.O1(false, true);
                                    if (!tL_error2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!tL_error2.text.startsWith("FLOOD_WAIT")) {
                                            kp6Var2.P1(fj6.M0(2131745599, null), tL_error2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.A(tL_error2.text).intValue();
                                            kp6Var2.P1(fj6.M0(2131745599, null), fj6.a0("FloodWaitTime", null, 2131750604, intValue2 < 60 ? fj6.G(intValue2, "Seconds", new Object[0]) : fj6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (kp6Var2.getParentActivity() != null) {
                                        en6Var2.a.setText("");
                                        kp6.U1(en6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    kp6Var2.b2(false, true);
                                    en6Var2.postDelayed(new m66(en6Var2, tLObject2, (byte) 29), 150L);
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
