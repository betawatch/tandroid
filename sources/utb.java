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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class utb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lvb b;

    public /* synthetic */ utb(lvb lvbVar, byte b) {
        this.a = b;
        this.b = lvbVar;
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
        kvb kvbVar;
        bvb bvbVar;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 2;
        lvb lvbVar = this.b;
        switch (b) {
            case 0:
                lvbVar.q();
                break;
            case 1:
                if (lvbVar.x2 >= 0) {
                    kq7.g1().edit().putFloat("frontflash_warmth", lvbVar.s.o).putFloat("frontflash_intensity", lvbVar.s.p).apply();
                }
                lvbVar.s.e(0.0f, 240L, null);
                lvbVar.I0.setSelected(false);
                break;
            case 2:
                lvbVar.getClass();
                lvbVar.e(1.0f, true, new utb(lvbVar, (byte) 5));
                lvbVar.f1.b(true, true);
                break;
            case 3:
                lvbVar.k();
                lvbVar.a2 = false;
                int i2 = lvbVar.c;
                if (lvbVar.O1 == null) {
                    lvbVar.p(true);
                    break;
                } else {
                    lvbVar.x();
                    vtb vtbVar = new vtb(lvbVar, b2);
                    if (lvbVar.L1 == null) {
                        urb urbVar = lvbVar.O1;
                        if (urbVar.K && !urbVar.v() && !urbVar.g) {
                            long j = urbVar.h0;
                            if (j > 0 && !urbVar.n) {
                                long j2 = (long) ((urbVar.a0 - urbVar.Z) * j);
                                if (j2 < 68999) {
                                    arrayList = null;
                                } else {
                                    arrayList = new ArrayList();
                                    urbVar.a0 = (59000.0f / urbVar.h0) + urbVar.Z;
                                    arrayList.add(urbVar);
                                    long j3 = 59000;
                                    long j4 = 59000;
                                    while (j4 < j2) {
                                        if (Math.min(j3, j2 - j4) >= 1000) {
                                            long j5 = j3;
                                            urb g = urbVar.g();
                                            float f = urbVar.Z;
                                            float f2 = urbVar.h0;
                                            g.Z = (j4 / f2) + f;
                                            g.a0 = ((r5 + j4) / f2) + urbVar.Z;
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
                                lvbVar.L1 = arrayList;
                                if (arrayList != null) {
                                    lvbVar.M1 = new ArrayList();
                                    lvbVar.N1 = new ArrayList();
                                    for (int i3 = i; i3 < lvbVar.L1.size(); i3 = qz6.f(i3, i3, 1, lvbVar.N1)) {
                                        lvbVar.M1.add(Integer.valueOf(i3));
                                    }
                                }
                            }
                        }
                        i = 0;
                        arrayList = null;
                        lvbVar.L1 = arrayList;
                        if (arrayList != null) {
                        }
                    } else {
                        i = 0;
                    }
                    if (lvbVar.L1 != null) {
                        ArrayList arrayList2 = lvbVar.N1;
                        int size = arrayList2.size();
                        int i4 = i;
                        while (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            Integer num = (Integer) obj;
                            if (lvbVar.M1.contains(num)) {
                                urb urbVar2 = (urb) lvbVar.L1.get(num.intValue());
                                urb urbVar3 = lvbVar.O1;
                                if (urbVar3 == urbVar2) {
                                    CharSequence[] charSequenceArr = new CharSequence[1];
                                    charSequenceArr[i] = lvbVar.g1.getText();
                                    ArrayList Z = kq7.w1(i2).s5() ? q57.e0(i2).Z(charSequenceArr, true, true) : new ArrayList();
                                    CharSequence[] charSequenceArr2 = new CharSequence[1];
                                    charSequenceArr2[i] = lvbVar.O1.C0;
                                    ArrayList Z2 = kq7.w1(i2).s5() ? q57.e0(i2).Z(charSequenceArr2, true, true) : new ArrayList();
                                    urb urbVar4 = lvbVar.O1;
                                    urbVar4.k = (TextUtils.equals(urbVar4.C0, charSequenceArr[i]) && q57.N(Z, Z2)) ? i : 1;
                                    lvbVar.O1.C0 = new SpannableString(lvbVar.g1.getText());
                                } else if (urbVar2.C0 == null) {
                                    urbVar3.k = i;
                                    urbVar3.C0 = new SpannableString("");
                                }
                                vtbVar.a(urbVar2);
                                i = 0;
                            }
                        }
                    } else {
                        CharSequence[] charSequenceArr3 = {lvbVar.g1.getText()};
                        ArrayList Z3 = kq7.w1(i2).s5() ? q57.e0(i2).Z(charSequenceArr3, true, true) : new ArrayList();
                        ArrayList Z4 = kq7.w1(i2).s5() ? q57.e0(i2).Z(new CharSequence[]{lvbVar.O1.C0}, true, true) : new ArrayList();
                        urb urbVar5 = lvbVar.O1;
                        urbVar5.k = (TextUtils.equals(urbVar5.C0, charSequenceArr3[0]) && q57.N(Z3, Z4)) ? false : true;
                        lvbVar.O1.C0 = new SpannableString(lvbVar.g1.getText());
                        vtbVar.a(lvbVar.O1);
                    }
                    long j6 = mfe.h(i2).n;
                    TLRPC.InputPeer inputPeer = lvbVar.O1.v0;
                    if (inputPeer != null && !(inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                        j6 = dm3.m(inputPeer);
                    }
                    lvbVar.O1 = null;
                    lvbVar.w = true;
                    lvbVar.x = j6;
                    lvbVar.G2 = true;
                    lvbVar.m();
                    l6a l6aVar = new l6a(lvbVar, j6, (byte) 10);
                    dvb dvbVar = lvbVar.y;
                    if (dvbVar != null) {
                        dvbVar.i(j6, l6aVar);
                    } else {
                        l6aVar.run();
                    }
                    kq7.g1().edit().putInt("storyhint2", 2).apply();
                    break;
                }
                break;
            case 4:
                urb urbVar6 = lvbVar.O1;
                if (urbVar6 != null) {
                    urbVar6.y0 = !urbVar6.y0;
                    bvb bvbVar2 = lvbVar.b1;
                    if (bvbVar2 != null) {
                        bvbVar2.u(urbVar6);
                    }
                    qub qubVar = lvbVar.z1;
                    if (qubVar != null && qubVar.v0 != null) {
                        while (r7 < lvbVar.z1.v0.getChildCount()) {
                            View childAt = lvbVar.z1.v0.getChildAt(r7);
                            if (childAt instanceof fh7) {
                                ((fh7) childAt).setupTheme(lvbVar.O1);
                            }
                            r7++;
                        }
                    }
                    lvbVar.o0(true);
                    break;
                }
                break;
            case 5:
            case 26:
                lvbVar.O();
                break;
            case 6:
                lvbVar.p(true);
                break;
            case 7:
                lvbVar.d = false;
                an.P3(lvbVar.b);
                if (lvbVar.F0 != null) {
                    if (lvbVar.U1) {
                        CameraController.getInstance().stopVideoRecording(lvbVar.F0.getCameraSession(), false);
                    }
                    lvbVar.u(false);
                }
                bvb bvbVar3 = lvbVar.b1;
                if (bvbVar3 != null) {
                    bvbVar3.set(null);
                }
                lvbVar.y();
                lvbVar.x();
                File file = lvbVar.K1;
                if (file != null && !lvbVar.w) {
                    try {
                        file.delete();
                    } catch (Exception unused) {
                    }
                }
                lvbVar.K1 = null;
                an.i3(new utb(lvbVar, (byte) 15), 16L);
                hvb hvbVar = lvbVar.J;
                if (hvbVar != null) {
                    hvbVar.f(false);
                }
                if (lvbVar.B2 != null) {
                    lvbVar.B2 = null;
                }
                lvbVar.p2 = null;
                lvb lvbVar2 = lvb.K2;
                if (lvbVar2 != null) {
                    lvbVar2.p(false);
                }
                lvb.K2 = null;
                kvb kvbVar2 = lvbVar.n;
                if (kvbVar2 != null) {
                    kvbVar2.setTag(R.id.bulletin_delegate_tag, null);
                }
                asb asbVar = lvbVar.p0;
                if (asbVar != null) {
                    asbVar.setTag(R.id.bulletin_delegate_tag, null);
                }
                avb avbVar = lvbVar.E0;
                if (avbVar != null) {
                    avbVar.b();
                    break;
                }
                break;
            case 8:
                lvbVar.a0(false);
                break;
            case 9:
                lvbVar.E0.setCameraThumb(lvbVar.z());
                rub rubVar = lvbVar.F0;
                if (rubVar != null) {
                    rubVar.destroy(true, null);
                    an.F2(lvbVar.F0);
                    avb avbVar2 = lvbVar.E0;
                    if (avbVar2 != null) {
                        avbVar2.setCameraView(null);
                    }
                    lvbVar.F0 = null;
                    break;
                }
                break;
            case 10:
                lvbVar.E0.setCameraThumb(lvbVar.z());
                break;
            case 11:
                lvbVar.E0.setCameraThumb(lvbVar.z());
                break;
            case 12:
                kvb kvbVar3 = lvbVar.n;
                ua3 ua3Var = lvbVar.a;
                new x51(kvbVar3, ua3Var).Q(R.raw.voip_invite, 36, an.S2(qo6.M0(2131744031, null), ord.Rc, 0, new fub(lvbVar, (byte) 1), ua3Var)).k(true);
                break;
            case 13:
                lvbVar.l0(-1, false, true);
                break;
            case 14:
                lvbVar.l0(-1, false, true);
                break;
            case 15:
                WindowManager windowManager = lvbVar.f;
                if (windowManager != null && (kvbVar = lvbVar.n) != null && kvbVar.getParent() != null) {
                    windowManager.removeView(lvbVar.n);
                    break;
                }
                break;
            case 16:
                lvbVar.d(false);
                lvbVar.q2 = null;
                break;
            case 17:
                if (lvbVar.j0 == 1) {
                    lvbVar.l0(2, false, true);
                    break;
                }
                break;
            case 18:
                hub hubVar = lvbVar.h1;
                if (hubVar != null) {
                    int i5 = -(an.M(24.0f) + lvbVar.g1.getEditTextHeight());
                    hubVar.setTranslationY(i5 - (lvbVar.d1 != null ? r0.getContentHeight() - an.M(5.0f) : 0));
                    break;
                }
                break;
            case 19:
                lvbVar.e(1.0f, true, new utb(lvbVar, (byte) 26));
                break;
            case 20:
                avb avbVar3 = lvbVar.E0;
                if (avbVar3 != null) {
                    avbVar3.c.b(lvbVar.H0.H ? (bg9) lvbVar.G0.e : null);
                    break;
                }
                break;
            case 21:
                lvbVar.m0(true);
                break;
            case 22:
                lvbVar.r();
                break;
            case 23:
                cvb cvbVar = lvbVar.g1;
                if (cvbVar != null) {
                    cvbVar.m();
                    break;
                }
                break;
            case 24:
                if (lvbVar.k0 == -1 && lvbVar.j0 == 1) {
                    cvb cvbVar2 = lvbVar.g1;
                    if (!cvbVar2.s0 && !cvbVar2.R1) {
                        owd owdVar = lvbVar.d1;
                        if (!owdVar.T) {
                            hub hubVar2 = lvbVar.h1;
                            if (hubVar2.Q) {
                                hubVar2.d(false, true);
                                break;
                            } else {
                                lvbVar.l0(0, false, true);
                                qub qubVar2 = lvbVar.z1;
                                if (qubVar2 != null) {
                                    qubVar2.L0(2);
                                    qubVar2.V1 = true;
                                    qubVar2.f0(true);
                                    lvbVar.z1.q0 = true;
                                    break;
                                }
                            }
                        } else {
                            owdVar.T = false;
                            if (owdVar.I && owdVar.h == null) {
                                owdVar.K = true;
                                hwd hwdVar = owdVar.a;
                                if (hwdVar != null) {
                                    hwdVar.e1(true);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 25:
                lvbVar.R1 = true;
                lvbVar.f1.setShareEnabled(false);
                ww3 ww3Var = lvbVar.i1;
                ww3Var.getClass();
                ww3Var.c(qo6.N0("VideoConvertFail"));
                break;
            case 27:
                ptb ptbVar = lvbVar.u0;
                if (ptbVar != null) {
                    ptbVar.dismiss();
                }
                lvbVar.J(2, true);
                break;
            case 28:
                if (!lvbVar.O1.b0 && lvbVar.u0 != null && (bvbVar = lvbVar.b1) != null) {
                    bvbVar.g(new vtb(lvbVar, b3), bvbVar, lvbVar.A1, lvbVar.D1);
                }
                lvbVar.J(1, true);
                break;
            default:
                lvbVar.j0(false);
                lvbVar.i2 = null;
                break;
        }
    }
}
