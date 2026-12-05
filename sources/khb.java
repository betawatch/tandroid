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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class khb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bjb b;

    public /* synthetic */ khb(bjb bjbVar, byte b) {
        this.a = b;
        this.b = bjbVar;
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
        ajb ajbVar;
        qib qibVar;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 2;
        bjb bjbVar = this.b;
        switch (b) {
            case 0:
                bjbVar.q();
                break;
            case 1:
                if (bjbVar.u2 >= 0) {
                    kh7.e1().edit().putFloat("frontflash_warmth", bjbVar.s.o).putFloat("frontflash_intensity", bjbVar.s.p).apply();
                }
                bjbVar.s.e(0.0f, 240L, null);
                bjbVar.F0.setSelected(false);
                break;
            case 2:
                bjbVar.getClass();
                bjbVar.e(1.0f, true, new khb(bjbVar, (byte) 5));
                bjbVar.c1.b(true, true);
                break;
            case 3:
                bjbVar.k();
                bjbVar.X1 = false;
                int i2 = bjbVar.c;
                if (bjbVar.L1 == null) {
                    bjbVar.p(true);
                    break;
                } else {
                    bjbVar.x();
                    lhb lhbVar = new lhb(bjbVar, b2);
                    if (bjbVar.I1 == null) {
                        lfb lfbVar = bjbVar.L1;
                        if (lfbVar.K && !lfbVar.v() && !lfbVar.g) {
                            long j = lfbVar.h0;
                            if (j > 0 && !lfbVar.n) {
                                long j2 = (long) ((lfbVar.a0 - lfbVar.Z) * j);
                                if (j2 < 68999) {
                                    arrayList = null;
                                } else {
                                    arrayList = new ArrayList();
                                    lfbVar.a0 = (59000.0f / lfbVar.h0) + lfbVar.Z;
                                    arrayList.add(lfbVar);
                                    long j3 = 59000;
                                    long j4 = 59000;
                                    while (j4 < j2) {
                                        if (Math.min(j3, j2 - j4) >= 1000) {
                                            long j5 = j3;
                                            lfb g = lfbVar.g();
                                            float f = lfbVar.Z;
                                            float f2 = lfbVar.h0;
                                            g.Z = (j4 / f2) + f;
                                            g.a0 = ((r5 + j4) / f2) + lfbVar.Z;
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
                                bjbVar.I1 = arrayList;
                                if (arrayList != null) {
                                    bjbVar.J1 = new ArrayList();
                                    bjbVar.K1 = new ArrayList();
                                    for (int i3 = i; i3 < bjbVar.I1.size(); i3 = tg4.g(i3, i3, 1, bjbVar.K1)) {
                                        bjbVar.J1.add(Integer.valueOf(i3));
                                    }
                                }
                            }
                        }
                        i = 0;
                        arrayList = null;
                        bjbVar.I1 = arrayList;
                        if (arrayList != null) {
                        }
                    } else {
                        i = 0;
                    }
                    if (bjbVar.I1 != null) {
                        ArrayList arrayList2 = bjbVar.K1;
                        int size = arrayList2.size();
                        int i4 = i;
                        while (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            Integer num = (Integer) obj;
                            if (bjbVar.J1.contains(num)) {
                                lfb lfbVar2 = (lfb) bjbVar.I1.get(num.intValue());
                                lfb lfbVar3 = bjbVar.L1;
                                if (lfbVar3 == lfbVar2) {
                                    CharSequence[] charSequenceArr = new CharSequence[1];
                                    charSequenceArr[i] = bjbVar.d1.getText();
                                    ArrayList Y = kh7.s1(i2).m5() ? sw6.d0(i2).Y(charSequenceArr, true, true) : new ArrayList();
                                    CharSequence[] charSequenceArr2 = new CharSequence[1];
                                    charSequenceArr2[i] = bjbVar.L1.C0;
                                    ArrayList Y2 = kh7.s1(i2).m5() ? sw6.d0(i2).Y(charSequenceArr2, true, true) : new ArrayList();
                                    lfb lfbVar4 = bjbVar.L1;
                                    lfbVar4.k = (TextUtils.equals(lfbVar4.C0, charSequenceArr[i]) && sw6.M(Y, Y2)) ? i : 1;
                                    bjbVar.L1.C0 = new SpannableString(bjbVar.d1.getText());
                                } else if (lfbVar2.C0 == null) {
                                    lfbVar3.k = i;
                                    lfbVar3.C0 = new SpannableString("");
                                }
                                lhbVar.a(lfbVar2);
                                i = 0;
                            }
                        }
                    } else {
                        CharSequence[] charSequenceArr3 = {bjbVar.d1.getText()};
                        ArrayList Y3 = kh7.s1(i2).m5() ? sw6.d0(i2).Y(charSequenceArr3, true, true) : new ArrayList();
                        ArrayList Y4 = kh7.s1(i2).m5() ? sw6.d0(i2).Y(new CharSequence[]{bjbVar.L1.C0}, true, true) : new ArrayList();
                        lfb lfbVar5 = bjbVar.L1;
                        lfbVar5.k = (TextUtils.equals(lfbVar5.C0, charSequenceArr3[0]) && sw6.M(Y3, Y4)) ? false : true;
                        bjbVar.L1.C0 = new SpannableString(bjbVar.d1.getText());
                        lhbVar.a(bjbVar.L1);
                    }
                    long j6 = nic.h(i2).n;
                    TLRPC.InputPeer inputPeer = bjbVar.L1.v0;
                    if (inputPeer != null && !(inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                        j6 = uh3.m(inputPeer);
                    }
                    bjbVar.L1 = null;
                    bjbVar.w = true;
                    bjbVar.x = j6;
                    bjbVar.D2 = true;
                    bjbVar.m();
                    uxa uxaVar = new uxa(bjbVar, j6, (byte) 6);
                    sib sibVar = bjbVar.y;
                    if (sibVar != null) {
                        sibVar.b(j6, uxaVar);
                    } else {
                        uxaVar.run();
                    }
                    kh7.e1().edit().putInt("storyhint2", 2).apply();
                    break;
                }
                break;
            case 4:
                lfb lfbVar6 = bjbVar.L1;
                if (lfbVar6 != null) {
                    lfbVar6.y0 = !lfbVar6.y0;
                    qib qibVar2 = bjbVar.Y0;
                    if (qibVar2 != null) {
                        qibVar2.u(lfbVar6);
                    }
                    fib fibVar = bjbVar.w1;
                    if (fibVar != null && fibVar.L0 != null) {
                        while (r7 < bjbVar.w1.L0.getChildCount()) {
                            View childAt = bjbVar.w1.L0.getChildAt(r7);
                            if (childAt instanceof o87) {
                                ((o87) childAt).setupTheme(bjbVar.L1);
                            }
                            r7++;
                        }
                    }
                    bjbVar.o0(true);
                    break;
                }
                break;
            case 5:
            case 26:
                bjbVar.O();
                break;
            case 6:
                bjbVar.p(true);
                break;
            case 7:
                bjbVar.d = false;
                pl.M3(bjbVar.b);
                if (bjbVar.C0 != null) {
                    if (bjbVar.R1) {
                        CameraController.getInstance().stopVideoRecording(bjbVar.C0.getCameraSession(), false);
                    }
                    bjbVar.u(false);
                }
                qib qibVar3 = bjbVar.Y0;
                if (qibVar3 != null) {
                    qibVar3.set(null);
                }
                bjbVar.y();
                bjbVar.x();
                File file = bjbVar.H1;
                if (file != null && !bjbVar.w) {
                    try {
                        file.delete();
                    } catch (Exception unused) {
                    }
                }
                bjbVar.H1 = null;
                pl.f3(new khb(bjbVar, (byte) 15), 16L);
                wib wibVar = bjbVar.G;
                if (wibVar != null) {
                    wibVar.f(false);
                }
                if (bjbVar.y2 != null) {
                    bjbVar.y2 = null;
                }
                bjbVar.m2 = null;
                bjb bjbVar2 = bjb.H2;
                if (bjbVar2 != null) {
                    bjbVar2.p(false);
                }
                bjb.H2 = null;
                ajb ajbVar2 = bjbVar.n;
                if (ajbVar2 != null) {
                    ajbVar2.setTag(R.id.bulletin_delegate_tag, null);
                }
                qfb qfbVar = bjbVar.m0;
                if (qfbVar != null) {
                    qfbVar.setTag(R.id.bulletin_delegate_tag, null);
                }
                pib pibVar = bjbVar.B0;
                if (pibVar != null) {
                    pibVar.b();
                    break;
                }
                break;
            case 8:
                bjbVar.a0(false);
                break;
            case 9:
                bjbVar.B0.setCameraThumb(bjbVar.z());
                gib gibVar = bjbVar.C0;
                if (gibVar != null) {
                    gibVar.destroy(true, null);
                    pl.D2(bjbVar.C0);
                    pib pibVar2 = bjbVar.B0;
                    if (pibVar2 != null) {
                        pibVar2.setCameraView(null);
                    }
                    bjbVar.C0 = null;
                    break;
                }
                break;
            case 10:
                bjbVar.B0.setCameraThumb(bjbVar.z());
                break;
            case 11:
                bjbVar.B0.setCameraThumb(bjbVar.z());
                break;
            case 12:
                ajb ajbVar3 = bjbVar.n;
                w73 w73Var = bjbVar.a;
                new c41(ajbVar3, w73Var).Q(R.raw.voip_invite, 36, pl.P2(ag6.M0(2131744176, null), lvb.Xc, 0, new vhb(bjbVar, (byte) 1), w73Var)).k(true);
                break;
            case 13:
                bjbVar.l0(-1, false, true);
                break;
            case 14:
                bjbVar.l0(-1, false, true);
                break;
            case 15:
                WindowManager windowManager = bjbVar.f;
                if (windowManager != null && (ajbVar = bjbVar.n) != null && ajbVar.getParent() != null) {
                    windowManager.removeView(bjbVar.n);
                    break;
                }
                break;
            case 16:
                bjbVar.d(false);
                bjbVar.n2 = null;
                break;
            case 17:
                if (bjbVar.g0 == 1) {
                    bjbVar.l0(2, false, true);
                    break;
                }
                break;
            case 18:
                xhb xhbVar = bjbVar.e1;
                if (xhbVar != null) {
                    int i5 = -(pl.M(24.0f) + bjbVar.d1.getEditTextHeight());
                    xhbVar.setTranslationY(i5 - (bjbVar.a1 != null ? r0.getContentHeight() - pl.M(5.0f) : 0));
                    break;
                }
                break;
            case 19:
                bjbVar.e(1.0f, true, new khb(bjbVar, (byte) 26));
                break;
            case 20:
                pib pibVar3 = bjbVar.B0;
                if (pibVar3 != null) {
                    pibVar3.c.b(bjbVar.E0.E ? (g59) bjbVar.D0.e : null);
                    break;
                }
                break;
            case 21:
                bjbVar.m0(true);
                break;
            case 22:
                bjbVar.r();
                break;
            case 23:
                rib ribVar = bjbVar.d1;
                if (ribVar != null) {
                    ribVar.m();
                    break;
                }
                break;
            case 24:
                if (bjbVar.h0 == -1 && bjbVar.g0 == 1) {
                    rib ribVar2 = bjbVar.d1;
                    if (!ribVar2.p0 && !ribVar2.O1) {
                        xzb xzbVar = bjbVar.a1;
                        if (!xzbVar.Q) {
                            xhb xhbVar2 = bjbVar.e1;
                            if (xhbVar2.N) {
                                xhbVar2.d(false, true);
                                break;
                            } else {
                                bjbVar.l0(0, false, true);
                                fib fibVar2 = bjbVar.w1;
                                if (fibVar2 != null) {
                                    fibVar2.S0(2);
                                    fibVar2.j2 = true;
                                    fibVar2.n0(true);
                                    bjbVar.w1.G0 = true;
                                    break;
                                }
                            }
                        } else {
                            xzbVar.Q = false;
                            if (xzbVar.F && xzbVar.h == null) {
                                xzbVar.H = true;
                                rzb rzbVar = xzbVar.a;
                                if (rzbVar != null) {
                                    rzbVar.f1(true);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 25:
                bjbVar.O1 = true;
                bjbVar.c1.setShareEnabled(false);
                is3 is3Var = bjbVar.f1;
                is3Var.getClass();
                is3Var.c(ag6.N0("VideoConvertFail"));
                break;
            case 27:
                fhb fhbVar = bjbVar.r0;
                if (fhbVar != null) {
                    fhbVar.dismiss();
                }
                bjbVar.J(2, true);
                break;
            case 28:
                if (!bjbVar.L1.b0 && bjbVar.r0 != null && (qibVar = bjbVar.Y0) != null) {
                    qibVar.g(new lhb(bjbVar, b3), qibVar, bjbVar.x1, bjbVar.A1);
                }
                bjbVar.J(1, true);
                break;
            default:
                bjbVar.j0(false);
                bjbVar.f2 = null;
                break;
        }
    }
}
