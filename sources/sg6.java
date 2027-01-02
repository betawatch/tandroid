// default package

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class sg6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zg6 b;
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ a1e d;

    public /* synthetic */ sg6(zg6 zg6Var, Bundle bundle, a1e a1eVar, byte b) {
        this.a = b;
        this.b = zg6Var;
        this.c = bundle;
        this.d = a1eVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final bvb bvbVar) {
        switch (this.a) {
            case 0:
                final byte b = 0;
                final zg6 zg6Var = this.b;
                final Bundle bundle = this.c;
                final a1e a1eVar = this.d;
                pm.h3(new Runnable() { // from class: ug6
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str;
                        int i;
                        String str2;
                        int i2;
                        byte b2 = b;
                        a1e a1eVar2 = a1eVar;
                        bvb bvbVar2 = bvbVar;
                        Bundle bundle2 = bundle;
                        TLObject tLObject2 = tLObject;
                        zg6 zg6Var2 = zg6Var;
                        switch (b2) {
                            case 0:
                                pj6 pj6Var = zg6Var2.d0;
                                if (pj6Var.getParentActivity() != null) {
                                    zg6Var2.c0 = false;
                                    if (!(tLObject2 instanceof dhd)) {
                                        if (bvbVar2 != null && (str = bvbVar2.text) != null) {
                                            if (!str.contains("TASK_ALREADY_EXISTS")) {
                                                if (!bvbVar2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    i = ((e) pj6Var).currentAccount;
                                                    sk.c0(i, bvbVar2, pj6Var, a1eVar2, new Object[0]);
                                                    break;
                                                } else {
                                                    pj6Var.a2(0, true, null, true);
                                                    pj6Var.P1(md6.M0(2131745599, null), md6.M0(2131751944, "CodeExpired"));
                                                    break;
                                                }
                                            } else {
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zg6Var2.getContext());
                                                String M0 = md6.M0(2131748335, null);
                                                bf bfVar = alertDialog$Builder.a;
                                                bfVar.V = M0;
                                                bfVar.X = pm.X2(md6.a0(null, null, 2131748336, md6.a(x98.g().f("+" + zg6Var2.P))));
                                                b50.v(null, 2131747363, alertDialog$Builder, null);
                                                break;
                                            }
                                        }
                                    } else {
                                        pj6Var.F1(bundle2, (dhd) tLObject2, true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                pj6 pj6Var2 = zg6Var2.d0;
                                if (!(tLObject2 instanceof dhd)) {
                                    if (bvbVar2 != null && (str2 = bvbVar2.text) != null) {
                                        if (!str2.contains("PHONE_CODE_EXPIRED")) {
                                            i2 = ((e) pj6Var2).currentAccount;
                                            sk.c0(i2, bvbVar2, pj6Var2, a1eVar2, new Object[0]);
                                            break;
                                        } else {
                                            pj6Var2.a2(0, true, null, true);
                                            pj6Var2.P1(md6.M0(2131745599, null), md6.M0(2131751944, "CodeExpired"));
                                            break;
                                        }
                                    }
                                } else {
                                    dhd dhdVar = (dhd) tLObject2;
                                    rgd rgdVar = dhdVar.type;
                                    if (rgdVar instanceof ugd) {
                                        ((ugd) rgdVar).email_pattern = zg6Var2.H.getString("emailPattern");
                                        zg6Var2.y = true;
                                    }
                                    pj6Var2.F1(bundle2, dhdVar, true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b2 = 1;
                final zg6 zg6Var2 = this.b;
                final Bundle bundle2 = this.c;
                final a1e a1eVar2 = this.d;
                pm.h3(new Runnable() { // from class: ug6
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str;
                        int i;
                        String str2;
                        int i2;
                        byte b22 = b2;
                        a1e a1eVar22 = a1eVar2;
                        bvb bvbVar2 = bvbVar;
                        Bundle bundle22 = bundle2;
                        TLObject tLObject2 = tLObject;
                        zg6 zg6Var22 = zg6Var2;
                        switch (b22) {
                            case 0:
                                pj6 pj6Var = zg6Var22.d0;
                                if (pj6Var.getParentActivity() != null) {
                                    zg6Var22.c0 = false;
                                    if (!(tLObject2 instanceof dhd)) {
                                        if (bvbVar2 != null && (str = bvbVar2.text) != null) {
                                            if (!str.contains("TASK_ALREADY_EXISTS")) {
                                                if (!bvbVar2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    i = ((e) pj6Var).currentAccount;
                                                    sk.c0(i, bvbVar2, pj6Var, a1eVar22, new Object[0]);
                                                    break;
                                                } else {
                                                    pj6Var.a2(0, true, null, true);
                                                    pj6Var.P1(md6.M0(2131745599, null), md6.M0(2131751944, "CodeExpired"));
                                                    break;
                                                }
                                            } else {
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zg6Var22.getContext());
                                                String M0 = md6.M0(2131748335, null);
                                                bf bfVar = alertDialog$Builder.a;
                                                bfVar.V = M0;
                                                bfVar.X = pm.X2(md6.a0(null, null, 2131748336, md6.a(x98.g().f("+" + zg6Var22.P))));
                                                b50.v(null, 2131747363, alertDialog$Builder, null);
                                                break;
                                            }
                                        }
                                    } else {
                                        pj6Var.F1(bundle22, (dhd) tLObject2, true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                pj6 pj6Var2 = zg6Var22.d0;
                                if (!(tLObject2 instanceof dhd)) {
                                    if (bvbVar2 != null && (str2 = bvbVar2.text) != null) {
                                        if (!str2.contains("PHONE_CODE_EXPIRED")) {
                                            i2 = ((e) pj6Var2).currentAccount;
                                            sk.c0(i2, bvbVar2, pj6Var2, a1eVar22, new Object[0]);
                                            break;
                                        } else {
                                            pj6Var2.a2(0, true, null, true);
                                            pj6Var2.P1(md6.M0(2131745599, null), md6.M0(2131751944, "CodeExpired"));
                                            break;
                                        }
                                    }
                                } else {
                                    dhd dhdVar = (dhd) tLObject2;
                                    rgd rgdVar = dhdVar.type;
                                    if (rgdVar instanceof ugd) {
                                        ((ugd) rgdVar).email_pattern = zg6Var22.H.getString("emailPattern");
                                        zg6Var22.y = true;
                                    }
                                    pj6Var2.F1(bundle22, dhdVar, true);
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
