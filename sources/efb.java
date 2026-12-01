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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class efb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vgb b;

    public /* synthetic */ efb(vgb vgbVar, byte b) {
        this.a = b;
        this.b = vgbVar;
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
        ugb ugbVar;
        kgb kgbVar;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 2;
        vgb vgbVar = this.b;
        switch (b) {
            case 0:
            case 15:
                vgbVar.q();
                break;
            case 1:
                if (vgbVar.u2 >= 0) {
                    fg7.e1().edit().putFloat("frontflash_warmth", vgbVar.s.o).putFloat("frontflash_intensity", vgbVar.s.p).apply();
                }
                vgbVar.s.e(0.0f, 240L, null);
                vgbVar.F0.setSelected(false);
                break;
            case 2:
                vgbVar.getClass();
                vgbVar.e(1.0f, true, new efb(vgbVar, (byte) 5));
                vgbVar.c1.b(true, true);
                break;
            case 3:
                vgbVar.k();
                vgbVar.X1 = false;
                int i2 = vgbVar.c;
                if (vgbVar.L1 == null) {
                    vgbVar.p(true);
                    break;
                } else {
                    vgbVar.x();
                    gfb gfbVar = new gfb(vgbVar, b2);
                    if (vgbVar.I1 == null) {
                        ddb ddbVar = vgbVar.L1;
                        if (ddbVar.K && !ddbVar.v() && !ddbVar.g) {
                            long j = ddbVar.h0;
                            if (j > 0 && !ddbVar.n) {
                                long j2 = (long) ((ddbVar.a0 - ddbVar.Z) * j);
                                if (j2 < 68999) {
                                    arrayList = null;
                                } else {
                                    arrayList = new ArrayList();
                                    ddbVar.a0 = (59000.0f / ddbVar.h0) + ddbVar.Z;
                                    arrayList.add(ddbVar);
                                    long j3 = 59000;
                                    long j4 = 59000;
                                    while (j4 < j2) {
                                        if (Math.min(j3, j2 - j4) >= 1000) {
                                            long j5 = j3;
                                            ddb g = ddbVar.g();
                                            float f = ddbVar.Z;
                                            float f2 = ddbVar.h0;
                                            g.Z = (j4 / f2) + f;
                                            g.a0 = ((r5 + j4) / f2) + ddbVar.Z;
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
                                vgbVar.I1 = arrayList;
                                if (arrayList != null) {
                                    vgbVar.J1 = new ArrayList();
                                    vgbVar.K1 = new ArrayList();
                                    for (int i3 = i; i3 < vgbVar.I1.size(); i3 = nf4.g(i3, i3, 1, vgbVar.K1)) {
                                        vgbVar.J1.add(Integer.valueOf(i3));
                                    }
                                }
                            }
                        }
                        i = 0;
                        arrayList = null;
                        vgbVar.I1 = arrayList;
                        if (arrayList != null) {
                        }
                    } else {
                        i = 0;
                    }
                    if (vgbVar.I1 != null) {
                        ArrayList arrayList2 = vgbVar.K1;
                        int size = arrayList2.size();
                        int i4 = i;
                        while (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            Integer num = (Integer) obj;
                            if (vgbVar.J1.contains(num)) {
                                ddb ddbVar2 = (ddb) vgbVar.I1.get(num.intValue());
                                ddb ddbVar3 = vgbVar.L1;
                                if (ddbVar3 == ddbVar2) {
                                    CharSequence[] charSequenceArr = new CharSequence[1];
                                    charSequenceArr[i] = vgbVar.d1.getText();
                                    ArrayList Y = fg7.s1(i2).l5() ? nv6.d0(i2).Y(charSequenceArr, true, true) : new ArrayList();
                                    CharSequence[] charSequenceArr2 = new CharSequence[1];
                                    charSequenceArr2[i] = vgbVar.L1.C0;
                                    ArrayList Y2 = fg7.s1(i2).l5() ? nv6.d0(i2).Y(charSequenceArr2, true, true) : new ArrayList();
                                    ddb ddbVar4 = vgbVar.L1;
                                    ddbVar4.k = (TextUtils.equals(ddbVar4.C0, charSequenceArr[i]) && nv6.M(Y, Y2)) ? i : 1;
                                    vgbVar.L1.C0 = new SpannableString(vgbVar.d1.getText());
                                } else if (ddbVar2.C0 == null) {
                                    ddbVar3.k = i;
                                    ddbVar3.C0 = new SpannableString("");
                                }
                                gfbVar.a(ddbVar2);
                                i = 0;
                            }
                        }
                    } else {
                        CharSequence[] charSequenceArr3 = {vgbVar.d1.getText()};
                        ArrayList Y3 = fg7.s1(i2).l5() ? nv6.d0(i2).Y(charSequenceArr3, true, true) : new ArrayList();
                        ArrayList Y4 = fg7.s1(i2).l5() ? nv6.d0(i2).Y(new CharSequence[]{vgbVar.L1.C0}, true, true) : new ArrayList();
                        ddb ddbVar5 = vgbVar.L1;
                        ddbVar5.k = (TextUtils.equals(ddbVar5.C0, charSequenceArr3[0]) && nv6.M(Y3, Y4)) ? false : true;
                        vgbVar.L1.C0 = new SpannableString(vgbVar.d1.getText());
                        gfbVar.a(vgbVar.L1);
                    }
                    long j6 = dgc.h(i2).n;
                    TLRPC.InputPeer inputPeer = vgbVar.L1.v0;
                    if (inputPeer != null && !(inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                        j6 = bh3.m(inputPeer);
                    }
                    vgbVar.L1 = null;
                    vgbVar.w = true;
                    vgbVar.x = j6;
                    vgbVar.D2 = true;
                    vgbVar.m();
                    ova ovaVar = new ova(vgbVar, j6, (byte) 6);
                    mgb mgbVar = vgbVar.y;
                    if (mgbVar != null) {
                        mgbVar.c(j6, ovaVar);
                    } else {
                        ovaVar.run();
                    }
                    fg7.e1().edit().putInt("storyhint2", 2).apply();
                    break;
                }
                break;
            case 4:
                ddb ddbVar6 = vgbVar.L1;
                if (ddbVar6 != null) {
                    ddbVar6.y0 = !ddbVar6.y0;
                    kgb kgbVar2 = vgbVar.Y0;
                    if (kgbVar2 != null) {
                        kgbVar2.u(ddbVar6);
                    }
                    zfb zfbVar = vgbVar.w1;
                    if (zfbVar != null && zfbVar.H0 != null) {
                        while (r7 < vgbVar.w1.H0.getChildCount()) {
                            View childAt = vgbVar.w1.H0.getChildAt(r7);
                            if (childAt instanceof j77) {
                                ((j77) childAt).setupTheme(vgbVar.L1);
                            }
                            r7++;
                        }
                    }
                    vgbVar.o0(true);
                    break;
                }
                break;
            case 5:
            case 27:
                vgbVar.O();
                break;
            case 6:
                vgbVar.p(true);
                break;
            case 7:
                vgbVar.d = false;
                gl.L3(vgbVar.b);
                if (vgbVar.C0 != null) {
                    if (vgbVar.R1) {
                        CameraController.getInstance().stopVideoRecording(vgbVar.C0.getCameraSession(), false);
                    }
                    vgbVar.u(false);
                }
                kgb kgbVar3 = vgbVar.Y0;
                if (kgbVar3 != null) {
                    kgbVar3.set(null);
                }
                vgbVar.y();
                vgbVar.x();
                File file = vgbVar.H1;
                if (file != null && !vgbVar.w) {
                    try {
                        file.delete();
                    } catch (Exception unused) {
                    }
                }
                vgbVar.H1 = null;
                gl.e3(new efb(vgbVar, (byte) 16), 16L);
                qgb qgbVar = vgbVar.G;
                if (qgbVar != null) {
                    qgbVar.f(false);
                }
                if (vgbVar.y2 != null) {
                    vgbVar.y2 = null;
                }
                vgbVar.m2 = null;
                vgb vgbVar2 = vgb.H2;
                if (vgbVar2 != null) {
                    vgbVar2.p(false);
                }
                vgb.H2 = null;
                ugb ugbVar2 = vgbVar.n;
                if (ugbVar2 != null) {
                    ugbVar2.setTag(R.id.bulletin_delegate_tag, null);
                }
                idb idbVar = vgbVar.m0;
                if (idbVar != null) {
                    idbVar.setTag(R.id.bulletin_delegate_tag, null);
                }
                jgb jgbVar = vgbVar.B0;
                if (jgbVar != null) {
                    jgbVar.b();
                    break;
                }
                break;
            case 8:
                vgbVar.a0(false);
                break;
            case 9:
                vgbVar.B0.setCameraThumb(vgbVar.z());
                agb agbVar = vgbVar.C0;
                if (agbVar != null) {
                    agbVar.destroy(true, null);
                    gl.C2(vgbVar.C0);
                    jgb jgbVar2 = vgbVar.B0;
                    if (jgbVar2 != null) {
                        jgbVar2.setCameraView(null);
                    }
                    vgbVar.C0 = null;
                    break;
                }
                break;
            case 10:
                vgbVar.B0.setCameraThumb(vgbVar.z());
                break;
            case 11:
                vgbVar.B0.setCameraThumb(vgbVar.z());
                break;
            case 12:
                ugb ugbVar3 = vgbVar.n;
                d73 d73Var = vgbVar.a;
                new p31(ugbVar3, d73Var).Q(R.raw.voip_invite, 36, gl.O2(ue6.M0(2131744225, null), etb.Xc, 0, new pfb(vgbVar, (byte) 2), d73Var)).k(true);
                break;
            case 13:
                vgbVar.l0(-1, false, true);
                break;
            case 14:
                vgbVar.l0(-1, false, true);
                break;
            case 16:
                WindowManager windowManager = vgbVar.f;
                if (windowManager != null && (ugbVar = vgbVar.n) != null && ugbVar.getParent() != null) {
                    windowManager.removeView(vgbVar.n);
                    break;
                }
                break;
            case 17:
                vgbVar.d(false);
                vgbVar.n2 = null;
                break;
            case 18:
                if (vgbVar.g0 == 1) {
                    vgbVar.l0(2, false, true);
                    break;
                }
                break;
            case 19:
                rfb rfbVar = vgbVar.e1;
                if (rfbVar != null) {
                    int i5 = -(gl.M(24.0f) + vgbVar.d1.getEditTextHeight());
                    rfbVar.setTranslationY(i5 - (vgbVar.a1 != null ? r0.getContentHeight() - gl.M(5.0f) : 0));
                    break;
                }
                break;
            case 20:
                vgbVar.e(1.0f, true, new efb(vgbVar, (byte) 27));
                break;
            case 21:
                jgb jgbVar3 = vgbVar.B0;
                if (jgbVar3 != null) {
                    jgbVar3.c.b(vgbVar.E0.E ? (f39) vgbVar.D0.e : null);
                    break;
                }
                break;
            case 22:
                vgbVar.m0(true);
                break;
            case 23:
                vgbVar.r();
                break;
            case 24:
                lgb lgbVar = vgbVar.d1;
                if (lgbVar != null) {
                    lgbVar.m();
                    break;
                }
                break;
            case 25:
                if (vgbVar.h0 == -1 && vgbVar.g0 == 1) {
                    lgb lgbVar2 = vgbVar.d1;
                    if (!lgbVar2.p0 && !lgbVar2.O1) {
                        pxb pxbVar = vgbVar.a1;
                        if (!pxbVar.Q) {
                            rfb rfbVar2 = vgbVar.e1;
                            if (rfbVar2.N) {
                                rfbVar2.d(false, true);
                                break;
                            } else {
                                vgbVar.l0(0, false, true);
                                zfb zfbVar2 = vgbVar.w1;
                                if (zfbVar2 != null) {
                                    zfbVar2.Q0(2);
                                    zfbVar2.f2 = true;
                                    zfbVar2.l0(true);
                                    vgbVar.w1.C0 = true;
                                    break;
                                }
                            }
                        } else {
                            pxbVar.Q = false;
                            if (pxbVar.F && pxbVar.h == null) {
                                pxbVar.H = true;
                                jxb jxbVar = pxbVar.a;
                                if (jxbVar != null) {
                                    jxbVar.h1(true);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 26:
                vgbVar.O1 = true;
                vgbVar.c1.setShareEnabled(false);
                mr3 mr3Var = vgbVar.f1;
                mr3Var.getClass();
                mr3Var.c(ue6.N0("VideoConvertFail"));
                break;
            case 28:
                zeb zebVar = vgbVar.r0;
                if (zebVar != null) {
                    zebVar.dismiss();
                }
                vgbVar.J(2, true);
                break;
            default:
                if (!vgbVar.L1.b0 && vgbVar.r0 != null && (kgbVar = vgbVar.Y0) != null) {
                    kgbVar.g(new gfb(vgbVar, b3), kgbVar, vgbVar.x1, vgbVar.A1);
                }
                vgbVar.J(1, true);
                break;
        }
    }
}
