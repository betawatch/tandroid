// default package

import android.app.Dialog;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fh6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ih6 b;

    public /* synthetic */ fh6(ih6 ih6Var, byte b) {
        this.a = b;
        this.b = ih6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final bvb bvbVar) {
        byte b = this.a;
        final ih6 ih6Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                pm.h3(new Runnable() { // from class: gh6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        bvb bvbVar2 = bvbVar;
                        ih6 ih6Var2 = ih6Var;
                        byte b4 = 0;
                        switch (b3) {
                            case 0:
                                if (bvbVar2 == null) {
                                    ih6Var2.n = (oed) tLObject2;
                                    ih6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                pj6 pj6Var = ih6Var2.H;
                                pj6Var.O1(false, true);
                                if (bvbVar2 != null) {
                                    if (!bvbVar2.text.startsWith("FLOOD_WAIT")) {
                                        pj6Var.P1(md6.M0(2131745599, null), bvbVar2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.A(bvbVar2.text).intValue();
                                        pj6Var.P1(md6.M0(2131742107, null), md6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? md6.G(intValue, "Seconds", new Object[0]) : md6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    pgd pgdVar = (pgd) tLObject2;
                                    if (pj6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pj6Var.getParentActivity());
                                        String str = pgdVar.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            ute uteVar = new ute();
                                            uteVar.a |= 256;
                                            uteVar.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            uteVar.c = i2;
                                            valueOf.setSpan(new vte(uteVar, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = pm.n0(md6.M0(2131745608, null), valueOf);
                                        bf bfVar = alertDialog$Builder.a;
                                        bfVar.X = n0;
                                        bfVar.V = md6.M0(2131745606, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(md6.M0(2131751694, null), new ju3(ih6Var2, pgdVar, (byte) 29));
                                        Dialog showDialog = pj6Var.showDialog(bfVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                pj6 pj6Var2 = ih6Var2.H;
                                ih6Var2.h = false;
                                if (bvbVar2 != null && "SRP_ID_INVALID".equals(bvbVar2.text)) {
                                    ywd ywdVar = new ywd();
                                    i = ((e) pj6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(ywdVar, new fh6(ih6Var2, b4), 8);
                                    break;
                                } else if (!(tLObject2 instanceof igd)) {
                                    pj6Var2.O1(false, true);
                                    if (!bvbVar2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!bvbVar2.text.startsWith("FLOOD_WAIT")) {
                                            pj6Var2.P1(md6.M0(2131745599, null), bvbVar2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.A(bvbVar2.text).intValue();
                                            pj6Var2.P1(md6.M0(2131745599, null), md6.a0("FloodWaitTime", null, 2131750604, intValue2 < 60 ? md6.G(intValue2, "Seconds", new Object[0]) : md6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (pj6Var2.getParentActivity() != null) {
                                        ih6Var2.a.setText("");
                                        pj6.U1(ih6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    pj6Var2.b2(false, true);
                                    ih6Var2.postDelayed(new y06(ih6Var2, tLObject2, (byte) 29), 150L);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 1;
                pm.h3(new Runnable() { // from class: gh6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        bvb bvbVar2 = bvbVar;
                        ih6 ih6Var2 = ih6Var;
                        byte b4 = 0;
                        switch (b32) {
                            case 0:
                                if (bvbVar2 == null) {
                                    ih6Var2.n = (oed) tLObject2;
                                    ih6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                pj6 pj6Var = ih6Var2.H;
                                pj6Var.O1(false, true);
                                if (bvbVar2 != null) {
                                    if (!bvbVar2.text.startsWith("FLOOD_WAIT")) {
                                        pj6Var.P1(md6.M0(2131745599, null), bvbVar2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.A(bvbVar2.text).intValue();
                                        pj6Var.P1(md6.M0(2131742107, null), md6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? md6.G(intValue, "Seconds", new Object[0]) : md6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    pgd pgdVar = (pgd) tLObject2;
                                    if (pj6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pj6Var.getParentActivity());
                                        String str = pgdVar.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            ute uteVar = new ute();
                                            uteVar.a |= 256;
                                            uteVar.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            uteVar.c = i2;
                                            valueOf.setSpan(new vte(uteVar, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = pm.n0(md6.M0(2131745608, null), valueOf);
                                        bf bfVar = alertDialog$Builder.a;
                                        bfVar.X = n0;
                                        bfVar.V = md6.M0(2131745606, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(md6.M0(2131751694, null), new ju3(ih6Var2, pgdVar, (byte) 29));
                                        Dialog showDialog = pj6Var.showDialog(bfVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                pj6 pj6Var2 = ih6Var2.H;
                                ih6Var2.h = false;
                                if (bvbVar2 != null && "SRP_ID_INVALID".equals(bvbVar2.text)) {
                                    ywd ywdVar = new ywd();
                                    i = ((e) pj6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(ywdVar, new fh6(ih6Var2, b4), 8);
                                    break;
                                } else if (!(tLObject2 instanceof igd)) {
                                    pj6Var2.O1(false, true);
                                    if (!bvbVar2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!bvbVar2.text.startsWith("FLOOD_WAIT")) {
                                            pj6Var2.P1(md6.M0(2131745599, null), bvbVar2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.A(bvbVar2.text).intValue();
                                            pj6Var2.P1(md6.M0(2131745599, null), md6.a0("FloodWaitTime", null, 2131750604, intValue2 < 60 ? md6.G(intValue2, "Seconds", new Object[0]) : md6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (pj6Var2.getParentActivity() != null) {
                                        ih6Var2.a.setText("");
                                        pj6.U1(ih6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    pj6Var2.b2(false, true);
                                    ih6Var2.postDelayed(new y06(ih6Var2, tLObject2, (byte) 29), 150L);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b4 = 2;
                pm.h3(new Runnable() { // from class: gh6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        bvb bvbVar2 = bvbVar;
                        ih6 ih6Var2 = ih6Var;
                        byte b42 = 0;
                        switch (b32) {
                            case 0:
                                if (bvbVar2 == null) {
                                    ih6Var2.n = (oed) tLObject2;
                                    ih6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                pj6 pj6Var = ih6Var2.H;
                                pj6Var.O1(false, true);
                                if (bvbVar2 != null) {
                                    if (!bvbVar2.text.startsWith("FLOOD_WAIT")) {
                                        pj6Var.P1(md6.M0(2131745599, null), bvbVar2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.A(bvbVar2.text).intValue();
                                        pj6Var.P1(md6.M0(2131742107, null), md6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? md6.G(intValue, "Seconds", new Object[0]) : md6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    pgd pgdVar = (pgd) tLObject2;
                                    if (pj6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pj6Var.getParentActivity());
                                        String str = pgdVar.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            ute uteVar = new ute();
                                            uteVar.a |= 256;
                                            uteVar.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            uteVar.c = i2;
                                            valueOf.setSpan(new vte(uteVar, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = pm.n0(md6.M0(2131745608, null), valueOf);
                                        bf bfVar = alertDialog$Builder.a;
                                        bfVar.X = n0;
                                        bfVar.V = md6.M0(2131745606, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(md6.M0(2131751694, null), new ju3(ih6Var2, pgdVar, (byte) 29));
                                        Dialog showDialog = pj6Var.showDialog(bfVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                pj6 pj6Var2 = ih6Var2.H;
                                ih6Var2.h = false;
                                if (bvbVar2 != null && "SRP_ID_INVALID".equals(bvbVar2.text)) {
                                    ywd ywdVar = new ywd();
                                    i = ((e) pj6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(ywdVar, new fh6(ih6Var2, b42), 8);
                                    break;
                                } else if (!(tLObject2 instanceof igd)) {
                                    pj6Var2.O1(false, true);
                                    if (!bvbVar2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!bvbVar2.text.startsWith("FLOOD_WAIT")) {
                                            pj6Var2.P1(md6.M0(2131745599, null), bvbVar2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.A(bvbVar2.text).intValue();
                                            pj6Var2.P1(md6.M0(2131745599, null), md6.a0("FloodWaitTime", null, 2131750604, intValue2 < 60 ? md6.G(intValue2, "Seconds", new Object[0]) : md6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (pj6Var2.getParentActivity() != null) {
                                        ih6Var2.a.setText("");
                                        pj6.U1(ih6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    pj6Var2.b2(false, true);
                                    ih6Var2.postDelayed(new y06(ih6Var2, tLObject2, (byte) 29), 150L);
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
