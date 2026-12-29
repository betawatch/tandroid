// default package

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class fn6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mn6 b;
    public final /* synthetic */ vrd c;

    public /* synthetic */ fn6(mn6 mn6Var, vrd vrdVar, byte b) {
        this.a = b;
        this.b = mn6Var;
        this.c = vrdVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final byte b = 0;
                final mn6 mn6Var = this.b;
                final vrd vrdVar = this.c;
                nm.h3(new Runnable() { // from class: gn6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b2 = b;
                        vrd vrdVar2 = vrdVar;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        mn6 mn6Var2 = mn6Var;
                        byte b3 = 1;
                        switch (b2) {
                            case 0:
                                byte b4 = mn6Var2.a;
                                l7 l7Var = mn6Var2.c;
                                kp6 kp6Var = mn6Var2.e0;
                                kp6Var.O1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.contains("SESSION_PASSWORD_NEEDED")) {
                                        mn6Var2.V = false;
                                        if (b4 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                kp6Var.P1(fj6.M0(2131745599, null), fj6.M0(2131748821, "InvalidPhoneNumber"));
                                            } else if (tL_error2.text.contains("PHONE_CODE_EMPTY") || tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                mn6Var2.s(false);
                                                l7Var.post(new in6(mn6Var2, (byte) 0));
                                                break;
                                            } else if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                mn6Var2.c(true);
                                                kp6Var.a2(0, true, null, true);
                                                kp6Var.P1(fj6.M0(2131745599, null), fj6.M0(2131751944, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                kp6Var.P1(fj6.M0(2131745599, null), fj6.M0(2131750605, "FloodWait"));
                                            } else {
                                                kp6Var.P1(fj6.M0(2131745599, null), fj6.M0(2131751028, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                            l7Var.setText("");
                                            l7Var.requestFocus();
                                            break;
                                        }
                                    } else {
                                        rnd rndVar = new rnd();
                                        i = ((e) kp6Var).currentAccount;
                                        ConnectionsManager.getInstance(i).sendRequest(rndVar, new fn6(mn6Var2, vrdVar2, b3), 10);
                                        mn6Var2.r();
                                    }
                                } else {
                                    mn6Var2.V = false;
                                    kp6Var.b2(false, true);
                                    mn6Var2.r();
                                    if (tLObject2 instanceof e8d) {
                                        e8d e8dVar = (e8d) tLObject2;
                                        kp6Var.v0 = e8dVar.sim_check_required;
                                        icd icdVar = e8dVar.terms_of_service;
                                        if (icdVar != null) {
                                            kp6Var.y0 = icdVar;
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", mn6Var2.K);
                                        bundle.putString("phoneHash", mn6Var2.L);
                                        bundle.putString("code", vrdVar2.phone_code);
                                        kp6Var.a2(5, true, bundle, false);
                                    } else {
                                        kp6Var.S1((d8d) tLObject2, false);
                                    }
                                }
                                if (b4 == 3) {
                                    nm.U();
                                    nm.C3(false);
                                    break;
                                }
                                break;
                            default:
                                mn6Var2.V = false;
                                kp6 kp6Var2 = mn6Var2.e0;
                                kp6Var2.b2(false, true);
                                if (tL_error2 != null) {
                                    kp6Var2.P1(fj6.M0(2131745599, null), tL_error2.text);
                                    break;
                                } else {
                                    j6d j6dVar = (j6d) tLObject2;
                                    if (!TwoStepVerificationActivity.j0(j6dVar, true)) {
                                        qk.u0(kp6Var2.getParentActivity(), fj6.M0(2131743235, "UpdateAppAlert"), true);
                                        break;
                                    } else {
                                        Bundle bundle2 = new Bundle();
                                        SerializedData serializedData = new SerializedData(j6dVar.getObjectSize());
                                        j6dVar.serializeToStream(serializedData);
                                        bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                        bundle2.putString("phoneFormated", mn6Var2.K);
                                        bundle2.putString("phoneHash", mn6Var2.L);
                                        bundle2.putString("code", vrdVar2.phone_code);
                                        kp6Var2.a2(6, true, bundle2, false);
                                        break;
                                    }
                                }
                        }
                    }
                });
                break;
            default:
                final byte b2 = 1;
                final mn6 mn6Var2 = this.b;
                final vrd vrdVar2 = this.c;
                nm.h3(new Runnable() { // from class: gn6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        byte b22 = b2;
                        vrd vrdVar22 = vrdVar2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        mn6 mn6Var22 = mn6Var2;
                        byte b3 = 1;
                        switch (b22) {
                            case 0:
                                byte b4 = mn6Var22.a;
                                l7 l7Var = mn6Var22.c;
                                kp6 kp6Var = mn6Var22.e0;
                                kp6Var.O1(false, true);
                                if (tL_error2 != null) {
                                    if (!tL_error2.text.contains("SESSION_PASSWORD_NEEDED")) {
                                        mn6Var22.V = false;
                                        if (b4 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                kp6Var.P1(fj6.M0(2131745599, null), fj6.M0(2131748821, "InvalidPhoneNumber"));
                                            } else if (tL_error2.text.contains("PHONE_CODE_EMPTY") || tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                mn6Var22.s(false);
                                                l7Var.post(new in6(mn6Var22, (byte) 0));
                                                break;
                                            } else if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                mn6Var22.c(true);
                                                kp6Var.a2(0, true, null, true);
                                                kp6Var.P1(fj6.M0(2131745599, null), fj6.M0(2131751944, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                kp6Var.P1(fj6.M0(2131745599, null), fj6.M0(2131750605, "FloodWait"));
                                            } else {
                                                kp6Var.P1(fj6.M0(2131745599, null), fj6.M0(2131751028, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                            l7Var.setText("");
                                            l7Var.requestFocus();
                                            break;
                                        }
                                    } else {
                                        rnd rndVar = new rnd();
                                        i = ((e) kp6Var).currentAccount;
                                        ConnectionsManager.getInstance(i).sendRequest(rndVar, new fn6(mn6Var22, vrdVar22, b3), 10);
                                        mn6Var22.r();
                                    }
                                } else {
                                    mn6Var22.V = false;
                                    kp6Var.b2(false, true);
                                    mn6Var22.r();
                                    if (tLObject2 instanceof e8d) {
                                        e8d e8dVar = (e8d) tLObject2;
                                        kp6Var.v0 = e8dVar.sim_check_required;
                                        icd icdVar = e8dVar.terms_of_service;
                                        if (icdVar != null) {
                                            kp6Var.y0 = icdVar;
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", mn6Var22.K);
                                        bundle.putString("phoneHash", mn6Var22.L);
                                        bundle.putString("code", vrdVar22.phone_code);
                                        kp6Var.a2(5, true, bundle, false);
                                    } else {
                                        kp6Var.S1((d8d) tLObject2, false);
                                    }
                                }
                                if (b4 == 3) {
                                    nm.U();
                                    nm.C3(false);
                                    break;
                                }
                                break;
                            default:
                                mn6Var22.V = false;
                                kp6 kp6Var2 = mn6Var22.e0;
                                kp6Var2.b2(false, true);
                                if (tL_error2 != null) {
                                    kp6Var2.P1(fj6.M0(2131745599, null), tL_error2.text);
                                    break;
                                } else {
                                    j6d j6dVar = (j6d) tLObject2;
                                    if (!TwoStepVerificationActivity.j0(j6dVar, true)) {
                                        qk.u0(kp6Var2.getParentActivity(), fj6.M0(2131743235, "UpdateAppAlert"), true);
                                        break;
                                    } else {
                                        Bundle bundle2 = new Bundle();
                                        SerializedData serializedData = new SerializedData(j6dVar.getObjectSize());
                                        j6dVar.serializeToStream(serializedData);
                                        bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                        bundle2.putString("phoneFormated", mn6Var22.K);
                                        bundle2.putString("phoneHash", mn6Var22.L);
                                        bundle2.putString("code", vrdVar22.phone_code);
                                        kp6Var2.a2(6, true, bundle2, false);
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
