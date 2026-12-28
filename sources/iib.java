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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class iib implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xjb b;

    public /* synthetic */ iib(xjb xjbVar, byte b) {
        this.a = b;
        this.b = xjbVar;
    }

    @Override // d8f
    public final void a(Object obj) {
        boolean z;
        qne qneVar;
        tib tibVar;
        byte b = this.a;
        int i = 0;
        xjb xjbVar = this.b;
        switch (b) {
            case 0:
                ip4 ip4Var = xjbVar.s;
                float floatValue = ((Float) obj).floatValue();
                ip4Var.o = floatValue;
                ip4Var.n = ip4.f(floatValue);
                ip4Var.g();
                break;
            case 1:
                ip4 ip4Var2 = xjbVar.s;
                ip4Var2.p = ((Float) obj).floatValue();
                ip4Var2.i();
                break;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                kgb kgbVar = xjbVar.O1;
                if (kgbVar != null) {
                    nm.A2(kgbVar.g0);
                    xjbVar.O1.g0 = bitmap;
                    cib cibVar = xjbVar.u0;
                    if (cibVar != null) {
                        cibVar.K0(bitmap);
                        break;
                    }
                }
                break;
            case 3:
                kgb kgbVar2 = (kgb) obj;
                xjbVar.W(kgbVar2, false);
                int i2 = xjbVar.c;
                deb S1 = gj7.w1(i2).S1();
                xo6 xo6Var = S1.e;
                int i3 = S1.a;
                ArrayList arrayList = S1.h;
                ArrayList arrayList2 = S1.g;
                ceb cebVar = new ceb(S1, kgbVar2);
                boolean z2 = kgbVar2.g;
                long j = cebVar.N;
                if (z2) {
                    HashMap hashMap = (HashMap) xo6Var.f(j);
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        xo6Var.k(j, hashMap);
                    }
                    hashMap.put(Integer.valueOf(kgbVar2.f), cebVar);
                } else {
                    S1.c(j, cebVar, S1.b, false);
                }
                S1.c(j, cebVar, S1.c, true);
                if (j != b6f.h(i3).n) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= arrayList2.size()) {
                            z = false;
                        } else if (fj3.n(((nic) arrayList2.get(i4)).peer) == j) {
                            arrayList2.add(0, (nic) arrayList2.remove(i4));
                            z = true;
                        } else {
                            i4++;
                        }
                    }
                    if (!z) {
                        int i5 = 0;
                        while (true) {
                            if (i5 < arrayList.size()) {
                                if (fj3.n(((nic) arrayList.get(i5)).peer) == j) {
                                    arrayList.add(0, (nic) arrayList.remove(i5));
                                    z = true;
                                } else {
                                    i5++;
                                }
                            }
                        }
                    }
                    if (!z) {
                        oic oicVar = new oic();
                        oicVar.peer = gj7.w1(i3).C1(j);
                        S1.d0(j, oicVar);
                        arrayList2.add(0, oicVar);
                        S1.Q(j);
                    }
                }
                cebVar.d();
                yv7.f(i3).k(yv7.E5, new Object[0]);
                if (kgbVar2.c && !kgbVar2.g) {
                    gj7.w1(i2).S1().w.b(kgbVar2);
                }
                if (kgbVar2.e1 != 0) {
                    ConnectionsManager.getInstance(kgbVar2.a).cancelRequest(kgbVar2.e1, true);
                    break;
                }
                break;
            case 4:
                b79 b79Var = (b79) obj;
                if (xjbVar.G0 != null) {
                    xjbVar.H0.setLink(b79Var == null ? null : b79Var.a);
                    ljb ljbVar = xjbVar.E0;
                    if (ljbVar != null) {
                        ljbVar.c.b(xjbVar.H0.H ? (b79) xjbVar.G0.e : null);
                        break;
                    }
                }
                break;
            case 5:
                Integer num = (Integer) obj;
                kgb kgbVar3 = xjbVar.O1;
                if (kgbVar3 != null) {
                    kgbVar3.I0 = num.intValue();
                    gj7.g1().edit().putInt("story_period", num.intValue()).apply();
                    break;
                }
                break;
            case 6:
                x73 x73Var = xjbVar.a;
                int intValue = ((Integer) obj).intValue() / 3600;
                g31 g31Var = new h31(xjbVar.b, new o00((byte) 15)).a;
                WindowManager.LayoutParams layout = g31Var.getLayout();
                if (layout != null) {
                    layout.height = -2;
                    layout.width = xjbVar.r.getWidth();
                    layout.y = (int) (xjbVar.r.getY() + nm.M(56.0f));
                    h31 h31Var = g31Var.a;
                    h31Var.getWindow().setAttributes(h31Var.b);
                }
                g31Var.setTouchable(true);
                new u41(g31Var, x73Var).G(R.raw.fire_on, 3, nm.S2(ki6.G(intValue, "StoryPeriodPremium", new Object[0]), aje.Rc, 0, new rib(xjbVar, (byte) 2), x73Var)).k(true);
                break;
            case 7:
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue() && (qneVar = xjbVar.d1) != null && qneVar.T) {
                    qneVar.T = false;
                    if (qneVar.I && qneVar.h == null) {
                        qneVar.K = true;
                        jne jneVar = qneVar.a;
                        if (jneVar != null) {
                            jneVar.X(true);
                        }
                    }
                }
                xjbVar.b1.x(2, bool.booleanValue());
                xjbVar.c1.clearAnimation();
                vs8.t(xjbVar.c1.animate(), bool.booleanValue() ? 0.0f : 1.0f, 120L);
                n41 n41Var = n41.x;
                if (n41Var != null && n41Var.a == 2) {
                    n41Var.l();
                    break;
                }
                break;
            case 8:
                xjbVar.j();
                xjbVar.k();
                xjbVar.g((Runnable) obj);
                break;
            case 9:
                um2 um2Var = (um2) obj;
                ljb ljbVar2 = xjbVar.E0;
                xjbVar.D0 = um2Var;
                ljbVar2.o(um2Var);
                xjbVar.M0.setSelected(um2Var);
                cjb cjbVar = xjbVar.F0;
                if (cjbVar != null) {
                    cjbVar.recordHevc = !xjbVar.E0.i();
                }
                xjbVar.K0.setDrawable(new vm2(um2Var, false));
                xjbVar.c0(xjbVar.L0, xjbVar.M0.e, true);
                xjbVar.S0.e(true, xjbVar.E0.i() ? xjbVar.E0.getFilledProgress() : 0.0f);
                jz4 jz4Var = xjbVar.Q0;
                if (jz4Var != null) {
                    jz4Var.setMultipleOnClick(xjbVar.E0.i());
                    xjbVar.Q0.setMaxCount(Math.min(10, um2.b() - xjbVar.E0.getFilledCount()));
                    break;
                }
                break;
            case 10:
                xjbVar.S = true;
                xjbVar.p(true);
                nm.i3(new gp0((d8f) obj, (byte) 14), 210L);
                break;
            case 11:
                Integer num2 = (Integer) obj;
                if (!xjbVar.T1 && !xjbVar.U1) {
                    int intValue2 = num2.intValue();
                    xjbVar.S1 = intValue2;
                    xjbVar.s0.a(intValue2 == -1, true);
                    xjbVar.i0(xjbVar.S1 == 1 && !xjbVar.M0.e, true);
                    xjbVar.U0.a(num2.intValue());
                    de9 de9Var = xjbVar.S0;
                    boolean z3 = num2.intValue() == 1;
                    de9Var.r0 = -1.0f;
                    de9Var.s0 = z3;
                    de9Var.invalidate();
                    if (num2.intValue() == -1) {
                        cjb cjbVar2 = xjbVar.F0;
                        if (cjbVar2 != null && cjbVar2.isDual()) {
                            xjbVar.F0.toggleDual();
                        }
                        ym5 ym5Var = xjbVar.p1;
                        if (ym5Var != null) {
                            ym5Var.f(true);
                        }
                        ym5 ym5Var2 = xjbVar.q1;
                        if (ym5Var2 != null) {
                            ym5Var2.f(true);
                        }
                        ym5 ym5Var3 = xjbVar.a1;
                        if (ym5Var3 != null) {
                            ym5Var3.f(true);
                        }
                        xjbVar.E0.o(null);
                        xjbVar.E0.b();
                        xjbVar.M0.setSelected((um2) null);
                        cjb cjbVar3 = xjbVar.F0;
                        if (cjbVar3 != null) {
                            cjbVar3.recordHevc = !xjbVar.E0.i();
                        }
                    }
                    xjbVar.M0.a(false, true);
                    xjbVar.m0(true);
                    break;
                }
                break;
            case 12:
                Float f = (Float) obj;
                de9 de9Var2 = xjbVar.S0;
                de9Var2.r0 = f.floatValue();
                de9Var2.invalidate();
                xjbVar.S0.setVisibility(f.floatValue() <= -1.0f ? 8 : 0);
                xjbVar.S0.setAlpha(Utilities.l(f.floatValue() + 1.0f));
                xjbVar.T0.setVisibility(f.floatValue() < 0.0f ? 0 : 8);
                xjbVar.T0.setAlpha(nm.B1(f.floatValue(), 0.0f, -1.0f));
                xjbVar.T0.setScaleX(nm.V1(0.8f, 1.0f, nm.B1(f.floatValue(), 0.0f, -1.0f)));
                xjbVar.T0.setScaleY(nm.V1(0.8f, 1.0f, nm.B1(f.floatValue(), 0.0f, -1.0f)));
                xjbVar.T0.setTranslationY(nm.Y1(nm.B1(f.floatValue(), 0.0f, -1.0f), nm.M(12.0f), 0));
                if (f.floatValue() < 0.0f) {
                    xjbVar.d(false);
                    break;
                }
                break;
            case 13:
                Integer num3 = (Integer) obj;
                if (xjbVar.O1 != null) {
                    njb njbVar = xjbVar.g1;
                    if (!njbVar.R1) {
                        njbVar.clearFocus();
                        if (num3.intValue() != 5) {
                            if (num3.intValue() != 0) {
                                if (num3.intValue() != 1) {
                                    if (num3.intValue() != 2) {
                                        if (num3.intValue() != 4) {
                                            if (num3.intValue() == 3) {
                                                xjbVar.l0(3, false, true);
                                                break;
                                            }
                                        } else {
                                            xjbVar.l0(1, false, true);
                                            break;
                                        }
                                    } else {
                                        xjbVar.t();
                                        xjbVar.G();
                                        bjb bjbVar = xjbVar.z1;
                                        if (bjbVar != null) {
                                            bjbVar.L0(1);
                                            bjbVar.t0();
                                            break;
                                        }
                                    }
                                } else {
                                    xjbVar.l0(0, false, true);
                                    bjb bjbVar2 = xjbVar.z1;
                                    if (bjbVar2 != null) {
                                        bjbVar2.L0(2);
                                        bjbVar2.V1 = true;
                                        bjbVar2.f0(true);
                                        xjbVar.z1.q0 = true;
                                        break;
                                    }
                                }
                            } else {
                                xjbVar.l0(0, false, true);
                                bjb bjbVar3 = xjbVar.z1;
                                if (bjbVar3 != null) {
                                    bjbVar3.q0 = false;
                                    bjbVar3.L0(0);
                                    bjbVar3.x0(null, true);
                                    break;
                                }
                            }
                        } else {
                            xjbVar.X();
                            break;
                        }
                    }
                }
                break;
            case 14:
                FrameLayout frameLayout = xjbVar.c1;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(xjbVar.k0 == 2 ? nm.M(68.0f) : nm.M(64.0f) + (-(nm.M(12.0f) + xjbVar.g1.getEditTextHeight())));
                }
                tib tibVar2 = xjbVar.h1;
                if (tibVar2 != null) {
                    int i6 = -(nm.M(24.0f) + xjbVar.g1.getEditTextHeight());
                    tibVar2.setTranslationY(i6 - (xjbVar.d1 == null ? 0 : r1.getContentHeight() - nm.M(5.0f)));
                }
                n41 n41Var2 = n41.x;
                if (n41Var2 != null && n41Var2.a == 2) {
                    n41Var2.l();
                }
                if (xjbVar.g1.s0 && (tibVar = xjbVar.h1) != null) {
                    tibVar.d(false, true);
                    break;
                }
                break;
            case 15:
                aib aibVar = (aib) obj;
                kgb kgbVar4 = xjbVar.O1;
                if (kgbVar4 != null) {
                    kgbVar4.E0 = aibVar;
                }
                ArrayList arrayList3 = xjbVar.L1;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    while (i < size) {
                        Object obj2 = arrayList3.get(i);
                        i++;
                        ((kgb) obj2).E0 = aibVar;
                    }
                    break;
                }
                break;
            case 16:
                p5c p5cVar = (p5c) obj;
                kgb kgbVar5 = xjbVar.O1;
                if (kgbVar5 != null) {
                    if (p5cVar == null) {
                        p5cVar = new y5c();
                    }
                    kgbVar5.v0 = p5cVar;
                    ArrayList arrayList4 = xjbVar.L1;
                    if (arrayList4 != null) {
                        int size2 = arrayList4.size();
                        while (i < size2) {
                            Object obj3 = arrayList4.get(i);
                            i++;
                            ((kgb) obj3).v0 = xjbVar.O1.v0;
                        }
                        break;
                    }
                }
                break;
            case 17:
                HashSet hashSet = (HashSet) obj;
                kgb kgbVar6 = xjbVar.O1;
                if (kgbVar6 != null) {
                    kgbVar6.w0 = hashSet;
                    ArrayList arrayList5 = xjbVar.L1;
                    if (arrayList5 != null) {
                        int size3 = arrayList5.size();
                        while (i < size3) {
                            Object obj4 = arrayList5.get(i);
                            i++;
                            ((kgb) obj4).w0 = hashSet;
                        }
                        break;
                    }
                }
                break;
            case 18:
                Bitmap bitmap2 = (Bitmap) obj;
                kgb kgbVar7 = xjbVar.O1;
                if (kgbVar7 != null) {
                    Bitmap bitmap3 = kgbVar7.g0;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    xjbVar.O1.g0 = bitmap2;
                    cib cibVar2 = xjbVar.u0;
                    if (cibVar2 != null) {
                        cibVar2.K0(bitmap2);
                        break;
                    }
                }
                break;
            case 19:
                xjbVar.C0 = (aib) obj;
                break;
            case 20:
                p5c p5cVar2 = (p5c) obj;
                jaa jaaVar = xjbVar.s0;
                xjbVar.B0 = p5cVar2;
                jaaVar.set(p5cVar2);
                break;
            default:
                p5c p5cVar3 = (p5c) obj;
                jaa jaaVar2 = xjbVar.s0;
                xjbVar.B0 = p5cVar3;
                jaaVar2.set(p5cVar3);
                break;
        }
    }
}
