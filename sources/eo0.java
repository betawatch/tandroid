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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class eo0 extends kqc {
    public final /* synthetic */ byte a;
    public final Object b;
    public final /* synthetic */ Object c;

    public eo0(h7c h7cVar) {
        this.a = (byte) 9;
        this.c = h7cVar;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        arrayList.add(new f7c(0));
        f7c f7cVar = new f7c(2);
        f7cVar.b = (byte) 0;
        arrayList.add(f7cVar);
        f7c f7cVar2 = new f7c(2);
        f7cVar2.b = (byte) 1;
        arrayList.add(f7cVar2);
        f7c f7cVar3 = new f7c(2);
        f7cVar3.b = (byte) 2;
        arrayList.add(f7cVar3);
        f7c f7cVar4 = new f7c(2);
        f7cVar4.b = (byte) 3;
        arrayList.add(f7cVar4);
        f7c f7cVar5 = new f7c(2);
        f7cVar5.b = (byte) 4;
        arrayList.add(f7cVar5);
    }

    @Override // kqc
    public final void b(View view, int i, int i2) {
        k15 k15Var;
        e eVar;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                break;
            case 1:
                js0 js0Var = (js0) view;
                lna lnaVar = (lna) obj;
                idb idbVar = i == 0 ? lnaVar.e : (idb) lnaVar.f.get(i - 1);
                idbVar.H(null);
                js0Var.setList(idbVar);
                js0Var.setVisibleHeight(lnaVar.w);
                break;
            case 2:
                if (view instanceof ow1) {
                    ((ow1) view).a.td(((gw1) obj).J3);
                }
                WeakHashMap weakHashMap = gpc.a;
                woc.c(view);
                break;
            case 3:
                rr7 rr7Var = (rr7) obj;
                nr7[] nr7VarArr = rr7Var.b;
                nr7VarArr[i].g.h3.O(false);
                nr7 nr7Var = nr7VarArr[i];
                if (!nr7Var.t) {
                    boolean z = nr7Var.B;
                    if (z) {
                        rr7Var.q1(i, false);
                    } else if ((i == 0 || i == 1) && !nr7Var.A && !z && !rr7Var.h) {
                        nr7Var.A = true;
                        gk7 messagesStorage = rr7Var.getMessagesStorage();
                        messagesStorage.a.b(new ta5((Object) messagesStorage, i, (Object) new m71((Object) rr7Var, (Object) nr7Var, i, (byte) 3), (byte) 15));
                    }
                }
                rr7Var.Y1(i, false);
                break;
            case 4:
                break;
            case 5:
                ((ni9) view).a(i2);
                break;
            case 6:
                el3 el3Var = (el3) obj;
                el3Var.P(view, i, el3Var.N0, true);
                break;
            case 7:
                m2b m2bVar = (m2b) obj;
                if (i2 == 0) {
                    m2bVar.m2(false);
                    k15Var = m2bVar.T1;
                    if (k15Var == null) {
                    }
                } else if (i2 == 2) {
                    m2bVar.m2(true);
                    k15Var = m2bVar.U1;
                    if (k15Var == null) {
                    }
                }
                z0b z0bVar = k15Var.P1;
                FrameLayout frameLayout = (FrameLayout) view;
                frameLayout.removeAllViews();
                ul.D2(z0bVar);
                frameLayout.addView(z0bVar);
                break;
            case 8:
                break;
            case 9:
                h7c h7cVar = (h7c) obj;
                h7cVar.M(view, i, h7cVar.e0, true);
                break;
            case 10:
                fqc fqcVar = (fqc) obj;
                SparseArray sparseArray = fqcVar.a;
                dqc dqcVar = (dqc) sparseArray.get(i);
                if (dqcVar != null) {
                    eVar = dqcVar.a;
                } else {
                    e a0 = fqcVar.a0(i);
                    dqc dqcVar2 = new dqc(a0);
                    sparseArray.put(i, dqcVar2);
                    eVar = a0;
                    dqcVar = dqcVar2;
                }
                if (!dqcVar.b) {
                    eVar.onFragmentCreate();
                    dqcVar.b = true;
                }
                eVar.setParentLayout(fqcVar.getParentLayout());
                eVar.setSimpleMenuOverlayHost(fqcVar);
                if (eVar.getFragmentView() == null) {
                    eVar.performCreateView((Context) this.b);
                    eVar.setTitleOverlayText(fqcVar.n, fqcVar.r, fqcVar.s);
                }
                FrameLayout frameLayout2 = (FrameLayout) view;
                frameLayout2.removeAllViews();
                View fragmentView = eVar.getFragmentView();
                ul.D2(fragmentView);
                if (!eVar.hasOwnBackground() && fragmentView.getBackground() == null) {
                    qwb.h(svb.d6, null, fragmentView);
                }
                frameLayout2.addView(fragmentView, n0f.c(-1.0f, -1));
                if (eVar.getActionBar() != null && eVar.getActionBar().L) {
                    ul.D2(eVar.getActionBar());
                    frameLayout2.addView(eVar.getActionBar());
                }
                WeakHashMap weakHashMap2 = gpc.a;
                woc.c(frameLayout2);
                fqcVar.checkSystemBarColors();
                fqcVar.Z();
                break;
            default:
                wyc.g1((mhc) view, false);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kqc
    public final View d(int i) {
        nvb nvbVar;
        nvb nvbVar2;
        z0b z0bVar;
        gk4 gk4Var;
        int i2;
        int i3;
        int i4;
        nvb nvbVar3;
        t25 t25Var;
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 1;
        byte b4 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return i == 0 ? ((dp0) obj2).b : ((w9a) obj).b;
            case 1:
                return new js0((lna) obj, (Context) obj2);
            case 2:
                Context context = (Context) obj2;
                gw1 gw1Var = (gw1) obj;
                if (i == 0) {
                    return new sv1(gw1Var, context);
                }
                Bundle bundle = new Bundle();
                bundle.putInt("chatMode", 7);
                bundle.putInt("searchType", i);
                bundle.putString("searchHashtag", gw1Var.J3);
                ps1 ps1Var = new ps1(context, gw1Var.getParentLayout(), bundle, (byte) 0);
                ps1Var.h = false;
                nw1 nw1Var = ps1Var.a;
                nw1Var.N.a = gw1Var.N;
                nw1Var.Ba = gw1Var.Da;
                nw1Var.Ca = gw1Var;
                nw1Var.p9 = new mhd(this);
                return ps1Var;
            case 3:
                rr7 rr7Var = (rr7) obj;
                nr7 nr7Var = rr7Var.b[i];
                Context context2 = (Context) obj2;
                nr7Var.g = rr7Var.z0(context2, i);
                nr7Var.h = null;
                mr7 mr7Var = nr7Var.g;
                nvbVar = ((e) rr7Var).resourceProvider;
                fr7 fr7Var = new fr7(this, (Context) obj2, mr7Var, nvbVar, new ej7(this, i, b2), i);
                nr7Var.i = fr7Var;
                nm0 nm0Var = rr7Var.getBaseSimpleGlass().c;
                nvbVar2 = ((e) rr7Var).resourceProvider;
                rm0 r = c2e.r(nvbVar2);
                FrameLayout frameLayout = fr7Var.d;
                frameLayout.setElevation(0.0f);
                lm0 c = nm0Var.c(frameLayout, null, false);
                c.q(r);
                c.s(ul.M(20.0f));
                frameLayout.setBackground(c);
                frameLayout.setClipToOutline(false);
                fr7Var.setClipChildren(false);
                fr7Var.setClipToPadding(false);
                rr7Var.A0(context2, i);
                nr7Var.i.addView(nr7Var.j, n0f.e(-2, 60, 49));
                rr7Var.Z1(i);
                return nr7Var.i;
            case 4:
                FrameLayout frameLayout2 = new FrameLayout((Activity) obj2);
                frameLayout2.setOnClickListener(new os7(this, (byte) 23));
                return frameLayout2;
            case 5:
                return new ni9((oi9) obj, (Context) obj2);
            case 6:
                el3 el3Var = (el3) obj;
                xl3 xl3Var = el3Var.M0;
                if (i == 1) {
                    return el3Var.a0;
                }
                if (i == 3) {
                    return el3Var.i0;
                }
                if (i == 4) {
                    return el3Var.n0;
                }
                if (i == 5) {
                    return el3Var.u0;
                }
                byte b5 = 8;
                if (i == 2) {
                    c3a c3aVar = new c3a(el3Var.K0, xl3Var);
                    el3Var.J0 = c3aVar;
                    c3aVar.b(el3Var.W0, el3Var.X0, false);
                    el3Var.J0.b.setClipToPadding(false);
                    el3Var.J0.b.j(new o4a(this, b4));
                    el3Var.J0.b.H0(new lx9(el3Var, b5));
                    el3Var.J0.setUiCallback(el3Var);
                    return el3Var.J0;
                }
                if (i == 6) {
                    return el3Var.s0;
                }
                gk4 gk4Var2 = new gk4(xl3Var);
                gk4Var2.setChatPreviewDelegate(el3Var.S0);
                gk4Var2.setUiCallback(el3Var);
                gk4Var2.j(el3Var.W0, el3Var.X0, false);
                nm0 nm0Var2 = el3Var.Z0;
                if (nm0Var2 != null) {
                    gk4Var2.setBlurredBackgroundDrawableFactory(nm0Var2);
                }
                xu xuVar = gk4Var2.b;
                xuVar.setClipToPadding(false);
                xuVar.j(new o4a(this, b3));
                xuVar.H0(new lx9(el3Var, b5));
                return gk4Var2;
            case 7:
                m2b m2bVar = (m2b) obj;
                if (i == 0) {
                    m2bVar.m2(false);
                    k15 k15Var = m2bVar.T1;
                    if (k15Var == null) {
                        return null;
                    }
                    z0bVar = k15Var.P1;
                } else if (i == 1) {
                    z0bVar = m2bVar.P1;
                } else {
                    if (i != 2) {
                        return null;
                    }
                    m2bVar.m2(true);
                    k15 k15Var2 = m2bVar.U1;
                    if (k15Var2 == null) {
                        return null;
                    }
                    z0bVar = k15Var2.P1;
                }
                ul.D2(z0bVar);
                FrameLayout frameLayout3 = new FrameLayout((Context) obj2);
                frameLayout3.addView(z0bVar, n0f.e(-1, -1, yt7.D1));
                return frameLayout3;
            case 8:
                FrameLayout frameLayout4 = new FrameLayout((Activity) obj2);
                frameLayout4.setOnClickListener(new mya(this, (byte) 20));
                return frameLayout4;
            case 9:
                h7c h7cVar = (h7c) obj;
                l7c l7cVar = h7cVar.w0;
                if (i == 1) {
                    return h7cVar.W;
                }
                if (i == 2) {
                    i2 = ((e) l7cVar).currentAccount;
                    c3a c3aVar2 = new c3a(i2, l7cVar);
                    c3aVar2.setUiCallback(h7cVar);
                    gk4Var = c3aVar2;
                } else {
                    gk4 gk4Var3 = new gk4(l7cVar);
                    gk4Var3.setChatPreviewDelegate(h7cVar.u0);
                    gk4Var3.setUiCallback(h7cVar);
                    gk4Var = gk4Var3;
                }
                return gk4Var;
            case 10:
                return new gy8((Context) obj2, (byte) 22);
            default:
                wyc wycVar = (wyc) obj;
                mhc[] mhcVarArr = wycVar.z0;
                mhc mhcVar = mhcVarArr[i];
                if (mhcVar != null) {
                    return mhcVar;
                }
                Context context3 = (Context) obj2;
                i3 = ((e) wycVar).currentAccount;
                i4 = ((e) wycVar).classGuid;
                d0 d0Var = new d0(this, i, b3);
                exc excVar = new exc(wycVar);
                exc excVar2 = new exc(wycVar);
                nvbVar3 = ((e) wycVar).resourceProvider;
                l54 l54Var = new l54(context3, i3, i4, false, d0Var, excVar, excVar2, nvbVar3, i == 1 ? 3 : -1, 1);
                mhcVarArr[i] = l54Var;
                wycVar.h1(i);
                t25Var = ((e) wycVar).glassEngine;
                t25Var.b(l54Var);
                l54Var.setFocusableInTouchMode(false);
                l54Var.setClipChildren(false);
                l54Var.setClipToPadding(false);
                if (i == 0) {
                    l54Var.y1();
                } else {
                    l54Var.setSelectorType(9);
                    l54Var.setSelectorDrawableColor(0);
                }
                l54Var.h3.r = false;
                l54Var.j(new edc(this, i));
                mhcVarArr[i] = l54Var;
                return l54Var;
        }
    }

    @Override // kqc
    public final int e() {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return 2;
            case 1:
                return ((lna) obj2).f.size() + 1;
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
                m2b m2bVar = (m2b) obj2;
                return (m2bVar.w1(true) ? 1 : 0) + (m2bVar.w1(false) ? 1 : 0) + 1;
            case 8:
                return 2;
            case 9:
                return ((ArrayList) obj).size();
            case 10:
                return 4;
            default:
                return ((wyc) obj2).l0 ? 2 : 1;
        }
    }

    @Override // kqc
    public final int f(int i) {
        switch (this.a) {
            case 1:
                if (i == 0) {
                    return 0;
                }
                return ((idb) ((lna) this.c).f.get(i - 1)).E.hashCode();
            default:
                return i;
        }
    }

    @Override // kqc
    public final CharSequence g(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                return i == 0 ? fg6.M0(2131746385, null) : jbc.G0(((idb) ((lna) this.c).f.get(i - 1)).E);
            case 2:
                return i != 1 ? i != 2 ? fg6.M0(2131745382, null) : fg6.M0(2131745385, null) : fg6.M0(2131745411, null);
            case 6:
                ArrayList arrayList = (ArrayList) obj;
                if (((p4a) arrayList.get(i)).a == 0) {
                    return fg6.M0(2131745496, null);
                }
                if (((p4a) arrayList.get(i)).a == 1) {
                    return fg6.M0(2131752216, null);
                }
                if (((p4a) arrayList.get(i)).a == 4) {
                    return fg6.M0(2131754163, null);
                }
                if (((p4a) arrayList.get(i)).a == 6) {
                    return fg6.M0(2131745406, null);
                }
                if (((p4a) arrayList.get(i)).a == 2) {
                    return fg6.M0(2131751301, null);
                }
                if (((p4a) arrayList.get(i)).a == 5) {
                    return fg6.M0(2131746259, null);
                }
                xk4 xk4Var = zk4.l3[((p4a) arrayList.get(i)).b];
                String str = xk4Var.c;
                return str != null ? str : fg6.M0(xk4Var.b, null);
            case 9:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((f7c) arrayList2.get(i)).a == 0) {
                    return fg6.M0(2131745429, null);
                }
                if (((f7c) arrayList2.get(i)).a == 1) {
                    return fg6.M0(2131751301, null);
                }
                xk4 xk4Var2 = zk4.l3[((f7c) arrayList2.get(i)).b];
                String str2 = xk4Var2.c;
                return str2 != null ? str2 : fg6.M0(xk4Var2.b, null);
            case 11:
                return fg6.M0(i == 0 ? 2131742496 : 2131742763, null);
            default:
                return super.g(i);
        }
    }

    @Override // kqc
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
                if (((p4a) arrayList.get(i)).a == 0) {
                    return 1;
                }
                if (((p4a) arrayList.get(i)).a == 1) {
                    return 3;
                }
                if (((p4a) arrayList.get(i)).a == 4) {
                    return 4;
                }
                if (((p4a) arrayList.get(i)).a == 2) {
                    return 2;
                }
                if (((p4a) arrayList.get(i)).a == 5) {
                    return 5;
                }
                if (((p4a) arrayList.get(i)).a != 6) {
                    return ((p4a) arrayList.get(i)).a + i;
                }
                return 6;
            case 7:
                return (i - (((m2b) this.c).w1(false) ? 1 : 0)) + 1;
            case 9:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((f7c) arrayList2.get(i)).a == 0) {
                    return 1;
                }
                if (((f7c) arrayList2.get(i)).a != 1) {
                    return ((f7c) arrayList2.get(i)).a + i;
                }
                return 2;
            case 11:
                return i;
        }
    }

    public final void l() {
        ArrayList arrayList = (ArrayList) this.b;
        arrayList.clear();
        arrayList.add(new p4a(0));
        el3 el3Var = (el3) this.c;
        if (el3Var.V0 == 0) {
            if (el3Var.t0) {
                arrayList.add(new p4a(5));
            }
            arrayList.add(new p4a(1));
            arrayList.add(new p4a(4));
            arrayList.add(new p4a(6));
            if (el3Var.R0) {
                return;
            }
            p4a p4aVar = new p4a(3);
            p4aVar.b = (byte) 0;
            arrayList.add(p4aVar);
            pk3 pk3Var = el3Var.c1.H3;
            if (pk3Var == null || !pk3Var.c()) {
                arrayList.add(new p4a(2));
            }
            p4a p4aVar2 = new p4a(3);
            p4aVar2.b = (byte) 1;
            arrayList.add(p4aVar2);
            p4a p4aVar3 = new p4a(3);
            p4aVar3.b = (byte) 2;
            arrayList.add(p4aVar3);
            p4a p4aVar4 = new p4a(3);
            p4aVar4.b = (byte) 3;
            arrayList.add(p4aVar4);
            p4a p4aVar5 = new p4a(3);
            p4aVar5.b = (byte) 4;
            arrayList.add(p4aVar5);
        }
    }

    private final void i(View view, int i, int i2) {
    }

    private final void j(View view, int i, int i2) {
    }

    private final void k(View view, int i, int i2) {
    }

    public eo0(dp0 dp0Var, w9a w9aVar) {
        this.a = (byte) 0;
        this.b = dp0Var;
        this.c = w9aVar;
    }

    public eo0(el3 el3Var) {
        this.a = (byte) 6;
        this.c = el3Var;
        this.b = new ArrayList();
        l();
    }

    public /* synthetic */ eo0(byte b, Context context, Object obj) {
        this.a = b;
        this.c = obj;
        this.b = context;
    }
}
