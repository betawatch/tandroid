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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gn6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ un6 b;
    public final /* synthetic */ apd c;

    public /* synthetic */ gn6(un6 un6Var, apd apdVar, byte b) {
        this.a = b;
        this.b = un6Var;
        this.c = apdVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final byte b = 0;
                final un6 un6Var = this.b;
                final apd apdVar = this.c;
                nm.h3(new Runnable() { // from class: kn6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int i2;
                        int i3;
                        int i4;
                        byte b2 = b;
                        apd apdVar2 = apdVar;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        final un6 un6Var2 = un6Var;
                        final byte b3 = 0;
                        final byte b4 = 1;
                        switch (b2) {
                            case 0:
                                byte b5 = un6Var2.l0;
                                po6 po6Var = un6Var2.y0;
                                un6Var2.z(false);
                                if (tL_error2 != null) {
                                    String str = tL_error2.text;
                                    un6Var2.k0 = str;
                                    if (!str.contains("SESSION_PASSWORD_NEEDED")) {
                                        un6Var2.j0 = false;
                                        po6Var.b2(false, true);
                                        if ((b5 == 3 && ((i3 = un6Var2.m0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b5 == 2 && ((i2 = un6Var2.m0) == 4 || i2 == 3)) || (b5 == 4 && ((i = un6Var2.m0) == 2 || i == 17 || i == 16)))) {
                                            un6Var2.s();
                                        }
                                        if (b5 == 15) {
                                            yv7.e().a(un6Var2, yv7.p4);
                                        } else if (b5 == 2) {
                                            nm.D3(true);
                                            yv7.e().a(un6Var2, yv7.p4);
                                        } else if (b5 == 3) {
                                            nm.C3(true);
                                            yv7.e().a(un6Var2, yv7.q4);
                                            nm.h3(new wq3((byte) 27));
                                        }
                                        un6Var2.i0 = true;
                                        if (b5 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                po6Var.P1(ki6.M0(2131745632, null), ki6.M0(2131748821, "InvalidPhoneNumber"));
                                            } else if (tL_error2.text.contains("PHONE_CODE_EMPTY") || tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                un6Var2.y();
                                                break;
                                            } else if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                un6Var2.c(true);
                                                po6Var.a2(0, true, null, true);
                                                po6Var.P1(ki6.M0(2131745632, null), ki6.M0(2131751944, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                po6Var.P1(ki6.M0(2131745632, null), ki6.M0(2131750605, "FloodWait"));
                                            } else {
                                                po6Var.P1(ki6.M0(2131745632, null), ki6.M0(2131751028, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                ul2 ul2Var = un6Var2.f;
                                                hm2[] hm2VarArr = ul2Var.f;
                                                if (i5 >= hm2VarArr.length) {
                                                    ul2Var.e = false;
                                                    hm2VarArr[0].requestFocus();
                                                    break;
                                                } else {
                                                    hm2VarArr[i5].setText("");
                                                    i5++;
                                                }
                                            }
                                        }
                                    } else {
                                        wkd wkdVar = new wkd();
                                        i4 = ((e) po6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(wkdVar, new gn6(un6Var2, apdVar2, b4), 10);
                                        un6Var2.u();
                                        un6Var2.t();
                                    }
                                } else {
                                    un6Var2.j0 = false;
                                    po6Var.b2(false, true);
                                    un6Var2.u();
                                    un6Var2.t();
                                    if (tLObject2 instanceof k5d) {
                                        k5d k5dVar = (k5d) tLObject2;
                                        po6Var.v0 = k5dVar.sim_check_required;
                                        o9d o9dVar = k5dVar.terms_of_service;
                                        if (o9dVar != null) {
                                            po6Var.y0 = o9dVar;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", un6Var2.d);
                                        bundle.putString("phoneHash", un6Var2.c);
                                        bundle.putString("code", apdVar2.phone_code);
                                        bundle.putBoolean("autoCodeEntry", apdVar2.auto_code_entry);
                                        un6Var2.o(new Runnable() { // from class: on6
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b6 = b3;
                                                Bundle bundle2 = bundle;
                                                un6 un6Var3 = un6Var2;
                                                switch (b6) {
                                                    case 0:
                                                        un6Var3.y0.a2(5, true, bundle2, false);
                                                        break;
                                                    default:
                                                        un6Var3.y0.a2(6, true, bundle2, false);
                                                        break;
                                                }
                                            }
                                        });
                                    } else {
                                        un6Var2.o(new vm6(un6Var2, tLObject2, (byte) 2));
                                    }
                                }
                                if (b5 == 3) {
                                    nm.U();
                                    nm.C3(false);
                                    break;
                                }
                                break;
                            default:
                                un6Var2.j0 = false;
                                po6 po6Var2 = un6Var2.y0;
                                po6Var2.b2(false, true);
                                if (tL_error2 != null) {
                                    po6Var2.P1(ki6.M0(2131745632, null), tL_error2.text);
                                    break;
                                } else {
                                    p3d p3dVar = (p3d) tLObject2;
                                    if (!TwoStepVerificationActivity.j0(p3dVar, true)) {
                                        qk.u0(po6Var2.getParentActivity(), ki6.M0(2131743269, "UpdateAppAlert"), true);
                                        break;
                                    } else {
                                        final Bundle bundle2 = new Bundle();
                                        SerializedData serializedData = new SerializedData(p3dVar.getObjectSize());
                                        p3dVar.serializeToStream(serializedData);
                                        bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                        bundle2.putString("phoneFormated", un6Var2.d);
                                        bundle2.putString("phoneHash", un6Var2.c);
                                        bundle2.putString("code", apdVar2.phone_code);
                                        un6Var2.o(new Runnable() { // from class: on6
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b6 = b4;
                                                Bundle bundle22 = bundle2;
                                                un6 un6Var3 = un6Var2;
                                                switch (b6) {
                                                    case 0:
                                                        un6Var3.y0.a2(5, true, bundle22, false);
                                                        break;
                                                    default:
                                                        un6Var3.y0.a2(6, true, bundle22, false);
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
                final un6 un6Var2 = this.b;
                final apd apdVar2 = this.c;
                nm.h3(new Runnable() { // from class: kn6
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int i2;
                        int i3;
                        int i4;
                        byte b22 = b2;
                        apd apdVar22 = apdVar2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        final un6 un6Var22 = un6Var2;
                        final byte b3 = 0;
                        final byte b4 = 1;
                        switch (b22) {
                            case 0:
                                byte b5 = un6Var22.l0;
                                po6 po6Var = un6Var22.y0;
                                un6Var22.z(false);
                                if (tL_error2 != null) {
                                    String str = tL_error2.text;
                                    un6Var22.k0 = str;
                                    if (!str.contains("SESSION_PASSWORD_NEEDED")) {
                                        un6Var22.j0 = false;
                                        po6Var.b2(false, true);
                                        if ((b5 == 3 && ((i3 = un6Var22.m0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b5 == 2 && ((i2 = un6Var22.m0) == 4 || i2 == 3)) || (b5 == 4 && ((i = un6Var22.m0) == 2 || i == 17 || i == 16)))) {
                                            un6Var22.s();
                                        }
                                        if (b5 == 15) {
                                            yv7.e().a(un6Var22, yv7.p4);
                                        } else if (b5 == 2) {
                                            nm.D3(true);
                                            yv7.e().a(un6Var22, yv7.p4);
                                        } else if (b5 == 3) {
                                            nm.C3(true);
                                            yv7.e().a(un6Var22, yv7.q4);
                                            nm.h3(new wq3((byte) 27));
                                        }
                                        un6Var22.i0 = true;
                                        if (b5 != 3) {
                                            if (tL_error2.text.contains("PHONE_NUMBER_INVALID")) {
                                                po6Var.P1(ki6.M0(2131745632, null), ki6.M0(2131748821, "InvalidPhoneNumber"));
                                            } else if (tL_error2.text.contains("PHONE_CODE_EMPTY") || tL_error2.text.contains("PHONE_CODE_INVALID")) {
                                                un6Var22.y();
                                                break;
                                            } else if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                un6Var22.c(true);
                                                po6Var.a2(0, true, null, true);
                                                po6Var.P1(ki6.M0(2131745632, null), ki6.M0(2131751944, "CodeExpired"));
                                            } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                                                po6Var.P1(ki6.M0(2131745632, null), ki6.M0(2131750605, "FloodWait"));
                                            } else {
                                                po6Var.P1(ki6.M0(2131745632, null), ki6.M0(2131751028, "ErrorOccurred") + "\n" + tL_error2.text);
                                            }
                                            int i5 = 0;
                                            while (true) {
                                                ul2 ul2Var = un6Var22.f;
                                                hm2[] hm2VarArr = ul2Var.f;
                                                if (i5 >= hm2VarArr.length) {
                                                    ul2Var.e = false;
                                                    hm2VarArr[0].requestFocus();
                                                    break;
                                                } else {
                                                    hm2VarArr[i5].setText("");
                                                    i5++;
                                                }
                                            }
                                        }
                                    } else {
                                        wkd wkdVar = new wkd();
                                        i4 = ((e) po6Var).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(wkdVar, new gn6(un6Var22, apdVar22, b4), 10);
                                        un6Var22.u();
                                        un6Var22.t();
                                    }
                                } else {
                                    un6Var22.j0 = false;
                                    po6Var.b2(false, true);
                                    un6Var22.u();
                                    un6Var22.t();
                                    if (tLObject2 instanceof k5d) {
                                        k5d k5dVar = (k5d) tLObject2;
                                        po6Var.v0 = k5dVar.sim_check_required;
                                        o9d o9dVar = k5dVar.terms_of_service;
                                        if (o9dVar != null) {
                                            po6Var.y0 = o9dVar;
                                        }
                                        final Bundle bundle = new Bundle();
                                        bundle.putString("phoneFormated", un6Var22.d);
                                        bundle.putString("phoneHash", un6Var22.c);
                                        bundle.putString("code", apdVar22.phone_code);
                                        bundle.putBoolean("autoCodeEntry", apdVar22.auto_code_entry);
                                        un6Var22.o(new Runnable() { // from class: on6
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b6 = b3;
                                                Bundle bundle22 = bundle;
                                                un6 un6Var3 = un6Var22;
                                                switch (b6) {
                                                    case 0:
                                                        un6Var3.y0.a2(5, true, bundle22, false);
                                                        break;
                                                    default:
                                                        un6Var3.y0.a2(6, true, bundle22, false);
                                                        break;
                                                }
                                            }
                                        });
                                    } else {
                                        un6Var22.o(new vm6(un6Var22, tLObject2, (byte) 2));
                                    }
                                }
                                if (b5 == 3) {
                                    nm.U();
                                    nm.C3(false);
                                    break;
                                }
                                break;
                            default:
                                un6Var22.j0 = false;
                                po6 po6Var2 = un6Var22.y0;
                                po6Var2.b2(false, true);
                                if (tL_error2 != null) {
                                    po6Var2.P1(ki6.M0(2131745632, null), tL_error2.text);
                                    break;
                                } else {
                                    p3d p3dVar = (p3d) tLObject2;
                                    if (!TwoStepVerificationActivity.j0(p3dVar, true)) {
                                        qk.u0(po6Var2.getParentActivity(), ki6.M0(2131743269, "UpdateAppAlert"), true);
                                        break;
                                    } else {
                                        final Bundle bundle2 = new Bundle();
                                        SerializedData serializedData = new SerializedData(p3dVar.getObjectSize());
                                        p3dVar.serializeToStream(serializedData);
                                        bundle2.putString("password", Utilities.f(serializedData.toByteArray()));
                                        bundle2.putString("phoneFormated", un6Var22.d);
                                        bundle2.putString("phoneHash", un6Var22.c);
                                        bundle2.putString("code", apdVar22.phone_code);
                                        un6Var22.o(new Runnable() { // from class: on6
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b6 = b4;
                                                Bundle bundle22 = bundle2;
                                                un6 un6Var3 = un6Var22;
                                                switch (b6) {
                                                    case 0:
                                                        un6Var3.y0.a2(5, true, bundle22, false);
                                                        break;
                                                    default:
                                                        un6Var3.y0.a2(6, true, bundle22, false);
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
