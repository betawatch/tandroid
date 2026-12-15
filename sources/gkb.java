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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gkb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xlb b;

    public /* synthetic */ gkb(xlb xlbVar, byte b) {
        this.a = b;
        this.b = xlbVar;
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
        wlb wlbVar;
        mlb mlbVar;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 2;
        xlb xlbVar = this.b;
        switch (b) {
            case 0:
                xlbVar.q();
                break;
            case 1:
                if (xlbVar.u2 >= 0) {
                    mj7.e1().edit().putFloat("frontflash_warmth", xlbVar.s.o).putFloat("frontflash_intensity", xlbVar.s.p).apply();
                }
                xlbVar.s.e(0.0f, 240L, null);
                xlbVar.F0.setSelected(false);
                break;
            case 2:
                xlbVar.getClass();
                xlbVar.e(1.0f, true, new gkb(xlbVar, (byte) 5));
                xlbVar.c1.b(true, true);
                break;
            case 3:
                xlbVar.k();
                xlbVar.X1 = false;
                int i2 = xlbVar.c;
                if (xlbVar.L1 == null) {
                    xlbVar.p(true);
                    break;
                } else {
                    xlbVar.x();
                    hkb hkbVar = new hkb(xlbVar, b2);
                    if (xlbVar.I1 == null) {
                        gib gibVar = xlbVar.L1;
                        if (gibVar.K && !gibVar.v() && !gibVar.g) {
                            long j = gibVar.h0;
                            if (j > 0 && !gibVar.n) {
                                long j2 = (long) ((gibVar.a0 - gibVar.Z) * j);
                                if (j2 < 68999) {
                                    arrayList = null;
                                } else {
                                    arrayList = new ArrayList();
                                    gibVar.a0 = (59000.0f / gibVar.h0) + gibVar.Z;
                                    arrayList.add(gibVar);
                                    long j3 = 59000;
                                    long j4 = 59000;
                                    while (j4 < j2) {
                                        if (Math.min(j3, j2 - j4) >= 1000) {
                                            long j5 = j3;
                                            gib g = gibVar.g();
                                            float f = gibVar.Z;
                                            float f2 = gibVar.h0;
                                            g.Z = (j4 / f2) + f;
                                            g.a0 = ((r5 + j4) / f2) + gibVar.Z;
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
                                xlbVar.I1 = arrayList;
                                if (arrayList != null) {
                                    xlbVar.J1 = new ArrayList();
                                    xlbVar.K1 = new ArrayList();
                                    for (int i3 = i; i3 < xlbVar.I1.size(); i3 = jo4.g(i3, i3, 1, xlbVar.K1)) {
                                        xlbVar.J1.add(Integer.valueOf(i3));
                                    }
                                }
                            }
                        }
                        i = 0;
                        arrayList = null;
                        xlbVar.I1 = arrayList;
                        if (arrayList != null) {
                        }
                    } else {
                        i = 0;
                    }
                    if (xlbVar.I1 != null) {
                        ArrayList arrayList2 = xlbVar.K1;
                        int size = arrayList2.size();
                        int i4 = i;
                        while (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            Integer num = (Integer) obj;
                            if (xlbVar.J1.contains(num)) {
                                gib gibVar2 = (gib) xlbVar.I1.get(num.intValue());
                                gib gibVar3 = xlbVar.L1;
                                if (gibVar3 == gibVar2) {
                                    CharSequence[] charSequenceArr = new CharSequence[1];
                                    charSequenceArr[i] = xlbVar.d1.getText();
                                    ArrayList Y = mj7.s1(i2).m5() ? qy6.d0(i2).Y(charSequenceArr, true, true) : new ArrayList();
                                    CharSequence[] charSequenceArr2 = new CharSequence[1];
                                    charSequenceArr2[i] = xlbVar.L1.C0;
                                    ArrayList Y2 = mj7.s1(i2).m5() ? qy6.d0(i2).Y(charSequenceArr2, true, true) : new ArrayList();
                                    gib gibVar4 = xlbVar.L1;
                                    gibVar4.k = (TextUtils.equals(gibVar4.C0, charSequenceArr[i]) && qy6.M(Y, Y2)) ? i : 1;
                                    xlbVar.L1.C0 = new SpannableString(xlbVar.d1.getText());
                                } else if (gibVar2.C0 == null) {
                                    gibVar3.k = i;
                                    gibVar3.C0 = new SpannableString("");
                                }
                                hkbVar.a(gibVar2);
                                i = 0;
                            }
                        }
                    } else {
                        CharSequence[] charSequenceArr3 = {xlbVar.d1.getText()};
                        ArrayList Y3 = mj7.s1(i2).m5() ? qy6.d0(i2).Y(charSequenceArr3, true, true) : new ArrayList();
                        ArrayList Y4 = mj7.s1(i2).m5() ? qy6.d0(i2).Y(new CharSequence[]{xlbVar.L1.C0}, true, true) : new ArrayList();
                        gib gibVar5 = xlbVar.L1;
                        gibVar5.k = (TextUtils.equals(gibVar5.C0, charSequenceArr3[0]) && qy6.M(Y3, Y4)) ? false : true;
                        xlbVar.L1.C0 = new SpannableString(xlbVar.d1.getText());
                        hkbVar.a(xlbVar.L1);
                    }
                    long j6 = glc.h(i2).n;
                    TLRPC.InputPeer inputPeer = xlbVar.L1.v0;
                    if (inputPeer != null && !(inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                        j6 = si3.m(inputPeer);
                    }
                    xlbVar.L1 = null;
                    xlbVar.w = true;
                    xlbVar.x = j6;
                    xlbVar.D2 = true;
                    xlbVar.m();
                    h0b h0bVar = new h0b(xlbVar, j6, (byte) 6);
                    olb olbVar = xlbVar.y;
                    if (olbVar != null) {
                        olbVar.b(j6, h0bVar);
                    } else {
                        h0bVar.run();
                    }
                    mj7.e1().edit().putInt("storyhint2", 2).apply();
                    break;
                }
                break;
            case 4:
                gib gibVar6 = xlbVar.L1;
                if (gibVar6 != null) {
                    gibVar6.y0 = !gibVar6.y0;
                    mlb mlbVar2 = xlbVar.Y0;
                    if (mlbVar2 != null) {
                        mlbVar2.u(gibVar6);
                    }
                    blb blbVar = xlbVar.w1;
                    if (blbVar != null && blbVar.s0 != null) {
                        while (r7 < xlbVar.w1.s0.getChildCount()) {
                            View childAt = xlbVar.w1.s0.getChildAt(r7);
                            if (childAt instanceof la7) {
                                ((la7) childAt).setupTheme(xlbVar.L1);
                            }
                            r7++;
                        }
                    }
                    xlbVar.o0(true);
                    break;
                }
                break;
            case 5:
            case 26:
                xlbVar.O();
                break;
            case 6:
                xlbVar.p(true);
                break;
            case 7:
                xlbVar.d = false;
                bm.N3(xlbVar.b);
                if (xlbVar.C0 != null) {
                    if (xlbVar.R1) {
                        CameraController.getInstance().stopVideoRecording(xlbVar.C0.getCameraSession(), false);
                    }
                    xlbVar.u(false);
                }
                mlb mlbVar3 = xlbVar.Y0;
                if (mlbVar3 != null) {
                    mlbVar3.set(null);
                }
                xlbVar.y();
                xlbVar.x();
                File file = xlbVar.H1;
                if (file != null && !xlbVar.w) {
                    try {
                        file.delete();
                    } catch (Exception unused) {
                    }
                }
                xlbVar.H1 = null;
                bm.g3(new gkb(xlbVar, (byte) 15), 16L);
                slb slbVar = xlbVar.G;
                if (slbVar != null) {
                    slbVar.f(false);
                }
                if (xlbVar.y2 != null) {
                    xlbVar.y2 = null;
                }
                xlbVar.m2 = null;
                xlb xlbVar2 = xlb.H2;
                if (xlbVar2 != null) {
                    xlbVar2.p(false);
                }
                xlb.H2 = null;
                wlb wlbVar2 = xlbVar.n;
                if (wlbVar2 != null) {
                    wlbVar2.setTag(R.id.bulletin_delegate_tag, null);
                }
                lib libVar = xlbVar.m0;
                if (libVar != null) {
                    libVar.setTag(R.id.bulletin_delegate_tag, null);
                }
                llb llbVar = xlbVar.B0;
                if (llbVar != null) {
                    llbVar.b();
                    break;
                }
                break;
            case 8:
                xlbVar.a0(false);
                break;
            case 9:
                xlbVar.B0.setCameraThumb(xlbVar.z());
                clb clbVar = xlbVar.C0;
                if (clbVar != null) {
                    clbVar.destroy(true, null);
                    bm.E2(xlbVar.C0);
                    llb llbVar2 = xlbVar.B0;
                    if (llbVar2 != null) {
                        llbVar2.setCameraView(null);
                    }
                    xlbVar.C0 = null;
                    break;
                }
                break;
            case 10:
                xlbVar.B0.setCameraThumb(xlbVar.z());
                break;
            case 11:
                xlbVar.B0.setCameraThumb(xlbVar.z());
                break;
            case 12:
                wlb wlbVar3 = xlbVar.n;
                s83 s83Var = xlbVar.a;
                new m41(wlbVar3, s83Var).Q(R.raw.voip_invite, 36, bm.Q2(ii6.M0(2131744138, null), eyb.Rc, 0, new rkb(xlbVar, (byte) 1), s83Var)).k(true);
                break;
            case 13:
                xlbVar.l0(-1, false, true);
                break;
            case 14:
                xlbVar.l0(-1, false, true);
                break;
            case 15:
                WindowManager windowManager = xlbVar.f;
                if (windowManager != null && (wlbVar = xlbVar.n) != null && wlbVar.getParent() != null) {
                    windowManager.removeView(xlbVar.n);
                    break;
                }
                break;
            case 16:
                xlbVar.d(false);
                xlbVar.n2 = null;
                break;
            case 17:
                if (xlbVar.g0 == 1) {
                    xlbVar.l0(2, false, true);
                    break;
                }
                break;
            case 18:
                tkb tkbVar = xlbVar.e1;
                if (tkbVar != null) {
                    int i5 = -(bm.M(24.0f) + xlbVar.d1.getEditTextHeight());
                    tkbVar.setTranslationY(i5 - (xlbVar.a1 != null ? r0.getContentHeight() - bm.M(5.0f) : 0));
                    break;
                }
                break;
            case 19:
                xlbVar.e(1.0f, true, new gkb(xlbVar, (byte) 26));
                break;
            case 20:
                llb llbVar3 = xlbVar.B0;
                if (llbVar3 != null) {
                    llbVar3.c.b(xlbVar.E0.E ? (r79) xlbVar.D0.d : null);
                    break;
                }
                break;
            case 21:
                xlbVar.m0(true);
                break;
            case 22:
                xlbVar.r();
                break;
            case 23:
                nlb nlbVar = xlbVar.d1;
                if (nlbVar != null) {
                    nlbVar.m();
                    break;
                }
                break;
            case 24:
                if (xlbVar.h0 == -1 && xlbVar.g0 == 1) {
                    nlb nlbVar2 = xlbVar.d1;
                    if (!nlbVar2.p0 && !nlbVar2.O1) {
                        u2c u2cVar = xlbVar.a1;
                        if (!u2cVar.Q) {
                            tkb tkbVar2 = xlbVar.e1;
                            if (tkbVar2.N) {
                                tkbVar2.d(false, true);
                                break;
                            } else {
                                xlbVar.l0(0, false, true);
                                blb blbVar2 = xlbVar.w1;
                                if (blbVar2 != null) {
                                    blbVar2.L0(2);
                                    blbVar2.Q1 = true;
                                    blbVar2.f0(true);
                                    xlbVar.w1.n0 = true;
                                    break;
                                }
                            }
                        } else {
                            u2cVar.Q = false;
                            if (u2cVar.F && u2cVar.h == null) {
                                u2cVar.H = true;
                                o2c o2cVar = u2cVar.a;
                                if (o2cVar != null) {
                                    o2cVar.Q(true);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 25:
                xlbVar.O1 = true;
                xlbVar.c1.setShareEnabled(false);
                ft3 ft3Var = xlbVar.f1;
                ft3Var.getClass();
                ft3Var.c(ii6.N0("VideoConvertFail"));
                break;
            case 27:
                bkb bkbVar = xlbVar.r0;
                if (bkbVar != null) {
                    bkbVar.dismiss();
                }
                xlbVar.J(2, true);
                break;
            case 28:
                if (!xlbVar.L1.b0 && xlbVar.r0 != null && (mlbVar = xlbVar.Y0) != null) {
                    mlbVar.g(new hkb(xlbVar, b3), mlbVar, xlbVar.x1, xlbVar.A1);
                }
                xlbVar.J(1, true);
                break;
            default:
                xlbVar.j0(false);
                xlbVar.f2 = null;
                break;
        }
    }
}
