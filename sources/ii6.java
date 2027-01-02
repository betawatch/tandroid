// default package

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ii6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ui6 b;
    public final /* synthetic */ c1e c;

    public /* synthetic */ ii6(ui6 ui6Var, c1e c1eVar, byte b) {
        this.a = b;
        this.b = ui6Var;
        this.c = c1eVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final bvb bvbVar) {
        switch (this.a) {
            case 0:
                final byte b = 0;
                final ui6 ui6Var = this.b;
                final c1e c1eVar = this.c;
                pm.h3(new Runnable() { // from class: ki6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int i2;
                        int i3;
                        int i4;
                        byte b2 = b;
                        c1e c1eVar2 = c1eVar;
                        TLObject tLObject2 = tLObject;
                        bvb bvbVar2 = bvbVar;
                        final ui6 ui6Var2 = ui6Var;
                        final byte b3 = 0;
                        final byte b4 = 1;
                        switch (b2) {
                            case 0:
                                byte b5 = ui6Var2.l0;
                                pj6 pj6Var = ui6Var2.y0;
                                ui6Var2.y(false);
                                byte b6 = 4;
                                if (bvbVar2 != null) {
                                    String str = bvbVar2.text;
                                    ui6Var2.k0 = str;
                                    if (!str.contains("SESSION_PASSWORD_NEEDED")) {
                                        ui6Var2.j0 = false;
                                        pj6Var.b2(false, true);
                                        if ((b5 == 3 && ((i3 = ui6Var2.m0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b5 == 2 && ((i2 = ui6Var2.m0) == 4 || i2 == 3)) || (b5 == 4 && ((i = ui6Var2.m0) == 2 || i == 17 || i == 16)))) {
                                            ui6Var2.r();
                                        }
                                        if (b5 == 15) {
                                            jq7.e().a(ui6Var2, jq7.p4);
                                        } else if (b5 == 2) {
                                            pm.D3(true);
                                            jq7.e().a(ui6Var2, jq7.p4);
                                        } else if (b5 == 3) {
                                            pm.C3(true);
                                            jq7.e().a(ui6Var2, jq7.q4);
                                            pm.h3(new ph6(b4));
                                        }
                                        ui6Var2.i0 = true;
                                        if (b5 != 3) {
                                            if (bvbVar2.text.contains("PHONE_NUMBER_INVALID")) {
                                                pj6Var.P1(md6.M0(2131745599, null), md6.M0(2131748821, "InvalidPhoneNumber"));
                                            } else if (bvbVar2.text.contains("PHONE_CODE_EMPTY") || bvbVar2.text.contains("PHONE_CODE_INVALID")) {
                                                ui6Var2.x();
                                                break;
                                            } else if (bvbVar2.text.contains("PHONE_CODE_EXPIRED")) {
                                                ui6Var2.c(true);
                                                pj6Var.a2(0, true, null, true);
                                                pj6Var.P1(md6.M0(2131745599, null), md6.M0(2131751944, "CodeExpired"));
                                            } else if (bvbVar2.text.startsWith("FLOOD_WAIT")) {
                                                pj6Var.P1(md6.M0(2131745599, null), md6.M0(2131750605, "FloodWait"));
                                            } else {
                                                pj6Var.P1(md6.M0(2131745599, null), md6.M0(2131751028, "ErrorOccurred") + "\n" + bvbVar2.text);
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                mj2 mj2Var = ui6Var2.f;
                                                zj2[] zj2VarArr = mj2Var.f;
                                                if (i5 >= zj2VarArr.length) {
                                                    mj2Var.e = false;
                                                    zj2VarArr[0].requestFocus();
                                                    break;
                                                } else {
                                                    zj2VarArr[i5].setText("");
                                                    i5++;
                                                }
                                            }
                                        }
                                    } else {
                                        ywd ywdVar = new ywd();
                                        i4 = ((e) pj6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(ywdVar, new ii6(ui6Var2, c1eVar2, b4), 10);
                                        ui6Var2.t();
                                        ui6Var2.s();
                                    }
                                } else {
                                    ui6Var2.j0 = false;
                                    pj6Var.b2(false, true);
                                    ui6Var2.t();
                                    ui6Var2.s();
                                    if (tLObject2 instanceof jgd) {
                                        jgd jgdVar = (jgd) tLObject2;
                                        pj6Var.v0 = jgdVar.sim_check_required;
                                        skd skdVar = jgdVar.terms_of_service;
                                        if (skdVar != null) {
                                            pj6Var.y0 = skdVar;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", ui6Var2.d);
                                        bundle.putString("phoneHash", ui6Var2.c);
                                        bundle.putString("code", c1eVar2.phone_code);
                                        bundle.putBoolean("autoCodeEntry", c1eVar2.auto_code_entry);
                                        ui6Var2.o(new Runnable() { // from class: oi6
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b7 = b3;
                                                Bundle bundle2 = bundle;
                                                ui6 ui6Var3 = ui6Var2;
                                                switch (b7) {
                                                    case 0:
                                                        ui6Var3.y0.a2(5, true, bundle2, false);
                                                        break;
                                                    default:
                                                        ui6Var3.y0.a2(6, true, bundle2, false);
                                                        break;
                                                }
                                            }
                                        });
                                    } else {
                                        ui6Var2.o(new hh6(ui6Var2, tLObject2, b6));
                                    }
                                }
                                if (b5 == 3) {
                                    pm.U();
                                    pm.C3(false);
                                    break;
                                }
                                break;
                            default:
                                ui6Var2.j0 = false;
                                pj6 pj6Var2 = ui6Var2.y0;
                                pj6Var2.b2(false, true);
                                if (bvbVar2 != null) {
                                    pj6Var2.P1(md6.M0(2131745599, null), bvbVar2.text);
                                    break;
                                } else {
                                    oed oedVar = (oed) tLObject2;
                                    if (!TwoStepVerificationActivity.h0(oedVar, true)) {
                                        sk.u0(pj6Var2.getParentActivity(), md6.M0(2131743171, "UpdateAppAlert"), true);
                                        break;
                                    } else {
                                        final Bundle bundle2 = new Bundle();
                                        SerializedData serializedData = new SerializedData(oedVar.getObjectSize());
                                        oedVar.serializeToStream(serializedData);
                                        bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                        bundle2.putString("phoneFormated", ui6Var2.d);
                                        bundle2.putString("phoneHash", ui6Var2.c);
                                        bundle2.putString("code", c1eVar2.phone_code);
                                        ui6Var2.o(new Runnable() { // from class: oi6
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b7 = b4;
                                                Bundle bundle22 = bundle2;
                                                ui6 ui6Var3 = ui6Var2;
                                                switch (b7) {
                                                    case 0:
                                                        ui6Var3.y0.a2(5, true, bundle22, false);
                                                        break;
                                                    default:
                                                        ui6Var3.y0.a2(6, true, bundle22, false);
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    }
                                }
                        }
                    }
                });
                break;
            default:
                final byte b2 = 1;
                final ui6 ui6Var2 = this.b;
                final c1e c1eVar2 = this.c;
                pm.h3(new Runnable() { // from class: ki6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int i2;
                        int i3;
                        int i4;
                        byte b22 = b2;
                        c1e c1eVar22 = c1eVar2;
                        TLObject tLObject2 = tLObject;
                        bvb bvbVar2 = bvbVar;
                        final ui6 ui6Var22 = ui6Var2;
                        final byte b3 = 0;
                        final byte b4 = 1;
                        switch (b22) {
                            case 0:
                                byte b5 = ui6Var22.l0;
                                pj6 pj6Var = ui6Var22.y0;
                                ui6Var22.y(false);
                                byte b6 = 4;
                                if (bvbVar2 != null) {
                                    String str = bvbVar2.text;
                                    ui6Var22.k0 = str;
                                    if (!str.contains("SESSION_PASSWORD_NEEDED")) {
                                        ui6Var22.j0 = false;
                                        pj6Var.b2(false, true);
                                        if ((b5 == 3 && ((i3 = ui6Var22.m0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b5 == 2 && ((i2 = ui6Var22.m0) == 4 || i2 == 3)) || (b5 == 4 && ((i = ui6Var22.m0) == 2 || i == 17 || i == 16)))) {
                                            ui6Var22.r();
                                        }
                                        if (b5 == 15) {
                                            jq7.e().a(ui6Var22, jq7.p4);
                                        } else if (b5 == 2) {
                                            pm.D3(true);
                                            jq7.e().a(ui6Var22, jq7.p4);
                                        } else if (b5 == 3) {
                                            pm.C3(true);
                                            jq7.e().a(ui6Var22, jq7.q4);
                                            pm.h3(new ph6(b4));
                                        }
                                        ui6Var22.i0 = true;
                                        if (b5 != 3) {
                                            if (bvbVar2.text.contains("PHONE_NUMBER_INVALID")) {
                                                pj6Var.P1(md6.M0(2131745599, null), md6.M0(2131748821, "InvalidPhoneNumber"));
                                            } else if (bvbVar2.text.contains("PHONE_CODE_EMPTY") || bvbVar2.text.contains("PHONE_CODE_INVALID")) {
                                                ui6Var22.x();
                                                break;
                                            } else if (bvbVar2.text.contains("PHONE_CODE_EXPIRED")) {
                                                ui6Var22.c(true);
                                                pj6Var.a2(0, true, null, true);
                                                pj6Var.P1(md6.M0(2131745599, null), md6.M0(2131751944, "CodeExpired"));
                                            } else if (bvbVar2.text.startsWith("FLOOD_WAIT")) {
                                                pj6Var.P1(md6.M0(2131745599, null), md6.M0(2131750605, "FloodWait"));
                                            } else {
                                                pj6Var.P1(md6.M0(2131745599, null), md6.M0(2131751028, "ErrorOccurred") + "\n" + bvbVar2.text);
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                mj2 mj2Var = ui6Var22.f;
                                                zj2[] zj2VarArr = mj2Var.f;
                                                if (i5 >= zj2VarArr.length) {
                                                    mj2Var.e = false;
                                                    zj2VarArr[0].requestFocus();
                                                    break;
                                                } else {
                                                    zj2VarArr[i5].setText("");
                                                    i5++;
                                                }
                                            }
                                        }
                                    } else {
                                        ywd ywdVar = new ywd();
                                        i4 = ((e) pj6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(ywdVar, new ii6(ui6Var22, c1eVar22, b4), 10);
                                        ui6Var22.t();
                                        ui6Var22.s();
                                    }
                                } else {
                                    ui6Var22.j0 = false;
                                    pj6Var.b2(false, true);
                                    ui6Var22.t();
                                    ui6Var22.s();
                                    if (tLObject2 instanceof jgd) {
                                        jgd jgdVar = (jgd) tLObject2;
                                        pj6Var.v0 = jgdVar.sim_check_required;
                                        skd skdVar = jgdVar.terms_of_service;
                                        if (skdVar != null) {
                                            pj6Var.y0 = skdVar;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", ui6Var22.d);
                                        bundle.putString("phoneHash", ui6Var22.c);
                                        bundle.putString("code", c1eVar22.phone_code);
                                        bundle.putBoolean("autoCodeEntry", c1eVar22.auto_code_entry);
                                        ui6Var22.o(new Runnable() { // from class: oi6
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b7 = b3;
                                                Bundle bundle22 = bundle;
                                                ui6 ui6Var3 = ui6Var22;
                                                switch (b7) {
                                                    case 0:
                                                        ui6Var3.y0.a2(5, true, bundle22, false);
                                                        break;
                                                    default:
                                                        ui6Var3.y0.a2(6, true, bundle22, false);
                                                        break;
                                                }
                                            }
                                        });
                                    } else {
                                        ui6Var22.o(new hh6(ui6Var22, tLObject2, b6));
                                    }
                                }
                                if (b5 == 3) {
                                    pm.U();
                                    pm.C3(false);
                                    break;
                                }
                                break;
                            default:
                                ui6Var22.j0 = false;
                                pj6 pj6Var2 = ui6Var22.y0;
                                pj6Var2.b2(false, true);
                                if (bvbVar2 != null) {
                                    pj6Var2.P1(md6.M0(2131745599, null), bvbVar2.text);
                                    break;
                                } else {
                                    oed oedVar = (oed) tLObject2;
                                    if (!TwoStepVerificationActivity.h0(oedVar, true)) {
                                        sk.u0(pj6Var2.getParentActivity(), md6.M0(2131743171, "UpdateAppAlert"), true);
                                        break;
                                    } else {
                                        final Bundle bundle2 = new Bundle();
                                        SerializedData serializedData = new SerializedData(oedVar.getObjectSize());
                                        oedVar.serializeToStream(serializedData);
                                        bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                        bundle2.putString("phoneFormated", ui6Var22.d);
                                        bundle2.putString("phoneHash", ui6Var22.c);
                                        bundle2.putString("code", c1eVar22.phone_code);
                                        ui6Var22.o(new Runnable() { // from class: oi6
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b7 = b4;
                                                Bundle bundle22 = bundle2;
                                                ui6 ui6Var3 = ui6Var22;
                                                switch (b7) {
                                                    case 0:
                                                        ui6Var3.y0.a2(5, true, bundle22, false);
                                                        break;
                                                    default:
                                                        ui6Var3.y0.a2(6, true, bundle22, false);
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    }
                                }
                        }
                    }
                });
                break;
        }
    }
}
