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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class thb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kjb b;

    public /* synthetic */ thb(kjb kjbVar, byte b) {
        this.a = b;
        this.b = kjbVar;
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
        jjb jjbVar;
        zib zibVar;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 2;
        kjb kjbVar = this.b;
        switch (b) {
            case 0:
            case 15:
                kjbVar.q();
                break;
            case 1:
                if (kjbVar.u2 >= 0) {
                    qh7.e1().edit().putFloat("frontflash_warmth", kjbVar.s.o).putFloat("frontflash_intensity", kjbVar.s.p).apply();
                }
                kjbVar.s.e(0.0f, 240L, null);
                kjbVar.F0.setSelected(false);
                break;
            case 2:
                kjbVar.getClass();
                kjbVar.e(1.0f, true, new thb(kjbVar, (byte) 5));
                kjbVar.c1.b(true, true);
                break;
            case 3:
                kjbVar.k();
                kjbVar.X1 = false;
                int i2 = kjbVar.c;
                if (kjbVar.L1 == null) {
                    kjbVar.p(true);
                    break;
                } else {
                    kjbVar.x();
                    vhb vhbVar = new vhb(kjbVar, b2);
                    if (kjbVar.I1 == null) {
                        ufb ufbVar = kjbVar.L1;
                        if (ufbVar.K && !ufbVar.v() && !ufbVar.g) {
                            long j = ufbVar.h0;
                            if (j > 0 && !ufbVar.n) {
                                long j2 = (long) ((ufbVar.a0 - ufbVar.Z) * j);
                                if (j2 < 68999) {
                                    arrayList = null;
                                } else {
                                    arrayList = new ArrayList();
                                    ufbVar.a0 = (59000.0f / ufbVar.h0) + ufbVar.Z;
                                    arrayList.add(ufbVar);
                                    long j3 = 59000;
                                    long j4 = 59000;
                                    while (j4 < j2) {
                                        if (Math.min(j3, j2 - j4) >= 1000) {
                                            long j5 = j3;
                                            ufb g = ufbVar.g();
                                            float f = ufbVar.Z;
                                            float f2 = ufbVar.h0;
                                            g.Z = (j4 / f2) + f;
                                            g.a0 = ((r5 + j4) / f2) + ufbVar.Z;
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
                                kjbVar.I1 = arrayList;
                                if (arrayList != null) {
                                    kjbVar.J1 = new ArrayList();
                                    kjbVar.K1 = new ArrayList();
                                    for (int i3 = i; i3 < kjbVar.I1.size(); i3 = xg4.g(i3, i3, 1, kjbVar.K1)) {
                                        kjbVar.J1.add(Integer.valueOf(i3));
                                    }
                                }
                            }
                        }
                        i = 0;
                        arrayList = null;
                        kjbVar.I1 = arrayList;
                        if (arrayList != null) {
                        }
                    } else {
                        i = 0;
                    }
                    if (kjbVar.I1 != null) {
                        ArrayList arrayList2 = kjbVar.K1;
                        int size = arrayList2.size();
                        int i4 = i;
                        while (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            Integer num = (Integer) obj;
                            if (kjbVar.J1.contains(num)) {
                                ufb ufbVar2 = (ufb) kjbVar.I1.get(num.intValue());
                                ufb ufbVar3 = kjbVar.L1;
                                if (ufbVar3 == ufbVar2) {
                                    CharSequence[] charSequenceArr = new CharSequence[1];
                                    charSequenceArr[i] = kjbVar.d1.getText();
                                    ArrayList Y = qh7.s1(i2).m5() ? yw6.d0(i2).Y(charSequenceArr, true, true) : new ArrayList();
                                    CharSequence[] charSequenceArr2 = new CharSequence[1];
                                    charSequenceArr2[i] = kjbVar.L1.C0;
                                    ArrayList Y2 = qh7.s1(i2).m5() ? yw6.d0(i2).Y(charSequenceArr2, true, true) : new ArrayList();
                                    ufb ufbVar4 = kjbVar.L1;
                                    ufbVar4.k = (TextUtils.equals(ufbVar4.C0, charSequenceArr[i]) && yw6.M(Y, Y2)) ? i : 1;
                                    kjbVar.L1.C0 = new SpannableString(kjbVar.d1.getText());
                                } else if (ufbVar2.C0 == null) {
                                    ufbVar3.k = i;
                                    ufbVar3.C0 = new SpannableString("");
                                }
                                vhbVar.a(ufbVar2);
                                i = 0;
                            }
                        }
                    } else {
                        CharSequence[] charSequenceArr3 = {kjbVar.d1.getText()};
                        ArrayList Y3 = qh7.s1(i2).m5() ? yw6.d0(i2).Y(charSequenceArr3, true, true) : new ArrayList();
                        ArrayList Y4 = qh7.s1(i2).m5() ? yw6.d0(i2).Y(new CharSequence[]{kjbVar.L1.C0}, true, true) : new ArrayList();
                        ufb ufbVar5 = kjbVar.L1;
                        ufbVar5.k = (TextUtils.equals(ufbVar5.C0, charSequenceArr3[0]) && yw6.M(Y3, Y4)) ? false : true;
                        kjbVar.L1.C0 = new SpannableString(kjbVar.d1.getText());
                        vhbVar.a(kjbVar.L1);
                    }
                    long j6 = uic.h(i2).n;
                    TLRPC.InputPeer inputPeer = kjbVar.L1.v0;
                    if (inputPeer != null && !(inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                        j6 = ai3.m(inputPeer);
                    }
                    kjbVar.L1 = null;
                    kjbVar.w = true;
                    kjbVar.x = j6;
                    kjbVar.D2 = true;
                    kjbVar.m();
                    dya dyaVar = new dya(kjbVar, j6, (byte) 6);
                    bjb bjbVar = kjbVar.y;
                    if (bjbVar != null) {
                        bjbVar.b(j6, dyaVar);
                    } else {
                        dyaVar.run();
                    }
                    qh7.e1().edit().putInt("storyhint2", 2).apply();
                    break;
                }
                break;
            case 4:
                ufb ufbVar6 = kjbVar.L1;
                if (ufbVar6 != null) {
                    ufbVar6.y0 = !ufbVar6.y0;
                    zib zibVar2 = kjbVar.Y0;
                    if (zibVar2 != null) {
                        zibVar2.u(ufbVar6);
                    }
                    oib oibVar = kjbVar.w1;
                    if (oibVar != null && oibVar.r0 != null) {
                        while (r7 < kjbVar.w1.r0.getChildCount()) {
                            View childAt = kjbVar.w1.r0.getChildAt(r7);
                            if (childAt instanceof u87) {
                                ((u87) childAt).setupTheme(kjbVar.L1);
                            }
                            r7++;
                        }
                    }
                    kjbVar.o0(true);
                    break;
                }
                break;
            case 5:
            case 27:
                kjbVar.O();
                break;
            case 6:
                kjbVar.p(true);
                break;
            case 7:
                kjbVar.d = false;
                ul.M3(kjbVar.b);
                if (kjbVar.C0 != null) {
                    if (kjbVar.R1) {
                        CameraController.getInstance().stopVideoRecording(kjbVar.C0.getCameraSession(), false);
                    }
                    kjbVar.u(false);
                }
                zib zibVar3 = kjbVar.Y0;
                if (zibVar3 != null) {
                    zibVar3.set(null);
                }
                kjbVar.y();
                kjbVar.x();
                File file = kjbVar.H1;
                if (file != null && !kjbVar.w) {
                    try {
                        file.delete();
                    } catch (Exception unused) {
                    }
                }
                kjbVar.H1 = null;
                ul.f3(new thb(kjbVar, (byte) 16), 16L);
                fjb fjbVar = kjbVar.G;
                if (fjbVar != null) {
                    fjbVar.f(false);
                }
                if (kjbVar.y2 != null) {
                    kjbVar.y2 = null;
                }
                kjbVar.m2 = null;
                kjb kjbVar2 = kjb.H2;
                if (kjbVar2 != null) {
                    kjbVar2.p(false);
                }
                kjb.H2 = null;
                jjb jjbVar2 = kjbVar.n;
                if (jjbVar2 != null) {
                    jjbVar2.setTag(R.id.bulletin_delegate_tag, null);
                }
                zfb zfbVar = kjbVar.m0;
                if (zfbVar != null) {
                    zfbVar.setTag(R.id.bulletin_delegate_tag, null);
                }
                yib yibVar = kjbVar.B0;
                if (yibVar != null) {
                    yibVar.b();
                    break;
                }
                break;
            case 8:
                kjbVar.a0(false);
                break;
            case 9:
                kjbVar.B0.setCameraThumb(kjbVar.z());
                pib pibVar = kjbVar.C0;
                if (pibVar != null) {
                    pibVar.destroy(true, null);
                    ul.D2(kjbVar.C0);
                    yib yibVar2 = kjbVar.B0;
                    if (yibVar2 != null) {
                        yibVar2.setCameraView(null);
                    }
                    kjbVar.C0 = null;
                    break;
                }
                break;
            case 10:
                kjbVar.B0.setCameraThumb(kjbVar.z());
                break;
            case 11:
                kjbVar.B0.setCameraThumb(kjbVar.z());
                break;
            case 12:
                jjb jjbVar3 = kjbVar.n;
                b83 b83Var = kjbVar.a;
                new h41(jjbVar3, b83Var).Q(R.raw.voip_invite, 36, ul.P2(fg6.M0(2131744177, null), svb.Xc, 0, new eib(kjbVar, (byte) 2), b83Var)).k(true);
                break;
            case 13:
                kjbVar.l0(-1, false, true);
                break;
            case 14:
                kjbVar.l0(-1, false, true);
                break;
            case 16:
                WindowManager windowManager = kjbVar.f;
                if (windowManager != null && (jjbVar = kjbVar.n) != null && jjbVar.getParent() != null) {
                    windowManager.removeView(kjbVar.n);
                    break;
                }
                break;
            case 17:
                kjbVar.d(false);
                kjbVar.n2 = null;
                break;
            case 18:
                if (kjbVar.g0 == 1) {
                    kjbVar.l0(2, false, true);
                    break;
                }
                break;
            case 19:
                gib gibVar = kjbVar.e1;
                if (gibVar != null) {
                    int i5 = -(ul.M(24.0f) + kjbVar.d1.getEditTextHeight());
                    gibVar.setTranslationY(i5 - (kjbVar.a1 != null ? r0.getContentHeight() - ul.M(5.0f) : 0));
                    break;
                }
                break;
            case 20:
                kjbVar.e(1.0f, true, new thb(kjbVar, (byte) 27));
                break;
            case 21:
                yib yibVar3 = kjbVar.B0;
                if (yibVar3 != null) {
                    yibVar3.c.b(kjbVar.E0.E ? (p59) kjbVar.D0.e : null);
                    break;
                }
                break;
            case 22:
                kjbVar.m0(true);
                break;
            case 23:
                kjbVar.r();
                break;
            case 24:
                ajb ajbVar = kjbVar.d1;
                if (ajbVar != null) {
                    ajbVar.m();
                    break;
                }
                break;
            case 25:
                if (kjbVar.h0 == -1 && kjbVar.g0 == 1) {
                    ajb ajbVar2 = kjbVar.d1;
                    if (!ajbVar2.p0 && !ajbVar2.O1) {
                        e0c e0cVar = kjbVar.a1;
                        if (!e0cVar.Q) {
                            gib gibVar2 = kjbVar.e1;
                            if (gibVar2.N) {
                                gibVar2.d(false, true);
                                break;
                            } else {
                                kjbVar.l0(0, false, true);
                                oib oibVar2 = kjbVar.w1;
                                if (oibVar2 != null) {
                                    oibVar2.L0(2);
                                    oibVar2.P1 = true;
                                    oibVar2.f0(true);
                                    kjbVar.w1.m0 = true;
                                    break;
                                }
                            }
                        } else {
                            e0cVar.Q = false;
                            if (e0cVar.F && e0cVar.h == null) {
                                e0cVar.H = true;
                                yzb yzbVar = e0cVar.a;
                                if (yzbVar != null) {
                                    yzbVar.b1(true);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 26:
                kjbVar.O1 = true;
                kjbVar.c1.setShareEnabled(false);
                ms3 ms3Var = kjbVar.f1;
                ms3Var.getClass();
                ms3Var.c(fg6.N0("VideoConvertFail"));
                break;
            case 28:
                ohb ohbVar = kjbVar.r0;
                if (ohbVar != null) {
                    ohbVar.dismiss();
                }
                kjbVar.J(2, true);
                break;
            default:
                if (!kjbVar.L1.b0 && kjbVar.r0 != null && (zibVar = kjbVar.Y0) != null) {
                    zibVar.g(new vhb(kjbVar, b3), zibVar, kjbVar.x1, kjbVar.A1);
                }
                kjbVar.J(1, true);
                break;
        }
    }
}
