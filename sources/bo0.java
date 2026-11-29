// default package

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class bo0 extends plc {
    public final /* synthetic */ byte a;
    public final Object b;
    public final /* synthetic */ Object c;

    public bo0(q2c q2cVar) {
        this.a = (byte) 9;
        this.c = q2cVar;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        arrayList.add(new n2c(0));
        n2c n2cVar = new n2c(2);
        n2cVar.b = (byte) 0;
        arrayList.add(n2cVar);
        n2c n2cVar2 = new n2c(2);
        n2cVar2.b = (byte) 1;
        arrayList.add(n2cVar2);
        n2c n2cVar3 = new n2c(2);
        n2cVar3.b = (byte) 2;
        arrayList.add(n2cVar3);
        n2c n2cVar4 = new n2c(2);
        n2cVar4.b = (byte) 3;
        arrayList.add(n2cVar4);
        n2c n2cVar5 = new n2c(2);
        n2cVar5.b = (byte) 4;
        arrayList.add(n2cVar5);
    }

    @Override // plc
    public final void b(View view, int i, int i2) {
        fz4 fz4Var;
        e eVar;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                break;
            case 1:
                gs0 gs0Var = (gs0) view;
                wia wiaVar = (wia) obj;
                m8b m8bVar = i == 0 ? wiaVar.e : (m8b) wiaVar.f.get(i - 1);
                m8bVar.H(null);
                gs0Var.setList(m8bVar);
                gs0Var.setVisibleHeight(wiaVar.w);
                break;
            case 2:
                if (view instanceof hw1) {
                    ((hw1) view).a.sd(((zv1) obj).J3);
                }
                WeakHashMap weakHashMap = lkc.a;
                bkc.c(view);
                break;
            case 3:
                qo7 qo7Var = (qo7) obj;
                oo7[] oo7VarArr = qo7Var.b;
                oo7VarArr[i].f.g3.O(false);
                if (!oo7VarArr[i].l) {
                    qo7Var.w0(i, false);
                    break;
                }
                break;
            case 4:
                break;
            case 5:
                ((ge9) view).a(i2);
                break;
            case 6:
                hk3 hk3Var = (hk3) obj;
                hk3Var.Q(view, i, hk3Var.N0, true);
                break;
            case 7:
                sxa sxaVar = (sxa) obj;
                if (i2 == 0) {
                    sxaVar.s2(false);
                    fz4Var = sxaVar.X1;
                    if (fz4Var == null) {
                    }
                } else if (i2 == 2) {
                    sxaVar.s2(true);
                    fz4Var = sxaVar.Y1;
                    if (fz4Var == null) {
                    }
                }
                ewa ewaVar = fz4Var.T1;
                FrameLayout frameLayout = (FrameLayout) view;
                frameLayout.removeAllViews();
                hm.B2(ewaVar);
                frameLayout.addView(ewaVar);
                break;
            case 8:
                break;
            case 9:
                q2c q2cVar = (q2c) obj;
                q2cVar.N(view, i, q2cVar.e0, true);
                break;
            case 10:
                klc klcVar = (klc) obj;
                SparseArray sparseArray = klcVar.a;
                ilc ilcVar = (ilc) sparseArray.get(i);
                if (ilcVar != null) {
                    eVar = ilcVar.a;
                } else {
                    e a0 = klcVar.a0(i);
                    ilc ilcVar2 = new ilc(a0);
                    sparseArray.put(i, ilcVar2);
                    eVar = a0;
                    ilcVar = ilcVar2;
                }
                if (!ilcVar.b) {
                    eVar.onFragmentCreate();
                    ilcVar.b = true;
                }
                eVar.setParentLayout(klcVar.getParentLayout());
                eVar.setSimpleMenuOverlayHost(klcVar);
                if (eVar.getFragmentView() == null) {
                    eVar.performCreateView((Context) this.b);
                    eVar.setTitleOverlayText(klcVar.n, klcVar.r, klcVar.s);
                }
                FrameLayout frameLayout2 = (FrameLayout) view;
                frameLayout2.removeAllViews();
                View fragmentView = eVar.getFragmentView();
                hm.B2(fragmentView);
                if (!eVar.hasOwnBackground() && fragmentView.getBackground() == null) {
                    asb.h(brb.d6, null, fragmentView);
                }
                frameLayout2.addView(fragmentView, dve.c(-1.0f, -1));
                if (eVar.getActionBar() != null && eVar.getActionBar().L) {
                    hm.B2(eVar.getActionBar());
                    frameLayout2.addView(eVar.getActionBar());
                }
                WeakHashMap weakHashMap2 = lkc.a;
                bkc.c(frameLayout2);
                klcVar.checkSystemBarColors();
                klcVar.Z();
                break;
            default:
                ytc.c1((scc) view, false);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // plc
    public final View d(int i) {
        wqb wqbVar;
        wqb wqbVar2;
        ewa ewaVar;
        fi4 fi4Var;
        int i2;
        int i3;
        int i4;
        wqb wqbVar3;
        o05 o05Var;
        byte b = this.a;
        byte b2 = 22;
        byte b3 = 0;
        Object obj = this.c;
        byte b4 = 1;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return i == 0 ? ((ap0) obj2).b : ((l5a) obj).b;
            case 1:
                return new gs0((wia) obj, (Context) obj2);
            case 2:
                Context context = (Context) obj2;
                zv1 zv1Var = (zv1) obj;
                if (i == 0) {
                    return new lv1(zv1Var, context);
                }
                Bundle bundle = new Bundle();
                bundle.putInt("chatMode", 7);
                bundle.putInt("searchType", i);
                bundle.putString("searchHashtag", zv1Var.J3);
                js1 js1Var = new js1(context, zv1Var.getParentLayout(), bundle, (byte) 0);
                js1Var.h = false;
                gw1 gw1Var = js1Var.a;
                gw1Var.N.a = zv1Var.N;
                gw1Var.Aa = zv1Var.Ca;
                gw1Var.Ba = zv1Var;
                gw1Var.o9 = new tp9((Object) this, (byte) 17);
                return js1Var;
            case 3:
                qo7 qo7Var = (qo7) obj;
                oo7 oo7Var = qo7Var.b[i];
                Context context2 = (Context) obj2;
                oo7Var.f = qo7Var.m0(context2, i);
                oo7Var.g = null;
                no7 no7Var = oo7Var.f;
                wqbVar = ((e) qo7Var).resourceProvider;
                za4 za4Var = new za4(context2, no7Var, wqbVar, new rg7(this, i, b4));
                oo7Var.h = za4Var;
                lm0 lm0Var = qo7Var.getBaseSimpleGlass().c;
                wqbVar2 = ((e) qo7Var).resourceProvider;
                om0 r = swd.r(wqbVar2);
                FrameLayout frameLayout = za4Var.d;
                frameLayout.setElevation(0.0f);
                jm0 c = lm0Var.c(frameLayout, null, false);
                c.q(r);
                c.s(hm.L(20.0f));
                frameLayout.setBackground(c);
                frameLayout.setClipToOutline(false);
                za4Var.setClipChildren(false);
                za4Var.setClipToPadding(false);
                return oo7Var.h;
            case 4:
                FrameLayout frameLayout2 = new FrameLayout((Activity) obj2);
                frameLayout2.setOnClickListener(new b97(this, (byte) 24));
                return frameLayout2;
            case 5:
                return new ge9((he9) obj, (Context) obj2);
            case 6:
                hk3 hk3Var = (hk3) obj;
                bl3 bl3Var = hk3Var.M0;
                if (i == 1) {
                    return hk3Var.a0;
                }
                if (i == 3) {
                    return hk3Var.i0;
                }
                if (i == 4) {
                    return hk3Var.n0;
                }
                if (i == 5) {
                    return hk3Var.u0;
                }
                if (i == 2) {
                    sy9 sy9Var = new sy9(hk3Var.K0, bl3Var);
                    hk3Var.J0 = sy9Var;
                    sy9Var.b(hk3Var.X0, hk3Var.Y0, false);
                    hk3Var.J0.b.setClipToPadding(false);
                    hk3Var.J0.b.j(new f0a(this, b3));
                    hk3Var.J0.b.F0(new xy9(hk3Var, b4));
                    hk3Var.J0.setUiCallback(hk3Var);
                    return hk3Var.J0;
                }
                if (i == 6) {
                    return hk3Var.s0;
                }
                fi4 fi4Var2 = new fi4(bl3Var);
                fi4Var2.setChatPreviewDelegate(hk3Var.S0);
                fi4Var2.setUiCallback(hk3Var);
                fi4Var2.j(hk3Var.X0, hk3Var.Y0, false);
                lm0 lm0Var2 = hk3Var.a1;
                if (lm0Var2 != null) {
                    fi4Var2.setBlurredBackgroundDrawableFactory(lm0Var2);
                }
                fv fvVar = fi4Var2.b;
                fvVar.setClipToPadding(false);
                fvVar.j(new f0a(this, b4));
                fvVar.F0(new xy9(hk3Var, b4));
                return fi4Var2;
            case 7:
                sxa sxaVar = (sxa) obj;
                if (i == 0) {
                    sxaVar.s2(false);
                    fz4 fz4Var = sxaVar.X1;
                    if (fz4Var == null) {
                        return null;
                    }
                    ewaVar = fz4Var.T1;
                } else if (i == 1) {
                    ewaVar = sxaVar.T1;
                } else {
                    if (i != 2) {
                        return null;
                    }
                    sxaVar.s2(true);
                    fz4 fz4Var2 = sxaVar.Y1;
                    if (fz4Var2 == null) {
                        return null;
                    }
                    ewaVar = fz4Var2.T1;
                }
                hm.B2(ewaVar);
                FrameLayout frameLayout3 = new FrameLayout((Context) obj2);
                frameLayout3.addView(ewaVar, dve.e(-1, -1, op7.D1));
                return frameLayout3;
            case 8:
                FrameLayout frameLayout4 = new FrameLayout((Activity) obj2);
                frameLayout4.setOnClickListener(new ama(this, b2));
                return frameLayout4;
            case 9:
                q2c q2cVar = (q2c) obj;
                u2c u2cVar = q2cVar.w0;
                if (i == 1) {
                    return q2cVar.W;
                }
                if (i == 2) {
                    i2 = ((e) u2cVar).currentAccount;
                    sy9 sy9Var2 = new sy9(i2, u2cVar);
                    sy9Var2.b.j(new p2c(b3));
                    sy9Var2.setUiCallback(q2cVar);
                    fi4Var = sy9Var2;
                } else {
                    fi4 fi4Var3 = new fi4(u2cVar);
                    fi4Var3.setChatPreviewDelegate(q2cVar.u0);
                    fi4Var3.setUiCallback(q2cVar);
                    fi4Var3.b.j(new p2c(b4));
                    fi4Var = fi4Var3;
                }
                return fi4Var;
            case 10:
                return new xt8((Context) obj2, (byte) 22);
            default:
                ytc ytcVar = (ytc) obj;
                scc[] sccVarArr = ytcVar.u0;
                scc sccVar = sccVarArr[i];
                if (sccVar != null) {
                    return sccVar;
                }
                Context context3 = (Context) obj2;
                i3 = ((e) ytcVar).currentAccount;
                i4 = ((e) ytcVar).classGuid;
                d0 d0Var = new d0(this, i, b4);
                fsc fscVar = new fsc(ytcVar);
                fsc fscVar2 = new fsc(ytcVar);
                wqbVar3 = ((e) ytcVar).resourceProvider;
                i44 i44Var = new i44(context3, i3, i4, false, d0Var, fscVar, fscVar2, wqbVar3, i == 1 ? 3 : -1, 1);
                sccVarArr[i] = i44Var;
                ytcVar.d1(i);
                o05Var = ((e) ytcVar).glassEngine;
                o05Var.b(i44Var);
                i44Var.setFocusableInTouchMode(false);
                i44Var.setClipChildren(false);
                i44Var.setClipToPadding(false);
                if (i == 0) {
                    i44Var.t1();
                } else {
                    i44Var.setSelectorType(9);
                    i44Var.setSelectorDrawableColor(0);
                }
                i44Var.g3.r = false;
                i44Var.j(new m8c(this, i));
                sccVarArr[i] = i44Var;
                return i44Var;
        }
    }

    @Override // plc
    public final int e() {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return 2;
            case 1:
                return ((wia) obj2).f.size() + 1;
            case 2:
                return 3;
            case 3:
            case 4:
                return 2;
            case 5:
                return 5;
            case 6:
                return ((ArrayList) obj).size();
            case 7:
                sxa sxaVar = (sxa) obj2;
                return (sxaVar.C1(true) ? 1 : 0) + (sxaVar.C1(false) ? 1 : 0) + 1;
            case 8:
                return 2;
            case 9:
                return ((ArrayList) obj).size();
            case 10:
                return 4;
            default:
                return ((ytc) obj2).g0 ? 2 : 1;
        }
    }

    @Override // plc
    public final int f(int i) {
        switch (this.a) {
            case 1:
                if (i == 0) {
                    return 0;
                }
                return ((m8b) ((wia) this.c).f.get(i - 1)).E.hashCode();
            default:
                return i;
        }
    }

    @Override // plc
    public final CharSequence g(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                return i == 0 ? nd6.M0(2131746405, null) : s6c.L0(((m8b) ((wia) this.c).f.get(i - 1)).E);
            case 2:
                return i != 1 ? i != 2 ? nd6.M0(2131745405, null) : nd6.M0(2131745408, null) : nd6.M0(2131745434, null);
            case 6:
                ArrayList arrayList = (ArrayList) obj;
                if (((g0a) arrayList.get(i)).a == 0) {
                    return nd6.M0(2131745519, null);
                }
                if (((g0a) arrayList.get(i)).a == 1) {
                    return nd6.M0(2131752191, null);
                }
                if (((g0a) arrayList.get(i)).a == 4) {
                    return nd6.M0(2131754139, null);
                }
                if (((g0a) arrayList.get(i)).a == 6) {
                    return nd6.M0(2131745429, null);
                }
                if (((g0a) arrayList.get(i)).a == 2) {
                    return nd6.M0(2131751276, null);
                }
                if (((g0a) arrayList.get(i)).a == 5) {
                    return nd6.M0(2131746279, null);
                }
                vi4 vi4Var = xi4.k3[((g0a) arrayList.get(i)).b];
                String str = vi4Var.c;
                return str != null ? str : nd6.M0(vi4Var.b, null);
            case 9:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((n2c) arrayList2.get(i)).a == 0) {
                    return nd6.M0(2131745452, null);
                }
                if (((n2c) arrayList2.get(i)).a == 1) {
                    return nd6.M0(2131751276, null);
                }
                vi4 vi4Var2 = xi4.k3[((n2c) arrayList2.get(i)).b];
                String str2 = vi4Var2.c;
                return str2 != null ? str2 : nd6.M0(vi4Var2.b, null);
            case 11:
                return nd6.M0(i == 0 ? 2131742581 : 2131742789, null);
            default:
                return super.g(i);
        }
    }

    @Override // plc
    public final int h(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 2:
            case 3:
                return i;
            case 1:
            case 4:
            case 8:
            case 10:
            default:
                return super.h(i);
            case 5:
                return i != 0 ? 1 : 0;
            case 6:
                ArrayList arrayList = (ArrayList) obj;
                if (((g0a) arrayList.get(i)).a == 0) {
                    return 1;
                }
                if (((g0a) arrayList.get(i)).a == 1) {
                    return 3;
                }
                if (((g0a) arrayList.get(i)).a == 4) {
                    return 4;
                }
                if (((g0a) arrayList.get(i)).a == 2) {
                    return 2;
                }
                if (((g0a) arrayList.get(i)).a == 5) {
                    return 5;
                }
                if (((g0a) arrayList.get(i)).a != 6) {
                    return ((g0a) arrayList.get(i)).a + i;
                }
                return 6;
            case 7:
                return (i - (((sxa) this.c).C1(false) ? 1 : 0)) + 1;
            case 9:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((n2c) arrayList2.get(i)).a == 0) {
                    return 1;
                }
                if (((n2c) arrayList2.get(i)).a != 1) {
                    return ((n2c) arrayList2.get(i)).a + i;
                }
                return 2;
            case 11:
                return i;
        }
    }

    public final void l() {
        ArrayList arrayList = (ArrayList) this.b;
        arrayList.clear();
        arrayList.add(new g0a(0));
        hk3 hk3Var = (hk3) this.c;
        if (hk3Var.W0 == 0) {
            if (hk3Var.t0) {
                arrayList.add(new g0a(5));
            }
            arrayList.add(new g0a(1));
            arrayList.add(new g0a(4));
            arrayList.add(new g0a(6));
            if (hk3Var.R0) {
                return;
            }
            g0a g0aVar = new g0a(3);
            g0aVar.b = (byte) 0;
            arrayList.add(g0aVar);
            sj3 sj3Var = hk3Var.d1.H3;
            if (sj3Var == null || !sj3Var.c()) {
                arrayList.add(new g0a(2));
            }
            g0a g0aVar2 = new g0a(3);
            g0aVar2.b = (byte) 1;
            arrayList.add(g0aVar2);
            g0a g0aVar3 = new g0a(3);
            g0aVar3.b = (byte) 2;
            arrayList.add(g0aVar3);
            g0a g0aVar4 = new g0a(3);
            g0aVar4.b = (byte) 3;
            arrayList.add(g0aVar4);
            g0a g0aVar5 = new g0a(3);
            g0aVar5.b = (byte) 4;
            arrayList.add(g0aVar5);
        }
    }

    private final void i(View view, int i, int i2) {
    }

    private final void j(View view, int i, int i2) {
    }

    private final void k(View view, int i, int i2) {
    }

    public bo0(ap0 ap0Var, l5a l5aVar) {
        this.a = (byte) 0;
        this.b = ap0Var;
        this.c = l5aVar;
    }

    public bo0(hk3 hk3Var) {
        this.a = (byte) 6;
        this.c = hk3Var;
        this.b = new ArrayList();
        l();
    }

    public /* synthetic */ bo0(byte b, Context context, Object obj) {
        this.a = b;
        this.c = obj;
        this.b = context;
    }
}
