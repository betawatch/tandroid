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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class jib implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bkb b;

    public /* synthetic */ jib(bkb bkbVar, byte b) {
        this.a = b;
        this.b = bkbVar;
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
        akb akbVar;
        qjb qjbVar;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 2;
        bkb bkbVar = this.b;
        switch (b) {
            case 0:
                bkbVar.q();
                break;
            case 1:
                if (bkbVar.u2 >= 0) {
                    li7.e1().edit().putFloat("frontflash_warmth", bkbVar.s.o).putFloat("frontflash_intensity", bkbVar.s.p).apply();
                }
                bkbVar.s.e(0.0f, 240L, null);
                bkbVar.F0.setSelected(false);
                break;
            case 2:
                bkbVar.getClass();
                bkbVar.e(1.0f, true, new jib(bkbVar, (byte) 5));
                bkbVar.c1.b(true, true);
                break;
            case 3:
                bkbVar.k();
                bkbVar.X1 = false;
                int i2 = bkbVar.c;
                if (bkbVar.L1 == null) {
                    bkbVar.p(true);
                    break;
                } else {
                    bkbVar.x();
                    kib kibVar = new kib(bkbVar, b2);
                    if (bkbVar.I1 == null) {
                        kgb kgbVar = bkbVar.L1;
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
                                bkbVar.I1 = arrayList;
                                if (arrayList != null) {
                                    bkbVar.J1 = new ArrayList();
                                    bkbVar.K1 = new ArrayList();
                                    for (int i3 = i; i3 < bkbVar.I1.size(); i3 = ah4.g(i3, i3, 1, bkbVar.K1)) {
                                        bkbVar.J1.add(Integer.valueOf(i3));
                                    }
                                }
                            }
                        }
                        i = 0;
                        arrayList = null;
                        bkbVar.I1 = arrayList;
                        if (arrayList != null) {
                        }
                    } else {
                        i = 0;
                    }
                    if (bkbVar.I1 != null) {
                        ArrayList arrayList2 = bkbVar.K1;
                        int size = arrayList2.size();
                        int i4 = i;
                        while (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            Integer num = (Integer) obj;
                            if (bkbVar.J1.contains(num)) {
                                kgb kgbVar2 = (kgb) bkbVar.I1.get(num.intValue());
                                kgb kgbVar3 = bkbVar.L1;
                                if (kgbVar3 == kgbVar2) {
                                    CharSequence[] charSequenceArr = new CharSequence[1];
                                    charSequenceArr[i] = bkbVar.d1.getText();
                                    ArrayList Y = li7.s1(i2).m5() ? rx6.d0(i2).Y(charSequenceArr, true, true) : new ArrayList();
                                    CharSequence[] charSequenceArr2 = new CharSequence[1];
                                    charSequenceArr2[i] = bkbVar.L1.C0;
                                    ArrayList Y2 = li7.s1(i2).m5() ? rx6.d0(i2).Y(charSequenceArr2, true, true) : new ArrayList();
                                    kgb kgbVar4 = bkbVar.L1;
                                    kgbVar4.k = (TextUtils.equals(kgbVar4.C0, charSequenceArr[i]) && rx6.M(Y, Y2)) ? i : 1;
                                    bkbVar.L1.C0 = new SpannableString(bkbVar.d1.getText());
                                } else if (kgbVar2.C0 == null) {
                                    kgbVar3.k = i;
                                    kgbVar3.C0 = new SpannableString("");
                                }
                                kibVar.a(kgbVar2);
                                i = 0;
                            }
                        }
                    } else {
                        CharSequence[] charSequenceArr3 = {bkbVar.d1.getText()};
                        ArrayList Y3 = li7.s1(i2).m5() ? rx6.d0(i2).Y(charSequenceArr3, true, true) : new ArrayList();
                        ArrayList Y4 = li7.s1(i2).m5() ? rx6.d0(i2).Y(new CharSequence[]{bkbVar.L1.C0}, true, true) : new ArrayList();
                        kgb kgbVar5 = bkbVar.L1;
                        kgbVar5.k = (TextUtils.equals(kgbVar5.C0, charSequenceArr3[0]) && rx6.M(Y3, Y4)) ? false : true;
                        bkbVar.L1.C0 = new SpannableString(bkbVar.d1.getText());
                        kibVar.a(bkbVar.L1);
                    }
                    long j6 = djc.h(i2).n;
                    TLRPC.InputPeer inputPeer = bkbVar.L1.v0;
                    if (inputPeer != null && !(inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                        j6 = fi3.m(inputPeer);
                    }
                    bkbVar.L1 = null;
                    bkbVar.w = true;
                    bkbVar.x = j6;
                    bkbVar.D2 = true;
                    bkbVar.m();
                    tya tyaVar = new tya(bkbVar, j6, (byte) 6);
                    sjb sjbVar = bkbVar.y;
                    if (sjbVar != null) {
                        sjbVar.b(j6, tyaVar);
                    } else {
                        tyaVar.run();
                    }
                    li7.e1().edit().putInt("storyhint2", 2).apply();
                    break;
                }
                break;
            case 4:
                kgb kgbVar6 = bkbVar.L1;
                if (kgbVar6 != null) {
                    kgbVar6.y0 = !kgbVar6.y0;
                    qjb qjbVar2 = bkbVar.Y0;
                    if (qjbVar2 != null) {
                        qjbVar2.u(kgbVar6);
                    }
                    fjb fjbVar = bkbVar.w1;
                    if (fjbVar != null && fjbVar.r0 != null) {
                        while (r7 < bkbVar.w1.r0.getChildCount()) {
                            View childAt = bkbVar.w1.r0.getChildAt(r7);
                            if (childAt instanceof m97) {
                                ((m97) childAt).setupTheme(bkbVar.L1);
                            }
                            r7++;
                        }
                    }
                    bkbVar.o0(true);
                    break;
                }
                break;
            case 5:
            case 26:
                bkbVar.O();
                break;
            case 6:
                bkbVar.p(true);
                break;
            case 7:
                bkbVar.d = false;
                am.N3(bkbVar.b);
                if (bkbVar.C0 != null) {
                    if (bkbVar.R1) {
                        CameraController.getInstance().stopVideoRecording(bkbVar.C0.getCameraSession(), false);
                    }
                    bkbVar.u(false);
                }
                qjb qjbVar3 = bkbVar.Y0;
                if (qjbVar3 != null) {
                    qjbVar3.set(null);
                }
                bkbVar.y();
                bkbVar.x();
                File file = bkbVar.H1;
                if (file != null && !bkbVar.w) {
                    try {
                        file.delete();
                    } catch (Exception unused) {
                    }
                }
                bkbVar.H1 = null;
                am.g3(new jib(bkbVar, (byte) 15), 16L);
                wjb wjbVar = bkbVar.G;
                if (wjbVar != null) {
                    wjbVar.f(false);
                }
                if (bkbVar.y2 != null) {
                    bkbVar.y2 = null;
                }
                bkbVar.m2 = null;
                bkb bkbVar2 = bkb.H2;
                if (bkbVar2 != null) {
                    bkbVar2.p(false);
                }
                bkb.H2 = null;
                akb akbVar2 = bkbVar.n;
                if (akbVar2 != null) {
                    akbVar2.setTag(R.id.bulletin_delegate_tag, null);
                }
                pgb pgbVar = bkbVar.m0;
                if (pgbVar != null) {
                    pgbVar.setTag(R.id.bulletin_delegate_tag, null);
                }
                pjb pjbVar = bkbVar.B0;
                if (pjbVar != null) {
                    pjbVar.b();
                    break;
                }
                break;
            case 8:
                bkbVar.a0(false);
                break;
            case 9:
                bkbVar.B0.setCameraThumb(bkbVar.z());
                gjb gjbVar = bkbVar.C0;
                if (gjbVar != null) {
                    gjbVar.destroy(true, null);
                    am.E2(bkbVar.C0);
                    pjb pjbVar2 = bkbVar.B0;
                    if (pjbVar2 != null) {
                        pjbVar2.setCameraView(null);
                    }
                    bkbVar.C0 = null;
                    break;
                }
                break;
            case 10:
                bkbVar.B0.setCameraThumb(bkbVar.z());
                break;
            case 11:
                bkbVar.B0.setCameraThumb(bkbVar.z());
                break;
            case 12:
                akb akbVar3 = bkbVar.n;
                e83 e83Var = bkbVar.a;
                new m41(akbVar3, e83Var).Q(R.raw.voip_invite, 36, am.Q2(jh6.M0(2131744154, null), jwb.Xc, 0, new vib(bkbVar, (byte) 1), e83Var)).k(true);
                break;
            case 13:
                bkbVar.l0(-1, false, true);
                break;
            case 14:
                bkbVar.l0(-1, false, true);
                break;
            case 15:
                WindowManager windowManager = bkbVar.f;
                if (windowManager != null && (akbVar = bkbVar.n) != null && akbVar.getParent() != null) {
                    windowManager.removeView(bkbVar.n);
                    break;
                }
                break;
            case 16:
                bkbVar.d(false);
                bkbVar.n2 = null;
                break;
            case 17:
                if (bkbVar.g0 == 1) {
                    bkbVar.l0(2, false, true);
                    break;
                }
                break;
            case 18:
                xib xibVar = bkbVar.e1;
                if (xibVar != null) {
                    int i5 = -(am.M(24.0f) + bkbVar.d1.getEditTextHeight());
                    xibVar.setTranslationY(i5 - (bkbVar.a1 != null ? r0.getContentHeight() - am.M(5.0f) : 0));
                    break;
                }
                break;
            case 19:
                bkbVar.e(1.0f, true, new jib(bkbVar, (byte) 26));
                break;
            case 20:
                pjb pjbVar3 = bkbVar.B0;
                if (pjbVar3 != null) {
                    pjbVar3.c.b(bkbVar.E0.E ? (m69) bkbVar.D0.e : null);
                    break;
                }
                break;
            case 21:
                bkbVar.m0(true);
                break;
            case 22:
                bkbVar.r();
                break;
            case 23:
                rjb rjbVar = bkbVar.d1;
                if (rjbVar != null) {
                    rjbVar.m();
                    break;
                }
                break;
            case 24:
                if (bkbVar.h0 == -1 && bkbVar.g0 == 1) {
                    rjb rjbVar2 = bkbVar.d1;
                    if (!rjbVar2.p0 && !rjbVar2.O1) {
                        t0c t0cVar = bkbVar.a1;
                        if (!t0cVar.Q) {
                            xib xibVar2 = bkbVar.e1;
                            if (xibVar2.N) {
                                xibVar2.d(false, true);
                                break;
                            } else {
                                bkbVar.l0(0, false, true);
                                fjb fjbVar2 = bkbVar.w1;
                                if (fjbVar2 != null) {
                                    fjbVar2.L0(2);
                                    fjbVar2.P1 = true;
                                    fjbVar2.f0(true);
                                    bkbVar.w1.m0 = true;
                                    break;
                                }
                            }
                        } else {
                            t0cVar.Q = false;
                            if (t0cVar.F && t0cVar.h == null) {
                                t0cVar.H = true;
                                n0c n0cVar = t0cVar.a;
                                if (n0cVar != null) {
                                    n0cVar.c1(true);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 25:
                bkbVar.O1 = true;
                bkbVar.c1.setShareEnabled(false);
                os3 os3Var = bkbVar.f1;
                os3Var.getClass();
                os3Var.c(jh6.N0("VideoConvertFail"));
                break;
            case 27:
                eib eibVar = bkbVar.r0;
                if (eibVar != null) {
                    eibVar.dismiss();
                }
                bkbVar.J(2, true);
                break;
            case 28:
                if (!bkbVar.L1.b0 && bkbVar.r0 != null && (qjbVar = bkbVar.Y0) != null) {
                    qjbVar.g(new kib(bkbVar, b3), qjbVar, bkbVar.x1, bkbVar.A1);
                }
                bkbVar.J(1, true);
                break;
            default:
                bkbVar.j0(false);
                bkbVar.f2 = null;
                break;
        }
    }
}
