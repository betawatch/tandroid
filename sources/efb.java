// default package

import android.graphics.Bitmap;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class efb implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ugb b;

    public /* synthetic */ efb(ugb ugbVar, byte b) {
        this.a = b;
        this.b = ugbVar;
    }

    @Override // shc
    public final void a(Object obj) {
        boolean z;
        nxb nxbVar;
        qfb qfbVar;
        byte b = this.a;
        int i = 0;
        ugb ugbVar = this.b;
        switch (b) {
            case 0:
                qm4 qm4Var = ugbVar.s;
                float floatValue = ((Float) obj).floatValue();
                qm4Var.o = floatValue;
                qm4Var.n = qm4.f(floatValue);
                qm4Var.g();
                break;
            case 1:
                qm4 qm4Var2 = ugbVar.s;
                qm4Var2.p = ((Float) obj).floatValue();
                qm4Var2.i();
                break;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                cdb cdbVar = ugbVar.L1;
                if (cdbVar != null) {
                    gl.x2(cdbVar.g0);
                    ugbVar.L1.g0 = bitmap;
                    yeb yebVar = ugbVar.r0;
                    if (yebVar != null) {
                        yebVar.J0(bitmap);
                        break;
                    }
                }
                break;
            case 3:
                cdb cdbVar2 = (cdb) obj;
                ugbVar.W(cdbVar2, false);
                int i2 = ugbVar.c;
                dbb O1 = fg7.s1(i2).O1();
                gl6 gl6Var = O1.e;
                int i3 = O1.a;
                ArrayList arrayList = O1.h;
                ArrayList arrayList2 = O1.g;
                cbb cbbVar = new cbb(O1, cdbVar2);
                boolean z2 = cdbVar2.g;
                long j = cbbVar.K;
                if (z2) {
                    HashMap hashMap = (HashMap) gl6Var.f(j);
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        gl6Var.k(j, hashMap);
                    }
                    hashMap.put(Integer.valueOf(cdbVar2.f), cbbVar);
                } else {
                    O1.c(j, cbbVar, O1.b, false);
                }
                O1.c(j, cbbVar, O1.c, true);
                if (j != bgc.h(i3).n) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= arrayList2.size()) {
                            z = false;
                        } else if (bh3.n(((TL_stories.PeerStories) arrayList2.get(i4)).peer) == j) {
                            arrayList2.add(0, (TL_stories.PeerStories) arrayList2.remove(i4));
                            z = true;
                        } else {
                            i4++;
                        }
                    }
                    if (!z) {
                        int i5 = 0;
                        while (true) {
                            if (i5 < arrayList.size()) {
                                if (bh3.n(((TL_stories.PeerStories) arrayList.get(i5)).peer) == j) {
                                    arrayList.add(0, (TL_stories.PeerStories) arrayList.remove(i5));
                                    z = true;
                                } else {
                                    i5++;
                                }
                            }
                        }
                    }
                    if (!z) {
                        TL_stories.TL_peerStories tL_peerStories = new TL_stories.TL_peerStories();
                        tL_peerStories.peer = fg7.s1(i3).y1(j);
                        O1.d0(j, tL_peerStories);
                        arrayList2.add(0, tL_peerStories);
                        O1.Q(j);
                    }
                }
                cbbVar.d();
                nr7.f(i3).k(nr7.y5, new Object[0]);
                if (cdbVar2.c && !cdbVar2.g) {
                    fg7.s1(i2).O1().w.b(cdbVar2);
                }
                if (cdbVar2.e1 != 0) {
                    ConnectionsManager.getInstance(cdbVar2.a).cancelRequest(cdbVar2.e1, true);
                    break;
                }
                break;
            case 4:
                e39 e39Var = (e39) obj;
                if (ugbVar.D0 != null) {
                    ugbVar.E0.setLink(e39Var == null ? null : e39Var.a);
                    igb igbVar = ugbVar.B0;
                    if (igbVar != null) {
                        igbVar.c.b(ugbVar.E0.E ? (e39) ugbVar.D0.e : null);
                        break;
                    }
                }
                break;
            case 5:
                Integer num = (Integer) obj;
                cdb cdbVar3 = ugbVar.L1;
                if (cdbVar3 != null) {
                    cdbVar3.I0 = num.intValue();
                    fg7.e1().edit().putInt("story_period", num.intValue()).apply();
                    break;
                }
                break;
            case 6:
                d73 d73Var = ugbVar.a;
                int intValue = ((Integer) obj).intValue() / 3600;
                z11 z11Var = new a21(ugbVar.b, new az((byte) 15)).a;
                WindowManager.LayoutParams layout = z11Var.getLayout();
                if (layout != null) {
                    layout.height = -2;
                    layout.width = ugbVar.r.getWidth();
                    layout.y = (int) (ugbVar.r.getY() + gl.M(56.0f));
                    a21 a21Var = z11Var.a;
                    a21Var.getWindow().setAttributes(a21Var.b);
                }
                z11Var.setTouchable(true);
                new p31(z11Var, d73Var).G(R.raw.fire_on, 3, gl.O2(ve6.G(intValue, "StoryPeriodPremium", new Object[0]), ctb.Xc, 0, new ofb(ugbVar, (byte) 1), d73Var)).k(true);
                break;
            case 7:
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue() && (nxbVar = ugbVar.a1) != null && nxbVar.Q) {
                    nxbVar.Q = false;
                    if (nxbVar.F && nxbVar.h == null) {
                        nxbVar.H = true;
                        gxb gxbVar = nxbVar.a;
                        if (gxbVar != null) {
                            gxbVar.h1(true);
                        }
                    }
                }
                ugbVar.Y0.x(2, bool.booleanValue());
                ugbVar.Z0.clearAnimation();
                yo8.s(ugbVar.Z0.animate(), bool.booleanValue() ? 0.0f : 1.0f, 120L);
                h31 h31Var = h31.x;
                if (h31Var != null && h31Var.a == 2) {
                    h31Var.l();
                    break;
                }
                break;
            case 8:
                ugbVar.j();
                ugbVar.k();
                ugbVar.g((Runnable) obj);
                break;
            case 9:
                dm2 dm2Var = (dm2) obj;
                igb igbVar2 = ugbVar.B0;
                ugbVar.A0 = dm2Var;
                igbVar2.o(dm2Var);
                ugbVar.J0.setSelected(dm2Var);
                zfb zfbVar = ugbVar.C0;
                if (zfbVar != null) {
                    zfbVar.recordHevc = !ugbVar.B0.i();
                }
                ugbVar.H0.setDrawable(new em2(dm2Var, false));
                ugbVar.c0(ugbVar.I0, ugbVar.J0.e, true);
                ugbVar.P0.e(true, ugbVar.B0.i() ? ugbVar.B0.getFilledProgress() : 0.0f);
                gw4 gw4Var = ugbVar.N0;
                if (gw4Var != null) {
                    gw4Var.setMultipleOnClick(ugbVar.B0.i());
                    ugbVar.N0.setMaxCount(Math.min(10, dm2.b() - ugbVar.B0.getFilledCount()));
                    break;
                }
                break;
            case 10:
                ugbVar.P = true;
                ugbVar.p(true);
                gl.e3(new un0((shc) obj, (byte) 14), 210L);
                break;
            case 11:
                Integer num2 = (Integer) obj;
                if (!ugbVar.Q1 && !ugbVar.R1) {
                    int intValue2 = num2.intValue();
                    ugbVar.P1 = intValue2;
                    ugbVar.p0.a(intValue2 == -1, true);
                    ugbVar.i0(ugbVar.P1 == 1 && !ugbVar.J0.e, true);
                    ugbVar.R0.a(num2.intValue());
                    la9 la9Var = ugbVar.P0;
                    boolean z3 = num2.intValue() == 1;
                    la9Var.o0 = -1.0f;
                    la9Var.p0 = z3;
                    la9Var.invalidate();
                    if (num2.intValue() == -1) {
                        zfb zfbVar2 = ugbVar.C0;
                        if (zfbVar2 != null && zfbVar2.isDual()) {
                            ugbVar.C0.toggleDual();
                        }
                        lj5 lj5Var = ugbVar.m1;
                        if (lj5Var != null) {
                            lj5Var.f(true);
                        }
                        lj5 lj5Var2 = ugbVar.n1;
                        if (lj5Var2 != null) {
                            lj5Var2.f(true);
                        }
                        lj5 lj5Var3 = ugbVar.X0;
                        if (lj5Var3 != null) {
                            lj5Var3.f(true);
                        }
                        ugbVar.B0.o(null);
                        ugbVar.B0.b();
                        ugbVar.J0.setSelected((dm2) null);
                        zfb zfbVar3 = ugbVar.C0;
                        if (zfbVar3 != null) {
                            zfbVar3.recordHevc = !ugbVar.B0.i();
                        }
                    }
                    ugbVar.J0.a(false, true);
                    ugbVar.m0(true);
                    break;
                }
                break;
            case 12:
                Float f = (Float) obj;
                la9 la9Var2 = ugbVar.P0;
                la9Var2.o0 = f.floatValue();
                la9Var2.invalidate();
                ugbVar.P0.setVisibility(f.floatValue() <= -1.0f ? 8 : 0);
                ugbVar.P0.setAlpha(Utilities.l(f.floatValue() + 1.0f));
                ugbVar.Q0.setVisibility(f.floatValue() < 0.0f ? 0 : 8);
                ugbVar.Q0.setAlpha(gl.y1(f.floatValue(), 0.0f, -1.0f));
                ugbVar.Q0.setScaleX(gl.S1(0.8f, 1.0f, gl.y1(f.floatValue(), 0.0f, -1.0f)));
                ugbVar.Q0.setScaleY(gl.S1(0.8f, 1.0f, gl.y1(f.floatValue(), 0.0f, -1.0f)));
                ugbVar.Q0.setTranslationY(gl.V1(gl.y1(f.floatValue(), 0.0f, -1.0f), gl.M(12.0f), 0));
                if (f.floatValue() < 0.0f) {
                    ugbVar.d(false);
                    break;
                }
                break;
            case 13:
                Integer num3 = (Integer) obj;
                if (ugbVar.L1 != null) {
                    kgb kgbVar = ugbVar.d1;
                    if (!kgbVar.O1) {
                        kgbVar.clearFocus();
                        if (num3.intValue() != 5) {
                            if (num3.intValue() != 0) {
                                if (num3.intValue() != 1) {
                                    if (num3.intValue() != 2) {
                                        if (num3.intValue() != 4) {
                                            if (num3.intValue() == 3) {
                                                ugbVar.l0(3, false, true);
                                                break;
                                            }
                                        } else {
                                            ugbVar.l0(1, false, true);
                                            break;
                                        }
                                    } else {
                                        ugbVar.t();
                                        ugbVar.G();
                                        yfb yfbVar = ugbVar.w1;
                                        if (yfbVar != null) {
                                            yfbVar.Q0(1);
                                            yfbVar.z0();
                                            break;
                                        }
                                    }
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
                                ugbVar.l0(0, false, true);
                                yfb yfbVar3 = ugbVar.w1;
                                if (yfbVar3 != null) {
                                    yfbVar3.C0 = false;
                                    yfbVar3.Q0(0);
                                    yfbVar3.C0(null, true);
                                    break;
                                }
                            }
                        } else {
                            ugbVar.X();
                            break;
                        }
                    }
                }
                break;
            case 14:
                FrameLayout frameLayout = ugbVar.Z0;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(ugbVar.h0 == 2 ? gl.M(68.0f) : gl.M(64.0f) + (-(gl.M(12.0f) + ugbVar.d1.getEditTextHeight())));
                }
                qfb qfbVar2 = ugbVar.e1;
                if (qfbVar2 != null) {
                    int i6 = -(gl.M(24.0f) + ugbVar.d1.getEditTextHeight());
                    qfbVar2.setTranslationY(i6 - (ugbVar.a1 == null ? 0 : r1.getContentHeight() - gl.M(5.0f)));
                }
                h31 h31Var2 = h31.x;
                if (h31Var2 != null && h31Var2.a == 2) {
                    h31Var2.l();
                }
                if (ugbVar.d1.p0 && (qfbVar = ugbVar.e1) != null) {
                    qfbVar.d(false, true);
                    break;
                }
                break;
            case 15:
                web webVar = (web) obj;
                cdb cdbVar4 = ugbVar.L1;
                if (cdbVar4 != null) {
                    cdbVar4.E0 = webVar;
                }
                ArrayList arrayList3 = ugbVar.I1;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    while (i < size) {
                        Object obj2 = arrayList3.get(i);
                        i++;
                        ((cdb) obj2).E0 = webVar;
                    }
                    break;
                }
                break;
            case 16:
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                cdb cdbVar5 = ugbVar.L1;
                if (cdbVar5 != null) {
                    if (inputPeer == null) {
                        inputPeer = new TLRPC.TL_inputPeerSelf();
                    }
                    cdbVar5.v0 = inputPeer;
                    ArrayList arrayList4 = ugbVar.I1;
                    if (arrayList4 != null) {
                        int size2 = arrayList4.size();
                        while (i < size2) {
                            Object obj3 = arrayList4.get(i);
                            i++;
                            ((cdb) obj3).v0 = ugbVar.L1.v0;
                        }
                        break;
                    }
                }
                break;
            case 17:
                HashSet hashSet = (HashSet) obj;
                cdb cdbVar6 = ugbVar.L1;
                if (cdbVar6 != null) {
                    cdbVar6.w0 = hashSet;
                    ArrayList arrayList5 = ugbVar.I1;
                    if (arrayList5 != null) {
                        int size3 = arrayList5.size();
                        while (i < size3) {
                            Object obj4 = arrayList5.get(i);
                            i++;
                            ((cdb) obj4).w0 = hashSet;
                        }
                        break;
                    }
                }
                break;
            case 18:
                Bitmap bitmap2 = (Bitmap) obj;
                cdb cdbVar7 = ugbVar.L1;
                if (cdbVar7 != null) {
                    Bitmap bitmap3 = cdbVar7.g0;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    ugbVar.L1.g0 = bitmap2;
                    yeb yebVar2 = ugbVar.r0;
                    if (yebVar2 != null) {
                        yebVar2.J0(bitmap2);
                        break;
                    }
                }
                break;
            case 19:
                ugbVar.z0 = (web) obj;
                break;
            case 20:
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) obj;
                d7a d7aVar = ugbVar.p0;
                ugbVar.y0 = inputPeer2;
                d7aVar.set(inputPeer2);
                break;
            default:
                TLRPC.InputPeer inputPeer3 = (TLRPC.InputPeer) obj;
                d7a d7aVar2 = ugbVar.p0;
                ugbVar.y0 = inputPeer3;
                d7aVar2.set(inputPeer3);
                break;
        }
    }
}
