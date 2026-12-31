// default package

import android.app.Dialog;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class kj6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nj6 b;

    public /* synthetic */ kj6(nj6 nj6Var, byte b) {
        this.a = b;
        this.b = nj6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final jxb jxbVar) {
        byte b = this.a;
        final nj6 nj6Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                pm.h3(new Runnable() { // from class: lj6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        jxb jxbVar2 = jxbVar;
                        nj6 nj6Var2 = nj6Var;
                        byte b4 = 0;
                        switch (b3) {
                            case 0:
                                if (jxbVar2 == null) {
                                    nj6Var2.n = (led) tLObject2;
                                    nj6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                tl6 tl6Var = nj6Var2.H;
                                tl6Var.O1(false, true);
                                if (jxbVar2 != null) {
                                    if (!jxbVar2.text.startsWith("FLOOD_WAIT")) {
                                        tl6Var.P1(rf6.M0(2131745599, null), jxbVar2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.A(jxbVar2.text).intValue();
                                        tl6Var.P1(rf6.M0(2131742169, null), rf6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? rf6.G(intValue, "Seconds", new Object[0]) : rf6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    mgd mgdVar = (mgd) tLObject2;
                                    if (tl6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tl6Var.getParentActivity());
                                        String str = mgdVar.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            qte qteVar = new qte();
                                            qteVar.a |= 256;
                                            qteVar.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            qteVar.c = i2;
                                            valueOf.setSpan(new rte(qteVar, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = pm.n0(rf6.M0(2131745608, null), valueOf);
                                        bf bfVar = alertDialog$Builder.a;
                                        bfVar.X = n0;
                                        bfVar.V = rf6.M0(2131745606, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(rf6.M0(2131751694, null), new sv3(nj6Var2, mgdVar, (byte) 29));
                                        Dialog showDialog = tl6Var.showDialog(bfVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                tl6 tl6Var2 = nj6Var2.H;
                                nj6Var2.h = false;
                                if (jxbVar2 != null && "SRP_ID_INVALID".equals(jxbVar2.text)) {
                                    twd twdVar = new twd();
                                    i = ((e) tl6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(twdVar, new kj6(nj6Var2, b4), 8);
                                    break;
                                } else if (!(tLObject2 instanceof fgd)) {
                                    tl6Var2.O1(false, true);
                                    if (!jxbVar2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!jxbVar2.text.startsWith("FLOOD_WAIT")) {
                                            tl6Var2.P1(rf6.M0(2131745599, null), jxbVar2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.A(jxbVar2.text).intValue();
                                            tl6Var2.P1(rf6.M0(2131745599, null), rf6.a0("FloodWaitTime", null, 2131750604, intValue2 < 60 ? rf6.G(intValue2, "Seconds", new Object[0]) : rf6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (tl6Var2.getParentActivity() != null) {
                                        nj6Var2.a.setText("");
                                        tl6.U1(nj6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    tl6Var2.b2(false, true);
                                    nj6Var2.postDelayed(new b36(nj6Var2, tLObject2, (byte) 29), 150L);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 1;
                pm.h3(new Runnable() { // from class: lj6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        jxb jxbVar2 = jxbVar;
                        nj6 nj6Var2 = nj6Var;
                        byte b4 = 0;
                        switch (b32) {
                            case 0:
                                if (jxbVar2 == null) {
                                    nj6Var2.n = (led) tLObject2;
                                    nj6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                tl6 tl6Var = nj6Var2.H;
                                tl6Var.O1(false, true);
                                if (jxbVar2 != null) {
                                    if (!jxbVar2.text.startsWith("FLOOD_WAIT")) {
                                        tl6Var.P1(rf6.M0(2131745599, null), jxbVar2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.A(jxbVar2.text).intValue();
                                        tl6Var.P1(rf6.M0(2131742169, null), rf6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? rf6.G(intValue, "Seconds", new Object[0]) : rf6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    mgd mgdVar = (mgd) tLObject2;
                                    if (tl6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tl6Var.getParentActivity());
                                        String str = mgdVar.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            qte qteVar = new qte();
                                            qteVar.a |= 256;
                                            qteVar.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            qteVar.c = i2;
                                            valueOf.setSpan(new rte(qteVar, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = pm.n0(rf6.M0(2131745608, null), valueOf);
                                        bf bfVar = alertDialog$Builder.a;
                                        bfVar.X = n0;
                                        bfVar.V = rf6.M0(2131745606, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(rf6.M0(2131751694, null), new sv3(nj6Var2, mgdVar, (byte) 29));
                                        Dialog showDialog = tl6Var.showDialog(bfVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                tl6 tl6Var2 = nj6Var2.H;
                                nj6Var2.h = false;
                                if (jxbVar2 != null && "SRP_ID_INVALID".equals(jxbVar2.text)) {
                                    twd twdVar = new twd();
                                    i = ((e) tl6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(twdVar, new kj6(nj6Var2, b4), 8);
                                    break;
                                } else if (!(tLObject2 instanceof fgd)) {
                                    tl6Var2.O1(false, true);
                                    if (!jxbVar2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!jxbVar2.text.startsWith("FLOOD_WAIT")) {
                                            tl6Var2.P1(rf6.M0(2131745599, null), jxbVar2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.A(jxbVar2.text).intValue();
                                            tl6Var2.P1(rf6.M0(2131745599, null), rf6.a0("FloodWaitTime", null, 2131750604, intValue2 < 60 ? rf6.G(intValue2, "Seconds", new Object[0]) : rf6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (tl6Var2.getParentActivity() != null) {
                                        nj6Var2.a.setText("");
                                        tl6.U1(nj6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    tl6Var2.b2(false, true);
                                    nj6Var2.postDelayed(new b36(nj6Var2, tLObject2, (byte) 29), 150L);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b4 = 2;
                pm.h3(new Runnable() { // from class: lj6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        jxb jxbVar2 = jxbVar;
                        nj6 nj6Var2 = nj6Var;
                        byte b42 = 0;
                        switch (b32) {
                            case 0:
                                if (jxbVar2 == null) {
                                    nj6Var2.n = (led) tLObject2;
                                    nj6Var2.h(null);
                                    break;
                                }
                                break;
                            case 1:
                                tl6 tl6Var = nj6Var2.H;
                                tl6Var.O1(false, true);
                                if (jxbVar2 != null) {
                                    if (!jxbVar2.text.startsWith("FLOOD_WAIT")) {
                                        tl6Var.P1(rf6.M0(2131745599, null), jxbVar2.text);
                                        break;
                                    } else {
                                        int intValue = Utilities.A(jxbVar2.text).intValue();
                                        tl6Var.P1(rf6.M0(2131742169, null), rf6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? rf6.G(intValue, "Seconds", new Object[0]) : rf6.G(intValue / 60, "Minutes", new Object[0])));
                                        break;
                                    }
                                } else {
                                    mgd mgdVar = (mgd) tLObject2;
                                    if (tl6Var.getParentActivity() != null) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tl6Var.getParentActivity());
                                        String str = mgdVar.email_pattern;
                                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(str);
                                        int indexOf = str.indexOf(42);
                                        int lastIndexOf = str.lastIndexOf(42);
                                        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                            qte qteVar = new qte();
                                            qteVar.a |= 256;
                                            qteVar.b = indexOf;
                                            int i2 = lastIndexOf + 1;
                                            qteVar.c = i2;
                                            valueOf.setSpan(new rte(qteVar, 0), indexOf, i2, 0);
                                        }
                                        SpannableStringBuilder n0 = pm.n0(rf6.M0(2131745608, null), valueOf);
                                        bf bfVar = alertDialog$Builder.a;
                                        bfVar.X = n0;
                                        bfVar.V = rf6.M0(2131745606, "RestoreEmailSentTitle");
                                        alertDialog$Builder.j(rf6.M0(2131751694, null), new sv3(nj6Var2, mgdVar, (byte) 29));
                                        Dialog showDialog = tl6Var.showDialog(bfVar);
                                        if (showDialog != null) {
                                            showDialog.setCanceledOnTouchOutside(false);
                                            showDialog.setCancelable(false);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                tl6 tl6Var2 = nj6Var2.H;
                                nj6Var2.h = false;
                                if (jxbVar2 != null && "SRP_ID_INVALID".equals(jxbVar2.text)) {
                                    twd twdVar = new twd();
                                    i = ((e) tl6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(twdVar, new kj6(nj6Var2, b42), 8);
                                    break;
                                } else if (!(tLObject2 instanceof fgd)) {
                                    tl6Var2.O1(false, true);
                                    if (!jxbVar2.text.equals("PASSWORD_HASH_INVALID")) {
                                        if (!jxbVar2.text.startsWith("FLOOD_WAIT")) {
                                            tl6Var2.P1(rf6.M0(2131745599, null), jxbVar2.text);
                                            break;
                                        } else {
                                            int intValue2 = Utilities.A(jxbVar2.text).intValue();
                                            tl6Var2.P1(rf6.M0(2131745599, null), rf6.a0("FloodWaitTime", null, 2131750604, intValue2 < 60 ? rf6.G(intValue2, "Seconds", new Object[0]) : rf6.G(intValue2 / 60, "Minutes", new Object[0])));
                                            break;
                                        }
                                    } else if (tl6Var2.getParentActivity() != null) {
                                        nj6Var2.a.setText("");
                                        tl6.U1(nj6Var2.y, true);
                                        break;
                                    }
                                } else {
                                    tl6Var2.b2(false, true);
                                    nj6Var2.postDelayed(new b36(nj6Var2, tLObject2, (byte) 29), 150L);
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
