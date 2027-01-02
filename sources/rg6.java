// default package

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class rg6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ zg6 b;
    public final /* synthetic */ bvb c;
    public final /* synthetic */ TLObject d;
    public final /* synthetic */ String e;

    public /* synthetic */ rg6(zg6 zg6Var, bvb bvbVar, String str, TLObject tLObject) {
        this.b = zg6Var;
        this.c = bvbVar;
        this.e = str;
        this.d = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        String str = this.e;
        TLObject tLObject = this.d;
        bvb bvbVar = this.c;
        final zg6 zg6Var = this.b;
        final byte b2 = 0;
        final byte b3 = 1;
        switch (b) {
            case 0:
                xg6 xg6Var = zg6Var.a;
                pj6 pj6Var = zg6Var.d0;
                pj6Var.O1(false, true);
                if (bvbVar == null) {
                    zg6Var.I = false;
                    pj6Var.b2(false, true);
                    final Bundle bundle = new Bundle();
                    bundle.putString("phone", zg6Var.M);
                    bundle.putString("ephone", zg6Var.N);
                    bundle.putString("phoneFormated", zg6Var.P);
                    bundle.putString("phoneHash", zg6Var.Q);
                    bundle.putString("code", str);
                    if (tLObject instanceof jgd) {
                        jgd jgdVar = (jgd) tLObject;
                        pj6Var.v0 = jgdVar.sim_check_required;
                        skd skdVar = jgdVar.terms_of_service;
                        if (skdVar != null) {
                            pj6Var.y0 = skdVar;
                        }
                        zg6Var.n(new Runnable() { // from class: vg6
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b2;
                                Bundle bundle2 = bundle;
                                zg6 zg6Var2 = zg6Var;
                                switch (b4) {
                                    case 0:
                                        zg6Var2.d0.a2(5, true, bundle2, false);
                                        break;
                                    default:
                                        zg6Var2.d0.a2(6, true, bundle2, false);
                                        break;
                                }
                            }
                        });
                    } else {
                        zg6Var.n(new vt5(zg6Var, tLObject, bundle, (byte) 29));
                    }
                } else if (bvbVar.text.contains("SESSION_PASSWORD_NEEDED")) {
                    ywd ywdVar = new ywd();
                    i = ((e) pj6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(ywdVar, new qg6(zg6Var, str, b3), 10);
                } else {
                    zg6Var.I = false;
                    pj6Var.b2(false, true);
                    if (bvbVar.text.contains("EMAIL_ADDRESS_INVALID")) {
                        pj6Var.P1(md6.M0(2131745599, null), md6.M0(2131751127, null));
                    } else if (bvbVar.text.contains("PHONE_NUMBER_INVALID")) {
                        pj6Var.P1(md6.M0(2131745599, null), md6.M0(2131748821, "InvalidPhoneNumber"));
                    } else if (bvbVar.text.contains("CODE_EMPTY") || bvbVar.text.contains("CODE_INVALID") || bvbVar.text.contains("EMAIL_CODE_INVALID") || bvbVar.text.contains("PHONE_CODE_INVALID")) {
                        tg6 tg6Var = zg6Var.W;
                        yg6 yg6Var = zg6Var.U;
                        byte b4 = 3;
                        try {
                            xg6Var.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        int i2 = 0;
                        while (true) {
                            zj2[] zj2VarArr = xg6Var.f;
                            if (i2 < zj2VarArr.length) {
                                zj2VarArr[i2].setText("");
                                xg6Var.f[i2].B(1.0f);
                                i2++;
                            } else {
                                if (yg6Var.getCurrentView() == zg6Var.e) {
                                    yg6Var.showNext();
                                    pm.Y3(zg6Var.h, false, 1.0f, true, true);
                                }
                                xg6Var.f[0].requestFocus();
                                pm.F3(10.0f, xg6Var, new tg6(zg6Var, b4));
                                zg6Var.removeCallbacks(tg6Var);
                                zg6Var.postDelayed(tg6Var, 5000L);
                                zg6Var.V = true;
                            }
                        }
                    } else if (bvbVar.text.contains("EMAIL_NOT_ALLOWED")) {
                        pj6Var.P1(md6.M0(2131745599, null), md6.M0(2131751123, null));
                    } else if (bvbVar.text.contains("EMAIL_TOKEN_INVALID")) {
                        pj6Var.P1(md6.M0(2131745599, null), md6.M0(2131751120, null));
                    } else if (bvbVar.text.contains("EMAIL_VERIFY_EXPIRED")) {
                        pj6Var.a2(0, true, null, true);
                        pj6Var.P1(md6.M0(2131745599, null), md6.M0(2131751944, "CodeExpired"));
                    } else if (bvbVar.text.startsWith("FLOOD_WAIT")) {
                        pj6Var.P1(md6.M0(2131745599, null), md6.M0(2131750605, "FloodWait"));
                    } else {
                        pj6Var.P1(md6.M0(2131745599, null), md6.M0(2131751028, "ErrorOccurred") + "\n" + bvbVar.text);
                    }
                    if (xg6Var.f != null) {
                        int i3 = 0;
                        while (true) {
                            zj2[] zj2VarArr2 = xg6Var.f;
                            if (i3 < zj2VarArr2.length) {
                                zj2VarArr2[i3].setText("");
                                i3++;
                            } else {
                                zj2VarArr2[0].requestFocus();
                            }
                        }
                    }
                    xg6Var.e = false;
                }
                zg6Var.J = null;
                break;
            default:
                zg6Var.I = false;
                pj6 pj6Var2 = zg6Var.d0;
                pj6Var2.b2(false, true);
                if (bvbVar != null) {
                    pj6Var2.P1(md6.M0(2131745599, null), bvbVar.text);
                    break;
                } else {
                    oed oedVar = (oed) tLObject;
                    if (!TwoStepVerificationActivity.h0(oedVar, true)) {
                        sk.u0(pj6Var2.getParentActivity(), md6.M0(2131743171, "UpdateAppAlert"), true);
                        break;
                    } else {
                        final Bundle bundle2 = new Bundle();
                        SerializedData serializedData = new SerializedData(oedVar.getObjectSize());
                        oedVar.serializeToStream(serializedData);
                        bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                        bundle2.putString("phoneFormated", zg6Var.P);
                        bundle2.putString("phoneHash", zg6Var.Q);
                        bundle2.putString("code", str);
                        zg6Var.n(new Runnable() { // from class: vg6
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b3;
                                Bundle bundle22 = bundle2;
                                zg6 zg6Var2 = zg6Var;
                                switch (b42) {
                                    case 0:
                                        zg6Var2.d0.a2(5, true, bundle22, false);
                                        break;
                                    default:
                                        zg6Var2.d0.a2(6, true, bundle22, false);
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
        }
    }

    public /* synthetic */ rg6(zg6 zg6Var, bvb bvbVar, TLObject tLObject, String str) {
        this.b = zg6Var;
        this.c = bvbVar;
        this.d = tLObject;
        this.e = str;
    }
}
