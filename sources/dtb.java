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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class dtb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uub b;

    public /* synthetic */ dtb(uub uubVar, byte b) {
        this.a = b;
        this.b = uubVar;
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
        tub tubVar;
        jub jubVar;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 2;
        uub uubVar = this.b;
        switch (b) {
            case 0:
            case 15:
                uubVar.q();
                break;
            case 1:
                if (uubVar.x2 >= 0) {
                    cq7.g1().edit().putFloat("frontflash_warmth", uubVar.s.o).putFloat("frontflash_intensity", uubVar.s.p).apply();
                }
                uubVar.s.e(0.0f, 240L, null);
                uubVar.I0.setSelected(false);
                break;
            case 2:
                uubVar.getClass();
                uubVar.e(1.0f, true, new dtb(uubVar, (byte) 5));
                uubVar.f1.b(true, true);
                break;
            case 3:
                uubVar.k();
                uubVar.a2 = false;
                int i2 = uubVar.c;
                if (uubVar.O1 == null) {
                    uubVar.p(true);
                    break;
                } else {
                    uubVar.x();
                    ftb ftbVar = new ftb(uubVar, b2);
                    if (uubVar.L1 == null) {
                        crb crbVar = uubVar.O1;
                        if (crbVar.K && !crbVar.v() && !crbVar.g) {
                            long j = crbVar.h0;
                            if (j > 0 && !crbVar.n) {
                                long j2 = (long) ((crbVar.a0 - crbVar.Z) * j);
                                if (j2 < 68999) {
                                    arrayList = null;
                                } else {
                                    arrayList = new ArrayList();
                                    crbVar.a0 = (59000.0f / crbVar.h0) + crbVar.Z;
                                    arrayList.add(crbVar);
                                    long j3 = 59000;
                                    long j4 = 59000;
                                    while (j4 < j2) {
                                        if (Math.min(j3, j2 - j4) >= 1000) {
                                            long j5 = j3;
                                            crb g = crbVar.g();
                                            float f = crbVar.Z;
                                            float f2 = crbVar.h0;
                                            g.Z = (j4 / f2) + f;
                                            g.a0 = ((r5 + j4) / f2) + crbVar.Z;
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
                                uubVar.L1 = arrayList;
                                if (arrayList != null) {
                                    uubVar.M1 = new ArrayList();
                                    uubVar.N1 = new ArrayList();
                                    for (int i3 = i; i3 < uubVar.L1.size(); i3 = jz6.f(i3, i3, 1, uubVar.N1)) {
                                        uubVar.M1.add(Integer.valueOf(i3));
                                    }
                                }
                            }
                        }
                        i = 0;
                        arrayList = null;
                        uubVar.L1 = arrayList;
                        if (arrayList != null) {
                        }
                    } else {
                        i = 0;
                    }
                    if (uubVar.L1 != null) {
                        ArrayList arrayList2 = uubVar.N1;
                        int size = arrayList2.size();
                        int i4 = i;
                        while (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            Integer num = (Integer) obj;
                            if (uubVar.M1.contains(num)) {
                                crb crbVar2 = (crb) uubVar.L1.get(num.intValue());
                                crb crbVar3 = uubVar.O1;
                                if (crbVar3 == crbVar2) {
                                    CharSequence[] charSequenceArr = new CharSequence[1];
                                    charSequenceArr[i] = uubVar.g1.getText();
                                    ArrayList Z = cq7.w1(i2).r5() ? i57.e0(i2).Z(charSequenceArr, true, true) : new ArrayList();
                                    CharSequence[] charSequenceArr2 = new CharSequence[1];
                                    charSequenceArr2[i] = uubVar.O1.C0;
                                    ArrayList Z2 = cq7.w1(i2).r5() ? i57.e0(i2).Z(charSequenceArr2, true, true) : new ArrayList();
                                    crb crbVar4 = uubVar.O1;
                                    crbVar4.k = (TextUtils.equals(crbVar4.C0, charSequenceArr[i]) && i57.N(Z, Z2)) ? i : 1;
                                    uubVar.O1.C0 = new SpannableString(uubVar.g1.getText());
                                } else if (crbVar2.C0 == null) {
                                    crbVar3.k = i;
                                    crbVar3.C0 = new SpannableString("");
                                }
                                ftbVar.a(crbVar2);
                                i = 0;
                            }
                        }
                    } else {
                        CharSequence[] charSequenceArr3 = {uubVar.g1.getText()};
                        ArrayList Z3 = cq7.w1(i2).r5() ? i57.e0(i2).Z(charSequenceArr3, true, true) : new ArrayList();
                        ArrayList Z4 = cq7.w1(i2).r5() ? i57.e0(i2).Z(new CharSequence[]{uubVar.O1.C0}, true, true) : new ArrayList();
                        crb crbVar5 = uubVar.O1;
                        crbVar5.k = (TextUtils.equals(crbVar5.C0, charSequenceArr3[0]) && i57.N(Z3, Z4)) ? false : true;
                        uubVar.O1.C0 = new SpannableString(uubVar.g1.getText());
                        ftbVar.a(uubVar.O1);
                    }
                    long j6 = yuc.h(i2).n;
                    TLRPC.InputPeer inputPeer = uubVar.O1.v0;
                    if (inputPeer != null && !(inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                        j6 = im3.m(inputPeer);
                    }
                    uubVar.O1 = null;
                    uubVar.w = true;
                    uubVar.x = j6;
                    uubVar.G2 = true;
                    uubVar.m();
                    t5a t5aVar = new t5a(uubVar, j6, (byte) 10);
                    lub lubVar = uubVar.y;
                    if (lubVar != null) {
                        lubVar.f(j6, t5aVar);
                    } else {
                        t5aVar.run();
                    }
                    cq7.g1().edit().putInt("storyhint2", 2).apply();
                    break;
                }
                break;
            case 4:
                crb crbVar6 = uubVar.O1;
                if (crbVar6 != null) {
                    crbVar6.y0 = !crbVar6.y0;
                    jub jubVar2 = uubVar.b1;
                    if (jubVar2 != null) {
                        jubVar2.u(crbVar6);
                    }
                    ytb ytbVar = uubVar.z1;
                    if (ytbVar != null && ytbVar.v0 != null) {
                        while (r7 < uubVar.z1.v0.getChildCount()) {
                            View childAt = uubVar.z1.v0.getChildAt(r7);
                            if (childAt instanceof ah7) {
                                ((ah7) childAt).setupTheme(uubVar.O1);
                            }
                            r7++;
                        }
                    }
                    uubVar.o0(true);
                    break;
                }
                break;
            case 5:
            case 27:
                uubVar.O();
                break;
            case 6:
                uubVar.p(true);
                break;
            case 7:
                uubVar.d = false;
                cn.O3(uubVar.b);
                if (uubVar.F0 != null) {
                    if (uubVar.U1) {
                        CameraController.getInstance().stopVideoRecording(uubVar.F0.getCameraSession(), false);
                    }
                    uubVar.u(false);
                }
                jub jubVar3 = uubVar.b1;
                if (jubVar3 != null) {
                    jubVar3.set(null);
                }
                uubVar.y();
                uubVar.x();
                File file = uubVar.K1;
                if (file != null && !uubVar.w) {
                    try {
                        file.delete();
                    } catch (Exception unused) {
                    }
                }
                uubVar.K1 = null;
                cn.h3(new dtb(uubVar, (byte) 16), 16L);
                pub pubVar = uubVar.J;
                if (pubVar != null) {
                    pubVar.f(false);
                }
                if (uubVar.B2 != null) {
                    uubVar.B2 = null;
                }
                uubVar.p2 = null;
                uub uubVar2 = uub.K2;
                if (uubVar2 != null) {
                    uubVar2.p(false);
                }
                uub.K2 = null;
                tub tubVar2 = uubVar.n;
                if (tubVar2 != null) {
                    tubVar2.setTag(R.id.bulletin_delegate_tag, null);
                }
                irb irbVar = uubVar.p0;
                if (irbVar != null) {
                    irbVar.setTag(R.id.bulletin_delegate_tag, null);
                }
                iub iubVar = uubVar.E0;
                if (iubVar != null) {
                    iubVar.b();
                    break;
                }
                break;
            case 8:
                uubVar.a0(false);
                break;
            case 9:
                uubVar.E0.setCameraThumb(uubVar.z());
                ztb ztbVar = uubVar.F0;
                if (ztbVar != null) {
                    ztbVar.destroy(true, null);
                    cn.F2(uubVar.F0);
                    iub iubVar2 = uubVar.E0;
                    if (iubVar2 != null) {
                        iubVar2.setCameraView(null);
                    }
                    uubVar.F0 = null;
                    break;
                }
                break;
            case 10:
                uubVar.E0.setCameraThumb(uubVar.z());
                break;
            case 11:
                uubVar.E0.setCameraThumb(uubVar.z());
                break;
            case 12:
                tub tubVar3 = uubVar.n;
                ab3 ab3Var = uubVar.a;
                new b61(tubVar3, ab3Var).Q(R.raw.voip_invite, 36, cn.R2(uo6.M0(2131744031, null), d7c.Rc, 0, new otb(uubVar, (byte) 2), ab3Var)).k(true);
                break;
            case 13:
                uubVar.l0(-1, false, true);
                break;
            case 14:
                uubVar.l0(-1, false, true);
                break;
            case 16:
                WindowManager windowManager = uubVar.f;
                if (windowManager != null && (tubVar = uubVar.n) != null && tubVar.getParent() != null) {
                    windowManager.removeView(uubVar.n);
                    break;
                }
                break;
            case 17:
                uubVar.d(false);
                uubVar.q2 = null;
                break;
            case 18:
                if (uubVar.j0 == 1) {
                    uubVar.l0(2, false, true);
                    break;
                }
                break;
            case 19:
                qtb qtbVar = uubVar.h1;
                if (qtbVar != null) {
                    int i5 = -(cn.M(24.0f) + uubVar.g1.getEditTextHeight());
                    qtbVar.setTranslationY(i5 - (uubVar.d1 != null ? r0.getContentHeight() - cn.M(5.0f) : 0));
                    break;
                }
                break;
            case 20:
                uubVar.e(1.0f, true, new dtb(uubVar, (byte) 27));
                break;
            case 21:
                iub iubVar3 = uubVar.E0;
                if (iubVar3 != null) {
                    iubVar3.c.b(uubVar.H0.H ? (gf9) uubVar.G0.e : null);
                    break;
                }
                break;
            case 22:
                uubVar.m0(true);
                break;
            case 23:
                uubVar.r();
                break;
            case 24:
                kub kubVar = uubVar.g1;
                if (kubVar != null) {
                    kubVar.m();
                    break;
                }
                break;
            case 25:
                if (uubVar.k0 == -1 && uubVar.j0 == 1) {
                    kub kubVar2 = uubVar.g1;
                    if (!kubVar2.s0 && !kubVar2.R1) {
                        acc accVar = uubVar.d1;
                        if (!accVar.T) {
                            qtb qtbVar2 = uubVar.h1;
                            if (qtbVar2.Q) {
                                qtbVar2.d(false, true);
                                break;
                            } else {
                                uubVar.l0(0, false, true);
                                ytb ytbVar2 = uubVar.z1;
                                if (ytbVar2 != null) {
                                    ytbVar2.L0(2);
                                    ytbVar2.V1 = true;
                                    ytbVar2.f0(true);
                                    uubVar.z1.q0 = true;
                                    break;
                                }
                            }
                        } else {
                            accVar.T = false;
                            if (accVar.I && accVar.h == null) {
                                accVar.K = true;
                                sbc sbcVar = accVar.a;
                                if (sbcVar != null) {
                                    sbcVar.a0(true);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 26:
                uubVar.R1 = true;
                uubVar.f1.setShareEnabled(false);
                ax3 ax3Var = uubVar.i1;
                ax3Var.getClass();
                ax3Var.c(uo6.N0("VideoConvertFail"));
                break;
            case 28:
                ysb ysbVar = uubVar.u0;
                if (ysbVar != null) {
                    ysbVar.dismiss();
                }
                uubVar.J(2, true);
                break;
            default:
                if (!uubVar.O1.b0 && uubVar.u0 != null && (jubVar = uubVar.b1) != null) {
                    jubVar.g(new ftb(uubVar, b3), jubVar, uubVar.A1, uubVar.D1);
                }
                uubVar.J(1, true);
                break;
        }
    }
}
