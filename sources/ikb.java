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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ikb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zlb b;

    public /* synthetic */ ikb(zlb zlbVar, byte b) {
        this.a = b;
        this.b = zlbVar;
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
        ylb ylbVar;
        olb olbVar;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 2;
        zlb zlbVar = this.b;
        switch (b) {
            case 0:
                zlbVar.q();
                break;
            case 1:
                if (zlbVar.u2 >= 0) {
                    oj7.e1().edit().putFloat("frontflash_warmth", zlbVar.s.o).putFloat("frontflash_intensity", zlbVar.s.p).apply();
                }
                zlbVar.s.e(0.0f, 240L, null);
                zlbVar.F0.setSelected(false);
                break;
            case 2:
                zlbVar.getClass();
                zlbVar.e(1.0f, true, new ikb(zlbVar, (byte) 5));
                zlbVar.c1.b(true, true);
                break;
            case 3:
                zlbVar.k();
                zlbVar.X1 = false;
                int i2 = zlbVar.c;
                if (zlbVar.L1 == null) {
                    zlbVar.p(true);
                    break;
                } else {
                    zlbVar.x();
                    jkb jkbVar = new jkb(zlbVar, b2);
                    if (zlbVar.I1 == null) {
                        iib iibVar = zlbVar.L1;
                        if (iibVar.K && !iibVar.v() && !iibVar.g) {
                            long j = iibVar.h0;
                            if (j > 0 && !iibVar.n) {
                                long j2 = (long) ((iibVar.a0 - iibVar.Z) * j);
                                if (j2 < 68999) {
                                    arrayList = null;
                                } else {
                                    arrayList = new ArrayList();
                                    iibVar.a0 = (59000.0f / iibVar.h0) + iibVar.Z;
                                    arrayList.add(iibVar);
                                    long j3 = 59000;
                                    long j4 = 59000;
                                    while (j4 < j2) {
                                        if (Math.min(j3, j2 - j4) >= 1000) {
                                            long j5 = j3;
                                            iib g = iibVar.g();
                                            float f = iibVar.Z;
                                            float f2 = iibVar.h0;
                                            g.Z = (j4 / f2) + f;
                                            g.a0 = ((r5 + j4) / f2) + iibVar.Z;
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
                                zlbVar.I1 = arrayList;
                                if (arrayList != null) {
                                    zlbVar.J1 = new ArrayList();
                                    zlbVar.K1 = new ArrayList();
                                    for (int i3 = i; i3 < zlbVar.I1.size(); i3 = jo4.g(i3, i3, 1, zlbVar.K1)) {
                                        zlbVar.J1.add(Integer.valueOf(i3));
                                    }
                                }
                            }
                        }
                        i = 0;
                        arrayList = null;
                        zlbVar.I1 = arrayList;
                        if (arrayList != null) {
                        }
                    } else {
                        i = 0;
                    }
                    if (zlbVar.I1 != null) {
                        ArrayList arrayList2 = zlbVar.K1;
                        int size = arrayList2.size();
                        int i4 = i;
                        while (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            Integer num = (Integer) obj;
                            if (zlbVar.J1.contains(num)) {
                                iib iibVar2 = (iib) zlbVar.I1.get(num.intValue());
                                iib iibVar3 = zlbVar.L1;
                                if (iibVar3 == iibVar2) {
                                    CharSequence[] charSequenceArr = new CharSequence[1];
                                    charSequenceArr[i] = zlbVar.d1.getText();
                                    ArrayList Y = oj7.s1(i2).m5() ? sy6.d0(i2).Y(charSequenceArr, true, true) : new ArrayList();
                                    CharSequence[] charSequenceArr2 = new CharSequence[1];
                                    charSequenceArr2[i] = zlbVar.L1.C0;
                                    ArrayList Y2 = oj7.s1(i2).m5() ? sy6.d0(i2).Y(charSequenceArr2, true, true) : new ArrayList();
                                    iib iibVar4 = zlbVar.L1;
                                    iibVar4.k = (TextUtils.equals(iibVar4.C0, charSequenceArr[i]) && sy6.M(Y, Y2)) ? i : 1;
                                    zlbVar.L1.C0 = new SpannableString(zlbVar.d1.getText());
                                } else if (iibVar2.C0 == null) {
                                    iibVar3.k = i;
                                    iibVar3.C0 = new SpannableString("");
                                }
                                jkbVar.a(iibVar2);
                                i = 0;
                            }
                        }
                    } else {
                        CharSequence[] charSequenceArr3 = {zlbVar.d1.getText()};
                        ArrayList Y3 = oj7.s1(i2).m5() ? sy6.d0(i2).Y(charSequenceArr3, true, true) : new ArrayList();
                        ArrayList Y4 = oj7.s1(i2).m5() ? sy6.d0(i2).Y(new CharSequence[]{zlbVar.L1.C0}, true, true) : new ArrayList();
                        iib iibVar5 = zlbVar.L1;
                        iibVar5.k = (TextUtils.equals(iibVar5.C0, charSequenceArr3[0]) && sy6.M(Y3, Y4)) ? false : true;
                        zlbVar.L1.C0 = new SpannableString(zlbVar.d1.getText());
                        jkbVar.a(zlbVar.L1);
                    }
                    long j6 = ilc.h(i2).n;
                    TLRPC.InputPeer inputPeer = zlbVar.L1.v0;
                    if (inputPeer != null && !(inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                        j6 = si3.m(inputPeer);
                    }
                    zlbVar.L1 = null;
                    zlbVar.w = true;
                    zlbVar.x = j6;
                    zlbVar.D2 = true;
                    zlbVar.m();
                    j0b j0bVar = new j0b(zlbVar, j6, (byte) 6);
                    qlb qlbVar = zlbVar.y;
                    if (qlbVar != null) {
                        qlbVar.b(j6, j0bVar);
                    } else {
                        j0bVar.run();
                    }
                    oj7.e1().edit().putInt("storyhint2", 2).apply();
                    break;
                }
                break;
            case 4:
                iib iibVar6 = zlbVar.L1;
                if (iibVar6 != null) {
                    iibVar6.y0 = !iibVar6.y0;
                    olb olbVar2 = zlbVar.Y0;
                    if (olbVar2 != null) {
                        olbVar2.u(iibVar6);
                    }
                    dlb dlbVar = zlbVar.w1;
                    if (dlbVar != null && dlbVar.s0 != null) {
                        while (r7 < zlbVar.w1.s0.getChildCount()) {
                            View childAt = zlbVar.w1.s0.getChildAt(r7);
                            if (childAt instanceof na7) {
                                ((na7) childAt).setupTheme(zlbVar.L1);
                            }
                            r7++;
                        }
                    }
                    zlbVar.o0(true);
                    break;
                }
                break;
            case 5:
            case 26:
                zlbVar.O();
                break;
            case 6:
                zlbVar.p(true);
                break;
            case 7:
                zlbVar.d = false;
                bm.N3(zlbVar.b);
                if (zlbVar.C0 != null) {
                    if (zlbVar.R1) {
                        CameraController.getInstance().stopVideoRecording(zlbVar.C0.getCameraSession(), false);
                    }
                    zlbVar.u(false);
                }
                olb olbVar3 = zlbVar.Y0;
                if (olbVar3 != null) {
                    olbVar3.set(null);
                }
                zlbVar.y();
                zlbVar.x();
                File file = zlbVar.H1;
                if (file != null && !zlbVar.w) {
                    try {
                        file.delete();
                    } catch (Exception unused) {
                    }
                }
                zlbVar.H1 = null;
                bm.g3(new ikb(zlbVar, (byte) 15), 16L);
                ulb ulbVar = zlbVar.G;
                if (ulbVar != null) {
                    ulbVar.f(false);
                }
                if (zlbVar.y2 != null) {
                    zlbVar.y2 = null;
                }
                zlbVar.m2 = null;
                zlb zlbVar2 = zlb.H2;
                if (zlbVar2 != null) {
                    zlbVar2.p(false);
                }
                zlb.H2 = null;
                ylb ylbVar2 = zlbVar.n;
                if (ylbVar2 != null) {
                    ylbVar2.setTag(R.id.bulletin_delegate_tag, null);
                }
                nib nibVar = zlbVar.m0;
                if (nibVar != null) {
                    nibVar.setTag(R.id.bulletin_delegate_tag, null);
                }
                nlb nlbVar = zlbVar.B0;
                if (nlbVar != null) {
                    nlbVar.b();
                    break;
                }
                break;
            case 8:
                zlbVar.a0(false);
                break;
            case 9:
                zlbVar.B0.setCameraThumb(zlbVar.z());
                elb elbVar = zlbVar.C0;
                if (elbVar != null) {
                    elbVar.destroy(true, null);
                    bm.E2(zlbVar.C0);
                    nlb nlbVar2 = zlbVar.B0;
                    if (nlbVar2 != null) {
                        nlbVar2.setCameraView(null);
                    }
                    zlbVar.C0 = null;
                    break;
                }
                break;
            case 10:
                zlbVar.B0.setCameraThumb(zlbVar.z());
                break;
            case 11:
                zlbVar.B0.setCameraThumb(zlbVar.z());
                break;
            case 12:
                ylb ylbVar3 = zlbVar.n;
                s83 s83Var = zlbVar.a;
                new m41(ylbVar3, s83Var).Q(R.raw.voip_invite, 36, bm.Q2(ki6.M0(2131744138, null), gyb.Rc, 0, new tkb(zlbVar, (byte) 1), s83Var)).k(true);
                break;
            case 13:
                zlbVar.l0(-1, false, true);
                break;
            case 14:
                zlbVar.l0(-1, false, true);
                break;
            case 15:
                WindowManager windowManager = zlbVar.f;
                if (windowManager != null && (ylbVar = zlbVar.n) != null && ylbVar.getParent() != null) {
                    windowManager.removeView(zlbVar.n);
                    break;
                }
                break;
            case 16:
                zlbVar.d(false);
                zlbVar.n2 = null;
                break;
            case 17:
                if (zlbVar.g0 == 1) {
                    zlbVar.l0(2, false, true);
                    break;
                }
                break;
            case 18:
                vkb vkbVar = zlbVar.e1;
                if (vkbVar != null) {
                    int i5 = -(bm.M(24.0f) + zlbVar.d1.getEditTextHeight());
                    vkbVar.setTranslationY(i5 - (zlbVar.a1 != null ? r0.getContentHeight() - bm.M(5.0f) : 0));
                    break;
                }
                break;
            case 19:
                zlbVar.e(1.0f, true, new ikb(zlbVar, (byte) 26));
                break;
            case 20:
                nlb nlbVar3 = zlbVar.B0;
                if (nlbVar3 != null) {
                    nlbVar3.c.b(zlbVar.E0.E ? (t79) zlbVar.D0.d : null);
                    break;
                }
                break;
            case 21:
                zlbVar.m0(true);
                break;
            case 22:
                zlbVar.r();
                break;
            case 23:
                plb plbVar = zlbVar.d1;
                if (plbVar != null) {
                    plbVar.m();
                    break;
                }
                break;
            case 24:
                if (zlbVar.h0 == -1 && zlbVar.g0 == 1) {
                    plb plbVar2 = zlbVar.d1;
                    if (!plbVar2.p0 && !plbVar2.O1) {
                        w2c w2cVar = zlbVar.a1;
                        if (!w2cVar.Q) {
                            vkb vkbVar2 = zlbVar.e1;
                            if (vkbVar2.N) {
                                vkbVar2.d(false, true);
                                break;
                            } else {
                                zlbVar.l0(0, false, true);
                                dlb dlbVar2 = zlbVar.w1;
                                if (dlbVar2 != null) {
                                    dlbVar2.L0(2);
                                    dlbVar2.Q1 = true;
                                    dlbVar2.f0(true);
                                    zlbVar.w1.n0 = true;
                                    break;
                                }
                            }
                        } else {
                            w2cVar.Q = false;
                            if (w2cVar.F && w2cVar.h == null) {
                                w2cVar.H = true;
                                q2c q2cVar = w2cVar.a;
                                if (q2cVar != null) {
                                    q2cVar.Q(true);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 25:
                zlbVar.O1 = true;
                zlbVar.c1.setShareEnabled(false);
                ft3 ft3Var = zlbVar.f1;
                ft3Var.getClass();
                ft3Var.c(ki6.N0("VideoConvertFail"));
                break;
            case 27:
                dkb dkbVar = zlbVar.r0;
                if (dkbVar != null) {
                    dkbVar.dismiss();
                }
                zlbVar.J(2, true);
                break;
            case 28:
                if (!zlbVar.L1.b0 && zlbVar.r0 != null && (olbVar = zlbVar.Y0) != null) {
                    olbVar.g(new jkb(zlbVar, b3), olbVar, zlbVar.x1, zlbVar.A1);
                }
                zlbVar.J(1, true);
                break;
            default:
                zlbVar.j0(false);
                zlbVar.f2 = null;
                break;
        }
    }
}
