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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lhb implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bjb b;

    public /* synthetic */ lhb(bjb bjbVar, byte b) {
        this.a = b;
        this.b = bjbVar;
    }

    @Override // fkc
    public final void a(Object obj) {
        boolean z;
        xzb xzbVar;
        xhb xhbVar;
        byte b = this.a;
        int i = 0;
        bjb bjbVar = this.b;
        switch (b) {
            case 0:
                tn4 tn4Var = bjbVar.s;
                float floatValue = ((Float) obj).floatValue();
                tn4Var.o = floatValue;
                tn4Var.n = tn4.f(floatValue);
                tn4Var.g();
                break;
            case 1:
                tn4 tn4Var2 = bjbVar.s;
                tn4Var2.p = ((Float) obj).floatValue();
                tn4Var2.i();
                break;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                lfb lfbVar = bjbVar.L1;
                if (lfbVar != null) {
                    pl.y2(lfbVar.g0);
                    bjbVar.L1.g0 = bitmap;
                    fhb fhbVar = bjbVar.r0;
                    if (fhbVar != null) {
                        fhbVar.J0(bitmap);
                        break;
                    }
                }
                break;
            case 3:
                lfb lfbVar2 = (lfb) obj;
                bjbVar.W(lfbVar2, false);
                int i2 = bjbVar.c;
                mdb O1 = kh7.s1(i2).O1();
                lm6 lm6Var = O1.e;
                int i3 = O1.a;
                ArrayList arrayList = O1.h;
                ArrayList arrayList2 = O1.g;
                ldb ldbVar = new ldb(O1, lfbVar2);
                boolean z2 = lfbVar2.g;
                long j = ldbVar.K;
                if (z2) {
                    HashMap hashMap = (HashMap) lm6Var.f(j);
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        lm6Var.k(j, hashMap);
                    }
                    hashMap.put(Integer.valueOf(lfbVar2.f), ldbVar);
                } else {
                    O1.c(j, ldbVar, O1.b, false);
                }
                O1.c(j, ldbVar, O1.c, true);
                if (j != nic.h(i3).n) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= arrayList2.size()) {
                            z = false;
                        } else if (uh3.n(((TL_stories.PeerStories) arrayList2.get(i4)).peer) == j) {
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
                                if (uh3.n(((TL_stories.PeerStories) arrayList.get(i5)).peer) == j) {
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
                        tL_peerStories.peer = kh7.s1(i3).y1(j);
                        O1.d0(j, tL_peerStories);
                        arrayList2.add(0, tL_peerStories);
                        O1.Q(j);
                    }
                }
                ldbVar.d();
                rt7.f(i3).k(rt7.A5, new Object[0]);
                if (lfbVar2.c && !lfbVar2.g) {
                    kh7.s1(i2).O1().w.b(lfbVar2);
                }
                if (lfbVar2.e1 != 0) {
                    ConnectionsManager.getInstance(lfbVar2.a).cancelRequest(lfbVar2.e1, true);
                    break;
                }
                break;
            case 4:
                g59 g59Var = (g59) obj;
                if (bjbVar.D0 != null) {
                    bjbVar.E0.setLink(g59Var == null ? null : g59Var.a);
                    pib pibVar = bjbVar.B0;
                    if (pibVar != null) {
                        pibVar.c.b(bjbVar.E0.E ? (g59) bjbVar.D0.e : null);
                        break;
                    }
                }
                break;
            case 5:
                Integer num = (Integer) obj;
                lfb lfbVar3 = bjbVar.L1;
                if (lfbVar3 != null) {
                    lfbVar3.I0 = num.intValue();
                    kh7.e1().edit().putInt("story_period", num.intValue()).apply();
                    break;
                }
                break;
            case 6:
                w73 w73Var = bjbVar.a;
                int intValue = ((Integer) obj).intValue() / 3600;
                m21 m21Var = new n21(bjbVar.b, new oz((byte) 15)).a;
                WindowManager.LayoutParams layout = m21Var.getLayout();
                if (layout != null) {
                    layout.height = -2;
                    layout.width = bjbVar.r.getWidth();
                    layout.y = (int) (bjbVar.r.getY() + pl.M(56.0f));
                    n21 n21Var = m21Var.a;
                    n21Var.getWindow().setAttributes(n21Var.b);
                }
                m21Var.setTouchable(true);
                new c41(m21Var, w73Var).G(R.raw.fire_on, 3, pl.P2(ag6.G(intValue, "StoryPeriodPremium", new Object[0]), lvb.Xc, 0, new vhb(bjbVar, (byte) 1), w73Var)).k(true);
                break;
            case 7:
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue() && (xzbVar = bjbVar.a1) != null && xzbVar.Q) {
                    xzbVar.Q = false;
                    if (xzbVar.F && xzbVar.h == null) {
                        xzbVar.H = true;
                        rzb rzbVar = xzbVar.a;
                        if (rzbVar != null) {
                            rzbVar.f1(true);
                        }
                    }
                }
                bjbVar.Y0.x(2, bool.booleanValue());
                bjbVar.Z0.clearAnimation();
                xq8.s(bjbVar.Z0.animate(), bool.booleanValue() ? 0.0f : 1.0f, 120L);
                u31 u31Var = u31.x;
                if (u31Var != null && u31Var.a == 2) {
                    u31Var.l();
                    break;
                }
                break;
            case 8:
                bjbVar.j();
                bjbVar.k();
                bjbVar.g((Runnable) obj);
                break;
            case 9:
                rm2 rm2Var = (rm2) obj;
                pib pibVar2 = bjbVar.B0;
                bjbVar.A0 = rm2Var;
                pibVar2.o(rm2Var);
                bjbVar.J0.setSelected(rm2Var);
                gib gibVar = bjbVar.C0;
                if (gibVar != null) {
                    gibVar.recordHevc = !bjbVar.B0.i();
                }
                bjbVar.H0.setDrawable(new sm2(rm2Var, false));
                bjbVar.c0(bjbVar.I0, bjbVar.J0.e, true);
                bjbVar.P0.e(true, bjbVar.B0.i() ? bjbVar.B0.getFilledProgress() : 0.0f);
                jx4 jx4Var = bjbVar.N0;
                if (jx4Var != null) {
                    jx4Var.setMultipleOnClick(bjbVar.B0.i());
                    bjbVar.N0.setMaxCount(Math.min(10, rm2.b() - bjbVar.B0.getFilledCount()));
                    break;
                }
                break;
            case 10:
                bjbVar.P = true;
                bjbVar.p(true);
                pl.f3(new ho0((fkc) obj, (byte) 14), 210L);
                break;
            case 11:
                Integer num2 = (Integer) obj;
                if (!bjbVar.Q1 && !bjbVar.R1) {
                    int intValue2 = num2.intValue();
                    bjbVar.P1 = intValue2;
                    bjbVar.p0.a(intValue2 == -1, true);
                    bjbVar.i0(bjbVar.P1 == 1 && !bjbVar.J0.e, true);
                    bjbVar.R0.a(num2.intValue());
                    lc9 lc9Var = bjbVar.P0;
                    boolean z3 = num2.intValue() == 1;
                    lc9Var.o0 = -1.0f;
                    lc9Var.p0 = z3;
                    lc9Var.invalidate();
                    if (num2.intValue() == -1) {
                        gib gibVar2 = bjbVar.C0;
                        if (gibVar2 != null && gibVar2.isDual()) {
                            bjbVar.C0.toggleDual();
                        }
                        ok5 ok5Var = bjbVar.m1;
                        if (ok5Var != null) {
                            ok5Var.f(true);
                        }
                        ok5 ok5Var2 = bjbVar.n1;
                        if (ok5Var2 != null) {
                            ok5Var2.f(true);
                        }
                        ok5 ok5Var3 = bjbVar.X0;
                        if (ok5Var3 != null) {
                            ok5Var3.f(true);
                        }
                        bjbVar.B0.o(null);
                        bjbVar.B0.b();
                        bjbVar.J0.setSelected((rm2) null);
                        gib gibVar3 = bjbVar.C0;
                        if (gibVar3 != null) {
                            gibVar3.recordHevc = !bjbVar.B0.i();
                        }
                    }
                    bjbVar.J0.a(false, true);
                    bjbVar.m0(true);
                    break;
                }
                break;
            case 12:
                Float f = (Float) obj;
                lc9 lc9Var2 = bjbVar.P0;
                lc9Var2.o0 = f.floatValue();
                lc9Var2.invalidate();
                bjbVar.P0.setVisibility(f.floatValue() <= -1.0f ? 8 : 0);
                bjbVar.P0.setAlpha(Utilities.l(f.floatValue() + 1.0f));
                bjbVar.Q0.setVisibility(f.floatValue() < 0.0f ? 0 : 8);
                bjbVar.Q0.setAlpha(pl.z1(f.floatValue(), 0.0f, -1.0f));
                bjbVar.Q0.setScaleX(pl.T1(0.8f, 1.0f, pl.z1(f.floatValue(), 0.0f, -1.0f)));
                bjbVar.Q0.setScaleY(pl.T1(0.8f, 1.0f, pl.z1(f.floatValue(), 0.0f, -1.0f)));
                bjbVar.Q0.setTranslationY(pl.W1(pl.z1(f.floatValue(), 0.0f, -1.0f), pl.M(12.0f), 0));
                if (f.floatValue() < 0.0f) {
                    bjbVar.d(false);
                    break;
                }
                break;
            case 13:
                Integer num3 = (Integer) obj;
                if (bjbVar.L1 != null) {
                    rib ribVar = bjbVar.d1;
                    if (!ribVar.O1) {
                        ribVar.clearFocus();
                        if (num3.intValue() != 5) {
                            if (num3.intValue() != 0) {
                                if (num3.intValue() != 1) {
                                    if (num3.intValue() != 2) {
                                        if (num3.intValue() != 4) {
                                            if (num3.intValue() == 3) {
                                                bjbVar.l0(3, false, true);
                                                break;
                                            }
                                        } else {
                                            bjbVar.l0(1, false, true);
                                            break;
                                        }
                                    } else {
                                        bjbVar.t();
                                        bjbVar.G();
                                        fib fibVar = bjbVar.w1;
                                        if (fibVar != null) {
                                            fibVar.S0(1);
                                            fibVar.B0();
                                            break;
                                        }
                                    }
                                } else {
                                    bjbVar.l0(0, false, true);
                                    fib fibVar2 = bjbVar.w1;
                                    if (fibVar2 != null) {
                                        fibVar2.S0(2);
                                        fibVar2.j2 = true;
                                        fibVar2.n0(true);
                                        bjbVar.w1.G0 = true;
                                        break;
                                    }
                                }
                            } else {
                                bjbVar.l0(0, false, true);
                                fib fibVar3 = bjbVar.w1;
                                if (fibVar3 != null) {
                                    fibVar3.G0 = false;
                                    fibVar3.S0(0);
                                    fibVar3.E0(null, true);
                                    break;
                                }
                            }
                        } else {
                            bjbVar.X();
                            break;
                        }
                    }
                }
                break;
            case 14:
                FrameLayout frameLayout = bjbVar.Z0;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(bjbVar.h0 == 2 ? pl.M(68.0f) : pl.M(64.0f) + (-(pl.M(12.0f) + bjbVar.d1.getEditTextHeight())));
                }
                xhb xhbVar2 = bjbVar.e1;
                if (xhbVar2 != null) {
                    int i6 = -(pl.M(24.0f) + bjbVar.d1.getEditTextHeight());
                    xhbVar2.setTranslationY(i6 - (bjbVar.a1 == null ? 0 : r1.getContentHeight() - pl.M(5.0f)));
                }
                u31 u31Var2 = u31.x;
                if (u31Var2 != null && u31Var2.a == 2) {
                    u31Var2.l();
                }
                if (bjbVar.d1.p0 && (xhbVar = bjbVar.e1) != null) {
                    xhbVar.d(false, true);
                    break;
                }
                break;
            case 15:
                dhb dhbVar = (dhb) obj;
                lfb lfbVar4 = bjbVar.L1;
                if (lfbVar4 != null) {
                    lfbVar4.E0 = dhbVar;
                }
                ArrayList arrayList3 = bjbVar.I1;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    while (i < size) {
                        Object obj2 = arrayList3.get(i);
                        i++;
                        ((lfb) obj2).E0 = dhbVar;
                    }
                    break;
                }
                break;
            case 16:
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                lfb lfbVar5 = bjbVar.L1;
                if (lfbVar5 != null) {
                    if (inputPeer == null) {
                        inputPeer = new TLRPC.TL_inputPeerSelf();
                    }
                    lfbVar5.v0 = inputPeer;
                    ArrayList arrayList4 = bjbVar.I1;
                    if (arrayList4 != null) {
                        int size2 = arrayList4.size();
                        while (i < size2) {
                            Object obj3 = arrayList4.get(i);
                            i++;
                            ((lfb) obj3).v0 = bjbVar.L1.v0;
                        }
                        break;
                    }
                }
                break;
            case 17:
                HashSet hashSet = (HashSet) obj;
                lfb lfbVar6 = bjbVar.L1;
                if (lfbVar6 != null) {
                    lfbVar6.w0 = hashSet;
                    ArrayList arrayList5 = bjbVar.I1;
                    if (arrayList5 != null) {
                        int size3 = arrayList5.size();
                        while (i < size3) {
                            Object obj4 = arrayList5.get(i);
                            i++;
                            ((lfb) obj4).w0 = hashSet;
                        }
                        break;
                    }
                }
                break;
            case 18:
                Bitmap bitmap2 = (Bitmap) obj;
                lfb lfbVar7 = bjbVar.L1;
                if (lfbVar7 != null) {
                    Bitmap bitmap3 = lfbVar7.g0;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    bjbVar.L1.g0 = bitmap2;
                    fhb fhbVar2 = bjbVar.r0;
                    if (fhbVar2 != null) {
                        fhbVar2.J0(bitmap2);
                        break;
                    }
                }
                break;
            case 19:
                bjbVar.z0 = (dhb) obj;
                break;
            case 20:
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) obj;
                a9a a9aVar = bjbVar.p0;
                bjbVar.y0 = inputPeer2;
                a9aVar.set(inputPeer2);
                break;
            default:
                TLRPC.InputPeer inputPeer3 = (TLRPC.InputPeer) obj;
                a9a a9aVar2 = bjbVar.p0;
                bjbVar.y0 = inputPeer3;
                a9aVar2.set(inputPeer3);
                break;
        }
    }
}
