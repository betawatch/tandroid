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
public final /* synthetic */ class jh6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qh6 b;
    public final /* synthetic */ c1e c;

    public /* synthetic */ jh6(qh6 qh6Var, c1e c1eVar, byte b) {
        this.a = b;
        this.b = qh6Var;
        this.c = c1eVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final bvb bvbVar) {
        switch (this.a) {
            case 0:
                final byte b = 0;
                final qh6 qh6Var = this.b;
                final c1e c1eVar = this.c;
                pm.h3(new Runnable() { // from class: lh6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b2 = b;
                        c1e c1eVar2 = c1eVar;
                        TLObject tLObject2 = tLObject;
                        bvb bvbVar2 = bvbVar;
                        qh6 qh6Var2 = qh6Var;
                        byte b3 = 1;
                        byte b4 = 0;
                        switch (b2) {
                            case 0:
                                byte b5 = qh6Var2.a;
                                n7 n7Var = qh6Var2.c;
                                pj6 pj6Var = qh6Var2.e0;
                                pj6Var.O1(false, true);
                                if (bvbVar2 != null) {
                                    if (!bvbVar2.text.contains("SESSION_PASSWORD_NEEDED")) {
                                        qh6Var2.V = false;
                                        if (b5 != 3) {
                                            if (bvbVar2.text.contains("PHONE_NUMBER_INVALID")) {
                                                pj6Var.P1(md6.M0(2131745599, null), md6.M0(2131748821, "InvalidPhoneNumber"));
                                            } else if (bvbVar2.text.contains("PHONE_CODE_EMPTY") || bvbVar2.text.contains("PHONE_CODE_INVALID")) {
                                                qh6Var2.r(false);
                                                n7Var.post(new nh6(qh6Var2, b4));
                                                break;
                                            } else if (bvbVar2.text.contains("PHONE_CODE_EXPIRED")) {
                                                qh6Var2.c(true);
                                                pj6Var.a2(0, true, null, true);
                                                pj6Var.P1(md6.M0(2131745599, null), md6.M0(2131751944, "CodeExpired"));
                                            } else if (bvbVar2.text.startsWith("FLOOD_WAIT")) {
                                                pj6Var.P1(md6.M0(2131745599, null), md6.M0(2131750605, "FloodWait"));
                                            } else {
                                                pj6Var.P1(md6.M0(2131745599, null), md6.M0(2131751028, "ErrorOccurred") + "\n" + bvbVar2.text);
                                            }
                                            n7Var.setText("");
                                            n7Var.requestFocus();
                                            break;
                                        }
                                    } else {
                                        ywd ywdVar = new ywd();
                                        i = ((e) pj6Var).currentAccount;
                                        ConnectionsManager.getInstance(i).sendRequest(ywdVar, new jh6(qh6Var2, c1eVar2, b3), 10);
                                        qh6Var2.q();
                                    }
                                } else {
                                    qh6Var2.V = false;
                                    pj6Var.b2(false, true);
                                    qh6Var2.q();
                                    if (tLObject2 instanceof jgd) {
                                        jgd jgdVar = (jgd) tLObject2;
                                        pj6Var.v0 = jgdVar.sim_check_required;
                                        skd skdVar = jgdVar.terms_of_service;
                                        if (skdVar != null) {
                                            pj6Var.y0 = skdVar;
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", qh6Var2.K);
                                        bundle.putString("phoneHash", qh6Var2.L);
                                        bundle.putString("code", c1eVar2.phone_code);
                                        pj6Var.a2(5, true, bundle, false);
                                    } else {
                                        pj6Var.S1((igd) tLObject2, false);
                                    }
                                }
                                if (b5 == 3) {
                                    pm.U();
                                    pm.C3(false);
                                    break;
                                }
                                break;
                            default:
                                qh6Var2.V = false;
                                pj6 pj6Var2 = qh6Var2.e0;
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
                                        Bundle bundle2 = new Bundle();
                                        SerializedData serializedData = new SerializedData(oedVar.getObjectSize());
                                        oedVar.serializeToStream(serializedData);
                                        bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                        bundle2.putString("phoneFormated", qh6Var2.K);
                                        bundle2.putString("phoneHash", qh6Var2.L);
                                        bundle2.putString("code", c1eVar2.phone_code);
                                        pj6Var2.a2(6, true, bundle2, false);
                                        break;
                                    }
                                }
                        }
                    }
                });
                break;
            default:
                final byte b2 = 1;
                final qh6 qh6Var2 = this.b;
                final c1e c1eVar2 = this.c;
                pm.h3(new Runnable() { // from class: lh6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b22 = b2;
                        c1e c1eVar22 = c1eVar2;
                        TLObject tLObject2 = tLObject;
                        bvb bvbVar2 = bvbVar;
                        qh6 qh6Var22 = qh6Var2;
                        byte b3 = 1;
                        byte b4 = 0;
                        switch (b22) {
                            case 0:
                                byte b5 = qh6Var22.a;
                                n7 n7Var = qh6Var22.c;
                                pj6 pj6Var = qh6Var22.e0;
                                pj6Var.O1(false, true);
                                if (bvbVar2 != null) {
                                    if (!bvbVar2.text.contains("SESSION_PASSWORD_NEEDED")) {
                                        qh6Var22.V = false;
                                        if (b5 != 3) {
                                            if (bvbVar2.text.contains("PHONE_NUMBER_INVALID")) {
                                                pj6Var.P1(md6.M0(2131745599, null), md6.M0(2131748821, "InvalidPhoneNumber"));
                                            } else if (bvbVar2.text.contains("PHONE_CODE_EMPTY") || bvbVar2.text.contains("PHONE_CODE_INVALID")) {
                                                qh6Var22.r(false);
                                                n7Var.post(new nh6(qh6Var22, b4));
                                                break;
                                            } else if (bvbVar2.text.contains("PHONE_CODE_EXPIRED")) {
                                                qh6Var22.c(true);
                                                pj6Var.a2(0, true, null, true);
                                                pj6Var.P1(md6.M0(2131745599, null), md6.M0(2131751944, "CodeExpired"));
                                            } else if (bvbVar2.text.startsWith("FLOOD_WAIT")) {
                                                pj6Var.P1(md6.M0(2131745599, null), md6.M0(2131750605, "FloodWait"));
                                            } else {
                                                pj6Var.P1(md6.M0(2131745599, null), md6.M0(2131751028, "ErrorOccurred") + "\n" + bvbVar2.text);
                                            }
                                            n7Var.setText("");
                                            n7Var.requestFocus();
                                            break;
                                        }
                                    } else {
                                        ywd ywdVar = new ywd();
                                        i = ((e) pj6Var).currentAccount;
                                        ConnectionsManager.getInstance(i).sendRequest(ywdVar, new jh6(qh6Var22, c1eVar22, b3), 10);
                                        qh6Var22.q();
                                    }
                                } else {
                                    qh6Var22.V = false;
                                    pj6Var.b2(false, true);
                                    qh6Var22.q();
                                    if (tLObject2 instanceof jgd) {
                                        jgd jgdVar = (jgd) tLObject2;
                                        pj6Var.v0 = jgdVar.sim_check_required;
                                        skd skdVar = jgdVar.terms_of_service;
                                        if (skdVar != null) {
                                            pj6Var.y0 = skdVar;
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", qh6Var22.K);
                                        bundle.putString("phoneHash", qh6Var22.L);
                                        bundle.putString("code", c1eVar22.phone_code);
                                        pj6Var.a2(5, true, bundle, false);
                                    } else {
                                        pj6Var.S1((igd) tLObject2, false);
                                    }
                                }
                                if (b5 == 3) {
                                    pm.U();
                                    pm.C3(false);
                                    break;
                                }
                                break;
                            default:
                                qh6Var22.V = false;
                                pj6 pj6Var2 = qh6Var22.e0;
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
                                        Bundle bundle2 = new Bundle();
                                        SerializedData serializedData = new SerializedData(oedVar.getObjectSize());
                                        oedVar.serializeToStream(serializedData);
                                        bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                        bundle2.putString("phoneFormated", qh6Var22.K);
                                        bundle2.putString("phoneHash", qh6Var22.L);
                                        bundle2.putString("code", c1eVar22.phone_code);
                                        pj6Var2.a2(6, true, bundle2, false);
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
