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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dkb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ulb b;

    public /* synthetic */ dkb(ulb ulbVar, byte b) {
        this.a = b;
        this.b = ulbVar;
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
        tlb tlbVar;
        jlb jlbVar;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 2;
        ulb ulbVar = this.b;
        switch (b) {
            case 0:
                ulbVar.q();
                break;
            case 1:
                if (ulbVar.u2 >= 0) {
                    lj7.e1().edit().putFloat("frontflash_warmth", ulbVar.s.o).putFloat("frontflash_intensity", ulbVar.s.p).apply();
                }
                ulbVar.s.e(0.0f, 240L, null);
                ulbVar.F0.setSelected(false);
                break;
            case 2:
                ulbVar.getClass();
                ulbVar.e(1.0f, true, new dkb(ulbVar, (byte) 5));
                ulbVar.c1.b(true, true);
                break;
            case 3:
                ulbVar.k();
                ulbVar.X1 = false;
                int i2 = ulbVar.c;
                if (ulbVar.L1 == null) {
                    ulbVar.p(true);
                    break;
                } else {
                    ulbVar.x();
                    ekb ekbVar = new ekb(ulbVar, b2);
                    if (ulbVar.I1 == null) {
                        dib dibVar = ulbVar.L1;
                        if (dibVar.K && !dibVar.v() && !dibVar.g) {
                            long j = dibVar.h0;
                            if (j > 0 && !dibVar.n) {
                                long j2 = (long) ((dibVar.a0 - dibVar.Z) * j);
                                if (j2 < 68999) {
                                    arrayList = null;
                                } else {
                                    arrayList = new ArrayList();
                                    dibVar.a0 = (59000.0f / dibVar.h0) + dibVar.Z;
                                    arrayList.add(dibVar);
                                    long j3 = 59000;
                                    long j4 = 59000;
                                    while (j4 < j2) {
                                        if (Math.min(j3, j2 - j4) >= 1000) {
                                            long j5 = j3;
                                            dib g = dibVar.g();
                                            float f = dibVar.Z;
                                            float f2 = dibVar.h0;
                                            g.Z = (j4 / f2) + f;
                                            g.a0 = ((r5 + j4) / f2) + dibVar.Z;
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
                                ulbVar.I1 = arrayList;
                                if (arrayList != null) {
                                    ulbVar.J1 = new ArrayList();
                                    ulbVar.K1 = new ArrayList();
                                    for (int i3 = i; i3 < ulbVar.I1.size(); i3 = io4.g(i3, i3, 1, ulbVar.K1)) {
                                        ulbVar.J1.add(Integer.valueOf(i3));
                                    }
                                }
                            }
                        }
                        i = 0;
                        arrayList = null;
                        ulbVar.I1 = arrayList;
                        if (arrayList != null) {
                        }
                    } else {
                        i = 0;
                    }
                    if (ulbVar.I1 != null) {
                        ArrayList arrayList2 = ulbVar.K1;
                        int size = arrayList2.size();
                        int i4 = i;
                        while (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            Integer num = (Integer) obj;
                            if (ulbVar.J1.contains(num)) {
                                dib dibVar2 = (dib) ulbVar.I1.get(num.intValue());
                                dib dibVar3 = ulbVar.L1;
                                if (dibVar3 == dibVar2) {
                                    CharSequence[] charSequenceArr = new CharSequence[1];
                                    charSequenceArr[i] = ulbVar.d1.getText();
                                    ArrayList Y = lj7.s1(i2).m5() ? py6.d0(i2).Y(charSequenceArr, true, true) : new ArrayList();
                                    CharSequence[] charSequenceArr2 = new CharSequence[1];
                                    charSequenceArr2[i] = ulbVar.L1.C0;
                                    ArrayList Y2 = lj7.s1(i2).m5() ? py6.d0(i2).Y(charSequenceArr2, true, true) : new ArrayList();
                                    dib dibVar4 = ulbVar.L1;
                                    dibVar4.k = (TextUtils.equals(dibVar4.C0, charSequenceArr[i]) && py6.M(Y, Y2)) ? i : 1;
                                    ulbVar.L1.C0 = new SpannableString(ulbVar.d1.getText());
                                } else if (dibVar2.C0 == null) {
                                    dibVar3.k = i;
                                    dibVar3.C0 = new SpannableString("");
                                }
                                ekbVar.a(dibVar2);
                                i = 0;
                            }
                        }
                    } else {
                        CharSequence[] charSequenceArr3 = {ulbVar.d1.getText()};
                        ArrayList Y3 = lj7.s1(i2).m5() ? py6.d0(i2).Y(charSequenceArr3, true, true) : new ArrayList();
                        ArrayList Y4 = lj7.s1(i2).m5() ? py6.d0(i2).Y(new CharSequence[]{ulbVar.L1.C0}, true, true) : new ArrayList();
                        dib dibVar5 = ulbVar.L1;
                        dibVar5.k = (TextUtils.equals(dibVar5.C0, charSequenceArr3[0]) && py6.M(Y3, Y4)) ? false : true;
                        ulbVar.L1.C0 = new SpannableString(ulbVar.d1.getText());
                        ekbVar.a(ulbVar.L1);
                    }
                    long j6 = dlc.h(i2).n;
                    TLRPC.InputPeer inputPeer = ulbVar.L1.v0;
                    if (inputPeer != null && !(inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                        j6 = si3.m(inputPeer);
                    }
                    ulbVar.L1 = null;
                    ulbVar.w = true;
                    ulbVar.x = j6;
                    ulbVar.D2 = true;
                    ulbVar.m();
                    g0b g0bVar = new g0b(ulbVar, j6, (byte) 6);
                    llb llbVar = ulbVar.y;
                    if (llbVar != null) {
                        llbVar.b(j6, g0bVar);
                    } else {
                        g0bVar.run();
                    }
                    lj7.e1().edit().putInt("storyhint2", 2).apply();
                    break;
                }
                break;
            case 4:
                dib dibVar6 = ulbVar.L1;
                if (dibVar6 != null) {
                    dibVar6.y0 = !dibVar6.y0;
                    jlb jlbVar2 = ulbVar.Y0;
                    if (jlbVar2 != null) {
                        jlbVar2.u(dibVar6);
                    }
                    ykb ykbVar = ulbVar.w1;
                    if (ykbVar != null && ykbVar.s0 != null) {
                        while (r7 < ulbVar.w1.s0.getChildCount()) {
                            View childAt = ulbVar.w1.s0.getChildAt(r7);
                            if (childAt instanceof ka7) {
                                ((ka7) childAt).setupTheme(ulbVar.L1);
                            }
                            r7++;
                        }
                    }
                    ulbVar.o0(true);
                    break;
                }
                break;
            case 5:
            case 26:
                ulbVar.O();
                break;
            case 6:
                ulbVar.p(true);
                break;
            case 7:
                ulbVar.d = false;
                bm.N3(ulbVar.b);
                if (ulbVar.C0 != null) {
                    if (ulbVar.R1) {
                        CameraController.getInstance().stopVideoRecording(ulbVar.C0.getCameraSession(), false);
                    }
                    ulbVar.u(false);
                }
                jlb jlbVar3 = ulbVar.Y0;
                if (jlbVar3 != null) {
                    jlbVar3.set(null);
                }
                ulbVar.y();
                ulbVar.x();
                File file = ulbVar.H1;
                if (file != null && !ulbVar.w) {
                    try {
                        file.delete();
                    } catch (Exception unused) {
                    }
                }
                ulbVar.H1 = null;
                bm.g3(new dkb(ulbVar, (byte) 15), 16L);
                plb plbVar = ulbVar.G;
                if (plbVar != null) {
                    plbVar.f(false);
                }
                if (ulbVar.y2 != null) {
                    ulbVar.y2 = null;
                }
                ulbVar.m2 = null;
                ulb ulbVar2 = ulb.H2;
                if (ulbVar2 != null) {
                    ulbVar2.p(false);
                }
                ulb.H2 = null;
                tlb tlbVar2 = ulbVar.n;
                if (tlbVar2 != null) {
                    tlbVar2.setTag(R.id.bulletin_delegate_tag, null);
                }
                iib iibVar = ulbVar.m0;
                if (iibVar != null) {
                    iibVar.setTag(R.id.bulletin_delegate_tag, null);
                }
                ilb ilbVar = ulbVar.B0;
                if (ilbVar != null) {
                    ilbVar.b();
                    break;
                }
                break;
            case 8:
                ulbVar.a0(false);
                break;
            case 9:
                ulbVar.B0.setCameraThumb(ulbVar.z());
                zkb zkbVar = ulbVar.C0;
                if (zkbVar != null) {
                    zkbVar.destroy(true, null);
                    bm.E2(ulbVar.C0);
                    ilb ilbVar2 = ulbVar.B0;
                    if (ilbVar2 != null) {
                        ilbVar2.setCameraView(null);
                    }
                    ulbVar.C0 = null;
                    break;
                }
                break;
            case 10:
                ulbVar.B0.setCameraThumb(ulbVar.z());
                break;
            case 11:
                ulbVar.B0.setCameraThumb(ulbVar.z());
                break;
            case 12:
                tlb tlbVar3 = ulbVar.n;
                s83 s83Var = ulbVar.a;
                new m41(tlbVar3, s83Var).Q(R.raw.voip_invite, 36, bm.Q2(hi6.M0(2131744138, null), cyb.Rc, 0, new okb(ulbVar, (byte) 1), s83Var)).k(true);
                break;
            case 13:
                ulbVar.l0(-1, false, true);
                break;
            case 14:
                ulbVar.l0(-1, false, true);
                break;
            case 15:
                WindowManager windowManager = ulbVar.f;
                if (windowManager != null && (tlbVar = ulbVar.n) != null && tlbVar.getParent() != null) {
                    windowManager.removeView(ulbVar.n);
                    break;
                }
                break;
            case 16:
                ulbVar.d(false);
                ulbVar.n2 = null;
                break;
            case 17:
                if (ulbVar.g0 == 1) {
                    ulbVar.l0(2, false, true);
                    break;
                }
                break;
            case 18:
                qkb qkbVar = ulbVar.e1;
                if (qkbVar != null) {
                    int i5 = -(bm.M(24.0f) + ulbVar.d1.getEditTextHeight());
                    qkbVar.setTranslationY(i5 - (ulbVar.a1 != null ? r0.getContentHeight() - bm.M(5.0f) : 0));
                    break;
                }
                break;
            case 19:
                ulbVar.e(1.0f, true, new dkb(ulbVar, (byte) 26));
                break;
            case 20:
                ilb ilbVar3 = ulbVar.B0;
                if (ilbVar3 != null) {
                    ilbVar3.c.b(ulbVar.E0.E ? (q79) ulbVar.D0.d : null);
                    break;
                }
                break;
            case 21:
                ulbVar.m0(true);
                break;
            case 22:
                ulbVar.r();
                break;
            case 23:
                klb klbVar = ulbVar.d1;
                if (klbVar != null) {
                    klbVar.m();
                    break;
                }
                break;
            case 24:
                if (ulbVar.h0 == -1 && ulbVar.g0 == 1) {
                    klb klbVar2 = ulbVar.d1;
                    if (!klbVar2.p0 && !klbVar2.O1) {
                        s2c s2cVar = ulbVar.a1;
                        if (!s2cVar.Q) {
                            qkb qkbVar2 = ulbVar.e1;
                            if (qkbVar2.N) {
                                qkbVar2.d(false, true);
                                break;
                            } else {
                                ulbVar.l0(0, false, true);
                                ykb ykbVar2 = ulbVar.w1;
                                if (ykbVar2 != null) {
                                    ykbVar2.L0(2);
                                    ykbVar2.Q1 = true;
                                    ykbVar2.f0(true);
                                    ulbVar.w1.n0 = true;
                                    break;
                                }
                            }
                        } else {
                            s2cVar.Q = false;
                            if (s2cVar.F && s2cVar.h == null) {
                                s2cVar.H = true;
                                m2c m2cVar = s2cVar.a;
                                if (m2cVar != null) {
                                    m2cVar.Q(true);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 25:
                ulbVar.O1 = true;
                ulbVar.c1.setShareEnabled(false);
                et3 et3Var = ulbVar.f1;
                et3Var.getClass();
                et3Var.c(hi6.N0("VideoConvertFail"));
                break;
            case 27:
                yjb yjbVar = ulbVar.r0;
                if (yjbVar != null) {
                    yjbVar.dismiss();
                }
                ulbVar.J(2, true);
                break;
            case 28:
                if (!ulbVar.L1.b0 && ulbVar.r0 != null && (jlbVar = ulbVar.Y0) != null) {
                    jlbVar.g(new ekb(ulbVar, b3), jlbVar, ulbVar.x1, ulbVar.A1);
                }
                ulbVar.J(1, true);
                break;
            default:
                ulbVar.j0(false);
                ulbVar.f2 = null;
                break;
        }
    }
}
