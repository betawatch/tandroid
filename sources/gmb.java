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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gmb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xnb b;

    public /* synthetic */ gmb(xnb xnbVar, byte b) {
        this.a = b;
        this.b = xnbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02eb  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        ArrayList arrayList;
        wnb wnbVar;
        nnb nnbVar;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 2;
        xnb xnbVar = this.b;
        switch (b) {
            case 0:
                xnbVar.q();
                break;
            case 1:
                if (xnbVar.u2 >= 0) {
                    pk7.e1().edit().putFloat("frontflash_warmth", xnbVar.s.o).putFloat("frontflash_intensity", xnbVar.s.p).apply();
                }
                xnbVar.s.e(0.0f, 240L, null);
                xnbVar.F0.setSelected(false);
                break;
            case 2:
                xnbVar.getClass();
                xnbVar.e(1.0f, true, new gmb(xnbVar, (byte) 5));
                xnbVar.c1.b(true, true);
                break;
            case 3:
                xnbVar.k();
                xnbVar.X1 = false;
                int i2 = xnbVar.c;
                if (xnbVar.L1 == null) {
                    xnbVar.p(true);
                    break;
                } else {
                    xnbVar.x();
                    hmb hmbVar = new hmb(xnbVar, b2);
                    if (xnbVar.I1 == null) {
                        hkb hkbVar = xnbVar.L1;
                        if (hkbVar.K && !hkbVar.v() && !hkbVar.g) {
                            long j = hkbVar.h0;
                            if (j > 0 && !hkbVar.n) {
                                long j2 = (long) ((hkbVar.a0 - hkbVar.Z) * j);
                                if (j2 < 68999) {
                                    arrayList = null;
                                } else {
                                    arrayList = new ArrayList();
                                    hkbVar.a0 = (59000.0f / hkbVar.h0) + hkbVar.Z;
                                    arrayList.add(hkbVar);
                                    long j3 = 59000;
                                    long j4 = 59000;
                                    while (j4 < j2) {
                                        if (Math.min(j3, j2 - j4) >= 1000) {
                                            long j5 = j3;
                                            hkb g = hkbVar.g();
                                            float f = hkbVar.Z;
                                            float f2 = hkbVar.h0;
                                            g.Z = (j4 / f2) + f;
                                            g.a0 = ((r5 + j4) / f2) + hkbVar.Z;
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
                                xnbVar.I1 = arrayList;
                                if (arrayList != null) {
                                    xnbVar.J1 = new ArrayList();
                                    xnbVar.K1 = new ArrayList();
                                    for (int i3 = i; i3 < xnbVar.I1.size(); i3 = ho4.g(i3, i3, 1, xnbVar.K1)) {
                                        xnbVar.J1.add(Integer.valueOf(i3));
                                    }
                                }
                            }
                        }
                        i = 0;
                        arrayList = null;
                        xnbVar.I1 = arrayList;
                        if (arrayList != null) {
                        }
                    } else {
                        i = 0;
                    }
                    if (xnbVar.I1 != null) {
                        ArrayList arrayList2 = xnbVar.K1;
                        int size = arrayList2.size();
                        int i4 = i;
                        while (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            Integer num = (Integer) obj;
                            if (xnbVar.J1.contains(num)) {
                                hkb hkbVar2 = (hkb) xnbVar.I1.get(num.intValue());
                                hkb hkbVar3 = xnbVar.L1;
                                if (hkbVar3 == hkbVar2) {
                                    CharSequence[] charSequenceArr = new CharSequence[1];
                                    charSequenceArr[i] = xnbVar.d1.getText();
                                    ArrayList Z = pk7.u1(i2).o5() ? uz6.e0(i2).Z(charSequenceArr, true, true) : new ArrayList();
                                    CharSequence[] charSequenceArr2 = new CharSequence[1];
                                    charSequenceArr2[i] = xnbVar.L1.C0;
                                    ArrayList Z2 = pk7.u1(i2).o5() ? uz6.e0(i2).Z(charSequenceArr2, true, true) : new ArrayList();
                                    hkb hkbVar4 = xnbVar.L1;
                                    hkbVar4.k = (TextUtils.equals(hkbVar4.C0, charSequenceArr[i]) && uz6.N(Z, Z2)) ? i : 1;
                                    xnbVar.L1.C0 = new SpannableString(xnbVar.d1.getText());
                                } else if (hkbVar2.C0 == null) {
                                    hkbVar3.k = i;
                                    hkbVar3.C0 = new SpannableString("");
                                }
                                hmbVar.a(hkbVar2);
                                i = 0;
                            }
                        }
                    } else {
                        CharSequence[] charSequenceArr3 = {xnbVar.d1.getText()};
                        ArrayList Z3 = pk7.u1(i2).o5() ? uz6.e0(i2).Z(charSequenceArr3, true, true) : new ArrayList();
                        ArrayList Z4 = pk7.u1(i2).o5() ? uz6.e0(i2).Z(new CharSequence[]{xnbVar.L1.C0}, true, true) : new ArrayList();
                        hkb hkbVar5 = xnbVar.L1;
                        hkbVar5.k = (TextUtils.equals(hkbVar5.C0, charSequenceArr3[0]) && uz6.N(Z3, Z4)) ? false : true;
                        xnbVar.L1.C0 = new SpannableString(xnbVar.d1.getText());
                        hmbVar.a(xnbVar.L1);
                    }
                    long j6 = znc.h(i2).n;
                    TLRPC.InputPeer inputPeer = xnbVar.L1.v0;
                    if (inputPeer != null && !(inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                        j6 = qi3.m(inputPeer);
                    }
                    xnbVar.L1 = null;
                    xnbVar.w = true;
                    xnbVar.x = j6;
                    xnbVar.D2 = true;
                    xnbVar.m();
                    fr9 fr9Var = new fr9(xnbVar, j6, (byte) 8);
                    pnb pnbVar = xnbVar.y;
                    if (pnbVar != null) {
                        pnbVar.b(j6, fr9Var);
                    } else {
                        fr9Var.run();
                    }
                    pk7.e1().edit().putInt("storyhint2", 2).apply();
                    break;
                }
                break;
            case 4:
                hkb hkbVar6 = xnbVar.L1;
                if (hkbVar6 != null) {
                    hkbVar6.y0 = !hkbVar6.y0;
                    nnb nnbVar2 = xnbVar.Y0;
                    if (nnbVar2 != null) {
                        nnbVar2.u(hkbVar6);
                    }
                    bnb bnbVar = xnbVar.w1;
                    if (bnbVar != null && bnbVar.s0 != null) {
                        while (r7 < xnbVar.w1.s0.getChildCount()) {
                            View childAt = xnbVar.w1.s0.getChildAt(r7);
                            if (childAt instanceof pb7) {
                                ((pb7) childAt).setupTheme(xnbVar.L1);
                            }
                            r7++;
                        }
                    }
                    xnbVar.o0(true);
                    break;
                }
                break;
            case 5:
            case 26:
                xnbVar.O();
                break;
            case 6:
                xnbVar.p(true);
                break;
            case 7:
                xnbVar.d = false;
                bm.O3(xnbVar.b);
                if (xnbVar.C0 != null) {
                    if (xnbVar.R1) {
                        CameraController.getInstance().stopVideoRecording(xnbVar.C0.getCameraSession(), false);
                    }
                    xnbVar.u(false);
                }
                nnb nnbVar3 = xnbVar.Y0;
                if (nnbVar3 != null) {
                    nnbVar3.set(null);
                }
                xnbVar.y();
                xnbVar.x();
                File file = xnbVar.H1;
                if (file != null && !xnbVar.w) {
                    try {
                        file.delete();
                    } catch (Exception unused) {
                    }
                }
                xnbVar.H1 = null;
                bm.h3(new gmb(xnbVar, (byte) 15), 16L);
                tnb tnbVar = xnbVar.G;
                if (tnbVar != null) {
                    tnbVar.f(false);
                }
                if (xnbVar.y2 != null) {
                    xnbVar.y2 = null;
                }
                xnbVar.m2 = null;
                xnb xnbVar2 = xnb.H2;
                if (xnbVar2 != null) {
                    xnbVar2.p(false);
                }
                xnb.H2 = null;
                wnb wnbVar2 = xnbVar.n;
                if (wnbVar2 != null) {
                    wnbVar2.setTag(R.id.bulletin_delegate_tag, null);
                }
                lnb lnbVar = xnbVar.m0;
                if (lnbVar != null) {
                    lnbVar.setTag(R.id.bulletin_delegate_tag, null);
                }
                mnb mnbVar = xnbVar.B0;
                if (mnbVar != null) {
                    mnbVar.b();
                    break;
                }
                break;
            case 8:
                xnbVar.a0(false);
                break;
            case 9:
                xnbVar.B0.setCameraThumb(xnbVar.z());
                cnb cnbVar = xnbVar.C0;
                if (cnbVar != null) {
                    cnbVar.destroy(true, null);
                    bm.F2(xnbVar.C0);
                    mnb mnbVar2 = xnbVar.B0;
                    if (mnbVar2 != null) {
                        mnbVar2.setCameraView(null);
                    }
                    xnbVar.C0 = null;
                    break;
                }
                break;
            case 10:
                xnbVar.B0.setCameraThumb(xnbVar.z());
                break;
            case 11:
                xnbVar.B0.setCameraThumb(xnbVar.z());
                break;
            case 12:
                wnb wnbVar3 = xnbVar.n;
                n83 n83Var = xnbVar.a;
                new j41(wnbVar3, n83Var).Q(R.raw.voip_invite, 36, bm.R2(wi6.M0(2131744059, null), p0c.Rc, 0, new rmb(xnbVar, (byte) 1), n83Var)).k(true);
                break;
            case 13:
                xnbVar.l0(-1, false, true);
                break;
            case 14:
                xnbVar.l0(-1, false, true);
                break;
            case 15:
                WindowManager windowManager = xnbVar.f;
                if (windowManager != null && (wnbVar = xnbVar.n) != null && wnbVar.getParent() != null) {
                    windowManager.removeView(xnbVar.n);
                    break;
                }
                break;
            case 16:
                xnbVar.d(false);
                xnbVar.n2 = null;
                break;
            case 17:
                if (xnbVar.g0 == 1) {
                    xnbVar.l0(2, false, true);
                    break;
                }
                break;
            case 18:
                tmb tmbVar = xnbVar.e1;
                if (tmbVar != null) {
                    int i5 = -(bm.M(24.0f) + xnbVar.d1.getEditTextHeight());
                    tmbVar.setTranslationY(i5 - (xnbVar.a1 != null ? r0.getContentHeight() - bm.M(5.0f) : 0));
                    break;
                }
                break;
            case 19:
                xnbVar.e(1.0f, true, new gmb(xnbVar, (byte) 26));
                break;
            case 20:
                mnb mnbVar3 = xnbVar.B0;
                if (mnbVar3 != null) {
                    mnbVar3.c.b(xnbVar.E0.E ? (o99) xnbVar.D0.e : null);
                    break;
                }
                break;
            case 21:
                xnbVar.m0(true);
                break;
            case 22:
                xnbVar.r();
                break;
            case 23:
                onb onbVar = xnbVar.d1;
                if (onbVar != null) {
                    onbVar.m();
                    break;
                }
                break;
            case 24:
                if (xnbVar.h0 == -1 && xnbVar.g0 == 1) {
                    onb onbVar2 = xnbVar.d1;
                    if (!onbVar2.p0 && !onbVar2.O1) {
                        m5c m5cVar = xnbVar.a1;
                        if (!m5cVar.Q) {
                            tmb tmbVar2 = xnbVar.e1;
                            if (tmbVar2.N) {
                                tmbVar2.d(false, true);
                                break;
                            } else {
                                xnbVar.l0(0, false, true);
                                bnb bnbVar2 = xnbVar.w1;
                                if (bnbVar2 != null) {
                                    bnbVar2.L0(2);
                                    bnbVar2.S1 = true;
                                    bnbVar2.f0(true);
                                    xnbVar.w1.n0 = true;
                                    break;
                                }
                            }
                        } else {
                            m5cVar.Q = false;
                            if (m5cVar.F && m5cVar.h == null) {
                                m5cVar.H = true;
                                f5c f5cVar = m5cVar.a;
                                if (f5cVar != null) {
                                    f5cVar.P(true);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 25:
                xnbVar.O1 = true;
                xnbVar.c1.setShareEnabled(false);
                it3 it3Var = xnbVar.f1;
                it3Var.getClass();
                it3Var.c(wi6.N0("VideoConvertFail"));
                break;
            case 27:
                bmb bmbVar = xnbVar.r0;
                if (bmbVar != null) {
                    bmbVar.dismiss();
                }
                xnbVar.J(2, true);
                break;
            case 28:
                if (!xnbVar.L1.b0 && xnbVar.r0 != null && (nnbVar = xnbVar.Y0) != null) {
                    nnbVar.g(new hmb(xnbVar, b3), nnbVar, xnbVar.x1, xnbVar.A1);
                }
                xnbVar.J(1, true);
                break;
            default:
                xnbVar.j0(false);
                xnbVar.f2 = null;
                break;
        }
    }
}
