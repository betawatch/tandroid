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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bdb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ seb b;

    public /* synthetic */ bdb(seb sebVar, byte b) {
        this.a = b;
        this.b = sebVar;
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
        reb rebVar;
        heb hebVar;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 2;
        seb sebVar = this.b;
        switch (b) {
            case 0:
            case 15:
                sebVar.q();
                break;
            case 1:
                if (sebVar.u2 >= 0) {
                    ye7.f1().edit().putFloat("frontflash_warmth", sebVar.s.o).putFloat("frontflash_intensity", sebVar.s.p).apply();
                }
                sebVar.s.e(0.0f, 240L, null);
                sebVar.F0.setSelected(false);
                break;
            case 2:
                sebVar.getClass();
                sebVar.e(1.0f, true, new bdb(sebVar, (byte) 5));
                sebVar.c1.b(true, true);
                break;
            case 3:
                sebVar.k();
                sebVar.X1 = false;
                int i2 = sebVar.c;
                if (sebVar.L1 == null) {
                    sebVar.p(true);
                    break;
                } else {
                    sebVar.x();
                    ddb ddbVar = new ddb(sebVar, b2);
                    if (sebVar.I1 == null) {
                        zab zabVar = sebVar.L1;
                        if (zabVar.K && !zabVar.v() && !zabVar.g) {
                            long j = zabVar.h0;
                            if (j > 0 && !zabVar.n) {
                                long j2 = (long) ((zabVar.a0 - zabVar.Z) * j);
                                if (j2 < 68999) {
                                    arrayList = null;
                                } else {
                                    arrayList = new ArrayList();
                                    zabVar.a0 = (59000.0f / zabVar.h0) + zabVar.Z;
                                    arrayList.add(zabVar);
                                    long j3 = 59000;
                                    long j4 = 59000;
                                    while (j4 < j2) {
                                        if (Math.min(j3, j2 - j4) >= 1000) {
                                            long j5 = j3;
                                            zab g = zabVar.g();
                                            float f = zabVar.Z;
                                            float f2 = zabVar.h0;
                                            g.Z = (j4 / f2) + f;
                                            g.a0 = ((r5 + j4) / f2) + zabVar.Z;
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
                                sebVar.I1 = arrayList;
                                if (arrayList != null) {
                                    sebVar.J1 = new ArrayList();
                                    sebVar.K1 = new ArrayList();
                                    for (int i3 = i; i3 < sebVar.I1.size(); i3 = te4.g(i3, i3, 1, sebVar.K1)) {
                                        sebVar.J1.add(Integer.valueOf(i3));
                                    }
                                }
                            }
                        }
                        i = 0;
                        arrayList = null;
                        sebVar.I1 = arrayList;
                        if (arrayList != null) {
                        }
                    } else {
                        i = 0;
                    }
                    if (sebVar.I1 != null) {
                        ArrayList arrayList2 = sebVar.K1;
                        int size = arrayList2.size();
                        int i4 = i;
                        while (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            Integer num = (Integer) obj;
                            if (sebVar.J1.contains(num)) {
                                zab zabVar2 = (zab) sebVar.I1.get(num.intValue());
                                zab zabVar3 = sebVar.L1;
                                if (zabVar3 == zabVar2) {
                                    CharSequence[] charSequenceArr = new CharSequence[1];
                                    charSequenceArr[i] = sebVar.d1.getText();
                                    ArrayList Y = ye7.t1(i2).m5() ? iu6.d0(i2).Y(charSequenceArr, true, true) : new ArrayList();
                                    CharSequence[] charSequenceArr2 = new CharSequence[1];
                                    charSequenceArr2[i] = sebVar.L1.C0;
                                    ArrayList Y2 = ye7.t1(i2).m5() ? iu6.d0(i2).Y(charSequenceArr2, true, true) : new ArrayList();
                                    zab zabVar4 = sebVar.L1;
                                    zabVar4.k = (TextUtils.equals(zabVar4.C0, charSequenceArr[i]) && iu6.M(Y, Y2)) ? i : 1;
                                    sebVar.L1.C0 = new SpannableString(sebVar.d1.getText());
                                } else if (zabVar2.C0 == null) {
                                    zabVar3.k = i;
                                    zabVar3.C0 = new SpannableString("");
                                }
                                ddbVar.a(zabVar2);
                                i = 0;
                            }
                        }
                    } else {
                        CharSequence[] charSequenceArr3 = {sebVar.d1.getText()};
                        ArrayList Y3 = ye7.t1(i2).m5() ? iu6.d0(i2).Y(charSequenceArr3, true, true) : new ArrayList();
                        ArrayList Y4 = ye7.t1(i2).m5() ? iu6.d0(i2).Y(new CharSequence[]{sebVar.L1.C0}, true, true) : new ArrayList();
                        zab zabVar5 = sebVar.L1;
                        zabVar5.k = (TextUtils.equals(zabVar5.C0, charSequenceArr3[0]) && iu6.M(Y3, Y4)) ? false : true;
                        sebVar.L1.C0 = new SpannableString(sebVar.d1.getText());
                        ddbVar.a(sebVar.L1);
                    }
                    long j6 = aec.h(i2).n;
                    TLRPC.InputPeer inputPeer = sebVar.L1.v0;
                    if (inputPeer != null && !(inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                        j6 = fh3.m(inputPeer);
                    }
                    sebVar.L1 = null;
                    sebVar.w = true;
                    sebVar.x = j6;
                    sebVar.D2 = true;
                    sebVar.m();
                    kta ktaVar = new kta(sebVar, j6, (byte) 6);
                    jeb jebVar = sebVar.y;
                    if (jebVar != null) {
                        jebVar.c(j6, ktaVar);
                    } else {
                        ktaVar.run();
                    }
                    ye7.f1().edit().putInt("storyhint2", 2).apply();
                    break;
                }
                break;
            case 4:
                zab zabVar6 = sebVar.L1;
                if (zabVar6 != null) {
                    zabVar6.y0 = !zabVar6.y0;
                    heb hebVar2 = sebVar.Y0;
                    if (hebVar2 != null) {
                        hebVar2.u(zabVar6);
                    }
                    wdb wdbVar = sebVar.w1;
                    if (wdbVar != null && wdbVar.H0 != null) {
                        while (r7 < sebVar.w1.H0.getChildCount()) {
                            View childAt = sebVar.w1.H0.getChildAt(r7);
                            if (childAt instanceof c67) {
                                ((c67) childAt).setupTheme(sebVar.L1);
                            }
                            r7++;
                        }
                    }
                    sebVar.o0(true);
                    break;
                }
                break;
            case 5:
            case 27:
                sebVar.O();
                break;
            case 6:
                sebVar.p(true);
                break;
            case 7:
                sebVar.d = false;
                hm.K3(sebVar.b);
                if (sebVar.C0 != null) {
                    if (sebVar.R1) {
                        CameraController.getInstance().stopVideoRecording(sebVar.C0.getCameraSession(), false);
                    }
                    sebVar.u(false);
                }
                heb hebVar3 = sebVar.Y0;
                if (hebVar3 != null) {
                    hebVar3.set(null);
                }
                sebVar.y();
                sebVar.x();
                File file = sebVar.H1;
                if (file != null && !sebVar.w) {
                    try {
                        file.delete();
                    } catch (Exception unused) {
                    }
                }
                sebVar.H1 = null;
                hm.d3(new bdb(sebVar, (byte) 16), 16L);
                neb nebVar = sebVar.G;
                if (nebVar != null) {
                    nebVar.f(false);
                }
                if (sebVar.y2 != null) {
                    sebVar.y2 = null;
                }
                sebVar.m2 = null;
                seb sebVar2 = seb.H2;
                if (sebVar2 != null) {
                    sebVar2.p(false);
                }
                seb.H2 = null;
                reb rebVar2 = sebVar.n;
                if (rebVar2 != null) {
                    rebVar2.setTag(R.id.bulletin_delegate_tag, null);
                }
                ebb ebbVar = sebVar.m0;
                if (ebbVar != null) {
                    ebbVar.setTag(R.id.bulletin_delegate_tag, null);
                }
                geb gebVar = sebVar.B0;
                if (gebVar != null) {
                    gebVar.b();
                    break;
                }
                break;
            case 8:
                sebVar.a0(false);
                break;
            case 9:
                sebVar.B0.setCameraThumb(sebVar.z());
                xdb xdbVar = sebVar.C0;
                if (xdbVar != null) {
                    xdbVar.destroy(true, null);
                    hm.B2(sebVar.C0);
                    geb gebVar2 = sebVar.B0;
                    if (gebVar2 != null) {
                        gebVar2.setCameraView(null);
                    }
                    sebVar.C0 = null;
                    break;
                }
                break;
            case 10:
                sebVar.B0.setCameraThumb(sebVar.z());
                break;
            case 11:
                sebVar.B0.setCameraThumb(sebVar.z());
                break;
            case 12:
                reb rebVar3 = sebVar.n;
                f73 f73Var = sebVar.a;
                new d41(rebVar3, f73Var).Q(R.raw.voip_invite, 36, hm.N2(nd6.M0(2131744203, null), brb.Xc, 0, new mdb(sebVar, (byte) 2), f73Var)).k(true);
                break;
            case 13:
                sebVar.l0(-1, false, true);
                break;
            case 14:
                sebVar.l0(-1, false, true);
                break;
            case 16:
                WindowManager windowManager = sebVar.f;
                if (windowManager != null && (rebVar = sebVar.n) != null && rebVar.getParent() != null) {
                    windowManager.removeView(sebVar.n);
                    break;
                }
                break;
            case 17:
                sebVar.d(false);
                sebVar.n2 = null;
                break;
            case 18:
                if (sebVar.g0 == 1) {
                    sebVar.l0(2, false, true);
                    break;
                }
                break;
            case 19:
                odb odbVar = sebVar.e1;
                if (odbVar != null) {
                    int i5 = -(hm.L(24.0f) + sebVar.d1.getEditTextHeight());
                    odbVar.setTranslationY(i5 - (sebVar.a1 != null ? r0.getContentHeight() - hm.L(5.0f) : 0));
                    break;
                }
                break;
            case 20:
                sebVar.e(1.0f, true, new bdb(sebVar, (byte) 27));
                break;
            case 21:
                geb gebVar3 = sebVar.B0;
                if (gebVar3 != null) {
                    gebVar3.c.b(sebVar.E0.E ? (b19) sebVar.D0.d : null);
                    break;
                }
                break;
            case 22:
                sebVar.m0(true);
                break;
            case 23:
                sebVar.r();
                break;
            case 24:
                ieb iebVar = sebVar.d1;
                if (iebVar != null) {
                    iebVar.m();
                    break;
                }
                break;
            case 25:
                if (sebVar.h0 == -1 && sebVar.g0 == 1) {
                    ieb iebVar2 = sebVar.d1;
                    if (!iebVar2.p0 && !iebVar2.O1) {
                        mvb mvbVar = sebVar.a1;
                        if (!mvbVar.Q) {
                            odb odbVar2 = sebVar.e1;
                            if (odbVar2.N) {
                                odbVar2.d(false, true);
                                break;
                            } else {
                                sebVar.l0(0, false, true);
                                wdb wdbVar2 = sebVar.w1;
                                if (wdbVar2 != null) {
                                    wdbVar2.Q0(2);
                                    wdbVar2.f2 = true;
                                    wdbVar2.l0(true);
                                    sebVar.w1.C0 = true;
                                    break;
                                }
                            }
                        } else {
                            mvbVar.Q = false;
                            if (mvbVar.F && mvbVar.h == null) {
                                mvbVar.H = true;
                                gvb gvbVar = mvbVar.a;
                                if (gvbVar != null) {
                                    gvbVar.e1(true);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 26:
                sebVar.O1 = true;
                sebVar.c1.setShareEnabled(false);
                mr3 mr3Var = sebVar.f1;
                mr3Var.getClass();
                mr3Var.c(nd6.N0("VideoConvertFail"));
                break;
            case 28:
                wcb wcbVar = sebVar.r0;
                if (wcbVar != null) {
                    wcbVar.dismiss();
                }
                sebVar.J(2, true);
                break;
            default:
                if (!sebVar.L1.b0 && sebVar.r0 != null && (hebVar = sebVar.Y0) != null) {
                    hebVar.g(new ddb(sebVar, b3), hebVar, sebVar.x1, sebVar.A1);
                }
                sebVar.J(1, true);
                break;
        }
    }
}
