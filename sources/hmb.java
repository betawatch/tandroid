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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hmb implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xnb b;

    public /* synthetic */ hmb(xnb xnbVar, byte b) {
        this.a = b;
        this.b = xnbVar;
    }

    @Override // cqc
    public final void a(Object obj) {
        boolean z;
        m5c m5cVar;
        tmb tmbVar;
        byte b = this.a;
        byte b2 = 14;
        int i = 0;
        xnb xnbVar = this.b;
        switch (b) {
            case 0:
                no4 no4Var = xnbVar.s;
                float floatValue = ((Float) obj).floatValue();
                no4Var.o = floatValue;
                no4Var.n = no4.f(floatValue);
                no4Var.g();
                break;
            case 1:
                no4 no4Var2 = xnbVar.s;
                no4Var2.p = ((Float) obj).floatValue();
                no4Var2.i();
                break;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                hkb hkbVar = xnbVar.L1;
                if (hkbVar != null) {
                    bm.A2(hkbVar.g0);
                    xnbVar.L1.g0 = bitmap;
                    bmb bmbVar = xnbVar.r0;
                    if (bmbVar != null) {
                        bmbVar.K0(bitmap);
                        break;
                    }
                }
                break;
            case 3:
                hkb hkbVar2 = (hkb) obj;
                xnbVar.W(hkbVar2, false);
                int i2 = xnbVar.c;
                yhb Q1 = pk7.u1(i2).Q1();
                kp6 kp6Var = Q1.e;
                int i3 = Q1.a;
                ArrayList arrayList = Q1.h;
                ArrayList arrayList2 = Q1.g;
                xhb xhbVar = new xhb(Q1, hkbVar2);
                boolean z2 = hkbVar2.g;
                long j = xhbVar.K;
                if (z2) {
                    HashMap hashMap = (HashMap) kp6Var.f(j);
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        kp6Var.k(j, hashMap);
                    }
                    hashMap.put(Integer.valueOf(hkbVar2.f), xhbVar);
                } else {
                    Q1.c(j, xhbVar, Q1.b, false);
                }
                Q1.c(j, xhbVar, Q1.c, true);
                if (j != znc.h(i3).n) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= arrayList2.size()) {
                            z = false;
                        } else if (qi3.n(((TL_stories.PeerStories) arrayList2.get(i4)).peer) == j) {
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
                                if (qi3.n(((TL_stories.PeerStories) arrayList.get(i5)).peer) == j) {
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
                        tL_peerStories.peer = pk7.u1(i3).A1(j);
                        Q1.d0(j, tL_peerStories);
                        arrayList2.add(0, tL_peerStories);
                        Q1.Q(j);
                    }
                }
                xhbVar.d();
                xw7.f(i3).k(xw7.D5, new Object[0]);
                if (hkbVar2.c && !hkbVar2.g) {
                    pk7.u1(i2).Q1().w.b(hkbVar2);
                }
                if (hkbVar2.e1 != 0) {
                    ConnectionsManager.getInstance(hkbVar2.a).cancelRequest(hkbVar2.e1, true);
                    break;
                }
                break;
            case 4:
                o99 o99Var = (o99) obj;
                if (xnbVar.D0 != null) {
                    xnbVar.E0.setLink(o99Var == null ? null : o99Var.a);
                    mnb mnbVar = xnbVar.B0;
                    if (mnbVar != null) {
                        mnbVar.c.b(xnbVar.E0.E ? (o99) xnbVar.D0.e : null);
                        break;
                    }
                }
                break;
            case 5:
                Integer num = (Integer) obj;
                hkb hkbVar3 = xnbVar.L1;
                if (hkbVar3 != null) {
                    hkbVar3.I0 = num.intValue();
                    pk7.e1().edit().putInt("story_period", num.intValue()).apply();
                    break;
                }
                break;
            case 6:
                n83 n83Var = xnbVar.a;
                int intValue = ((Integer) obj).intValue() / 3600;
                t21 t21Var = new u21(xnbVar.b, new a00(b2)).a;
                WindowManager.LayoutParams layout = t21Var.getLayout();
                if (layout != null) {
                    layout.height = -2;
                    layout.width = xnbVar.r.getWidth();
                    layout.y = (int) (xnbVar.r.getY() + bm.M(56.0f));
                    u21 u21Var = t21Var.a;
                    u21Var.getWindow().setAttributes(u21Var.b);
                }
                t21Var.setTouchable(true);
                new j41(t21Var, n83Var).G(R.raw.fire_on, 3, bm.R2(wi6.G(intValue, "StoryPeriodPremium", new Object[0]), p0c.Rc, 0, new rmb(xnbVar, (byte) 1), n83Var)).k(true);
                break;
            case 7:
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue() && (m5cVar = xnbVar.a1) != null && m5cVar.Q) {
                    m5cVar.Q = false;
                    if (m5cVar.F && m5cVar.h == null) {
                        m5cVar.H = true;
                        f5c f5cVar = m5cVar.a;
                        if (f5cVar != null) {
                            f5cVar.P(true);
                        }
                    }
                }
                xnbVar.Y0.x(2, bool.booleanValue());
                xnbVar.Z0.clearAnimation();
                vu8.t(xnbVar.Z0.animate(), bool.booleanValue() ? 0.0f : 1.0f, 120L);
                b41 b41Var = b41.x;
                if (b41Var != null && b41Var.a == 2) {
                    b41Var.l();
                    break;
                }
                break;
            case 8:
                xnbVar.j();
                xnbVar.k();
                xnbVar.g((Runnable) obj);
                break;
            case 9:
                kn2 kn2Var = (kn2) obj;
                mnb mnbVar2 = xnbVar.B0;
                xnbVar.A0 = kn2Var;
                mnbVar2.o(kn2Var);
                xnbVar.J0.setSelected(kn2Var);
                cnb cnbVar = xnbVar.C0;
                if (cnbVar != null) {
                    cnbVar.recordHevc = !xnbVar.B0.i();
                }
                xnbVar.H0.setDrawable(new ln2(kn2Var, false));
                xnbVar.c0(xnbVar.I0, xnbVar.J0.e, true);
                xnbVar.P0.e(true, xnbVar.B0.i() ? xnbVar.B0.getFilledProgress() : 0.0f);
                oy4 oy4Var = xnbVar.N0;
                if (oy4Var != null) {
                    oy4Var.setMultipleOnClick(xnbVar.B0.i());
                    xnbVar.N0.setMaxCount(Math.min(10, kn2.b() - xnbVar.B0.getFilledCount()));
                    break;
                }
                break;
            case 10:
                xnbVar.P = true;
                xnbVar.p(true);
                bm.h3(new qo0((cqc) obj, b2), 210L);
                break;
            case 11:
                Integer num2 = (Integer) obj;
                if (!xnbVar.Q1 && !xnbVar.R1) {
                    int intValue2 = num2.intValue();
                    xnbVar.P1 = intValue2;
                    xnbVar.p0.a(intValue2 == -1, true);
                    xnbVar.i0(xnbVar.P1 == 1 && !xnbVar.J0.e, true);
                    xnbVar.R0.a(num2.intValue());
                    tg9 tg9Var = xnbVar.P0;
                    boolean z3 = num2.intValue() == 1;
                    tg9Var.o0 = -1.0f;
                    tg9Var.p0 = z3;
                    tg9Var.invalidate();
                    if (num2.intValue() == -1) {
                        cnb cnbVar2 = xnbVar.C0;
                        if (cnbVar2 != null && cnbVar2.isDual()) {
                            xnbVar.C0.toggleDual();
                        }
                        in5 in5Var = xnbVar.m1;
                        if (in5Var != null) {
                            in5Var.f(true);
                        }
                        in5 in5Var2 = xnbVar.n1;
                        if (in5Var2 != null) {
                            in5Var2.f(true);
                        }
                        in5 in5Var3 = xnbVar.X0;
                        if (in5Var3 != null) {
                            in5Var3.f(true);
                        }
                        xnbVar.B0.o(null);
                        xnbVar.B0.b();
                        xnbVar.J0.setSelected((kn2) null);
                        cnb cnbVar3 = xnbVar.C0;
                        if (cnbVar3 != null) {
                            cnbVar3.recordHevc = !xnbVar.B0.i();
                        }
                    }
                    xnbVar.J0.a(false, true);
                    xnbVar.m0(true);
                    break;
                }
                break;
            case 12:
                Float f = (Float) obj;
                tg9 tg9Var2 = xnbVar.P0;
                tg9Var2.o0 = f.floatValue();
                tg9Var2.invalidate();
                xnbVar.P0.setVisibility(f.floatValue() <= -1.0f ? 8 : 0);
                xnbVar.P0.setAlpha(Utilities.l(f.floatValue() + 1.0f));
                xnbVar.Q0.setVisibility(f.floatValue() < 0.0f ? 0 : 8);
                xnbVar.Q0.setAlpha(bm.B1(f.floatValue(), 0.0f, -1.0f));
                xnbVar.Q0.setScaleX(bm.V1(0.8f, 1.0f, bm.B1(f.floatValue(), 0.0f, -1.0f)));
                xnbVar.Q0.setScaleY(bm.V1(0.8f, 1.0f, bm.B1(f.floatValue(), 0.0f, -1.0f)));
                xnbVar.Q0.setTranslationY(bm.Y1(bm.B1(f.floatValue(), 0.0f, -1.0f), bm.M(12.0f), 0));
                if (f.floatValue() < 0.0f) {
                    xnbVar.d(false);
                    break;
                }
                break;
            case 13:
                Integer num3 = (Integer) obj;
                if (xnbVar.L1 != null) {
                    onb onbVar = xnbVar.d1;
                    if (!onbVar.O1) {
                        onbVar.clearFocus();
                        if (num3.intValue() != 5) {
                            if (num3.intValue() != 0) {
                                if (num3.intValue() != 1) {
                                    if (num3.intValue() != 2) {
                                        if (num3.intValue() != 4) {
                                            if (num3.intValue() == 3) {
                                                xnbVar.l0(3, false, true);
                                                break;
                                            }
                                        } else {
                                            xnbVar.l0(1, false, true);
                                            break;
                                        }
                                    } else {
                                        xnbVar.t();
                                        xnbVar.G();
                                        bnb bnbVar = xnbVar.w1;
                                        if (bnbVar != null) {
                                            bnbVar.L0(1);
                                            bnbVar.t0();
                                            break;
                                        }
                                    }
                                } else {
                                    xnbVar.l0(0, false, true);
                                    bnb bnbVar2 = xnbVar.w1;
                                    if (bnbVar2 != null) {
                                        bnbVar2.L0(2);
                                        bnbVar2.S1 = true;
                                        bnbVar2.f0(true);
                                        xnbVar.w1.n0 = true;
                                        break;
                                    }
                                }
                            } else {
                                xnbVar.l0(0, false, true);
                                bnb bnbVar3 = xnbVar.w1;
                                if (bnbVar3 != null) {
                                    bnbVar3.n0 = false;
                                    bnbVar3.L0(0);
                                    bnbVar3.x0(null, true);
                                    break;
                                }
                            }
                        } else {
                            xnbVar.X();
                            break;
                        }
                    }
                }
                break;
            case 14:
                FrameLayout frameLayout = xnbVar.Z0;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(xnbVar.h0 == 2 ? bm.M(68.0f) : bm.M(64.0f) + (-(bm.M(12.0f) + xnbVar.d1.getEditTextHeight())));
                }
                tmb tmbVar2 = xnbVar.e1;
                if (tmbVar2 != null) {
                    int i6 = -(bm.M(24.0f) + xnbVar.d1.getEditTextHeight());
                    tmbVar2.setTranslationY(i6 - (xnbVar.a1 == null ? 0 : r1.getContentHeight() - bm.M(5.0f)));
                }
                b41 b41Var2 = b41.x;
                if (b41Var2 != null && b41Var2.a == 2) {
                    b41Var2.l();
                }
                if (xnbVar.d1.p0 && (tmbVar = xnbVar.e1) != null) {
                    tmbVar.d(false, true);
                    break;
                }
                break;
            case 15:
                zlb zlbVar = (zlb) obj;
                hkb hkbVar4 = xnbVar.L1;
                if (hkbVar4 != null) {
                    hkbVar4.E0 = zlbVar;
                }
                ArrayList arrayList3 = xnbVar.I1;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    while (i < size) {
                        Object obj2 = arrayList3.get(i);
                        i++;
                        ((hkb) obj2).E0 = zlbVar;
                    }
                    break;
                }
                break;
            case 16:
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                hkb hkbVar5 = xnbVar.L1;
                if (hkbVar5 != null) {
                    if (inputPeer == null) {
                        inputPeer = new TLRPC.TL_inputPeerSelf();
                    }
                    hkbVar5.v0 = inputPeer;
                    ArrayList arrayList4 = xnbVar.I1;
                    if (arrayList4 != null) {
                        int size2 = arrayList4.size();
                        while (i < size2) {
                            Object obj3 = arrayList4.get(i);
                            i++;
                            ((hkb) obj3).v0 = xnbVar.L1.v0;
                        }
                        break;
                    }
                }
                break;
            case 17:
                HashSet hashSet = (HashSet) obj;
                hkb hkbVar6 = xnbVar.L1;
                if (hkbVar6 != null) {
                    hkbVar6.w0 = hashSet;
                    ArrayList arrayList5 = xnbVar.I1;
                    if (arrayList5 != null) {
                        int size3 = arrayList5.size();
                        while (i < size3) {
                            Object obj4 = arrayList5.get(i);
                            i++;
                            ((hkb) obj4).w0 = hashSet;
                        }
                        break;
                    }
                }
                break;
            case 18:
                Bitmap bitmap2 = (Bitmap) obj;
                hkb hkbVar7 = xnbVar.L1;
                if (hkbVar7 != null) {
                    Bitmap bitmap3 = hkbVar7.g0;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    xnbVar.L1.g0 = bitmap2;
                    bmb bmbVar2 = xnbVar.r0;
                    if (bmbVar2 != null) {
                        bmbVar2.K0(bitmap2);
                        break;
                    }
                }
                break;
            case 19:
                xnbVar.z0 = (zlb) obj;
                break;
            case 20:
                TLRPC.InputPeer inputPeer2 = (TLRPC.InputPeer) obj;
                eda edaVar = xnbVar.p0;
                xnbVar.y0 = inputPeer2;
                edaVar.set(inputPeer2);
                break;
            default:
                TLRPC.InputPeer inputPeer3 = (TLRPC.InputPeer) obj;
                eda edaVar2 = xnbVar.p0;
                xnbVar.y0 = inputPeer3;
                edaVar2.set(inputPeer3);
                break;
        }
    }
}
