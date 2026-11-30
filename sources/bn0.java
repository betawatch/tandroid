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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class bn0 extends elc {
    public final /* synthetic */ byte a;
    public final Object b;
    public final /* synthetic */ Object c;

    public bn0(f2c f2cVar) {
        this.a = (byte) 9;
        this.c = f2cVar;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        arrayList.add(new c2c(0));
        c2c c2cVar = new c2c(2);
        c2cVar.b = (byte) 0;
        arrayList.add(c2cVar);
        c2c c2cVar2 = new c2c(2);
        c2cVar2.b = (byte) 1;
        arrayList.add(c2cVar2);
        c2c c2cVar3 = new c2c(2);
        c2cVar3.b = (byte) 2;
        arrayList.add(c2cVar3);
        c2c c2cVar4 = new c2c(2);
        c2cVar4.b = (byte) 3;
        arrayList.add(c2cVar4);
        c2c c2cVar5 = new c2c(2);
        c2cVar5.b = (byte) 4;
        arrayList.add(c2cVar5);
    }

    @Override // elc
    public final void b(View view, int i, int i2) {
        jy4 jy4Var;
        e eVar;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                break;
            case 1:
                gr0 gr0Var = (gr0) view;
                oia oiaVar = (oia) obj;
                f8b f8bVar = i == 0 ? oiaVar.e : (f8b) oiaVar.f.get(i - 1);
                f8bVar.H(null);
                gr0Var.setList(f8bVar);
                gr0Var.setVisibleHeight(oiaVar.w);
                break;
            case 2:
                if (view instanceof kv1) {
                    ((kv1) view).a.qd(((cv1) obj).J3);
                }
                WeakHashMap weakHashMap = zjc.a;
                pjc.c(view);
                break;
            case 3:
                zn7 zn7Var = (zn7) obj;
                wn7[] wn7VarArr = zn7Var.b;
                wn7VarArr[i].f.g3.O(false);
                if (!wn7VarArr[i].l) {
                    zn7Var.B0(i, false);
                    break;
                }
                break;
            case 4:
                break;
            case 5:
                ((wd9) view).a(i2);
                break;
            case 6:
                kj3 kj3Var = (kj3) obj;
                kj3Var.Q(view, i, kj3Var.N0, true);
                break;
            case 7:
                kxa kxaVar = (kxa) obj;
                if (i2 == 0) {
                    kxaVar.s2(false);
                    jy4Var = kxaVar.X1;
                    if (jy4Var == null) {
                    }
                } else if (i2 == 2) {
                    kxaVar.s2(true);
                    jy4Var = kxaVar.Y1;
                    if (jy4Var == null) {
                    }
                }
                xva xvaVar = jy4Var.T1;
                FrameLayout frameLayout = (FrameLayout) view;
                frameLayout.removeAllViews();
                gl.C2(xvaVar);
                frameLayout.addView(xvaVar);
                break;
            case 8:
                break;
            case 9:
                f2c f2cVar = (f2c) obj;
                f2cVar.N(view, i, f2cVar.e0, true);
                break;
            case 10:
                zkc zkcVar = (zkc) obj;
                SparseArray sparseArray = zkcVar.a;
                xkc xkcVar = (xkc) sparseArray.get(i);
                if (xkcVar != null) {
                    eVar = xkcVar.a;
                } else {
                    e Y = zkcVar.Y(i);
                    xkc xkcVar2 = new xkc(Y);
                    sparseArray.put(i, xkcVar2);
                    eVar = Y;
                    xkcVar = xkcVar2;
                }
                if (!xkcVar.b) {
                    eVar.onFragmentCreate();
                    xkcVar.b = true;
                }
                eVar.setParentLayout(zkcVar.getParentLayout());
                eVar.setSimpleMenuOverlayHost(zkcVar);
                if (eVar.getFragmentView() == null) {
                    eVar.performCreateView((Context) this.b);
                    eVar.setTitleOverlayText(zkcVar.n, zkcVar.r, zkcVar.s);
                }
                FrameLayout frameLayout2 = (FrameLayout) view;
                frameLayout2.removeAllViews();
                View fragmentView = eVar.getFragmentView();
                gl.C2(fragmentView);
                if (!eVar.hasOwnBackground() && fragmentView.getBackground() == null) {
                    nrb.h(pqb.d6, null, fragmentView);
                }
                frameLayout2.addView(fragmentView, que.c(-1.0f, -1));
                if (eVar.getActionBar() != null && eVar.getActionBar().L) {
                    gl.C2(eVar.getActionBar());
                    frameLayout2.addView(eVar.getActionBar());
                }
                WeakHashMap weakHashMap2 = zjc.a;
                pjc.c(frameLayout2);
                zkcVar.checkSystemBarColors();
                zkcVar.X();
                break;
            default:
                otc.b1((hcc) view, false);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // elc
    public final View d(int i) {
        kqb kqbVar;
        kqb kqbVar2;
        xva xvaVar;
        vh4 vh4Var;
        int i2;
        int i3;
        int i4;
        kqb kqbVar3;
        sz4 sz4Var;
        byte b = this.a;
        byte b2 = 22;
        byte b3 = 2;
        byte b4 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        byte b5 = 0;
        switch (b) {
            case 0:
                return i == 0 ? ((ao0) obj2).b : ((e5a) obj).b;
            case 1:
                return new gr0((oia) obj, (Context) obj2);
            case 2:
                Context context = (Context) obj2;
                cv1 cv1Var = (cv1) obj;
                if (i == 0) {
                    return new ou1(cv1Var, context);
                }
                Bundle bundle = new Bundle();
                bundle.putInt("chatMode", 7);
                bundle.putInt("searchType", i);
                bundle.putString("searchHashtag", cv1Var.J3);
                lr1 lr1Var = new lr1(context, cv1Var.getParentLayout(), bundle, (byte) 0);
                lr1Var.h = false;
                jv1 jv1Var = lr1Var.a;
                jv1Var.N.a = cv1Var.N;
                jv1Var.Aa = cv1Var.Ca;
                jv1Var.Ba = cv1Var;
                jv1Var.o9 = new kp9((Object) this, (byte) 16);
                return lr1Var;
            case 3:
                zn7 zn7Var = (zn7) obj;
                wn7 wn7Var = zn7Var.b[i];
                Context context2 = (Context) obj2;
                wn7Var.f = zn7Var.l0(context2, i);
                wn7Var.g = null;
                vn7 vn7Var = wn7Var.f;
                kqbVar = ((e) zn7Var).resourceProvider;
                sa4 sa4Var = new sa4(context2, vn7Var, kqbVar, new vf7(this, i, b3));
                wn7Var.h = sa4Var;
                ll0 ll0Var = zn7Var.getBaseSimpleGlass().c;
                kqbVar2 = ((e) zn7Var).resourceProvider;
                ol0 r = awd.r(kqbVar2);
                FrameLayout frameLayout = sa4Var.d;
                frameLayout.setElevation(0.0f);
                jl0 c = ll0Var.c(frameLayout, null, false);
                c.q(r);
                c.s(gl.M(20.0f));
                frameLayout.setBackground(c);
                frameLayout.setClipToOutline(false);
                sa4Var.setClipChildren(false);
                sa4Var.setClipToPadding(false);
                return wn7Var.h;
            case 4:
                FrameLayout frameLayout2 = new FrameLayout((Activity) obj2);
                frameLayout2.setOnClickListener(new ls7(this, b2));
                return frameLayout2;
            case 5:
                return new wd9((xd9) obj, (Context) obj2);
            case 6:
                kj3 kj3Var = (kj3) obj;
                dk3 dk3Var = kj3Var.M0;
                if (i == 1) {
                    return kj3Var.a0;
                }
                if (i == 3) {
                    return kj3Var.i0;
                }
                if (i == 4) {
                    return kj3Var.n0;
                }
                if (i == 5) {
                    return kj3Var.u0;
                }
                if (i == 2) {
                    ky9 ky9Var = new ky9(kj3Var.K0, dk3Var);
                    kj3Var.J0 = ky9Var;
                    ky9Var.b(kj3Var.X0, kj3Var.Y0, false);
                    kj3Var.J0.b.setClipToPadding(false);
                    kj3Var.J0.b.j(new xz9(this, b5));
                    kj3Var.J0.b.G0(new jz9(kj3Var, b5));
                    kj3Var.J0.setUiCallback(kj3Var);
                    return kj3Var.J0;
                }
                if (i == 6) {
                    return kj3Var.s0;
                }
                vh4 vh4Var2 = new vh4(dk3Var);
                vh4Var2.setChatPreviewDelegate(kj3Var.S0);
                vh4Var2.setUiCallback(kj3Var);
                vh4Var2.j(kj3Var.X0, kj3Var.Y0, false);
                ll0 ll0Var2 = kj3Var.a1;
                if (ll0Var2 != null) {
                    vh4Var2.setBlurredBackgroundDrawableFactory(ll0Var2);
                }
                fu fuVar = vh4Var2.b;
                fuVar.setClipToPadding(false);
                fuVar.j(new xz9(this, b4));
                fuVar.G0(new jz9(kj3Var, b5));
                return vh4Var2;
            case 7:
                kxa kxaVar = (kxa) obj;
                if (i == 0) {
                    kxaVar.s2(false);
                    jy4 jy4Var = kxaVar.X1;
                    if (jy4Var == null) {
                        return null;
                    }
                    xvaVar = jy4Var.T1;
                } else if (i == 1) {
                    xvaVar = kxaVar.T1;
                } else {
                    if (i != 2) {
                        return null;
                    }
                    kxaVar.s2(true);
                    jy4 jy4Var2 = kxaVar.Y1;
                    if (jy4Var2 == null) {
                        return null;
                    }
                    xvaVar = jy4Var2.T1;
                }
                gl.C2(xvaVar);
                FrameLayout frameLayout3 = new FrameLayout((Context) obj2);
                frameLayout3.addView(xvaVar, que.e(-1, -1, ep7.D1));
                return frameLayout3;
            case 8:
                FrameLayout frameLayout4 = new FrameLayout((Activity) obj2);
                frameLayout4.setOnClickListener(new ava(this, (byte) 19));
                return frameLayout4;
            case 9:
                f2c f2cVar = (f2c) obj;
                k2c k2cVar = f2cVar.w0;
                if (i == 1) {
                    return f2cVar.W;
                }
                if (i == 2) {
                    i2 = ((e) k2cVar).currentAccount;
                    ky9 ky9Var2 = new ky9(i2, k2cVar);
                    ky9Var2.b.j(new e2c(b5));
                    ky9Var2.setUiCallback(f2cVar);
                    vh4Var = ky9Var2;
                } else {
                    vh4 vh4Var3 = new vh4(k2cVar);
                    vh4Var3.setChatPreviewDelegate(f2cVar.u0);
                    vh4Var3.setUiCallback(f2cVar);
                    vh4Var3.b.j(new e2c(b4));
                    vh4Var = vh4Var3;
                }
                return vh4Var;
            case 10:
                return new ot8((Context) obj2, (byte) 22);
            default:
                otc otcVar = (otc) obj;
                hcc[] hccVarArr = otcVar.u0;
                hcc hccVar = hccVarArr[i];
                if (hccVar != null) {
                    return hccVar;
                }
                Context context3 = (Context) obj2;
                i3 = ((e) otcVar).currentAccount;
                i4 = ((e) otcVar).classGuid;
                d0 d0Var = new d0(this, i, b4);
                vrc vrcVar = new vrc(otcVar);
                vrc vrcVar2 = new vrc(otcVar);
                kqbVar3 = ((e) otcVar).resourceProvider;
                m34 m34Var = new m34(context3, i3, i4, false, d0Var, vrcVar, vrcVar2, kqbVar3, i == 1 ? 3 : -1, 1);
                hccVarArr[i] = m34Var;
                otcVar.c1(i);
                sz4Var = ((e) otcVar).glassEngine;
                sz4Var.b(m34Var);
                m34Var.setFocusableInTouchMode(false);
                m34Var.setClipChildren(false);
                m34Var.setClipToPadding(false);
                if (i == 0) {
                    m34Var.u1();
                } else {
                    m34Var.setSelectorType(9);
                    m34Var.setSelectorDrawableColor(0);
                }
                m34Var.g3.r = false;
                m34Var.j(new c8c(this, i));
                hccVarArr[i] = m34Var;
                return m34Var;
        }
    }

    @Override // elc
    public final int e() {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return 2;
            case 1:
                return ((oia) obj2).f.size() + 1;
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
                kxa kxaVar = (kxa) obj2;
                return (kxaVar.C1(true) ? 1 : 0) + (kxaVar.C1(false) ? 1 : 0) + 1;
            case 8:
                return 2;
            case 9:
                return ((ArrayList) obj).size();
            case 10:
                return 4;
            default:
                return ((otc) obj2).g0 ? 2 : 1;
        }
    }

    @Override // elc
    public final int f(int i) {
        switch (this.a) {
            case 1:
                if (i == 0) {
                    return 0;
                }
                return ((f8b) ((oia) this.c).f.get(i - 1)).E.hashCode();
            default:
                return i;
        }
    }

    @Override // elc
    public final CharSequence g(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                return i == 0 ? sc6.M0(2131746429, null) : i6c.L0(((f8b) ((oia) this.c).f.get(i - 1)).E);
            case 2:
                return i != 1 ? i != 2 ? sc6.M0(2131745429, null) : sc6.M0(2131745432, null) : sc6.M0(2131745458, null);
            case 6:
                ArrayList arrayList = (ArrayList) obj;
                if (((yz9) arrayList.get(i)).a == 0) {
                    return sc6.M0(2131745543, null);
                }
                if (((yz9) arrayList.get(i)).a == 1) {
                    return sc6.M0(2131752215, null);
                }
                if (((yz9) arrayList.get(i)).a == 4) {
                    return sc6.M0(2131754163, null);
                }
                if (((yz9) arrayList.get(i)).a == 6) {
                    return sc6.M0(2131745453, null);
                }
                if (((yz9) arrayList.get(i)).a == 2) {
                    return sc6.M0(2131751300, null);
                }
                if (((yz9) arrayList.get(i)).a == 5) {
                    return sc6.M0(2131746303, null);
                }
                mi4 mi4Var = oi4.k3[((yz9) arrayList.get(i)).b];
                String str = mi4Var.c;
                return str != null ? str : sc6.M0(mi4Var.b, null);
            case 9:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((c2c) arrayList2.get(i)).a == 0) {
                    return sc6.M0(2131745476, null);
                }
                if (((c2c) arrayList2.get(i)).a == 1) {
                    return sc6.M0(2131751300, null);
                }
                mi4 mi4Var2 = oi4.k3[((c2c) arrayList2.get(i)).b];
                String str2 = mi4Var2.c;
                return str2 != null ? str2 : sc6.M0(mi4Var2.b, null);
            case 11:
                return sc6.M0(i == 0 ? 2131742605 : 2131742813, null);
            default:
                return super.g(i);
        }
    }

    @Override // elc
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
                if (((yz9) arrayList.get(i)).a == 0) {
                    return 1;
                }
                if (((yz9) arrayList.get(i)).a == 1) {
                    return 3;
                }
                if (((yz9) arrayList.get(i)).a == 4) {
                    return 4;
                }
                if (((yz9) arrayList.get(i)).a == 2) {
                    return 2;
                }
                if (((yz9) arrayList.get(i)).a == 5) {
                    return 5;
                }
                if (((yz9) arrayList.get(i)).a != 6) {
                    return ((yz9) arrayList.get(i)).a + i;
                }
                return 6;
            case 7:
                return (i - (((kxa) this.c).C1(false) ? 1 : 0)) + 1;
            case 9:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((c2c) arrayList2.get(i)).a == 0) {
                    return 1;
                }
                if (((c2c) arrayList2.get(i)).a != 1) {
                    return ((c2c) arrayList2.get(i)).a + i;
                }
                return 2;
            case 11:
                return i;
        }
    }

    public final void l() {
        ArrayList arrayList = (ArrayList) this.b;
        arrayList.clear();
        arrayList.add(new yz9(0));
        kj3 kj3Var = (kj3) this.c;
        if (kj3Var.W0 == 0) {
            if (kj3Var.t0) {
                arrayList.add(new yz9(5));
            }
            arrayList.add(new yz9(1));
            arrayList.add(new yz9(4));
            arrayList.add(new yz9(6));
            if (kj3Var.R0) {
                return;
            }
            yz9 yz9Var = new yz9(3);
            yz9Var.b = (byte) 0;
            arrayList.add(yz9Var);
            ui3 ui3Var = kj3Var.d1.H3;
            if (ui3Var == null || !ui3Var.c()) {
                arrayList.add(new yz9(2));
            }
            yz9 yz9Var2 = new yz9(3);
            yz9Var2.b = (byte) 1;
            arrayList.add(yz9Var2);
            yz9 yz9Var3 = new yz9(3);
            yz9Var3.b = (byte) 2;
            arrayList.add(yz9Var3);
            yz9 yz9Var4 = new yz9(3);
            yz9Var4.b = (byte) 3;
            arrayList.add(yz9Var4);
            yz9 yz9Var5 = new yz9(3);
            yz9Var5.b = (byte) 4;
            arrayList.add(yz9Var5);
        }
    }

    private final void i(View view, int i, int i2) {
    }

    private final void j(View view, int i, int i2) {
    }

    private final void k(View view, int i, int i2) {
    }

    public bn0(ao0 ao0Var, e5a e5aVar) {
        this.a = (byte) 0;
        this.b = ao0Var;
        this.c = e5aVar;
    }

    public bn0(kj3 kj3Var) {
        this.a = (byte) 6;
        this.c = kj3Var;
        this.b = new ArrayList();
        l();
    }

    public /* synthetic */ bn0(byte b, Context context, Object obj) {
        this.a = b;
        this.c = obj;
        this.b = context;
    }
}
