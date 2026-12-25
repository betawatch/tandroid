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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class ftb implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uub b;

    public /* synthetic */ ftb(uub uubVar, byte b) {
        this.a = b;
        this.b = uubVar;
    }

    @Override // cxc
    public final void a(Object obj) {
        boolean z;
        acc accVar;
        qtb qtbVar;
        byte b = this.a;
        byte b2 = 14;
        int i = 0;
        uub uubVar = this.b;
        switch (b) {
            case 0:
                lt4 lt4Var = uubVar.s;
                float floatValue = ((Float) obj).floatValue();
                lt4Var.o = floatValue;
                lt4Var.n = lt4.f(floatValue);
                lt4Var.g();
                break;
            case 1:
                lt4 lt4Var2 = uubVar.s;
                lt4Var2.p = ((Float) obj).floatValue();
                lt4Var2.i();
                break;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                crb crbVar = uubVar.O1;
                if (crbVar != null) {
                    cn.A2(crbVar.g0);
                    uubVar.O1.g0 = bitmap;
                    ysb ysbVar = uubVar.u0;
                    if (ysbVar != null) {
                        ysbVar.K0(bitmap);
                        break;
                    }
                }
                break;
            case 3:
                crb crbVar2 = (crb) obj;
                uubVar.W(crbVar2, false);
                int i2 = uubVar.c;
                uob S1 = cq7.w1(i2).S1();
                jv6 jv6Var = S1.e;
                int i3 = S1.a;
                ArrayList arrayList = S1.h;
                ArrayList arrayList2 = S1.g;
                tob tobVar = new tob(S1, crbVar2);
                boolean z2 = crbVar2.g;
                long j = tobVar.N;
                if (z2) {
                    HashMap hashMap = (HashMap) jv6Var.f(j);
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        jv6Var.k(j, hashMap);
                    }
                    hashMap.put(Integer.valueOf(crbVar2.f), tobVar);
                } else {
                    S1.c(j, tobVar, S1.b, false);
                }
                S1.c(j, tobVar, S1.c, true);
                if (j != yuc.h(i3).n) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= arrayList2.size()) {
                            z = false;
                        } else if (im3.n(((TL_stories.PeerStories) arrayList2.get(i4)).peer) == j) {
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
                                if (im3.n(((TL_stories.PeerStories) arrayList.get(i5)).peer) == j) {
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
                        tL_peerStories.peer = cq7.w1(i3).C1(j);
                        S1.d0(j, tL_peerStories);
                        arrayList2.add(0, tL_peerStories);
                        S1.Q(j);
                    }
                }
                tobVar.d();
                v28.f(i3).k(v28.E5, new Object[0]);
                if (crbVar2.c && !crbVar2.g) {
                    cq7.w1(i2).S1().w.b(crbVar2);
                }
                if (crbVar2.e1 != 0) {
                    ConnectionsManager.getInstance(crbVar2.a).cancelRequest(crbVar2.e1, true);
                    break;
                }
                break;
            case 4:
                gf9 gf9Var = (gf9) obj;
                if (uubVar.G0 != null) {
                    uubVar.H0.setLink(gf9Var == null ? null : gf9Var.a);
                    iub iubVar = uubVar.E0;
                    if (iubVar != null) {
                        iubVar.c.b(uubVar.H0.H ? (gf9) uubVar.G0.e : null);
                        break;
                    }
                }
                break;
            case 5:
                Integer num = (Integer) obj;
                crb crbVar3 = uubVar.O1;
                if (crbVar3 != null) {
                    crbVar3.I0 = num.intValue();
                    cq7.g1().edit().putInt("story_period", num.intValue()).apply();
                    break;
                }
                break;
            case 6:
                ab3 ab3Var = uubVar.a;
                int intValue = ((Integer) obj).intValue() / 3600;
                m41 m41Var = new n41(uubVar.b, new f10(b2)).a;
                WindowManager.LayoutParams layout = m41Var.getLayout();
                if (layout != null) {
                    layout.height = -2;
                    layout.width = uubVar.r.getWidth();
                    layout.y = (int) (uubVar.r.getY() + cn.M(56.0f));
                    n41 n41Var = m41Var.a;
                    n41Var.getWindow().setAttributes(n41Var.b);
                }
                m41Var.setTouchable(true);
                new b61(m41Var, ab3Var).G(R.raw.fire_on, 3, cn.R2(uo6.G(intValue, "StoryPeriodPremium", new Object[0]), d7c.Rc, 0, new otb(uubVar, (byte) 2), ab3Var)).k(true);
                break;
            case 7:
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue() && (accVar = uubVar.d1) != null && accVar.T) {
                    accVar.T = false;
                    if (accVar.I && accVar.h == null) {
                        accVar.K = true;
                        sbc sbcVar = accVar.a;
                        if (sbcVar != null) {
                            sbcVar.a0(true);
                        }
                    }
                }
                uubVar.b1.x(2, bool.booleanValue());
                uubVar.c1.clearAnimation();
                k09.t(uubVar.c1.animate(), bool.booleanValue() ? 0.0f : 1.0f, 120L);
                u51 u51Var = u51.x;
                if (u51Var != null && u51Var.a == 2) {
                    u51Var.l();
                    break;
                }
                break;
            case 8:
                uubVar.j();
                uubVar.k();
                uubVar.g((Runnable) obj);
                break;
            case 9:
                pp2 pp2Var = (pp2) obj;
                iub iubVar2 = uubVar.E0;
                uubVar.D0 = pp2Var;
                iubVar2.o(pp2Var);
                uubVar.M0.setSelected(pp2Var);
                ztb ztbVar = uubVar.F0;
                if (ztbVar != null) {
                    ztbVar.recordHevc = !uubVar.E0.i();
                }
                uubVar.K0.setDrawable(new qp2(pp2Var, false));
                uubVar.c0(uubVar.L0, uubVar.M0.e, true);
                uubVar.S0.e(true, uubVar.E0.i() ? uubVar.E0.getFilledProgress() : 0.0f);
                n35 n35Var = uubVar.Q0;
                if (n35Var != null) {
                    n35Var.setMultipleOnClick(uubVar.E0.i());
                    uubVar.Q0.setMaxCount(Math.min(10, pp2.b() - uubVar.E0.getFilledCount()));
                    break;
                }
                break;
            case 10:
                uubVar.S = true;
                uubVar.p(true);
                cn.h3(new hq0((cxc) obj, b2), 210L);
                break;
            case 11:
                Integer num2 = (Integer) obj;
                if (!uubVar.T1 && !uubVar.U1) {
                    int intValue2 = num2.intValue();
                    uubVar.S1 = intValue2;
                    uubVar.s0.a(intValue2 == -1, true);
                    uubVar.i0(uubVar.S1 == 1 && !uubVar.M0.e, true);
                    uubVar.U0.a(num2.intValue());
                    nm9 nm9Var = uubVar.S0;
                    boolean z3 = num2.intValue() == 1;
                    nm9Var.r0 = -1.0f;
                    nm9Var.s0 = z3;
                    nm9Var.invalidate();
                    if (num2.intValue() == -1) {
                        ztb ztbVar2 = uubVar.F0;
                        if (ztbVar2 != null && ztbVar2.isDual()) {
                            uubVar.F0.toggleDual();
                        }
                        ss5 ss5Var = uubVar.p1;
                        if (ss5Var != null) {
                            ss5Var.f(true);
                        }
                        ss5 ss5Var2 = uubVar.q1;
                        if (ss5Var2 != null) {
                            ss5Var2.f(true);
                        }
                        ss5 ss5Var3 = uubVar.a1;
                        if (ss5Var3 != null) {
                            ss5Var3.f(true);
                        }
                        uubVar.E0.o(null);
                        uubVar.E0.b();
                        uubVar.M0.setSelected((pp2) null);
                        ztb ztbVar3 = uubVar.F0;
                        if (ztbVar3 != null) {
                            ztbVar3.recordHevc = !uubVar.E0.i();
                        }
                    }
                    uubVar.M0.a(false, true);
                    uubVar.m0(true);
                    break;
                }
                break;
            case 12:
                Float f = (Float) obj;
                nm9 nm9Var2 = uubVar.S0;
                nm9Var2.r0 = f.floatValue();
                nm9Var2.invalidate();
                uubVar.S0.setVisibility(f.floatValue() <= -1.0f ? 8 : 0);
                uubVar.S0.setAlpha(Utilities.l(f.floatValue() + 1.0f));
                uubVar.T0.setVisibility(f.floatValue() < 0.0f ? 0 : 8);
                uubVar.T0.setAlpha(cn.B1(f.floatValue(), 0.0f, -1.0f));
                uubVar.T0.setScaleX(cn.V1(0.8f, 1.0f, cn.B1(f.floatValue(), 0.0f, -1.0f)));
                uubVar.T0.setScaleY(cn.V1(0.8f, 1.0f, cn.B1(f.floatValue(), 0.0f, -1.0f)));
                uubVar.T0.setTranslationY(cn.Y1(cn.B1(f.floatValue(), 0.0f, -1.0f), cn.M(12.0f), 0));
                if (f.floatValue() < 0.0f) {
                    uubVar.d(false);
                    break;
                }
                break;
            case 13:
                Integer num3 = (Integer) obj;
                if (uubVar.O1 != null) {
                    kub kubVar = uubVar.g1;
                    if (!kubVar.R1) {
                        kubVar.clearFocus();
                        if (num3.intValue() != 5) {
                            if (num3.intValue() != 0) {
                                if (num3.intValue() != 1) {
                                    if (num3.intValue() != 2) {
                                        if (num3.intValue() != 4) {
                                            if (num3.intValue() == 3) {
                                                uubVar.l0(3, false, true);
                                                break;
                                            }
                                        } else {
                                            uubVar.l0(1, false, true);
                                            break;
                                        }
                                    } else {
                                        uubVar.t();
                                        uubVar.G();
                                        ytb ytbVar = uubVar.z1;
                                        if (ytbVar != null) {
                                            ytbVar.L0(1);
                                            ytbVar.t0();
                                            break;
                                        }
                                    }
                                } else {
                                    uubVar.l0(0, false, true);
                                    ytb ytbVar2 = uubVar.z1;
                                    if (ytbVar2 != null) {
                                        ytbVar2.L0(2);
                                        ytbVar2.V1 = true;
                                        ytbVar2.f0(true);
                                        uubVar.z1.q0 = true;
                                        break;
                                    }
                                }
                            } else {
                                uubVar.l0(0, false, true);
                                ytb ytbVar3 = uubVar.z1;
                                if (ytbVar3 != null) {
                                    ytbVar3.q0 = false;
                                    ytbVar3.L0(0);
                                    ytbVar3.x0(null, true);
                                    break;
                                }
                            }
                        } else {
                            uubVar.X();
                            break;
                        }
                    }
                }
                break;
            case 14:
                FrameLayout frameLayout = uubVar.c1;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(uubVar.k0 == 2 ? cn.M(68.0f) : cn.M(64.0f) + (-(cn.M(12.0f) + uubVar.g1.getEditTextHeight())));
                }
                qtb qtbVar2 = uubVar.h1;
                if (qtbVar2 != null) {
                    int i6 = -(cn.M(24.0f) + uubVar.g1.getEditTextHeight());
                    qtbVar2.setTranslationY(i6 - (uubVar.d1 == null ? 0 : r1.getContentHeight() - cn.M(5.0f)));
                }
                u51 u51Var2 = u51.x;
                if (u51Var2 != null && u51Var2.a == 2) {
                    u51Var2.l();
                }
                if (uubVar.g1.s0 && (qtbVar = uubVar.h1) != null) {
                    qtbVar.d(false, true);
                    break;
                }
                break;
            case 15:
                wsb wsbVar = (wsb) obj;
                crb crbVar4 = uubVar.O1;
                if (crbVar4 != null) {
                    crbVar4.E0 = wsbVar;
                }
                ArrayList arrayList3 = uubVar.L1;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    while (i < size) {
                        Object obj2 = arrayList3.get(i);
                        i++;
                        ((crb) obj2).E0 = wsbVar;
                    }
                    break;
                }
                break;
            case 16:
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                crb crbVar5 = uubVar.O1;
                if (crbVar5 != null) {
                    if (inputPeer == null) {
                        inputPeer = new TLRPC.TL_inputPeerSelf();
                    }
                    crbVar5.v0 = inputPeer;
                    ArrayList arrayList4 = uubVar.L1;
                    if (arrayList4 != null) {
                        int size2 = arrayList4.size();
                        while (i < size2) {
                            Object obj3 = arrayList4.get(i);
                            i++;
                            ((crb) obj3).v0 = uubVar.O1.v0;
                        }
                        break;
                    }
                }
                break;
            case 17:
                HashSet hashSet = (HashSet) obj;
                crb crbVar6 = uubVar.O1;
                if (crbVar6 != null) {
                    crbVar6.w0 = hashSet;
                    ArrayList arrayList5 = uubVar.L1;
                    if (arrayList5 != null) {
                        int size3 = arrayList5.size();
                        while (i < size3) {
                            Object obj4 = arrayList5.get(i);
                            i++;
                            ((crb) obj4).w0 = hashSet;
                        }
                        break;
                    }
                }
                break;
            case 18:
                Bitmap bitmap2 = (Bitmap) obj;
                crb crbVar7 = uubVar.O1;
                if (crbVar7 != null) {
                    Bitmap bitmap3 = crbVar7.g0;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    uubVar.O1.g0 = bitmap2;
                    ysb ysbVar2 = uubVar.u0;
                    if (ysbVar2 != null) {
                        ysbVar2.K0(bitmap2);
                        break;
                    }
                }
                break;
            case 19:
                uubVar.C0 = (wsb) obj;
                break;
            case 20:
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) obj;
                tja tjaVar = uubVar.s0;
                uubVar.B0 = inputPeer2;
                tjaVar.set(inputPeer2);
                break;
            default:
                TLRPC.InputPeer inputPeer3 = (TLRPC.InputPeer) obj;
                tja tjaVar2 = uubVar.s0;
                uubVar.B0 = inputPeer3;
                tjaVar2.set(inputPeer3);
                break;
        }
    }
}
