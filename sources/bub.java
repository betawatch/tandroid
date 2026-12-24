// default package

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bub implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ svb b;

    public /* synthetic */ bub(svb svbVar, byte b) {
        this.a = b;
        this.b = svbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02e5  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        ArrayList arrayList;
        rvb rvbVar;
        ivb ivbVar;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 2;
        svb svbVar = this.b;
        switch (b) {
            case 0:
            case 15:
                svbVar.q();
                break;
            case 1:
                if (svbVar.x2 >= 0) {
                    pq7.f1().edit().putFloat("frontflash_warmth", svbVar.s.o).putFloat("frontflash_intensity", svbVar.s.p).apply();
                }
                svbVar.s.e(0.0f, 240L, null);
                svbVar.I0.setSelected(false);
                break;
            case 2:
                svbVar.getClass();
                svbVar.e(1.0f, true, new bub(svbVar, (byte) 5));
                svbVar.f1.b(true, true);
                break;
            case 3:
                svbVar.k();
                svbVar.a2 = false;
                int i2 = svbVar.c;
                if (svbVar.O1 == null) {
                    svbVar.p(true);
                    break;
                } else {
                    svbVar.x();
                    dub dubVar = new dub(svbVar, b2);
                    if (svbVar.L1 == null) {
                        bsb bsbVar = svbVar.O1;
                        if (bsbVar.K && !bsbVar.v() && !bsbVar.g) {
                            long j = bsbVar.h0;
                            if (j > 0 && !bsbVar.n) {
                                long j2 = (long) ((bsbVar.a0 - bsbVar.Z) * j);
                                if (j2 < 68999) {
                                    arrayList = null;
                                } else {
                                    arrayList = new ArrayList();
                                    bsbVar.a0 = (59000.0f / bsbVar.h0) + bsbVar.Z;
                                    arrayList.add(bsbVar);
                                    long j3 = 59000;
                                    long j4 = 59000;
                                    while (j4 < j2) {
                                        if (Math.min(j3, j2 - j4) >= 1000) {
                                            long j5 = j3;
                                            bsb g = bsbVar.g();
                                            float f = bsbVar.Z;
                                            float f2 = bsbVar.h0;
                                            g.Z = (j4 / f2) + f;
                                            g.a0 = ((r5 + j4) / f2) + bsbVar.Z;
                                            g.C0 = "";
                                            j4 += j5;
                                            arrayList.add(g);
                                            j3 = j5;
                                            r7 = r7;
                                            j2 = j2;
                                        }
                                    }
                                }
                                i = r7;
                                svbVar.L1 = arrayList;
                                if (arrayList != null) {
                                    svbVar.M1 = new ArrayList();
                                    svbVar.N1 = new ArrayList();
                                    for (int i3 = i; i3 < svbVar.L1.size(); i3 = yz6.e(i3, i3, 1, svbVar.N1)) {
                                        svbVar.M1.add(Integer.valueOf(i3));
                                    }
                                }
                            }
                        }
                        i = 0;
                        arrayList = null;
                        svbVar.L1 = arrayList;
                        if (arrayList != null) {
                        }
                    } else {
                        i = 0;
                    }
                    if (svbVar.L1 != null) {
                        ArrayList arrayList2 = svbVar.N1;
                        int size = arrayList2.size();
                        int i4 = i;
                        while (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            Integer num = (Integer) obj;
                            if (svbVar.M1.contains(num)) {
                                bsb bsbVar2 = (bsb) svbVar.L1.get(num.intValue());
                                bsb bsbVar3 = svbVar.O1;
                                if (bsbVar3 == bsbVar2) {
                                    CharSequence[] charSequenceArr = new CharSequence[1];
                                    charSequenceArr[i] = svbVar.g1.getText();
                                    ArrayList Z = pq7.v1(i2).q5() ? x57.e0(i2).Z(charSequenceArr, true, true) : new ArrayList();
                                    CharSequence[] charSequenceArr2 = new CharSequence[1];
                                    charSequenceArr2[i] = svbVar.O1.C0;
                                    ArrayList Z2 = pq7.v1(i2).q5() ? x57.e0(i2).Z(charSequenceArr2, true, true) : new ArrayList();
                                    bsb bsbVar4 = svbVar.O1;
                                    bsbVar4.k = (TextUtils.equals(bsbVar4.C0, charSequenceArr[i]) && x57.N(Z, Z2)) ? i : 1;
                                    svbVar.O1.C0 = new SpannableString(svbVar.g1.getText());
                                } else if (bsbVar2.C0 == null) {
                                    bsbVar3.k = i;
                                    bsbVar3.C0 = new SpannableString("");
                                }
                                dubVar.a(bsbVar2);
                                i = 0;
                            }
                        }
                    } else {
                        CharSequence[] charSequenceArr3 = {svbVar.g1.getText()};
                        ArrayList Z3 = pq7.v1(i2).q5() ? x57.e0(i2).Z(charSequenceArr3, true, true) : new ArrayList();
                        ArrayList Z4 = pq7.v1(i2).q5() ? x57.e0(i2).Z(new CharSequence[]{svbVar.O1.C0}, true, true) : new ArrayList();
                        bsb bsbVar5 = svbVar.O1;
                        bsbVar5.k = (TextUtils.equals(bsbVar5.C0, charSequenceArr3[0]) && x57.N(Z3, Z4)) ? false : true;
                        svbVar.O1.C0 = new SpannableString(svbVar.g1.getText());
                        dubVar.a(svbVar.O1);
                    }
                    long j6 = hwc.h(i2).n;
                    TLRPC.InputPeer inputPeer = svbVar.O1.v0;
                    if (inputPeer != null && !(inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                        j6 = km3.m(inputPeer);
                    }
                    svbVar.O1 = null;
                    svbVar.w = true;
                    svbVar.x = j6;
                    svbVar.G2 = true;
                    svbVar.m();
                    yx9 yx9Var = new yx9(svbVar, j6, (byte) 11);
                    kvb kvbVar = svbVar.y;
                    if (kvbVar != null) {
                        kvbVar.f(j6, yx9Var);
                    } else {
                        yx9Var.run();
                    }
                    pq7.f1().edit().putInt("storyhint2", 2).apply();
                    break;
                }
                break;
            case 4:
                bsb bsbVar6 = svbVar.O1;
                if (bsbVar6 != null) {
                    bsbVar6.y0 = !bsbVar6.y0;
                    ivb ivbVar2 = svbVar.b1;
                    if (ivbVar2 != null) {
                        ivbVar2.u(bsbVar6);
                    }
                    xub xubVar = svbVar.z1;
                    if (xubVar != null && xubVar.v0 != null) {
                        while (r7 < svbVar.z1.v0.getChildCount()) {
                            View childAt = svbVar.z1.v0.getChildAt(r7);
                            if (childAt instanceof ph7) {
                                ((ph7) childAt).setupTheme(svbVar.O1);
                            }
                            r7++;
                        }
                    }
                    svbVar.o0(true);
                    break;
                }
                break;
            case 5:
            case 27:
                svbVar.O();
                break;
            case 6:
                svbVar.p(true);
                break;
            case 7:
                svbVar.d = false;
                cn.O3(svbVar.b);
                if (svbVar.F0 != null) {
                    if (svbVar.U1) {
                        CameraController.getInstance().stopVideoRecording(svbVar.F0.getCameraSession(), false);
                    }
                    svbVar.u(false);
                }
                ivb ivbVar3 = svbVar.b1;
                if (ivbVar3 != null) {
                    ivbVar3.set(null);
                }
                svbVar.y();
                svbVar.x();
                File file = svbVar.K1;
                if (file != null && !svbVar.w) {
                    try {
                        file.delete();
                    } catch (Exception unused) {
                    }
                }
                svbVar.K1 = null;
                cn.h3(new bub(svbVar, (byte) 16), 16L);
                ovb ovbVar = svbVar.J;
                if (ovbVar != null) {
                    ovbVar.f(false);
                }
                if (svbVar.B2 != null) {
                    svbVar.B2 = null;
                }
                svbVar.p2 = null;
                svb svbVar2 = svb.K2;
                if (svbVar2 != null) {
                    svbVar2.p(false);
                }
                svb.K2 = null;
                rvb rvbVar2 = svbVar.n;
                if (rvbVar2 != null) {
                    rvbVar2.setTag(R.id.bulletin_delegate_tag, null);
                }
                gsb gsbVar = svbVar.p0;
                if (gsbVar != null) {
                    gsbVar.setTag(R.id.bulletin_delegate_tag, null);
                }
                hvb hvbVar = svbVar.E0;
                if (hvbVar != null) {
                    hvbVar.b();
                    break;
                }
                break;
            case 8:
                svbVar.a0(false);
                break;
            case 9:
                svbVar.E0.setCameraThumb(svbVar.z());
                yub yubVar = svbVar.F0;
                if (yubVar != null) {
                    yubVar.destroy(true, null);
                    cn.F2(svbVar.F0);
                    hvb hvbVar2 = svbVar.E0;
                    if (hvbVar2 != null) {
                        hvbVar2.setCameraView(null);
                    }
                    svbVar.F0 = null;
                    break;
                }
                break;
            case 10:
                svbVar.E0.setCameraThumb(svbVar.z());
                break;
            case 11:
                svbVar.E0.setCameraThumb(svbVar.z());
                break;
            case 12:
                rvb rvbVar3 = svbVar.n;
                cb3 cb3Var = svbVar.a;
                new d61(rvbVar3, cb3Var).Q(R.raw.voip_invite, 36, cn.R2(xo6.M0(2131744028, null), l8c.Rc, 0, new mub(svbVar, (byte) 2), cb3Var)).k(true);
                break;
            case 13:
                svbVar.l0(-1, false, true);
                break;
            case 14:
                svbVar.l0(-1, false, true);
                break;
            case 16:
                WindowManager windowManager = svbVar.f;
                if (windowManager != null && (rvbVar = svbVar.n) != null && rvbVar.getParent() != null) {
                    windowManager.removeView(svbVar.n);
                    break;
                }
                break;
            case 17:
                svbVar.d(false);
                svbVar.q2 = null;
                break;
            case 18:
                if (svbVar.j0 == 1) {
                    svbVar.l0(2, false, true);
                    break;
                }
                break;
            case 19:
                oub oubVar = svbVar.h1;
                if (oubVar != null) {
                    int i5 = -(cn.M(24.0f) + svbVar.g1.getEditTextHeight());
                    oubVar.setTranslationY(i5 - (svbVar.d1 != null ? r0.getContentHeight() - cn.M(5.0f) : 0));
                    break;
                }
                break;
            case 20:
                svbVar.e(1.0f, true, new bub(svbVar, (byte) 27));
                break;
            case 21:
                hvb hvbVar3 = svbVar.E0;
                if (hvbVar3 != null) {
                    hvbVar3.c.b(svbVar.H0.H ? (gg9) svbVar.G0.e : null);
                    break;
                }
                break;
            case 22:
                svbVar.m0(true);
                break;
            case 23:
                svbVar.r();
                break;
            case 24:
                jvb jvbVar = svbVar.g1;
                if (jvbVar != null) {
                    jvbVar.m();
                    break;
                }
                break;
            case 25:
                if (svbVar.k0 == -1 && svbVar.j0 == 1) {
                    jvb jvbVar2 = svbVar.g1;
                    if (!jvbVar2.s0 && !jvbVar2.R1) {
                        kdc kdcVar = svbVar.d1;
                        if (!kdcVar.T) {
                            oub oubVar2 = svbVar.h1;
                            if (oubVar2.Q) {
                                oubVar2.d(false, true);
                                break;
                            } else {
                                svbVar.l0(0, false, true);
                                xub xubVar2 = svbVar.z1;
                                if (xubVar2 != null) {
                                    xubVar2.L0(2);
                                    xubVar2.V1 = true;
                                    xubVar2.f0(true);
                                    svbVar.z1.q0 = true;
                                    break;
                                }
                            }
                        } else {
                            kdcVar.T = false;
                            if (kdcVar.I && kdcVar.h == null) {
                                kdcVar.K = true;
                                ddc ddcVar = kdcVar.a;
                                if (ddcVar != null) {
                                    ddcVar.a0(true);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 26:
                svbVar.R1 = true;
                svbVar.f1.setShareEnabled(false);
                cx3 cx3Var = svbVar.i1;
                cx3Var.getClass();
                cx3Var.c(xo6.N0("VideoConvertFail"));
                break;
            case 28:
                wtb wtbVar = svbVar.u0;
                if (wtbVar != null) {
                    wtbVar.dismiss();
                }
                svbVar.J(2, true);
                break;
            default:
                if (!svbVar.O1.b0 && svbVar.u0 != null && (ivbVar = svbVar.b1) != null) {
                    ivbVar.g(new dub(svbVar, b3), ivbVar, svbVar.A1, svbVar.D1);
                }
                svbVar.J(1, true);
                break;
        }
    }
}
