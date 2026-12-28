// default package

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gib implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xjb b;

    public /* synthetic */ gib(xjb xjbVar, byte b) {
        this.a = b;
        this.b = xjbVar;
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
        wjb wjbVar;
        mjb mjbVar;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 2;
        xjb xjbVar = this.b;
        switch (b) {
            case 0:
            case 15:
                xjbVar.q();
                break;
            case 1:
                if (xjbVar.x2 >= 0) {
                    gj7.g1().edit().putFloat("frontflash_warmth", xjbVar.s.o).putFloat("frontflash_intensity", xjbVar.s.p).apply();
                }
                xjbVar.s.e(0.0f, 240L, null);
                xjbVar.I0.setSelected(false);
                break;
            case 2:
                xjbVar.getClass();
                xjbVar.e(1.0f, true, new gib(xjbVar, (byte) 5));
                xjbVar.f1.b(true, true);
                break;
            case 3:
                xjbVar.k();
                xjbVar.a2 = false;
                int i2 = xjbVar.c;
                if (xjbVar.O1 == null) {
                    xjbVar.p(true);
                    break;
                } else {
                    xjbVar.x();
                    iib iibVar = new iib(xjbVar, b2);
                    if (xjbVar.L1 == null) {
                        kgb kgbVar = xjbVar.O1;
                        if (kgbVar.K && !kgbVar.v() && !kgbVar.g) {
                            long j = kgbVar.h0;
                            if (j > 0 && !kgbVar.n) {
                                long j2 = (long) ((kgbVar.a0 - kgbVar.Z) * j);
                                if (j2 < 68999) {
                                    arrayList = null;
                                } else {
                                    arrayList = new ArrayList();
                                    kgbVar.a0 = (59000.0f / kgbVar.h0) + kgbVar.Z;
                                    arrayList.add(kgbVar);
                                    long j3 = 59000;
                                    long j4 = 59000;
                                    while (j4 < j2) {
                                        if (Math.min(j3, j2 - j4) >= 1000) {
                                            long j5 = j3;
                                            kgb g = kgbVar.g();
                                            float f = kgbVar.Z;
                                            float f2 = kgbVar.h0;
                                            g.Z = (j4 / f2) + f;
                                            g.a0 = ((r5 + j4) / f2) + kgbVar.Z;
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
                                xjbVar.L1 = arrayList;
                                if (arrayList != null) {
                                    xjbVar.M1 = new ArrayList();
                                    xjbVar.N1 = new ArrayList();
                                    for (int i3 = i; i3 < xjbVar.L1.size(); i3 = ss6.g(i3, i3, 1, xjbVar.N1)) {
                                        xjbVar.M1.add(Integer.valueOf(i3));
                                    }
                                }
                            }
                        }
                        i = 0;
                        arrayList = null;
                        xjbVar.L1 = arrayList;
                        if (arrayList != null) {
                        }
                    } else {
                        i = 0;
                    }
                    if (xjbVar.L1 != null) {
                        ArrayList arrayList2 = xjbVar.N1;
                        int size = arrayList2.size();
                        int i4 = i;
                        while (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            Integer num = (Integer) obj;
                            if (xjbVar.M1.contains(num)) {
                                kgb kgbVar2 = (kgb) xjbVar.L1.get(num.intValue());
                                kgb kgbVar3 = xjbVar.O1;
                                if (kgbVar3 == kgbVar2) {
                                    CharSequence[] charSequenceArr = new CharSequence[1];
                                    charSequenceArr[i] = xjbVar.g1.getText();
                                    ArrayList Z = gj7.w1(i2).s5() ? sy6.e0(i2).Z(charSequenceArr, true, true) : new ArrayList();
                                    CharSequence[] charSequenceArr2 = new CharSequence[1];
                                    charSequenceArr2[i] = xjbVar.O1.C0;
                                    ArrayList Z2 = gj7.w1(i2).s5() ? sy6.e0(i2).Z(charSequenceArr2, true, true) : new ArrayList();
                                    kgb kgbVar4 = xjbVar.O1;
                                    kgbVar4.k = (TextUtils.equals(kgbVar4.C0, charSequenceArr[i]) && sy6.N(Z, Z2)) ? i : 1;
                                    xjbVar.O1.C0 = new SpannableString(xjbVar.g1.getText());
                                } else if (kgbVar2.C0 == null) {
                                    kgbVar3.k = i;
                                    kgbVar3.C0 = new SpannableString("");
                                }
                                iibVar.a(kgbVar2);
                                i = 0;
                            }
                        }
                    } else {
                        CharSequence[] charSequenceArr3 = {xjbVar.g1.getText()};
                        ArrayList Z3 = gj7.w1(i2).s5() ? sy6.e0(i2).Z(charSequenceArr3, true, true) : new ArrayList();
                        ArrayList Z4 = gj7.w1(i2).s5() ? sy6.e0(i2).Z(new CharSequence[]{xjbVar.O1.C0}, true, true) : new ArrayList();
                        kgb kgbVar5 = xjbVar.O1;
                        kgbVar5.k = (TextUtils.equals(kgbVar5.C0, charSequenceArr3[0]) && sy6.N(Z3, Z4)) ? false : true;
                        xjbVar.O1.C0 = new SpannableString(xjbVar.g1.getText());
                        iibVar.a(xjbVar.O1);
                    }
                    long j6 = b6f.h(i2).n;
                    p5c p5cVar = xjbVar.O1.v0;
                    if (p5cVar != null && !(p5cVar instanceof y5c)) {
                        j6 = fj3.m(p5cVar);
                    }
                    xjbVar.O1 = null;
                    xjbVar.w = true;
                    xjbVar.x = j6;
                    xjbVar.G2 = true;
                    xjbVar.m();
                    vx9 vx9Var = new vx9(xjbVar, j6, (byte) 9);
                    ojb ojbVar = xjbVar.y;
                    if (ojbVar != null) {
                        ojbVar.b(j6, vx9Var);
                    } else {
                        vx9Var.run();
                    }
                    gj7.g1().edit().putInt("storyhint2", 2).apply();
                    break;
                }
                break;
            case 4:
                kgb kgbVar6 = xjbVar.O1;
                if (kgbVar6 != null) {
                    kgbVar6.y0 = !kgbVar6.y0;
                    mjb mjbVar2 = xjbVar.b1;
                    if (mjbVar2 != null) {
                        mjbVar2.u(kgbVar6);
                    }
                    bjb bjbVar = xjbVar.z1;
                    if (bjbVar != null && bjbVar.v0 != null) {
                        while (r7 < xjbVar.z1.v0.getChildCount()) {
                            View childAt = xjbVar.z1.v0.getChildAt(r7);
                            if (childAt instanceof ha7) {
                                ((ha7) childAt).setupTheme(xjbVar.O1);
                            }
                            r7++;
                        }
                    }
                    xjbVar.o0(true);
                    break;
                }
                break;
            case 5:
            case 27:
                xjbVar.O();
                break;
            case 6:
                xjbVar.p(true);
                break;
            case 7:
                xjbVar.d = false;
                nm.P3(xjbVar.b);
                if (xjbVar.F0 != null) {
                    if (xjbVar.U1) {
                        CameraController.getInstance().stopVideoRecording(xjbVar.F0.getCameraSession(), false);
                    }
                    xjbVar.u(false);
                }
                mjb mjbVar3 = xjbVar.b1;
                if (mjbVar3 != null) {
                    mjbVar3.set(null);
                }
                xjbVar.y();
                xjbVar.x();
                File file = xjbVar.K1;
                if (file != null && !xjbVar.w) {
                    try {
                        file.delete();
                    } catch (Exception unused) {
                    }
                }
                xjbVar.K1 = null;
                nm.i3(new gib(xjbVar, (byte) 16), 16L);
                sjb sjbVar = xjbVar.J;
                if (sjbVar != null) {
                    sjbVar.f(false);
                }
                if (xjbVar.B2 != null) {
                    xjbVar.B2 = null;
                }
                xjbVar.p2 = null;
                xjb xjbVar2 = xjb.K2;
                if (xjbVar2 != null) {
                    xjbVar2.p(false);
                }
                xjb.K2 = null;
                wjb wjbVar2 = xjbVar.n;
                if (wjbVar2 != null) {
                    wjbVar2.setTag(R.id.bulletin_delegate_tag, null);
                }
                j1b j1bVar = xjbVar.p0;
                if (j1bVar != null) {
                    j1bVar.setTag(R.id.bulletin_delegate_tag, null);
                }
                ljb ljbVar = xjbVar.E0;
                if (ljbVar != null) {
                    ljbVar.b();
                    break;
                }
                break;
            case 8:
                xjbVar.a0(false);
                break;
            case 9:
                xjbVar.E0.setCameraThumb(xjbVar.z());
                cjb cjbVar = xjbVar.F0;
                if (cjbVar != null) {
                    cjbVar.destroy(true, null);
                    nm.F2(xjbVar.F0);
                    ljb ljbVar2 = xjbVar.E0;
                    if (ljbVar2 != null) {
                        ljbVar2.setCameraView(null);
                    }
                    xjbVar.F0 = null;
                    break;
                }
                break;
            case 10:
                xjbVar.E0.setCameraThumb(xjbVar.z());
                break;
            case 11:
                xjbVar.E0.setCameraThumb(xjbVar.z());
                break;
            case 12:
                wjb wjbVar3 = xjbVar.n;
                x73 x73Var = xjbVar.a;
                new u41(wjbVar3, x73Var).Q(R.raw.voip_invite, 36, nm.S2(ki6.M0(2131744031, null), aje.Rc, 0, new rib(xjbVar, (byte) 2), x73Var)).k(true);
                break;
            case 13:
                xjbVar.l0(-1, false, true);
                break;
            case 14:
                xjbVar.l0(-1, false, true);
                break;
            case 16:
                WindowManager windowManager = xjbVar.f;
                if (windowManager != null && (wjbVar = xjbVar.n) != null && wjbVar.getParent() != null) {
                    windowManager.removeView(xjbVar.n);
                    break;
                }
                break;
            case 17:
                xjbVar.d(false);
                xjbVar.q2 = null;
                break;
            case 18:
                if (xjbVar.j0 == 1) {
                    xjbVar.l0(2, false, true);
                    break;
                }
                break;
            case 19:
                tib tibVar = xjbVar.h1;
                if (tibVar != null) {
                    int i5 = -(nm.M(24.0f) + xjbVar.g1.getEditTextHeight());
                    tibVar.setTranslationY(i5 - (xjbVar.d1 != null ? r0.getContentHeight() - nm.M(5.0f) : 0));
                    break;
                }
                break;
            case 20:
                xjbVar.e(1.0f, true, new gib(xjbVar, (byte) 27));
                break;
            case 21:
                ljb ljbVar3 = xjbVar.E0;
                if (ljbVar3 != null) {
                    ljbVar3.c.b(xjbVar.H0.H ? (b79) xjbVar.G0.e : null);
                    break;
                }
                break;
            case 22:
                xjbVar.m0(true);
                break;
            case 23:
                xjbVar.r();
                break;
            case 24:
                njb njbVar = xjbVar.g1;
                if (njbVar != null) {
                    njbVar.m();
                    break;
                }
                break;
            case 25:
                if (xjbVar.k0 == -1 && xjbVar.j0 == 1) {
                    njb njbVar2 = xjbVar.g1;
                    if (!njbVar2.s0 && !njbVar2.R1) {
                        qne qneVar = xjbVar.d1;
                        if (!qneVar.T) {
                            tib tibVar2 = xjbVar.h1;
                            if (tibVar2.Q) {
                                tibVar2.d(false, true);
                                break;
                            } else {
                                xjbVar.l0(0, false, true);
                                bjb bjbVar2 = xjbVar.z1;
                                if (bjbVar2 != null) {
                                    bjbVar2.L0(2);
                                    bjbVar2.V1 = true;
                                    bjbVar2.f0(true);
                                    xjbVar.z1.q0 = true;
                                    break;
                                }
                            }
                        } else {
                            qneVar.T = false;
                            if (qneVar.I && qneVar.h == null) {
                                qneVar.K = true;
                                jne jneVar = qneVar.a;
                                if (jneVar != null) {
                                    jneVar.X(true);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 26:
                xjbVar.R1 = true;
                xjbVar.f1.setShareEnabled(false);
                ut3 ut3Var = xjbVar.i1;
                ut3Var.getClass();
                ut3Var.c(ki6.N0("VideoConvertFail"));
                break;
            case 28:
                cib cibVar = xjbVar.u0;
                if (cibVar != null) {
                    cibVar.dismiss();
                }
                xjbVar.J(2, true);
                break;
            default:
                if (!xjbVar.O1.b0 && xjbVar.u0 != null && (mjbVar = xjbVar.b1) != null) {
                    mjbVar.g(new iib(xjbVar, b3), mjbVar, xjbVar.A1, xjbVar.D1);
                }
                xjbVar.J(1, true);
                break;
        }
    }
}
