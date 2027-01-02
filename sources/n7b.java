// default package

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class n7b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e9b b;

    public /* synthetic */ n7b(e9b e9bVar, byte b) {
        this.a = b;
        this.b = e9bVar;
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
        d9b d9bVar;
        u8b u8bVar;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 2;
        e9b e9bVar = this.b;
        switch (b) {
            case 0:
                e9bVar.q();
                break;
            case 1:
                if (e9bVar.x2 >= 0) {
                    rd7.g1().edit().putFloat("frontflash_warmth", e9bVar.s.o).putFloat("frontflash_intensity", e9bVar.s.p).apply();
                }
                e9bVar.s.e(0.0f, 240L, null);
                e9bVar.I0.setSelected(false);
                break;
            case 2:
                e9bVar.getClass();
                e9bVar.e(1.0f, true, new n7b(e9bVar, (byte) 5));
                e9bVar.f1.b(true, true);
                break;
            case 3:
                e9bVar.k();
                e9bVar.a2 = false;
                int i2 = e9bVar.c;
                if (e9bVar.O1 == null) {
                    e9bVar.p(true);
                    break;
                } else {
                    e9bVar.x();
                    o7b o7bVar = new o7b(e9bVar, b2);
                    if (e9bVar.L1 == null) {
                        s5b s5bVar = e9bVar.O1;
                        if (s5bVar.K && !s5bVar.v() && !s5bVar.g) {
                            long j = s5bVar.h0;
                            if (j > 0 && !s5bVar.n) {
                                long j2 = (long) ((s5bVar.a0 - s5bVar.Z) * j);
                                if (j2 < 68999) {
                                    arrayList = null;
                                } else {
                                    arrayList = new ArrayList();
                                    s5bVar.a0 = (59000.0f / s5bVar.h0) + s5bVar.Z;
                                    arrayList.add(s5bVar);
                                    long j3 = 59000;
                                    long j4 = 59000;
                                    while (j4 < j2) {
                                        if (Math.min(j3, j2 - j4) >= 1000) {
                                            long j5 = j3;
                                            s5b g = s5bVar.g();
                                            float f = s5bVar.Z;
                                            float f2 = s5bVar.h0;
                                            g.Z = (j4 / f2) + f;
                                            g.a0 = ((r5 + j4) / f2) + s5bVar.Z;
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
                                e9bVar.L1 = arrayList;
                                if (arrayList != null) {
                                    e9bVar.M1 = new ArrayList();
                                    e9bVar.N1 = new ArrayList();
                                    for (int i3 = i; i3 < e9bVar.L1.size(); i3 = tm6.i(i3, i3, 1, e9bVar.N1)) {
                                        e9bVar.M1.add(Integer.valueOf(i3));
                                    }
                                }
                            }
                        }
                        i = 0;
                        arrayList = null;
                        e9bVar.L1 = arrayList;
                        if (arrayList != null) {
                        }
                    } else {
                        i = 0;
                    }
                    if (e9bVar.L1 != null) {
                        ArrayList arrayList2 = e9bVar.N1;
                        int size = arrayList2.size();
                        int i4 = i;
                        while (i4 < size) {
                            Object obj = arrayList2.get(i4);
                            i4++;
                            Integer num = (Integer) obj;
                            if (e9bVar.M1.contains(num)) {
                                s5b s5bVar2 = (s5b) e9bVar.L1.get(num.intValue());
                                s5b s5bVar3 = e9bVar.O1;
                                if (s5bVar3 == s5bVar2) {
                                    CharSequence[] charSequenceArr = new CharSequence[1];
                                    charSequenceArr[i] = e9bVar.g1.getText();
                                    ArrayList Z = rd7.w1(i2).q5() ? ut6.e0(i2).Z(charSequenceArr, true, true) : new ArrayList();
                                    CharSequence[] charSequenceArr2 = new CharSequence[1];
                                    charSequenceArr2[i] = e9bVar.O1.C0;
                                    ArrayList Z2 = rd7.w1(i2).q5() ? ut6.e0(i2).Z(charSequenceArr2, true, true) : new ArrayList();
                                    s5b s5bVar4 = e9bVar.O1;
                                    s5bVar4.k = (TextUtils.equals(s5bVar4.C0, charSequenceArr[i]) && ut6.N(Z, Z2)) ? i : 1;
                                    e9bVar.O1.C0 = new SpannableString(e9bVar.g1.getText());
                                } else if (s5bVar2.C0 == null) {
                                    s5bVar3.k = i;
                                    s5bVar3.C0 = new SpannableString("");
                                }
                                o7bVar.a(s5bVar2);
                                i = 0;
                            }
                        }
                    } else {
                        CharSequence[] charSequenceArr3 = {e9bVar.g1.getText()};
                        ArrayList Z3 = rd7.w1(i2).q5() ? ut6.e0(i2).Z(charSequenceArr3, true, true) : new ArrayList();
                        ArrayList Z4 = rd7.w1(i2).q5() ? ut6.e0(i2).Z(new CharSequence[]{e9bVar.O1.C0}, true, true) : new ArrayList();
                        s5b s5bVar5 = e9bVar.O1;
                        s5bVar5.k = (TextUtils.equals(s5bVar5.C0, charSequenceArr3[0]) && ut6.N(Z3, Z4)) ? false : true;
                        e9bVar.O1.C0 = new SpannableString(e9bVar.g1.getText());
                        o7bVar.a(e9bVar.O1);
                    }
                    long j6 = yhf.h(i2).n;
                    r2c r2cVar = e9bVar.O1.v0;
                    if (r2cVar != null && !(r2cVar instanceof a3c)) {
                        j6 = pth.m(r2cVar);
                    }
                    e9bVar.O1 = null;
                    e9bVar.w = true;
                    e9bVar.x = j6;
                    e9bVar.G2 = true;
                    e9bVar.m();
                    po9 po9Var = new po9(e9bVar, j6, (byte) 10);
                    w8b w8bVar = e9bVar.y;
                    if (w8bVar != null) {
                        w8bVar.b(j6, po9Var);
                    } else {
                        po9Var.run();
                    }
                    rd7.g1().edit().putInt("storyhint2", 2).apply();
                    break;
                }
                break;
            case 4:
                s5b s5bVar6 = e9bVar.O1;
                if (s5bVar6 != null) {
                    s5bVar6.y0 = !s5bVar6.y0;
                    u8b u8bVar2 = e9bVar.b1;
                    if (u8bVar2 != null) {
                        u8bVar2.u(s5bVar6);
                    }
                    j8b j8bVar = e9bVar.z1;
                    if (j8bVar != null && j8bVar.v0 != null) {
                        while (r7 < e9bVar.z1.v0.getChildCount()) {
                            View childAt = e9bVar.z1.v0.getChildAt(r7);
                            if (childAt instanceof z47) {
                                ((z47) childAt).setupTheme(e9bVar.O1);
                            }
                            r7++;
                        }
                    }
                    e9bVar.o0(true);
                    break;
                }
                break;
            case 5:
            case 26:
                e9bVar.O();
                break;
            case 6:
                e9bVar.p(true);
                break;
            case 7:
                e9bVar.d = false;
                pm.P3(e9bVar.b);
                if (e9bVar.F0 != null) {
                    if (e9bVar.U1) {
                        CameraController.getInstance().stopVideoRecording(e9bVar.F0.getCameraSession(), false);
                    }
                    e9bVar.u(false);
                }
                u8b u8bVar3 = e9bVar.b1;
                if (u8bVar3 != null) {
                    u8bVar3.set(null);
                }
                e9bVar.y();
                e9bVar.x();
                File file = e9bVar.K1;
                if (file != null && !e9bVar.w) {
                    try {
                        file.delete();
                    } catch (Exception unused) {
                    }
                }
                e9bVar.K1 = null;
                pm.i3(new n7b(e9bVar, (byte) 15), 16L);
                a9b a9bVar = e9bVar.J;
                if (a9bVar != null) {
                    a9bVar.f(false);
                }
                if (e9bVar.B2 != null) {
                    e9bVar.B2 = null;
                }
                e9bVar.p2 = null;
                e9b e9bVar2 = e9b.K2;
                if (e9bVar2 != null) {
                    e9bVar2.p(false);
                }
                e9b.K2 = null;
                d9b d9bVar2 = e9bVar.n;
                if (d9bVar2 != null) {
                    d9bVar2.setTag(R.id.bulletin_delegate_tag, null);
                }
                nia niaVar = e9bVar.p0;
                if (niaVar != null) {
                    niaVar.setTag(R.id.bulletin_delegate_tag, null);
                }
                t8b t8bVar = e9bVar.E0;
                if (t8bVar != null) {
                    t8bVar.b();
                    break;
                }
                break;
            case 8:
                e9bVar.a0(false);
                break;
            case 9:
                e9bVar.E0.setCameraThumb(e9bVar.z());
                k8b k8bVar = e9bVar.F0;
                if (k8bVar != null) {
                    k8bVar.destroy(true, null);
                    pm.F2(e9bVar.F0);
                    t8b t8bVar2 = e9bVar.E0;
                    if (t8bVar2 != null) {
                        t8bVar2.setCameraView(null);
                    }
                    e9bVar.F0 = null;
                    break;
                }
                break;
            case 10:
                e9bVar.E0.setCameraThumb(e9bVar.z());
                break;
            case 11:
                e9bVar.E0.setCameraThumb(e9bVar.z());
                break;
            case 12:
                d9b d9bVar3 = e9bVar.n;
                e53 e53Var = e9bVar.a;
                new d41(d9bVar3, e53Var).Q(R.raw.voip_invite, 36, pm.S2(md6.M0(2131743942, null), eve.Rc, 0, new z7b(e9bVar, (byte) 1), e53Var)).k(true);
                break;
            case 13:
                e9bVar.l0(-1, false, true);
                break;
            case 14:
                e9bVar.l0(-1, false, true);
                break;
            case 15:
                WindowManager windowManager = e9bVar.f;
                if (windowManager != null && (d9bVar = e9bVar.n) != null && d9bVar.getParent() != null) {
                    windowManager.removeView(e9bVar.n);
                    break;
                }
                break;
            case 16:
                e9bVar.d(false);
                e9bVar.q2 = null;
                break;
            case 17:
                if (e9bVar.j0 == 1) {
                    e9bVar.l0(2, false, true);
                    break;
                }
                break;
            case 18:
                b8b b8bVar = e9bVar.h1;
                if (b8bVar != null) {
                    int i5 = -(pm.M(24.0f) + e9bVar.g1.getEditTextHeight());
                    b8bVar.setTranslationY(i5 - (e9bVar.d1 != null ? r0.getContentHeight() - pm.M(5.0f) : 0));
                    break;
                }
                break;
            case 19:
                e9bVar.e(1.0f, true, new n7b(e9bVar, (byte) 26));
                break;
            case 20:
                t8b t8bVar3 = e9bVar.E0;
                if (t8bVar3 != null) {
                    t8bVar3.c.b(e9bVar.H0.H ? (c09) e9bVar.G0.d : null);
                    break;
                }
                break;
            case 21:
                e9bVar.m0(true);
                break;
            case 22:
                e9bVar.r();
                break;
            case 23:
                v8b v8bVar = e9bVar.g1;
                if (v8bVar != null) {
                    v8bVar.m();
                    break;
                }
                break;
            case 24:
                if (e9bVar.k0 == -1 && e9bVar.j0 == 1) {
                    v8b v8bVar2 = e9bVar.g1;
                    if (!v8bVar2.s0 && !v8bVar2.R1) {
                        sze szeVar = e9bVar.d1;
                        if (!szeVar.T) {
                            b8b b8bVar2 = e9bVar.h1;
                            if (b8bVar2.Q) {
                                b8bVar2.d(false, true);
                                break;
                            } else {
                                e9bVar.l0(0, false, true);
                                j8b j8bVar2 = e9bVar.z1;
                                if (j8bVar2 != null) {
                                    j8bVar2.L0(2);
                                    j8bVar2.V1 = true;
                                    j8bVar2.f0(true);
                                    e9bVar.z1.q0 = true;
                                    break;
                                }
                            }
                        } else {
                            szeVar.T = false;
                            if (szeVar.I && szeVar.h == null) {
                                szeVar.K = true;
                                lze lzeVar = szeVar.a;
                                if (lzeVar != null) {
                                    lzeVar.b1(true);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 25:
                e9bVar.R1 = true;
                e9bVar.f1.setShareEnabled(false);
                vq3 vq3Var = e9bVar.i1;
                vq3Var.getClass();
                vq3Var.c(md6.N0("VideoConvertFail"));
                break;
            case 27:
                j7b j7bVar = e9bVar.u0;
                if (j7bVar != null) {
                    j7bVar.dismiss();
                }
                e9bVar.J(2, true);
                break;
            case 28:
                if (!e9bVar.O1.b0 && e9bVar.u0 != null && (u8bVar = e9bVar.b1) != null) {
                    u8bVar.g(new o7b(e9bVar, b3), u8bVar, e9bVar.A1, e9bVar.D1);
                }
                e9bVar.J(1, true);
                break;
            default:
                e9bVar.j0(false);
                e9bVar.i2 = null;
                break;
        }
    }
}
