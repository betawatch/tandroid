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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class o7b implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e9b b;

    public /* synthetic */ o7b(e9b e9bVar, byte b) {
        this.a = b;
        this.b = e9bVar;
    }

    @Override // xjf
    public final void a(Object obj) {
        boolean z;
        sze szeVar;
        b8b b8bVar;
        byte b = this.a;
        int i = 0;
        e9b e9bVar = this.b;
        switch (b) {
            case 0:
                dl4 dl4Var = e9bVar.s;
                float floatValue = ((Float) obj).floatValue();
                dl4Var.o = floatValue;
                dl4Var.n = dl4.f(floatValue);
                dl4Var.g();
                break;
            case 1:
                dl4 dl4Var2 = e9bVar.s;
                dl4Var2.p = ((Float) obj).floatValue();
                dl4Var2.i();
                break;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                s5b s5bVar = e9bVar.O1;
                if (s5bVar != null) {
                    pm.A2(s5bVar.g0);
                    e9bVar.O1.g0 = bitmap;
                    j7b j7bVar = e9bVar.u0;
                    if (j7bVar != null) {
                        j7bVar.K0(bitmap);
                        break;
                    }
                }
                break;
            case 3:
                s5b s5bVar2 = (s5b) obj;
                e9bVar.W(s5bVar2, false);
                int i2 = e9bVar.c;
                o3b S1 = rd7.w1(i2).S1();
                xj6 xj6Var = S1.e;
                int i3 = S1.a;
                ArrayList arrayList = S1.h;
                ArrayList arrayList2 = S1.g;
                n3b n3bVar = new n3b(S1, s5bVar2);
                boolean z2 = s5bVar2.g;
                long j = n3bVar.N;
                if (z2) {
                    HashMap hashMap = (HashMap) xj6Var.f(j);
                    if (hashMap == null) {
                        hashMap = new HashMap();
                        xj6Var.k(j, hashMap);
                    }
                    hashMap.put(Integer.valueOf(s5bVar2.f), n3bVar);
                } else {
                    S1.c(j, n3bVar, S1.b, false);
                }
                S1.c(j, n3bVar, S1.c, true);
                if (j != yhf.h(i3).n) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= arrayList2.size()) {
                            z = false;
                        } else if (pth.n(((nmc) arrayList2.get(i4)).peer) == j) {
                            arrayList2.add(0, (nmc) arrayList2.remove(i4));
                            z = true;
                        } else {
                            i4++;
                        }
                    }
                    if (!z) {
                        int i5 = 0;
                        while (true) {
                            if (i5 < arrayList.size()) {
                                if (pth.n(((nmc) arrayList.get(i5)).peer) == j) {
                                    arrayList.add(0, (nmc) arrayList.remove(i5));
                                    z = true;
                                } else {
                                    i5++;
                                }
                            }
                        }
                    }
                    if (!z) {
                        omc omcVar = new omc();
                        omcVar.peer = rd7.w1(i3).C1(j);
                        S1.d0(j, omcVar);
                        arrayList2.add(0, omcVar);
                        S1.Q(j);
                    }
                }
                n3bVar.d();
                jq7.f(i3).k(jq7.E5, new Object[0]);
                if (s5bVar2.c && !s5bVar2.g) {
                    rd7.w1(i2).S1().w.b(s5bVar2);
                }
                if (s5bVar2.e1 != 0) {
                    ConnectionsManager.getInstance(s5bVar2.a).cancelRequest(s5bVar2.e1, true);
                    break;
                }
                break;
            case 4:
                c09 c09Var = (c09) obj;
                if (e9bVar.G0 != null) {
                    e9bVar.H0.setLink(c09Var == null ? null : c09Var.a);
                    t8b t8bVar = e9bVar.E0;
                    if (t8bVar != null) {
                        t8bVar.c.b(e9bVar.H0.H ? (c09) e9bVar.G0.d : null);
                        break;
                    }
                }
                break;
            case 5:
                Integer num = (Integer) obj;
                s5b s5bVar3 = e9bVar.O1;
                if (s5bVar3 != null) {
                    s5bVar3.I0 = num.intValue();
                    rd7.g1().edit().putInt("story_period", num.intValue()).apply();
                    break;
                }
                break;
            case 6:
                e53 e53Var = e9bVar.a;
                int intValue = ((Integer) obj).intValue() / 3600;
                q21 q21Var = new r21(e9bVar.b, new j00((byte) 15)).a;
                WindowManager.LayoutParams layout = q21Var.getLayout();
                if (layout != null) {
                    layout.height = -2;
                    layout.width = e9bVar.r.getWidth();
                    layout.y = (int) (e9bVar.r.getY() + pm.M(56.0f));
                    r21 r21Var = q21Var.a;
                    r21Var.getWindow().setAttributes(r21Var.b);
                }
                q21Var.setTouchable(true);
                new d41(q21Var, e53Var).G(R.raw.fire_on, 3, pm.S2(md6.G(intValue, "StoryPeriodPremium", new Object[0]), eve.Rc, 0, new z7b(e9bVar, (byte) 1), e53Var)).k(true);
                break;
            case 7:
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue() && (szeVar = e9bVar.d1) != null && szeVar.T) {
                    szeVar.T = false;
                    if (szeVar.I && szeVar.h == null) {
                        szeVar.K = true;
                        lze lzeVar = szeVar.a;
                        if (lzeVar != null) {
                            lzeVar.b1(true);
                        }
                    }
                }
                e9bVar.b1.x(2, bool.booleanValue());
                e9bVar.c1.clearAnimation();
                qm8.t(e9bVar.c1.animate(), bool.booleanValue() ? 0.0f : 1.0f, 120L);
                w31 w31Var = w31.x;
                if (w31Var != null && w31Var.a == 2) {
                    w31Var.l();
                    break;
                }
                break;
            case 8:
                e9bVar.j();
                e9bVar.k();
                e9bVar.g((Runnable) obj);
                break;
            case 9:
                mk2 mk2Var = (mk2) obj;
                t8b t8bVar2 = e9bVar.E0;
                e9bVar.D0 = mk2Var;
                t8bVar2.o(mk2Var);
                e9bVar.M0.setSelected(mk2Var);
                k8b k8bVar = e9bVar.F0;
                if (k8bVar != null) {
                    k8bVar.recordHevc = !e9bVar.E0.i();
                }
                e9bVar.K0.setDrawable(new nk2(mk2Var, false));
                e9bVar.c0(e9bVar.L0, e9bVar.M0.e, true);
                e9bVar.S0.e(true, e9bVar.E0.i() ? e9bVar.E0.getFilledProgress() : 0.0f);
                av4 av4Var = e9bVar.Q0;
                if (av4Var != null) {
                    av4Var.setMultipleOnClick(e9bVar.E0.i());
                    e9bVar.Q0.setMaxCount(Math.min(10, mk2.b() - e9bVar.E0.getFilledCount()));
                    break;
                }
                break;
            case 10:
                e9bVar.S = true;
                e9bVar.p(true);
                pm.i3(new xo0((xjf) obj, (byte) 14), 210L);
                break;
            case 11:
                Integer num2 = (Integer) obj;
                if (!e9bVar.T1 && !e9bVar.U1) {
                    int intValue2 = num2.intValue();
                    e9bVar.S1 = intValue2;
                    e9bVar.s0.a(intValue2 == -1, true);
                    e9bVar.i0(e9bVar.S1 == 1 && !e9bVar.M0.e, true);
                    e9bVar.U0.a(num2.intValue());
                    u69 u69Var = e9bVar.S0;
                    boolean z3 = num2.intValue() == 1;
                    u69Var.r0 = -1.0f;
                    u69Var.s0 = z3;
                    u69Var.invalidate();
                    if (num2.intValue() == -1) {
                        k8b k8bVar2 = e9bVar.F0;
                        if (k8bVar2 != null && k8bVar2.isDual()) {
                            e9bVar.F0.toggleDual();
                        }
                        yh5 yh5Var = e9bVar.p1;
                        if (yh5Var != null) {
                            yh5Var.f(true);
                        }
                        yh5 yh5Var2 = e9bVar.q1;
                        if (yh5Var2 != null) {
                            yh5Var2.f(true);
                        }
                        yh5 yh5Var3 = e9bVar.a1;
                        if (yh5Var3 != null) {
                            yh5Var3.f(true);
                        }
                        e9bVar.E0.o(null);
                        e9bVar.E0.b();
                        e9bVar.M0.setSelected((mk2) null);
                        k8b k8bVar3 = e9bVar.F0;
                        if (k8bVar3 != null) {
                            k8bVar3.recordHevc = !e9bVar.E0.i();
                        }
                    }
                    e9bVar.M0.a(false, true);
                    e9bVar.m0(true);
                    break;
                }
                break;
            case 12:
                Float f = (Float) obj;
                u69 u69Var2 = e9bVar.S0;
                u69Var2.r0 = f.floatValue();
                u69Var2.invalidate();
                e9bVar.S0.setVisibility(f.floatValue() <= -1.0f ? 8 : 0);
                e9bVar.S0.setAlpha(Utilities.l(f.floatValue() + 1.0f));
                e9bVar.T0.setVisibility(f.floatValue() < 0.0f ? 0 : 8);
                e9bVar.T0.setAlpha(pm.B1(f.floatValue(), 0.0f, -1.0f));
                e9bVar.T0.setScaleX(pm.V1(0.8f, 1.0f, pm.B1(f.floatValue(), 0.0f, -1.0f)));
                e9bVar.T0.setScaleY(pm.V1(0.8f, 1.0f, pm.B1(f.floatValue(), 0.0f, -1.0f)));
                e9bVar.T0.setTranslationY(pm.Y1(pm.B1(f.floatValue(), 0.0f, -1.0f), pm.M(12.0f), 0));
                if (f.floatValue() < 0.0f) {
                    e9bVar.d(false);
                    break;
                }
                break;
            case 13:
                Integer num3 = (Integer) obj;
                if (e9bVar.O1 != null) {
                    v8b v8bVar = e9bVar.g1;
                    if (!v8bVar.R1) {
                        v8bVar.clearFocus();
                        if (num3.intValue() != 5) {
                            if (num3.intValue() != 0) {
                                if (num3.intValue() != 1) {
                                    if (num3.intValue() != 2) {
                                        if (num3.intValue() != 4) {
                                            if (num3.intValue() == 3) {
                                                e9bVar.l0(3, false, true);
                                                break;
                                            }
                                        } else {
                                            e9bVar.l0(1, false, true);
                                            break;
                                        }
                                    } else {
                                        e9bVar.t();
                                        e9bVar.G();
                                        j8b j8bVar = e9bVar.z1;
                                        if (j8bVar != null) {
                                            j8bVar.L0(1);
                                            j8bVar.t0();
                                            break;
                                        }
                                    }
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
                                e9bVar.l0(0, false, true);
                                j8b j8bVar3 = e9bVar.z1;
                                if (j8bVar3 != null) {
                                    j8bVar3.q0 = false;
                                    j8bVar3.L0(0);
                                    j8bVar3.x0(null, true);
                                    break;
                                }
                            }
                        } else {
                            e9bVar.X();
                            break;
                        }
                    }
                }
                break;
            case 14:
                FrameLayout frameLayout = e9bVar.c1;
                if (frameLayout != null) {
                    frameLayout.setTranslationY(e9bVar.k0 == 2 ? pm.M(68.0f) : pm.M(64.0f) + (-(pm.M(12.0f) + e9bVar.g1.getEditTextHeight())));
                }
                b8b b8bVar2 = e9bVar.h1;
                if (b8bVar2 != null) {
                    int i6 = -(pm.M(24.0f) + e9bVar.g1.getEditTextHeight());
                    b8bVar2.setTranslationY(i6 - (e9bVar.d1 == null ? 0 : r1.getContentHeight() - pm.M(5.0f)));
                }
                w31 w31Var2 = w31.x;
                if (w31Var2 != null && w31Var2.a == 2) {
                    w31Var2.l();
                }
                if (e9bVar.g1.s0 && (b8bVar = e9bVar.h1) != null) {
                    b8bVar.d(false, true);
                    break;
                }
                break;
            case 15:
                h7b h7bVar = (h7b) obj;
                s5b s5bVar4 = e9bVar.O1;
                if (s5bVar4 != null) {
                    s5bVar4.E0 = h7bVar;
                }
                ArrayList arrayList3 = e9bVar.L1;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    while (i < size) {
                        Object obj2 = arrayList3.get(i);
                        i++;
                        ((s5b) obj2).E0 = h7bVar;
                    }
                    break;
                }
                break;
            case 16:
                r2c r2cVar = (r2c) obj;
                s5b s5bVar5 = e9bVar.O1;
                if (s5bVar5 != null) {
                    if (r2cVar == null) {
                        r2cVar = new a3c();
                    }
                    s5bVar5.v0 = r2cVar;
                    ArrayList arrayList4 = e9bVar.L1;
                    if (arrayList4 != null) {
                        int size2 = arrayList4.size();
                        while (i < size2) {
                            Object obj3 = arrayList4.get(i);
                            i++;
                            ((s5b) obj3).v0 = e9bVar.O1.v0;
                        }
                        break;
                    }
                }
                break;
            case 17:
                HashSet hashSet = (HashSet) obj;
                s5b s5bVar6 = e9bVar.O1;
                if (s5bVar6 != null) {
                    s5bVar6.w0 = hashSet;
                    ArrayList arrayList5 = e9bVar.L1;
                    if (arrayList5 != null) {
                        int size3 = arrayList5.size();
                        while (i < size3) {
                            Object obj4 = arrayList5.get(i);
                            i++;
                            ((s5b) obj4).w0 = hashSet;
                        }
                        break;
                    }
                }
                break;
            case 18:
                Bitmap bitmap2 = (Bitmap) obj;
                s5b s5bVar7 = e9bVar.O1;
                if (s5bVar7 != null) {
                    Bitmap bitmap3 = s5bVar7.g0;
                    if (bitmap3 != null) {
                        bitmap3.recycle();
                    }
                    e9bVar.O1.g0 = bitmap2;
                    j7b j7bVar2 = e9bVar.u0;
                    if (j7bVar2 != null) {
                        j7bVar2.K0(bitmap2);
                        break;
                    }
                }
                break;
            case 19:
                e9bVar.C0 = (h7b) obj;
                break;
            case 20:
                r2c r2cVar2 = (r2c) obj;
                t1a t1aVar = e9bVar.s0;
                e9bVar.B0 = r2cVar2;
                t1aVar.set(r2cVar2);
                break;
            default:
                r2c r2cVar3 = (r2c) obj;
                t1a t1aVar2 = e9bVar.s0;
                e9bVar.B0 = r2cVar3;
                t1aVar2.set(r2cVar3);
                break;
        }
    }
}
