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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pib implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gkb b;

    public /* synthetic */ pib(gkb gkbVar, byte b) {
        this.a = b;
        this.b = gkbVar;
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
        fkb fkbVar;
        vjb vjbVar;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 2;
        gkb gkbVar = this.b;
        switch (b) {
            case 0:
            case 15:
                gkbVar.q();
                break;
            case 1:
                if (gkbVar.u2 >= 0) {
                    xi7.e1().edit().putFloat("frontflash_warmth", gkbVar.s.o).putFloat("frontflash_intensity", gkbVar.s.p).apply();
                }
                gkbVar.s.e(0.0f, 240L, null);
                gkbVar.F0.setSelected(false);
                break;
            case 2:
                gkbVar.getClass();
                gkbVar.e(1.0f, true, new pib(gkbVar, (byte) 5));
                gkbVar.c1.b(true, true);
                break;
            case 3:
                gkbVar.k();
                gkbVar.X1 = false;
                int i2 = gkbVar.c;
                if (gkbVar.L1 == null) {
                    gkbVar.p(true);
                    break;
                } else {
                    gkbVar.x();
                    rib ribVar = new rib(gkbVar, b2);
                    if (gkbVar.I1 == null) {
                        pgb pgbVar = gkbVar.L1;
                        if (pgbVar.K && !pgbVar.v() && !pgbVar.g) {
                            long j = pgbVar.h0;
                            if (j > 0 && !pgbVar.n) {
                                long j2 = (long) ((pgbVar.a0 - pgbVar.Z) * j);
                                if (j2 < 68999) {
                                    arrayList = null;
                                } else {
                                    arrayList = new ArrayList();
                                    pgbVar.a0 = (59000.0f / pgbVar.h0) + pgbVar.Z;
                                    arrayList.add(pgbVar);
                                    long j3 = 59000;
                                    long j4 = 59000;
                                    while (j4 < j2) {
                                        if (Math.min(j3, j2 - j4) >= 1000) {
                                            long j5 = j3;
                                            pgb g = pgbVar.g();
                                            float f = pgbVar.Z;
                                            float f2 = pgbVar.h0;
                                            g.Z = (j4 / f2) + f;
                                            g.a0 = ((r5 + j4) / f2) + pgbVar.Z;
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
                                gkbVar.I1 = arrayList;
                                if (arrayList != null) {
                                    gkbVar.J1 = new ArrayList();
                                    gkbVar.K1 = new ArrayList();
                                    for (int i3 = i; i3 < gkbVar.I1.size(); i3 = bh4.g(i3, i3, 1, gkbVar.K1)) {
                                        gkbVar.J1.add(Integer.valueOf(i3));
                                    }
                                }
                            }
                        }
                        i = 0;
                        arrayList = null;
                        gkbVar.I1 = arrayList;
                        if (arrayList != null) {
                        }
                    } else {
                        i = 0;
                    }
                    if (gkbVar.I1 != null) {
                        ArrayList arrayList2 = gkbVar.K1;
                        int size = arrayList2.size();
                        int i4 = i;
                        while (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            Integer num = (Integer) obj;
                            if (gkbVar.J1.contains(num)) {
                                pgb pgbVar2 = (pgb) gkbVar.I1.get(num.intValue());
                                pgb pgbVar3 = gkbVar.L1;
                                if (pgbVar3 == pgbVar2) {
                                    CharSequence[] charSequenceArr = new CharSequence[1];
                                    charSequenceArr[i] = gkbVar.d1.getText();
                                    ArrayList Y = xi7.s1(i2).m5() ? dy6.d0(i2).Y(charSequenceArr, true, true) : new ArrayList();
                                    CharSequence[] charSequenceArr2 = new CharSequence[1];
                                    charSequenceArr2[i] = gkbVar.L1.C0;
                                    ArrayList Y2 = xi7.s1(i2).m5() ? dy6.d0(i2).Y(charSequenceArr2, true, true) : new ArrayList();
                                    pgb pgbVar4 = gkbVar.L1;
                                    pgbVar4.k = (TextUtils.equals(pgbVar4.C0, charSequenceArr[i]) && dy6.M(Y, Y2)) ? i : 1;
                                    gkbVar.L1.C0 = new SpannableString(gkbVar.d1.getText());
                                } else if (pgbVar2.C0 == null) {
                                    pgbVar3.k = i;
                                    pgbVar3.C0 = new SpannableString("");
                                }
                                ribVar.a(pgbVar2);
                                i = 0;
                            }
                        }
                    } else {
                        CharSequence[] charSequenceArr3 = {gkbVar.d1.getText()};
                        ArrayList Y3 = xi7.s1(i2).m5() ? dy6.d0(i2).Y(charSequenceArr3, true, true) : new ArrayList();
                        ArrayList Y4 = xi7.s1(i2).m5() ? dy6.d0(i2).Y(new CharSequence[]{gkbVar.L1.C0}, true, true) : new ArrayList();
                        pgb pgbVar5 = gkbVar.L1;
                        pgbVar5.k = (TextUtils.equals(pgbVar5.C0, charSequenceArr3[0]) && dy6.M(Y3, Y4)) ? false : true;
                        gkbVar.L1.C0 = new SpannableString(gkbVar.d1.getText());
                        ribVar.a(gkbVar.L1);
                    }
                    long j6 = njc.h(i2).n;
                    TLRPC.InputPeer inputPeer = gkbVar.L1.v0;
                    if (inputPeer != null && !(inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                        j6 = gi3.m(inputPeer);
                    }
                    gkbVar.L1 = null;
                    gkbVar.w = true;
                    gkbVar.x = j6;
                    gkbVar.D2 = true;
                    gkbVar.m();
                    zya zyaVar = new zya(gkbVar, j6, (byte) 6);
                    xjb xjbVar = gkbVar.y;
                    if (xjbVar != null) {
                        xjbVar.b(j6, zyaVar);
                    } else {
                        zyaVar.run();
                    }
                    xi7.e1().edit().putInt("storyhint2", 2).apply();
                    break;
                }
                break;
            case 4:
                pgb pgbVar6 = gkbVar.L1;
                if (pgbVar6 != null) {
                    pgbVar6.y0 = !pgbVar6.y0;
                    vjb vjbVar2 = gkbVar.Y0;
                    if (vjbVar2 != null) {
                        vjbVar2.u(pgbVar6);
                    }
                    kjb kjbVar = gkbVar.w1;
                    if (kjbVar != null && kjbVar.r0 != null) {
                        while (r7 < gkbVar.w1.r0.getChildCount()) {
                            View childAt = gkbVar.w1.r0.getChildAt(r7);
                            if (childAt instanceof z97) {
                                ((z97) childAt).setupTheme(gkbVar.L1);
                            }
                            r7++;
                        }
                    }
                    gkbVar.o0(true);
                    break;
                }
                break;
            case 5:
            case 27:
                gkbVar.O();
                break;
            case 6:
                gkbVar.p(true);
                break;
            case 7:
                gkbVar.d = false;
                bm.N3(gkbVar.b);
                if (gkbVar.C0 != null) {
                    if (gkbVar.R1) {
                        CameraController.getInstance().stopVideoRecording(gkbVar.C0.getCameraSession(), false);
                    }
                    gkbVar.u(false);
                }
                vjb vjbVar3 = gkbVar.Y0;
                if (vjbVar3 != null) {
                    vjbVar3.set(null);
                }
                gkbVar.y();
                gkbVar.x();
                File file = gkbVar.H1;
                if (file != null && !gkbVar.w) {
                    try {
                        file.delete();
                    } catch (Exception unused) {
                    }
                }
                gkbVar.H1 = null;
                bm.g3(new pib(gkbVar, (byte) 16), 16L);
                bkb bkbVar = gkbVar.G;
                if (bkbVar != null) {
                    bkbVar.f(false);
                }
                if (gkbVar.y2 != null) {
                    gkbVar.y2 = null;
                }
                gkbVar.m2 = null;
                gkb gkbVar2 = gkb.H2;
                if (gkbVar2 != null) {
                    gkbVar2.p(false);
                }
                gkb.H2 = null;
                fkb fkbVar2 = gkbVar.n;
                if (fkbVar2 != null) {
                    fkbVar2.setTag(R.id.bulletin_delegate_tag, null);
                }
                rcb rcbVar = gkbVar.m0;
                if (rcbVar != null) {
                    rcbVar.setTag(R.id.bulletin_delegate_tag, null);
                }
                ujb ujbVar = gkbVar.B0;
                if (ujbVar != null) {
                    ujbVar.b();
                    break;
                }
                break;
            case 8:
                gkbVar.a0(false);
                break;
            case 9:
                gkbVar.B0.setCameraThumb(gkbVar.z());
                ljb ljbVar = gkbVar.C0;
                if (ljbVar != null) {
                    ljbVar.destroy(true, null);
                    bm.E2(gkbVar.C0);
                    ujb ujbVar2 = gkbVar.B0;
                    if (ujbVar2 != null) {
                        ujbVar2.setCameraView(null);
                    }
                    gkbVar.C0 = null;
                    break;
                }
                break;
            case 10:
                gkbVar.B0.setCameraThumb(gkbVar.z());
                break;
            case 11:
                gkbVar.B0.setCameraThumb(gkbVar.z());
                break;
            case 12:
                fkb fkbVar3 = gkbVar.n;
                g83 g83Var = gkbVar.a;
                new m41(fkbVar3, g83Var).Q(R.raw.voip_invite, 36, bm.Q2(kh6.M0(2131744168, null), nwb.Xc, 0, new ajb(gkbVar, (byte) 2), g83Var)).k(true);
                break;
            case 13:
                gkbVar.l0(-1, false, true);
                break;
            case 14:
                gkbVar.l0(-1, false, true);
                break;
            case 16:
                WindowManager windowManager = gkbVar.f;
                if (windowManager != null && (fkbVar = gkbVar.n) != null && fkbVar.getParent() != null) {
                    windowManager.removeView(gkbVar.n);
                    break;
                }
                break;
            case 17:
                gkbVar.d(false);
                gkbVar.n2 = null;
                break;
            case 18:
                if (gkbVar.g0 == 1) {
                    gkbVar.l0(2, false, true);
                    break;
                }
                break;
            case 19:
                cjb cjbVar = gkbVar.e1;
                if (cjbVar != null) {
                    int i5 = -(bm.M(24.0f) + gkbVar.d1.getEditTextHeight());
                    cjbVar.setTranslationY(i5 - (gkbVar.a1 != null ? r0.getContentHeight() - bm.M(5.0f) : 0));
                    break;
                }
                break;
            case 20:
                gkbVar.e(1.0f, true, new pib(gkbVar, (byte) 27));
                break;
            case 21:
                ujb ujbVar3 = gkbVar.B0;
                if (ujbVar3 != null) {
                    ujbVar3.c.b(gkbVar.E0.E ? (w69) gkbVar.D0.e : null);
                    break;
                }
                break;
            case 22:
                gkbVar.m0(true);
                break;
            case 23:
                gkbVar.r();
                break;
            case 24:
                wjb wjbVar = gkbVar.d1;
                if (wjbVar != null) {
                    wjbVar.m();
                    break;
                }
                break;
            case 25:
                if (gkbVar.h0 == -1 && gkbVar.g0 == 1) {
                    wjb wjbVar2 = gkbVar.d1;
                    if (!wjbVar2.p0 && !wjbVar2.O1) {
                        y0c y0cVar = gkbVar.a1;
                        if (!y0cVar.Q) {
                            cjb cjbVar2 = gkbVar.e1;
                            if (cjbVar2.N) {
                                cjbVar2.d(false, true);
                                break;
                            } else {
                                gkbVar.l0(0, false, true);
                                kjb kjbVar2 = gkbVar.w1;
                                if (kjbVar2 != null) {
                                    kjbVar2.L0(2);
                                    kjbVar2.P1 = true;
                                    kjbVar2.f0(true);
                                    gkbVar.w1.m0 = true;
                                    break;
                                }
                            }
                        } else {
                            y0cVar.Q = false;
                            if (y0cVar.F && y0cVar.h == null) {
                                y0cVar.H = true;
                                s0c s0cVar = y0cVar.a;
                                if (s0cVar != null) {
                                    s0cVar.f1(true);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 26:
                gkbVar.O1 = true;
                gkbVar.c1.setShareEnabled(false);
                qs3 qs3Var = gkbVar.f1;
                qs3Var.getClass();
                qs3Var.c(kh6.N0("VideoConvertFail"));
                break;
            case 28:
                kib kibVar = gkbVar.r0;
                if (kibVar != null) {
                    kibVar.dismiss();
                }
                gkbVar.J(2, true);
                break;
            default:
                if (!gkbVar.L1.b0 && gkbVar.r0 != null && (vjbVar = gkbVar.Y0) != null) {
                    vjbVar.g(new rib(gkbVar, b3), vjbVar, gkbVar.x1, gkbVar.A1);
                }
                gkbVar.J(1, true);
                break;
        }
    }
}
