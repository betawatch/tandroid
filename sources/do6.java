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
public final /* synthetic */ class do6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ po6 b;
    public final /* synthetic */ vrd c;

    public /* synthetic */ do6(po6 po6Var, vrd vrdVar, byte b) {
        this.a = b;
        this.b = po6Var;
        this.c = vrdVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final byte b = 0;
                final po6 po6Var = this.b;
                final vrd vrdVar = this.c;
                nm.h3(new Runnable() { // from class: go6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int i2;
                        int i3;
                        int i4;
                        byte b2 = b;
                        vrd vrdVar2 = vrdVar;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        final po6 po6Var2 = po6Var;
                        final byte b3 = 0;
                        final byte b4 = 1;
                        switch (b2) {
                            case 0:
                                byte b5 = po6Var2.l0;
                                kp6 kp6Var = po6Var2.y0;
                                po6Var2.z(false);
                                byte b6 = 4;
                                if (tL_error2 != null) {
                                    String str = tL_error2.text;
                                    po6Var2.k0 = str;
                                    if (!str.contains("SESSION_PASSWORD_NEEDED")) {
                                        po6Var2.j0 = false;
                                        kp6Var.b2(false, true);
                                        if ((b5 == 3 && ((i3 = po6Var2.m0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b5 == 2 && ((i2 = po6Var2.m0) == 4 || i2 == 3)) || (b5 == 4 && ((i = po6Var2.m0) == 2 || i == 17 || i == 16)))) {
                                            po6Var2.s();
                                        }
                                        if (b5 == 15) {
                                            ex7.e().a(po6Var2, ex7.p4);
                                        } else if (b5 == 2) {
                                            nm.D3(true);
                                            ex7.e().a(po6Var2, ex7.p4);
                                        } else if (b5 == 3) {
                                            nm.C3(true);
                                            ex7.e().a(po6Var2, ex7.q4);
                                            nm.h3(new ln6((byte) 1));
                                        }
                                        po6Var2.i0 = true;
                                        if (b5 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                kp6Var.P1(fj6.M0(2131745599, null), fj6.M0(2131748821, "InvalidPhoneNumber"));
                                            } else if (tL_error2.text.contains("PHONE_CODE_EMPTY") || tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                po6Var2.y();
                                                break;
                                            } else if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                po6Var2.c(true);
                                                kp6Var.a2(0, true, null, true);
                                                kp6Var.P1(fj6.M0(2131745599, null), fj6.M0(2131751944, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                kp6Var.P1(fj6.M0(2131745599, null), fj6.M0(2131750605, "FloodWait"));
                                            } else {
                                                kp6Var.P1(fj6.M0(2131745599, null), fj6.M0(2131751028, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                vl2 vl2Var = po6Var2.f;
                                                im2[] im2VarArr = vl2Var.f;
                                                if (i5 >= im2VarArr.length) {
                                                    vl2Var.e = false;
                                                    im2VarArr[0].requestFocus();
                                                    break;
                                                } else {
                                                    im2VarArr[i5].setText("");
                                                    i5++;
                                                }
                                            }
                                        }
                                    } else {
                                        rnd rndVar = new rnd();
                                        i4 = ((e) kp6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(rndVar, new do6(po6Var2, vrdVar2, b4), 10);
                                        po6Var2.u();
                                        po6Var2.t();
                                    }
                                } else {
                                    po6Var2.j0 = false;
                                    kp6Var.b2(false, true);
                                    po6Var2.u();
                                    po6Var2.t();
                                    if (tLObject2 instanceof e8d) {
                                        e8d e8dVar = (e8d) tLObject2;
                                        kp6Var.v0 = e8dVar.sim_check_required;
                                        icd icdVar = e8dVar.terms_of_service;
                                        if (icdVar != null) {
                                            kp6Var.y0 = icdVar;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", po6Var2.d);
                                        bundle.putString("phoneHash", po6Var2.c);
                                        bundle.putString("code", vrdVar2.phone_code);
                                        bundle.putBoolean("autoCodeEntry", vrdVar2.auto_code_entry);
                                        po6Var2.o(new Runnable() { // from class: jo6
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b7 = b3;
                                                Bundle bundle2 = bundle;
                                                po6 po6Var3 = po6Var2;
                                                switch (b7) {
                                                    case 0:
                                                        po6Var3.y0.a2(5, true, bundle2, false);
                                                        break;
                                                    default:
                                                        po6Var3.y0.a2(6, true, bundle2, false);
                                                        break;
                                                }
                                            }
                                        });
                                    } else {
                                        po6Var2.o(new dn6(po6Var2, tLObject2, b6));
                                    }
                                }
                                if (b5 == 3) {
                                    nm.U();
                                    nm.C3(false);
                                    break;
                                }
                                break;
                            default:
                                po6Var2.j0 = false;
                                kp6 kp6Var2 = po6Var2.y0;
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
                                        final Bundle bundle2 = new Bundle();
                                        SerializedData serializedData = new SerializedData(j6dVar.getObjectSize());
                                        j6dVar.serializeToStream(serializedData);
                                        bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                        bundle2.putString("phoneFormated", po6Var2.d);
                                        bundle2.putString("phoneHash", po6Var2.c);
                                        bundle2.putString("code", vrdVar2.phone_code);
                                        po6Var2.o(new Runnable() { // from class: jo6
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b7 = b4;
                                                Bundle bundle22 = bundle2;
                                                po6 po6Var3 = po6Var2;
                                                switch (b7) {
                                                    case 0:
                                                        po6Var3.y0.a2(5, true, bundle22, false);
                                                        break;
                                                    default:
                                                        po6Var3.y0.a2(6, true, bundle22, false);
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
                final po6 po6Var2 = this.b;
                final vrd vrdVar2 = this.c;
                nm.h3(new Runnable() { // from class: go6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int i2;
                        int i3;
                        int i4;
                        byte b22 = b2;
                        vrd vrdVar22 = vrdVar2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        final po6 po6Var22 = po6Var2;
                        final byte b3 = 0;
                        final byte b4 = 1;
                        switch (b22) {
                            case 0:
                                byte b5 = po6Var22.l0;
                                kp6 kp6Var = po6Var22.y0;
                                po6Var22.z(false);
                                byte b6 = 4;
                                if (tL_error2 != null) {
                                    String str = tL_error2.text;
                                    po6Var22.k0 = str;
                                    if (!str.contains("SESSION_PASSWORD_NEEDED")) {
                                        po6Var22.j0 = false;
                                        kp6Var.b2(false, true);
                                        if ((b5 == 3 && ((i3 = po6Var22.m0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b5 == 2 && ((i2 = po6Var22.m0) == 4 || i2 == 3)) || (b5 == 4 && ((i = po6Var22.m0) == 2 || i == 17 || i == 16)))) {
                                            po6Var22.s();
                                        }
                                        if (b5 == 15) {
                                            ex7.e().a(po6Var22, ex7.p4);
                                        } else if (b5 == 2) {
                                            nm.D3(true);
                                            ex7.e().a(po6Var22, ex7.p4);
                                        } else if (b5 == 3) {
                                            nm.C3(true);
                                            ex7.e().a(po6Var22, ex7.q4);
                                            nm.h3(new ln6((byte) 1));
                                        }
                                        po6Var22.i0 = true;
                                        if (b5 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                kp6Var.P1(fj6.M0(2131745599, null), fj6.M0(2131748821, "InvalidPhoneNumber"));
                                            } else if (tL_error2.text.contains("PHONE_CODE_EMPTY") || tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                po6Var22.y();
                                                break;
                                            } else if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                po6Var22.c(true);
                                                kp6Var.a2(0, true, null, true);
                                                kp6Var.P1(fj6.M0(2131745599, null), fj6.M0(2131751944, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                kp6Var.P1(fj6.M0(2131745599, null), fj6.M0(2131750605, "FloodWait"));
                                            } else {
                                                kp6Var.P1(fj6.M0(2131745599, null), fj6.M0(2131751028, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                vl2 vl2Var = po6Var22.f;
                                                im2[] im2VarArr = vl2Var.f;
                                                if (i5 >= im2VarArr.length) {
                                                    vl2Var.e = false;
                                                    im2VarArr[0].requestFocus();
                                                    break;
                                                } else {
                                                    im2VarArr[i5].setText("");
                                                    i5++;
                                                }
                                            }
                                        }
                                    } else {
                                        rnd rndVar = new rnd();
                                        i4 = ((e) kp6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(rndVar, new do6(po6Var22, vrdVar22, b4), 10);
                                        po6Var22.u();
                                        po6Var22.t();
                                    }
                                } else {
                                    po6Var22.j0 = false;
                                    kp6Var.b2(false, true);
                                    po6Var22.u();
                                    po6Var22.t();
                                    if (tLObject2 instanceof e8d) {
                                        e8d e8dVar = (e8d) tLObject2;
                                        kp6Var.v0 = e8dVar.sim_check_required;
                                        icd icdVar = e8dVar.terms_of_service;
                                        if (icdVar != null) {
                                            kp6Var.y0 = icdVar;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", po6Var22.d);
                                        bundle.putString("phoneHash", po6Var22.c);
                                        bundle.putString("code", vrdVar22.phone_code);
                                        bundle.putBoolean("autoCodeEntry", vrdVar22.auto_code_entry);
                                        po6Var22.o(new Runnable() { // from class: jo6
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b7 = b3;
                                                Bundle bundle22 = bundle;
                                                po6 po6Var3 = po6Var22;
                                                switch (b7) {
                                                    case 0:
                                                        po6Var3.y0.a2(5, true, bundle22, false);
                                                        break;
                                                    default:
                                                        po6Var3.y0.a2(6, true, bundle22, false);
                                                        break;
                                                }
                                            }
                                        });
                                    } else {
                                        po6Var22.o(new dn6(po6Var22, tLObject2, b6));
                                    }
                                }
                                if (b5 == 3) {
                                    nm.U();
                                    nm.C3(false);
                                    break;
                                }
                                break;
                            default:
                                po6Var22.j0 = false;
                                kp6 kp6Var2 = po6Var22.y0;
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
                                        final Bundle bundle2 = new Bundle();
                                        SerializedData serializedData = new SerializedData(j6dVar.getObjectSize());
                                        j6dVar.serializeToStream(serializedData);
                                        bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                        bundle2.putString("phoneFormated", po6Var22.d);
                                        bundle2.putString("phoneHash", po6Var22.c);
                                        bundle2.putString("code", vrdVar22.phone_code);
                                        po6Var22.o(new Runnable() { // from class: jo6
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b7 = b4;
                                                Bundle bundle22 = bundle2;
                                                po6 po6Var3 = po6Var22;
                                                switch (b7) {
                                                    case 0:
                                                        po6Var3.y0.a2(5, true, bundle22, false);
                                                        break;
                                                    default:
                                                        po6Var3.y0.a2(6, true, bundle22, false);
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
