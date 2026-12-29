// default package

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class bkb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rlb b;

    public /* synthetic */ bkb(rlb rlbVar, byte b) {
        this.a = b;
        this.b = rlbVar;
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
        qlb qlbVar;
        hlb hlbVar;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 2;
        rlb rlbVar = this.b;
        switch (b) {
            case 0:
            case 15:
                rlbVar.q();
                break;
            case 1:
                if (rlbVar.x2 >= 0) {
                    mk7.g1().edit().putFloat("frontflash_warmth", rlbVar.s.o).putFloat("frontflash_intensity", rlbVar.s.p).apply();
                }
                rlbVar.s.e(0.0f, 240L, null);
                rlbVar.I0.setSelected(false);
                break;
            case 2:
                rlbVar.getClass();
                rlbVar.e(1.0f, true, new bkb(rlbVar, (byte) 5));
                rlbVar.f1.b(true, true);
                break;
            case 3:
                rlbVar.k();
                rlbVar.a2 = false;
                int i2 = rlbVar.c;
                if (rlbVar.O1 == null) {
                    rlbVar.p(true);
                    break;
                } else {
                    rlbVar.x();
                    dkb dkbVar = new dkb(rlbVar, b2);
                    if (rlbVar.L1 == null) {
                        fib fibVar = rlbVar.O1;
                        if (fibVar.K && !fibVar.v() && !fibVar.g) {
                            long j = fibVar.h0;
                            if (j > 0 && !fibVar.n) {
                                long j2 = (long) ((fibVar.a0 - fibVar.Z) * j);
                                if (j2 < 68999) {
                                    arrayList = null;
                                } else {
                                    arrayList = new ArrayList();
                                    fibVar.a0 = (59000.0f / fibVar.h0) + fibVar.Z;
                                    arrayList.add(fibVar);
                                    long j3 = 59000;
                                    long j4 = 59000;
                                    while (j4 < j2) {
                                        if (Math.min(j3, j2 - j4) >= 1000) {
                                            long j5 = j3;
                                            fib g = fibVar.g();
                                            float f = fibVar.Z;
                                            float f2 = fibVar.h0;
                                            g.Z = (j4 / f2) + f;
                                            g.a0 = ((r5 + j4) / f2) + fibVar.Z;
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
                                rlbVar.L1 = arrayList;
                                if (arrayList != null) {
                                    rlbVar.M1 = new ArrayList();
                                    rlbVar.N1 = new ArrayList();
                                    for (int i3 = i; i3 < rlbVar.L1.size(); i3 = zt6.g(i3, i3, 1, rlbVar.N1)) {
                                        rlbVar.M1.add(Integer.valueOf(i3));
                                    }
                                }
                            }
                        }
                        i = 0;
                        arrayList = null;
                        rlbVar.L1 = arrayList;
                        if (arrayList != null) {
                        }
                    } else {
                        i = 0;
                    }
                    if (rlbVar.L1 != null) {
                        ArrayList arrayList2 = rlbVar.N1;
                        int size = arrayList2.size();
                        int i4 = i;
                        while (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            Integer num = (Integer) obj;
                            if (rlbVar.M1.contains(num)) {
                                fib fibVar2 = (fib) rlbVar.L1.get(num.intValue());
                                fib fibVar3 = rlbVar.O1;
                                if (fibVar3 == fibVar2) {
                                    CharSequence[] charSequenceArr = new CharSequence[1];
                                    charSequenceArr[i] = rlbVar.g1.getText();
                                    ArrayList Z = mk7.w1(i2).q5() ? zz6.e0(i2).Z(charSequenceArr, true, true) : new ArrayList();
                                    CharSequence[] charSequenceArr2 = new CharSequence[1];
                                    charSequenceArr2[i] = rlbVar.O1.C0;
                                    ArrayList Z2 = mk7.w1(i2).q5() ? zz6.e0(i2).Z(charSequenceArr2, true, true) : new ArrayList();
                                    fib fibVar4 = rlbVar.O1;
                                    fibVar4.k = (TextUtils.equals(fibVar4.C0, charSequenceArr[i]) && zz6.N(Z, Z2)) ? i : 1;
                                    rlbVar.O1.C0 = new SpannableString(rlbVar.g1.getText());
                                } else if (fibVar2.C0 == null) {
                                    fibVar3.k = i;
                                    fibVar3.C0 = new SpannableString("");
                                }
                                dkbVar.a(fibVar2);
                                i = 0;
                            }
                        }
                    } else {
                        CharSequence[] charSequenceArr3 = {rlbVar.g1.getText()};
                        ArrayList Z3 = mk7.w1(i2).q5() ? zz6.e0(i2).Z(charSequenceArr3, true, true) : new ArrayList();
                        ArrayList Z4 = mk7.w1(i2).q5() ? zz6.e0(i2).Z(new CharSequence[]{rlbVar.O1.C0}, true, true) : new ArrayList();
                        fib fibVar5 = rlbVar.O1;
                        fibVar5.k = (TextUtils.equals(fibVar5.C0, charSequenceArr3[0]) && zz6.N(Z3, Z4)) ? false : true;
                        rlbVar.O1.C0 = new SpannableString(rlbVar.g1.getText());
                        dkbVar.a(rlbVar.O1);
                    }
                    long j6 = t9f.h(i2).n;
                    g8c g8cVar = rlbVar.O1.v0;
                    if (g8cVar != null && !(g8cVar instanceof p8c)) {
                        j6 = gj3.m(g8cVar);
                    }
                    rlbVar.O1 = null;
                    rlbVar.w = true;
                    rlbVar.x = j6;
                    rlbVar.G2 = true;
                    rlbVar.m();
                    xy9 xy9Var = new xy9(rlbVar, j6, (byte) 10);
                    jlb jlbVar = rlbVar.y;
                    if (jlbVar != null) {
                        jlbVar.b(j6, xy9Var);
                    } else {
                        xy9Var.run();
                    }
                    mk7.g1().edit().putInt("storyhint2", 2).apply();
                    break;
                }
                break;
            case 4:
                fib fibVar6 = rlbVar.O1;
                if (fibVar6 != null) {
                    fibVar6.y0 = !fibVar6.y0;
                    hlb hlbVar2 = rlbVar.b1;
                    if (hlbVar2 != null) {
                        hlbVar2.u(fibVar6);
                    }
                    wkb wkbVar = rlbVar.z1;
                    if (wkbVar != null && wkbVar.v0 != null) {
                        while (r7 < rlbVar.z1.v0.getChildCount()) {
                            View childAt = rlbVar.z1.v0.getChildAt(r7);
                            if (childAt instanceof nb7) {
                                ((nb7) childAt).setupTheme(rlbVar.O1);
                            }
                            r7++;
                        }
                    }
                    rlbVar.o0(true);
                    break;
                }
                break;
            case 5:
            case 27:
                rlbVar.O();
                break;
            case 6:
                rlbVar.p(true);
                break;
            case 7:
                rlbVar.d = false;
                nm.P3(rlbVar.b);
                if (rlbVar.F0 != null) {
                    if (rlbVar.U1) {
                        CameraController.getInstance().stopVideoRecording(rlbVar.F0.getCameraSession(), false);
                    }
                    rlbVar.u(false);
                }
                hlb hlbVar3 = rlbVar.b1;
                if (hlbVar3 != null) {
                    hlbVar3.set(null);
                }
                rlbVar.y();
                rlbVar.x();
                File file = rlbVar.K1;
                if (file != null && !rlbVar.w) {
                    try {
                        file.delete();
                    } catch (Exception unused) {
                    }
                }
                rlbVar.K1 = null;
                nm.i3(new bkb(rlbVar, (byte) 16), 16L);
                nlb nlbVar = rlbVar.J;
                if (nlbVar != null) {
                    nlbVar.f(false);
                }
                if (rlbVar.B2 != null) {
                    rlbVar.B2 = null;
                }
                rlbVar.p2 = null;
                rlb rlbVar2 = rlb.K2;
                if (rlbVar2 != null) {
                    rlbVar2.p(false);
                }
                rlb.K2 = null;
                qlb qlbVar2 = rlbVar.n;
                if (qlbVar2 != null) {
                    qlbVar2.setTag(R.id.bulletin_delegate_tag, null);
                }
                c3b c3bVar = rlbVar.p0;
                if (c3bVar != null) {
                    c3bVar.setTag(R.id.bulletin_delegate_tag, null);
                }
                glb glbVar = rlbVar.E0;
                if (glbVar != null) {
                    glbVar.b();
                    break;
                }
                break;
            case 8:
                rlbVar.a0(false);
                break;
            case 9:
                rlbVar.E0.setCameraThumb(rlbVar.z());
                xkb xkbVar = rlbVar.F0;
                if (xkbVar != null) {
                    xkbVar.destroy(true, null);
                    nm.F2(rlbVar.F0);
                    glb glbVar2 = rlbVar.E0;
                    if (glbVar2 != null) {
                        glbVar2.setCameraView(null);
                    }
                    rlbVar.F0 = null;
                    break;
                }
                break;
            case 10:
                rlbVar.E0.setCameraThumb(rlbVar.z());
                break;
            case 11:
                rlbVar.E0.setCameraThumb(rlbVar.z());
                break;
            case 12:
                qlb qlbVar3 = rlbVar.n;
                y73 y73Var = rlbVar.a;
                new v41(qlbVar3, y73Var).Q(R.raw.voip_invite, 36, nm.S2(fj6.M0(2131743997, null), yle.Rc, 0, new mkb(rlbVar, (byte) 2), y73Var)).k(true);
                break;
            case 13:
                rlbVar.l0(-1, false, true);
                break;
            case 14:
                rlbVar.l0(-1, false, true);
                break;
            case 16:
                WindowManager windowManager = rlbVar.f;
                if (windowManager != null && (qlbVar = rlbVar.n) != null && qlbVar.getParent() != null) {
                    windowManager.removeView(rlbVar.n);
                    break;
                }
                break;
            case 17:
                rlbVar.d(false);
                rlbVar.q2 = null;
                break;
            case 18:
                if (rlbVar.j0 == 1) {
                    rlbVar.l0(2, false, true);
                    break;
                }
                break;
            case 19:
                okb okbVar = rlbVar.h1;
                if (okbVar != null) {
                    int i5 = -(nm.M(24.0f) + rlbVar.g1.getEditTextHeight());
                    okbVar.setTranslationY(i5 - (rlbVar.d1 != null ? r0.getContentHeight() - nm.M(5.0f) : 0));
                    break;
                }
                break;
            case 20:
                rlbVar.e(1.0f, true, new bkb(rlbVar, (byte) 27));
                break;
            case 21:
                glb glbVar3 = rlbVar.E0;
                if (glbVar3 != null) {
                    glbVar3.c.b(rlbVar.H0.H ? (u89) rlbVar.G0.d : null);
                    break;
                }
                break;
            case 22:
                rlbVar.m0(true);
                break;
            case 23:
                rlbVar.r();
                break;
            case 24:
                ilb ilbVar = rlbVar.g1;
                if (ilbVar != null) {
                    ilbVar.m();
                    break;
                }
                break;
            case 25:
                if (rlbVar.k0 == -1 && rlbVar.j0 == 1) {
                    ilb ilbVar2 = rlbVar.g1;
                    if (!ilbVar2.s0 && !ilbVar2.R1) {
                        rqe rqeVar = rlbVar.d1;
                        if (!rqeVar.T) {
                            okb okbVar2 = rlbVar.h1;
                            if (okbVar2.Q) {
                                okbVar2.d(false, true);
                                break;
                            } else {
                                rlbVar.l0(0, false, true);
                                wkb wkbVar2 = rlbVar.z1;
                                if (wkbVar2 != null) {
                                    wkbVar2.L0(2);
                                    wkbVar2.V1 = true;
                                    wkbVar2.f0(true);
                                    rlbVar.z1.q0 = true;
                                    break;
                                }
                            }
                        } else {
                            rqeVar.T = false;
                            if (rqeVar.I && rqeVar.h == null) {
                                rqeVar.K = true;
                                kqe kqeVar = rqeVar.a;
                                if (kqeVar != null) {
                                    kqeVar.W(true);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 26:
                rlbVar.R1 = true;
                rlbVar.f1.setShareEnabled(false);
                vt3 vt3Var = rlbVar.i1;
                vt3Var.getClass();
                vt3Var.c(fj6.N0("VideoConvertFail"));
                break;
            case 28:
                xjb xjbVar = rlbVar.u0;
                if (xjbVar != null) {
                    xjbVar.dismiss();
                }
                rlbVar.J(2, true);
                break;
            default:
                if (!rlbVar.O1.b0 && rlbVar.u0 != null && (hlbVar = rlbVar.b1) != null) {
                    hlbVar.g(new dkb(rlbVar, b3), hlbVar, rlbVar.A1, rlbVar.D1);
                }
                rlbVar.J(1, true);
                break;
        }
    }
}
