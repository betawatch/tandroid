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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ko0 extends uqc {
    public final /* synthetic */ byte a;
    public final Object b;
    public final /* synthetic */ Object c;

    public ko0(v7c v7cVar) {
        this.a = (byte) 9;
        this.c = v7cVar;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        arrayList.add(new t7c(0));
        t7c t7cVar = new t7c(2);
        t7cVar.b = (byte) 0;
        arrayList.add(t7cVar);
        t7c t7cVar2 = new t7c(2);
        t7cVar2.b = (byte) 1;
        arrayList.add(t7cVar2);
        t7c t7cVar3 = new t7c(2);
        t7cVar3.b = (byte) 2;
        arrayList.add(t7cVar3);
        t7c t7cVar4 = new t7c(2);
        t7cVar4.b = (byte) 3;
        arrayList.add(t7cVar4);
        t7c t7cVar5 = new t7c(2);
        t7cVar5.b = (byte) 4;
        arrayList.add(t7cVar5);
    }

    @Override // uqc
    public final void b(View view, int i, int i2) {
        o25 o25Var;
        e eVar;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                break;
            case 1:
                ps0 ps0Var = (ps0) view;
                zna znaVar = (zna) obj;
                zdb zdbVar = i == 0 ? znaVar.e : (zdb) znaVar.f.get(i - 1);
                zdbVar.H(null);
                ps0Var.setList(zdbVar);
                ps0Var.setVisibleHeight(znaVar.w);
                break;
            case 2:
                if (view instanceof pw1) {
                    ((pw1) view).a.ud(((hw1) obj).J3);
                }
                WeakHashMap weakHashMap = qpc.a;
                gpc.c(view);
                break;
            case 3:
                ms7 ms7Var = (ms7) obj;
                is7[] is7VarArr = ms7Var.b;
                is7VarArr[i].g.h3.O(false);
                is7 is7Var = is7VarArr[i];
                if (!is7Var.t) {
                    if (is7Var.B) {
                        ms7Var.u1(i, false);
                    } else {
                        ms7Var.v1(i);
                    }
                }
                ms7Var.d2(i, false);
                break;
            case 4:
                break;
            case 5:
                ((jj9) view).a(i2);
                break;
            case 6:
                hl3 hl3Var = (hl3) obj;
                hl3Var.O(view, i, hl3Var.N0, true);
                break;
            case 7:
                d3b d3bVar = (d3b) obj;
                if (i2 == 0) {
                    d3bVar.p2(false);
                    o25Var = d3bVar.T1;
                    if (o25Var == null) {
                    }
                } else if (i2 == 2) {
                    d3bVar.p2(true);
                    o25Var = d3bVar.U1;
                    if (o25Var == null) {
                    }
                }
                p1b p1bVar = o25Var.P1;
                FrameLayout frameLayout = (FrameLayout) view;
                frameLayout.removeAllViews();
                am.E2(p1bVar);
                frameLayout.addView(p1bVar);
                break;
            case 8:
                break;
            case 9:
                v7c v7cVar = (v7c) obj;
                v7cVar.L(view, i, v7cVar.e0, true);
                break;
            case 10:
                pqc pqcVar = (pqc) obj;
                SparseArray sparseArray = pqcVar.a;
                nqc nqcVar = (nqc) sparseArray.get(i);
                if (nqcVar != null) {
                    eVar = nqcVar.a;
                } else {
                    e b0 = pqcVar.b0(i);
                    nqc nqcVar2 = new nqc(b0);
                    sparseArray.put(i, nqcVar2);
                    eVar = b0;
                    nqcVar = nqcVar2;
                }
                if (!nqcVar.b) {
                    eVar.onFragmentCreate();
                    nqcVar.b = true;
                }
                eVar.setParentLayout(pqcVar.getParentLayout());
                eVar.setSimpleMenuOverlayHost(pqcVar);
                if (eVar.getFragmentView() == null) {
                    eVar.performCreateView((Context) this.b);
                    eVar.setTitleOverlayText(pqcVar.n, pqcVar.r, pqcVar.s);
                }
                FrameLayout frameLayout2 = (FrameLayout) view;
                frameLayout2.removeAllViews();
                View fragmentView = eVar.getFragmentView();
                am.E2(fragmentView);
                if (!eVar.hasOwnBackground() && fragmentView.getBackground() == null) {
                    hxb.h(jwb.d6, null, fragmentView);
                }
                frameLayout2.addView(fragmentView, b1f.c(-1.0f, -1));
                if (eVar.getActionBar() != null && eVar.getActionBar().L) {
                    am.E2(eVar.getActionBar());
                    frameLayout2.addView(eVar.getActionBar());
                }
                WeakHashMap weakHashMap2 = qpc.a;
                gpc.c(frameLayout2);
                pqcVar.checkSystemBarColors();
                pqcVar.a0();
                break;
            default:
                hzc.h1((whc) view, false);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // uqc
    public final View d(int i) {
        ewb ewbVar;
        ewb ewbVar2;
        p1b p1bVar;
        kk4 kk4Var;
        int i2;
        int i3;
        int i4;
        ewb ewbVar3;
        y35 y35Var;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 1;
        byte b4 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return i == 0 ? ((jp0) obj2).b : ((jaa) obj).b;
            case 1:
                return new ps0((zna) obj, (Context) obj2);
            case 2:
                Context context = (Context) obj2;
                hw1 hw1Var = (hw1) obj;
                if (i == 0) {
                    return new tv1(hw1Var, context);
                }
                Bundle bundle = new Bundle();
                bundle.putInt("chatMode", 7);
                bundle.putInt("searchType", i);
                bundle.putString("searchHashtag", hw1Var.J3);
                ss1 ss1Var = new ss1(context, hw1Var.getParentLayout(), bundle, (byte) 0);
                ss1Var.h = false;
                ow1 ow1Var = ss1Var.a;
                ow1Var.N.a = hw1Var.N;
                ow1Var.Fa = hw1Var.Ha;
                ow1Var.Ga = hw1Var;
                ow1Var.p9 = new ou9((Object) this, (byte) 19);
                return ss1Var;
            case 3:
                ms7 ms7Var = (ms7) obj;
                is7 is7Var = ms7Var.b[i];
                Context context2 = (Context) obj2;
                is7Var.g = ms7Var.C0(context2, i);
                is7Var.h = null;
                hs7 hs7Var = is7Var.g;
                ewbVar = ((e) ms7Var).resourceProvider;
                bs7 bs7Var = new bs7(this, (Context) obj2, hs7Var, ewbVar, new jh7(this, i, b2), i);
                is7Var.i = bs7Var;
                tm0 tm0Var = ms7Var.getBaseSimpleGlass().c;
                ewbVar2 = ((e) ms7Var).resourceProvider;
                xm0 r = o2e.r(ewbVar2);
                FrameLayout frameLayout = bs7Var.d;
                frameLayout.setElevation(0.0f);
                rm0 c = tm0Var.c(frameLayout, null, false);
                c.q(r);
                c.s(am.M(20.0f));
                frameLayout.setBackground(c);
                frameLayout.setClipToOutline(false);
                bs7Var.setClipChildren(false);
                bs7Var.setClipToPadding(false);
                ms7Var.D0(context2, i);
                is7Var.i.addView(is7Var.j, b1f.e(-2, 60, 49));
                ms7Var.e2(i);
                return is7Var.i;
            case 4:
                FrameLayout frameLayout2 = new FrameLayout((Activity) obj2);
                frameLayout2.setOnClickListener(new fb7(this, (byte) 26));
                return frameLayout2;
            case 5:
                return new jj9((kj9) obj, (Context) obj2);
            case 6:
                hl3 hl3Var = (hl3) obj;
                am3 am3Var = hl3Var.M0;
                if (i == 1) {
                    return hl3Var.a0;
                }
                if (i == 3) {
                    return hl3Var.i0;
                }
                if (i == 4) {
                    return hl3Var.n0;
                }
                if (i == 5) {
                    return hl3Var.u0;
                }
                byte b5 = 12;
                if (i == 2) {
                    p3a p3aVar = new p3a(hl3Var.K0, am3Var);
                    hl3Var.J0 = p3aVar;
                    p3aVar.b(hl3Var.W0, hl3Var.X0, false);
                    hl3Var.J0.b.setClipToPadding(false);
                    hl3Var.J0.b.j(new a5a(this, b4));
                    hl3Var.J0.b.H0(new mw9(hl3Var, b5));
                    hl3Var.J0.setUiCallback(hl3Var);
                    return hl3Var.J0;
                }
                if (i == 6) {
                    return hl3Var.s0;
                }
                kk4 kk4Var2 = new kk4(am3Var);
                kk4Var2.setChatPreviewDelegate(hl3Var.S0);
                kk4Var2.setUiCallback(hl3Var);
                kk4Var2.j(hl3Var.W0, hl3Var.X0, false);
                tm0 tm0Var2 = hl3Var.Z0;
                if (tm0Var2 != null) {
                    kk4Var2.setBlurredBackgroundDrawableFactory(tm0Var2);
                }
                bv bvVar = kk4Var2.b;
                bvVar.setClipToPadding(false);
                bvVar.j(new a5a(this, b3));
                bvVar.H0(new mw9(hl3Var, b5));
                return kk4Var2;
            case 7:
                d3b d3bVar = (d3b) obj;
                if (i == 0) {
                    d3bVar.p2(false);
                    o25 o25Var = d3bVar.T1;
                    if (o25Var == null) {
                        return null;
                    }
                    p1bVar = o25Var.P1;
                } else if (i == 1) {
                    p1bVar = d3bVar.P1;
                } else {
                    if (i != 2) {
                        return null;
                    }
                    d3bVar.p2(true);
                    o25 o25Var2 = d3bVar.U1;
                    if (o25Var2 == null) {
                        return null;
                    }
                    p1bVar = o25Var2.P1;
                }
                am.E2(p1bVar);
                FrameLayout frameLayout3 = new FrameLayout((Context) obj2);
                frameLayout3.addView(p1bVar, b1f.e(-1, -1, ru7.D1));
                return frameLayout3;
            case 8:
                FrameLayout frameLayout4 = new FrameLayout((Activity) obj2);
                frameLayout4.setOnClickListener(new opa(this, (byte) 25));
                return frameLayout4;
            case 9:
                v7c v7cVar = (v7c) obj;
                z7c z7cVar = v7cVar.w0;
                if (i == 1) {
                    return v7cVar.W;
                }
                if (i == 2) {
                    i2 = ((e) z7cVar).currentAccount;
                    p3a p3aVar2 = new p3a(i2, z7cVar);
                    p3aVar2.setUiCallback(v7cVar);
                    kk4Var = p3aVar2;
                } else {
                    kk4 kk4Var3 = new kk4(z7cVar);
                    kk4Var3.setChatPreviewDelegate(v7cVar.u0);
                    kk4Var3.setUiCallback(v7cVar);
                    kk4Var = kk4Var3;
                }
                return kk4Var;
            case 10:
                return new dz8((Context) obj2, (byte) 22);
            default:
                hzc hzcVar = (hzc) obj;
                whc[] whcVarArr = hzcVar.z0;
                whc whcVar = whcVarArr[i];
                if (whcVar != null) {
                    return whcVar;
                }
                Context context3 = (Context) obj2;
                i3 = ((e) hzcVar).currentAccount;
                i4 = ((e) hzcVar).classGuid;
                d0 d0Var = new d0(this, i, b3);
                oxc oxcVar = new oxc(hzcVar);
                oxc oxcVar2 = new oxc(hzcVar);
                ewbVar3 = ((e) hzcVar).resourceProvider;
                n54 n54Var = new n54(context3, i3, i4, false, d0Var, oxcVar, oxcVar2, ewbVar3, i == 1 ? 3 : -1, 1);
                whcVarArr[i] = n54Var;
                hzcVar.i1(i);
                y35Var = ((e) hzcVar).glassEngine;
                y35Var.b(n54Var);
                n54Var.setFocusableInTouchMode(false);
                n54Var.setClipChildren(false);
                n54Var.setClipToPadding(false);
                if (i == 0) {
                    n54Var.y1();
                } else {
                    n54Var.setSelectorType(9);
                    n54Var.setSelectorDrawableColor(0);
                }
                n54Var.h3.r = false;
                n54Var.j(new tdc(this, i));
                whcVarArr[i] = n54Var;
                return n54Var;
        }
    }

    @Override // uqc
    public final int e() {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return 2;
            case 1:
                return ((zna) obj2).f.size() + 1;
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
                d3b d3bVar = (d3b) obj2;
                return (d3bVar.y1(true) ? 1 : 0) + (d3bVar.y1(false) ? 1 : 0) + 1;
            case 8:
                return 2;
            case 9:
                return ((ArrayList) obj).size();
            case 10:
                return 4;
            default:
                return ((hzc) obj2).l0 ? 2 : 1;
        }
    }

    @Override // uqc
    public final int f(int i) {
        switch (this.a) {
            case 1:
                if (i == 0) {
                    return 0;
                }
                return ((zdb) ((zna) this.c).f.get(i - 1)).E.hashCode();
            default:
                return i;
        }
    }

    @Override // uqc
    public final CharSequence g(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                return i == 0 ? jh6.M0(2131746368, null) : xbc.G0(((zdb) ((zna) this.c).f.get(i - 1)).E);
            case 2:
                return i != 1 ? i != 2 ? jh6.M0(2131745365, null) : jh6.M0(2131745368, null) : jh6.M0(2131745394, null);
            case 6:
                ArrayList arrayList = (ArrayList) obj;
                if (((b5a) arrayList.get(i)).a == 0) {
                    return jh6.M0(2131745479, null);
                }
                if (((b5a) arrayList.get(i)).a == 1) {
                    return jh6.M0(2131752217, null);
                }
                if (((b5a) arrayList.get(i)).a == 4) {
                    return jh6.M0(2131754163, null);
                }
                if (((b5a) arrayList.get(i)).a == 6) {
                    return jh6.M0(2131745389, null);
                }
                if (((b5a) arrayList.get(i)).a == 2) {
                    return jh6.M0(2131751302, null);
                }
                if (((b5a) arrayList.get(i)).a == 5) {
                    return jh6.M0(2131746242, null);
                }
                bl4 bl4Var = dl4.l3[((b5a) arrayList.get(i)).b];
                String str = bl4Var.c;
                return str != null ? str : jh6.M0(bl4Var.b, null);
            case 9:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((t7c) arrayList2.get(i)).a == 0) {
                    return jh6.M0(2131745412, null);
                }
                if (((t7c) arrayList2.get(i)).a == 1) {
                    return jh6.M0(2131751302, null);
                }
                bl4 bl4Var2 = dl4.l3[((t7c) arrayList2.get(i)).b];
                String str2 = bl4Var2.c;
                return str2 != null ? str2 : jh6.M0(bl4Var2.b, null);
            case 11:
                return jh6.M0(i == 0 ? 2131742473 : 2131742740, null);
            default:
                return super.g(i);
        }
    }

    @Override // uqc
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
                if (((b5a) arrayList.get(i)).a == 0) {
                    return 1;
                }
                if (((b5a) arrayList.get(i)).a == 1) {
                    return 3;
                }
                if (((b5a) arrayList.get(i)).a == 4) {
                    return 4;
                }
                if (((b5a) arrayList.get(i)).a == 2) {
                    return 2;
                }
                if (((b5a) arrayList.get(i)).a == 5) {
                    return 5;
                }
                if (((b5a) arrayList.get(i)).a != 6) {
                    return ((b5a) arrayList.get(i)).a + i;
                }
                return 6;
            case 7:
                return (i - (((d3b) this.c).y1(false) ? 1 : 0)) + 1;
            case 9:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((t7c) arrayList2.get(i)).a == 0) {
                    return 1;
                }
                if (((t7c) arrayList2.get(i)).a != 1) {
                    return ((t7c) arrayList2.get(i)).a + i;
                }
                return 2;
            case 11:
                return i;
        }
    }

    public final void l() {
        ArrayList arrayList = (ArrayList) this.b;
        arrayList.clear();
        arrayList.add(new b5a(0));
        hl3 hl3Var = (hl3) this.c;
        if (hl3Var.V0 == 0) {
            if (hl3Var.t0) {
                arrayList.add(new b5a(5));
            }
            arrayList.add(new b5a(1));
            arrayList.add(new b5a(4));
            arrayList.add(new b5a(6));
            if (hl3Var.R0) {
                return;
            }
            b5a b5aVar = new b5a(3);
            b5aVar.b = (byte) 0;
            arrayList.add(b5aVar);
            sk3 sk3Var = hl3Var.c1.H3;
            if (sk3Var == null || !sk3Var.c()) {
                arrayList.add(new b5a(2));
            }
            b5a b5aVar2 = new b5a(3);
            b5aVar2.b = (byte) 1;
            arrayList.add(b5aVar2);
            b5a b5aVar3 = new b5a(3);
            b5aVar3.b = (byte) 2;
            arrayList.add(b5aVar3);
            b5a b5aVar4 = new b5a(3);
            b5aVar4.b = (byte) 3;
            arrayList.add(b5aVar4);
            b5a b5aVar5 = new b5a(3);
            b5aVar5.b = (byte) 4;
            arrayList.add(b5aVar5);
        }
    }

    public ko0(jp0 jp0Var, jaa jaaVar) {
        this.a = (byte) 0;
        this.b = jp0Var;
        this.c = jaaVar;
    }

    private final void i(View view, int i, int i2) {
    }

    private final void j(View view, int i, int i2) {
    }

    private final void k(View view, int i, int i2) {
    }

    public ko0(hl3 hl3Var) {
        this.a = (byte) 6;
        this.c = hl3Var;
        this.b = new ArrayList();
        l();
    }

    public /* synthetic */ ko0(byte b, Context context, Object obj) {
        this.a = b;
        this.c = obj;
        this.b = context;
    }
}
