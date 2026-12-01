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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dfb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ugb b;

    public /* synthetic */ dfb(ugb ugbVar, byte b) {
        this.a = b;
        this.b = ugbVar;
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
        tgb tgbVar;
        jgb jgbVar;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 2;
        ugb ugbVar = this.b;
        switch (b) {
            case 0:
                ugbVar.q();
                break;
            case 1:
                if (ugbVar.u2 >= 0) {
                    fg7.e1().edit().putFloat("frontflash_warmth", ugbVar.s.o).putFloat("frontflash_intensity", ugbVar.s.p).apply();
                }
                ugbVar.s.e(0.0f, 240L, null);
                ugbVar.F0.setSelected(false);
                break;
            case 2:
                ugbVar.getClass();
                ugbVar.e(1.0f, true, new dfb(ugbVar, (byte) 5));
                ugbVar.c1.b(true, true);
                break;
            case 3:
                ugbVar.k();
                ugbVar.X1 = false;
                int i2 = ugbVar.c;
                if (ugbVar.L1 == null) {
                    ugbVar.p(true);
                    break;
                } else {
                    ugbVar.x();
                    efb efbVar = new efb(ugbVar, b2);
                    if (ugbVar.I1 == null) {
                        cdb cdbVar = ugbVar.L1;
                        if (cdbVar.K && !cdbVar.v() && !cdbVar.g) {
                            long j = cdbVar.h0;
                            if (j > 0 && !cdbVar.n) {
                                long j2 = (long) ((cdbVar.a0 - cdbVar.Z) * j);
                                if (j2 < 68999) {
                                    arrayList = null;
                                } else {
                                    arrayList = new ArrayList();
                                    cdbVar.a0 = (59000.0f / cdbVar.h0) + cdbVar.Z;
                                    arrayList.add(cdbVar);
                                    long j3 = 59000;
                                    long j4 = 59000;
                                    while (j4 < j2) {
                                        if (Math.min(j3, j2 - j4) >= 1000) {
                                            long j5 = j3;
                                            cdb g = cdbVar.g();
                                            float f = cdbVar.Z;
                                            float f2 = cdbVar.h0;
                                            g.Z = (j4 / f2) + f;
                                            g.a0 = ((r5 + j4) / f2) + cdbVar.Z;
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
                                ugbVar.I1 = arrayList;
                                if (arrayList != null) {
                                    ugbVar.J1 = new ArrayList();
                                    ugbVar.K1 = new ArrayList();
                                    for (int i3 = i; i3 < ugbVar.I1.size(); i3 = of4.g(i3, i3, 1, ugbVar.K1)) {
                                        ugbVar.J1.add(Integer.valueOf(i3));
                                    }
                                }
                            }
                        }
                        i = 0;
                        arrayList = null;
                        ugbVar.I1 = arrayList;
                        if (arrayList != null) {
                        }
                    } else {
                        i = 0;
                    }
                    if (ugbVar.I1 != null) {
                        ArrayList arrayList2 = ugbVar.K1;
                        int size = arrayList2.size();
                        int i4 = i;
                        while (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            Integer num = (Integer) obj;
                            if (ugbVar.J1.contains(num)) {
                                cdb cdbVar2 = (cdb) ugbVar.I1.get(num.intValue());
                                cdb cdbVar3 = ugbVar.L1;
                                if (cdbVar3 == cdbVar2) {
                                    CharSequence[] charSequenceArr = new CharSequence[1];
                                    charSequenceArr[i] = ugbVar.d1.getText();
                                    ArrayList Y = fg7.s1(i2).l5() ? ov6.d0(i2).Y(charSequenceArr, true, true) : new ArrayList();
                                    CharSequence[] charSequenceArr2 = new CharSequence[1];
                                    charSequenceArr2[i] = ugbVar.L1.C0;
                                    ArrayList Y2 = fg7.s1(i2).l5() ? ov6.d0(i2).Y(charSequenceArr2, true, true) : new ArrayList();
                                    cdb cdbVar4 = ugbVar.L1;
                                    cdbVar4.k = (TextUtils.equals(cdbVar4.C0, charSequenceArr[i]) && ov6.M(Y, Y2)) ? i : 1;
                                    ugbVar.L1.C0 = new SpannableString(ugbVar.d1.getText());
                                } else if (cdbVar2.C0 == null) {
                                    cdbVar3.k = i;
                                    cdbVar3.C0 = new SpannableString("");
                                }
                                efbVar.a(cdbVar2);
                                i = 0;
                            }
                        }
                    } else {
                        CharSequence[] charSequenceArr3 = {ugbVar.d1.getText()};
                        ArrayList Y3 = fg7.s1(i2).l5() ? ov6.d0(i2).Y(charSequenceArr3, true, true) : new ArrayList();
                        ArrayList Y4 = fg7.s1(i2).l5() ? ov6.d0(i2).Y(new CharSequence[]{ugbVar.L1.C0}, true, true) : new ArrayList();
                        cdb cdbVar5 = ugbVar.L1;
                        cdbVar5.k = (TextUtils.equals(cdbVar5.C0, charSequenceArr3[0]) && ov6.M(Y3, Y4)) ? false : true;
                        ugbVar.L1.C0 = new SpannableString(ugbVar.d1.getText());
                        efbVar.a(ugbVar.L1);
                    }
                    long j6 = bgc.h(i2).n;
                    TLRPC.InputPeer inputPeer = ugbVar.L1.v0;
                    if (inputPeer != null && !(inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                        j6 = bh3.m(inputPeer);
                    }
                    ugbVar.L1 = null;
                    ugbVar.w = true;
                    ugbVar.x = j6;
                    ugbVar.D2 = true;
                    ugbVar.m();
                    nva nvaVar = new nva(ugbVar, j6, (byte) 6);
                    lgb lgbVar = ugbVar.y;
                    if (lgbVar != null) {
                        lgbVar.c(j6, nvaVar);
                    } else {
                        nvaVar.run();
                    }
                    fg7.e1().edit().putInt("storyhint2", 2).apply();
                    break;
                }
                break;
            case 4:
                cdb cdbVar6 = ugbVar.L1;
                if (cdbVar6 != null) {
                    cdbVar6.y0 = !cdbVar6.y0;
                    jgb jgbVar2 = ugbVar.Y0;
                    if (jgbVar2 != null) {
                        jgbVar2.u(cdbVar6);
                    }
                    yfb yfbVar = ugbVar.w1;
                    if (yfbVar != null && yfbVar.H0 != null) {
                        while (r7 < ugbVar.w1.H0.getChildCount()) {
                            View childAt = ugbVar.w1.H0.getChildAt(r7);
                            if (childAt instanceof k77) {
                                ((k77) childAt).setupTheme(ugbVar.L1);
                            }
                            r7++;
                        }
                    }
                    ugbVar.o0(true);
                    break;
                }
                break;
            case 5:
            case 26:
                ugbVar.O();
                break;
            case 6:
                ugbVar.p(true);
                break;
            case 7:
                ugbVar.d = false;
                gl.L3(ugbVar.b);
                if (ugbVar.C0 != null) {
                    if (ugbVar.R1) {
                        CameraController.getInstance().stopVideoRecording(ugbVar.C0.getCameraSession(), false);
                    }
                    ugbVar.u(false);
                }
                jgb jgbVar3 = ugbVar.Y0;
                if (jgbVar3 != null) {
                    jgbVar3.set(null);
                }
                ugbVar.y();
                ugbVar.x();
                File file = ugbVar.H1;
                if (file != null && !ugbVar.w) {
                    try {
                        file.delete();
                    } catch (Exception unused) {
                    }
                }
                ugbVar.H1 = null;
                gl.e3(new dfb(ugbVar, (byte) 15), 16L);
                pgb pgbVar = ugbVar.G;
                if (pgbVar != null) {
                    pgbVar.f(false);
                }
                if (ugbVar.y2 != null) {
                    ugbVar.y2 = null;
                }
                ugbVar.m2 = null;
                ugb ugbVar2 = ugb.H2;
                if (ugbVar2 != null) {
                    ugbVar2.p(false);
                }
                ugb.H2 = null;
                tgb tgbVar2 = ugbVar.n;
                if (tgbVar2 != null) {
                    tgbVar2.setTag(R.id.bulletin_delegate_tag, null);
                }
                hdb hdbVar = ugbVar.m0;
                if (hdbVar != null) {
                    hdbVar.setTag(R.id.bulletin_delegate_tag, null);
                }
                igb igbVar = ugbVar.B0;
                if (igbVar != null) {
                    igbVar.b();
                    break;
                }
                break;
            case 8:
                ugbVar.a0(false);
                break;
            case 9:
                ugbVar.B0.setCameraThumb(ugbVar.z());
                zfb zfbVar = ugbVar.C0;
                if (zfbVar != null) {
                    zfbVar.destroy(true, null);
                    gl.C2(ugbVar.C0);
                    igb igbVar2 = ugbVar.B0;
                    if (igbVar2 != null) {
                        igbVar2.setCameraView(null);
                    }
                    ugbVar.C0 = null;
                    break;
                }
                break;
            case 10:
                ugbVar.B0.setCameraThumb(ugbVar.z());
                break;
            case 11:
                ugbVar.B0.setCameraThumb(ugbVar.z());
                break;
            case 12:
                tgb tgbVar3 = ugbVar.n;
                d73 d73Var = ugbVar.a;
                new p31(tgbVar3, d73Var).Q(R.raw.voip_invite, 36, gl.O2(ve6.M0(2131744227, null), ctb.Xc, 0, new ofb(ugbVar, (byte) 1), d73Var)).k(true);
                break;
            case 13:
                ugbVar.l0(-1, false, true);
                break;
            case 14:
                ugbVar.l0(-1, false, true);
                break;
            case 15:
                WindowManager windowManager = ugbVar.f;
                if (windowManager != null && (tgbVar = ugbVar.n) != null && tgbVar.getParent() != null) {
                    windowManager.removeView(ugbVar.n);
                    break;
                }
                break;
            case 16:
                ugbVar.d(false);
                ugbVar.n2 = null;
                break;
            case 17:
                if (ugbVar.g0 == 1) {
                    ugbVar.l0(2, false, true);
                    break;
                }
                break;
            case 18:
                qfb qfbVar = ugbVar.e1;
                if (qfbVar != null) {
                    int i5 = -(gl.M(24.0f) + ugbVar.d1.getEditTextHeight());
                    qfbVar.setTranslationY(i5 - (ugbVar.a1 != null ? r0.getContentHeight() - gl.M(5.0f) : 0));
                    break;
                }
                break;
            case 19:
                ugbVar.e(1.0f, true, new dfb(ugbVar, (byte) 26));
                break;
            case 20:
                igb igbVar3 = ugbVar.B0;
                if (igbVar3 != null) {
                    igbVar3.c.b(ugbVar.E0.E ? (e39) ugbVar.D0.e : null);
                    break;
                }
                break;
            case 21:
                ugbVar.m0(true);
                break;
            case 22:
                ugbVar.r();
                break;
            case 23:
                kgb kgbVar = ugbVar.d1;
                if (kgbVar != null) {
                    kgbVar.m();
                    break;
                }
                break;
            case 24:
                if (ugbVar.h0 == -1 && ugbVar.g0 == 1) {
                    kgb kgbVar2 = ugbVar.d1;
                    if (!kgbVar2.p0 && !kgbVar2.O1) {
                        nxb nxbVar = ugbVar.a1;
                        if (!nxbVar.Q) {
                            qfb qfbVar2 = ugbVar.e1;
                            if (qfbVar2.N) {
                                qfbVar2.d(false, true);
                                break;
                            } else {
                                ugbVar.l0(0, false, true);
                                yfb yfbVar2 = ugbVar.w1;
                                if (yfbVar2 != null) {
                                    yfbVar2.Q0(2);
                                    yfbVar2.f2 = true;
                                    yfbVar2.l0(true);
                                    ugbVar.w1.C0 = true;
                                    break;
                                }
                            }
                        } else {
                            nxbVar.Q = false;
                            if (nxbVar.F && nxbVar.h == null) {
                                nxbVar.H = true;
                                gxb gxbVar = nxbVar.a;
                                if (gxbVar != null) {
                                    gxbVar.h1(true);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 25:
                ugbVar.O1 = true;
                ugbVar.c1.setShareEnabled(false);
                nr3 nr3Var = ugbVar.f1;
                nr3Var.getClass();
                nr3Var.c(ve6.N0("VideoConvertFail"));
                break;
            case 27:
                yeb yebVar = ugbVar.r0;
                if (yebVar != null) {
                    yebVar.dismiss();
                }
                ugbVar.J(2, true);
                break;
            case 28:
                if (!ugbVar.L1.b0 && ugbVar.r0 != null && (jgbVar = ugbVar.Y0) != null) {
                    jgbVar.g(new efb(ugbVar, b3), jgbVar, ugbVar.x1, ugbVar.A1);
                }
                ugbVar.J(1, true);
                break;
            default:
                ugbVar.j0(false);
                ugbVar.f2 = null;
                break;
        }
    }
}
