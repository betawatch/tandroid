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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class bn0 extends mmc {
    public final /* synthetic */ byte a;
    public final Object b;
    public final /* synthetic */ Object c;

    public bn0(m3c m3cVar) {
        this.a = (byte) 9;
        this.c = m3cVar;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        arrayList.add(new j3c(0));
        j3c j3cVar = new j3c(2);
        j3cVar.b = (byte) 0;
        arrayList.add(j3cVar);
        j3c j3cVar2 = new j3c(2);
        j3cVar2.b = (byte) 1;
        arrayList.add(j3cVar2);
        j3c j3cVar3 = new j3c(2);
        j3cVar3.b = (byte) 2;
        arrayList.add(j3cVar3);
        j3c j3cVar4 = new j3c(2);
        j3cVar4.b = (byte) 3;
        arrayList.add(j3cVar4);
        j3c j3cVar5 = new j3c(2);
        j3cVar5.b = (byte) 4;
        arrayList.add(j3cVar5);
    }

    @Override // mmc
    public final void b(View view, int i, int i2) {
        ez4 ez4Var;
        e eVar;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                break;
            case 1:
                gr0 gr0Var = (gr0) view;
                vja vjaVar = (vja) obj;
                m9b m9bVar = i == 0 ? vjaVar.e : (m9b) vjaVar.f.get(i - 1);
                m9bVar.H(null);
                gr0Var.setList(m9bVar);
                gr0Var.setVisibleHeight(vjaVar.w);
                break;
            case 2:
                if (view instanceof kv1) {
                    ((kv1) view).a.qd(((cv1) obj).J3);
                }
                WeakHashMap weakHashMap = hlc.a;
                xkc.c(view);
                break;
            case 3:
                ep7 ep7Var = (ep7) obj;
                bp7[] bp7VarArr = ep7Var.b;
                bp7VarArr[i].f.g3.O(false);
                if (!bp7VarArr[i].l) {
                    ep7Var.I0(i, false);
                    break;
                }
                break;
            case 4:
                break;
            case 5:
                ((df9) view).a(i2);
                break;
            case 6:
                mj3 mj3Var = (mj3) obj;
                mj3Var.Q(view, i, mj3Var.N0, true);
                break;
            case 7:
                sya syaVar = (sya) obj;
                if (i2 == 0) {
                    syaVar.s2(false);
                    ez4Var = syaVar.X1;
                    if (ez4Var == null) {
                    }
                } else if (i2 == 2) {
                    syaVar.s2(true);
                    ez4Var = syaVar.Y1;
                    if (ez4Var == null) {
                    }
                }
                fxa fxaVar = ez4Var.T1;
                FrameLayout frameLayout = (FrameLayout) view;
                frameLayout.removeAllViews();
                hl.C2(fxaVar);
                frameLayout.addView(fxaVar);
                break;
            case 8:
                break;
            case 9:
                m3c m3cVar = (m3c) obj;
                m3cVar.N(view, i, m3cVar.e0, true);
                break;
            case 10:
                hmc hmcVar = (hmc) obj;
                SparseArray sparseArray = hmcVar.a;
                fmc fmcVar = (fmc) sparseArray.get(i);
                if (fmcVar != null) {
                    eVar = fmcVar.a;
                } else {
                    e Z = hmcVar.Z(i);
                    fmc fmcVar2 = new fmc(Z);
                    sparseArray.put(i, fmcVar2);
                    eVar = Z;
                    fmcVar = fmcVar2;
                }
                if (!fmcVar.b) {
                    eVar.onFragmentCreate();
                    fmcVar.b = true;
                }
                eVar.setParentLayout(hmcVar.getParentLayout());
                eVar.setSimpleMenuOverlayHost(hmcVar);
                if (eVar.getFragmentView() == null) {
                    eVar.performCreateView((Context) this.b);
                    eVar.setTitleOverlayText(hmcVar.n, hmcVar.r, hmcVar.s);
                }
                FrameLayout frameLayout2 = (FrameLayout) view;
                frameLayout2.removeAllViews();
                View fragmentView = eVar.getFragmentView();
                hl.C2(fragmentView);
                if (!eVar.hasOwnBackground() && fragmentView.getBackground() == null) {
                    vsb.h(xrb.d6, null, fragmentView);
                }
                frameLayout2.addView(fragmentView, rwe.c(-1.0f, -1));
                if (eVar.getActionBar() != null && eVar.getActionBar().L) {
                    hl.C2(eVar.getActionBar());
                    frameLayout2.addView(eVar.getActionBar());
                }
                WeakHashMap weakHashMap2 = hlc.a;
                xkc.c(frameLayout2);
                hmcVar.checkSystemBarColors();
                hmcVar.Y();
                break;
            default:
                zuc.f1((odc) view, false);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mmc
    public final View d(int i) {
        trb trbVar;
        trb trbVar2;
        fxa fxaVar;
        ci4 ci4Var;
        int i2;
        int i3;
        int i4;
        trb trbVar3;
        n05 n05Var;
        byte b = this.a;
        byte b2 = 22;
        byte b3 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        byte b4 = 0;
        switch (b) {
            case 0:
                return i == 0 ? ((ao0) obj2).b : ((l6a) obj).b;
            case 1:
                return new gr0((vja) obj, (Context) obj2);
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
                jv1Var.Ba = cv1Var.Da;
                jv1Var.Ca = cv1Var;
                jv1Var.p9 = new rq9((Object) this, (byte) 17);
                return lr1Var;
            case 3:
                ep7 ep7Var = (ep7) obj;
                bp7 bp7Var = ep7Var.b[i];
                Context context2 = (Context) obj2;
                bp7Var.f = ep7Var.o0(context2, i);
                bp7Var.g = null;
                ap7 ap7Var = bp7Var.f;
                trbVar = ((e) ep7Var).resourceProvider;
                ya4 ya4Var = new ya4(context2, ap7Var, trbVar, new yg7(this, i, b3));
                bp7Var.h = ya4Var;
                ll0 ll0Var = ep7Var.getBaseSimpleGlass().c;
                trbVar2 = ((e) ep7Var).resourceProvider;
                ol0 r = cyd.r(trbVar2);
                FrameLayout frameLayout = ya4Var.d;
                frameLayout.setElevation(0.0f);
                jl0 c = ll0Var.c(frameLayout, null, false);
                c.q(r);
                c.s(hl.M(20.0f));
                frameLayout.setBackground(c);
                frameLayout.setClipToOutline(false);
                ya4Var.setClipChildren(false);
                ya4Var.setClipToPadding(false);
                return bp7Var.h;
            case 4:
                FrameLayout frameLayout2 = new FrameLayout((Activity) obj2);
                frameLayout2.setOnClickListener(new tt7(this, b2));
                return frameLayout2;
            case 5:
                return new df9((ef9) obj, (Context) obj2);
            case 6:
                mj3 mj3Var = (mj3) obj;
                gk3 gk3Var = mj3Var.M0;
                if (i == 1) {
                    return mj3Var.a0;
                }
                if (i == 3) {
                    return mj3Var.i0;
                }
                if (i == 4) {
                    return mj3Var.n0;
                }
                if (i == 5) {
                    return mj3Var.u0;
                }
                if (i == 2) {
                    rz9 rz9Var = new rz9(mj3Var.K0, gk3Var);
                    mj3Var.J0 = rz9Var;
                    rz9Var.b(mj3Var.X0, mj3Var.Y0, false);
                    mj3Var.J0.b.setClipToPadding(false);
                    mj3Var.J0.b.j(new e1a(this, b4));
                    mj3Var.J0.b.G0(new q0a(mj3Var, b4));
                    mj3Var.J0.setUiCallback(mj3Var);
                    return mj3Var.J0;
                }
                if (i == 6) {
                    return mj3Var.s0;
                }
                ci4 ci4Var2 = new ci4(gk3Var);
                ci4Var2.setChatPreviewDelegate(mj3Var.S0);
                ci4Var2.setUiCallback(mj3Var);
                ci4Var2.j(mj3Var.X0, mj3Var.Y0, false);
                ll0 ll0Var2 = mj3Var.a1;
                if (ll0Var2 != null) {
                    ci4Var2.setBlurredBackgroundDrawableFactory(ll0Var2);
                }
                fu fuVar = ci4Var2.b;
                fuVar.setClipToPadding(false);
                fuVar.j(new e1a(this, b3));
                fuVar.G0(new q0a(mj3Var, b4));
                return ci4Var2;
            case 7:
                sya syaVar = (sya) obj;
                if (i == 0) {
                    syaVar.s2(false);
                    ez4 ez4Var = syaVar.X1;
                    if (ez4Var == null) {
                        return null;
                    }
                    fxaVar = ez4Var.T1;
                } else if (i == 1) {
                    fxaVar = syaVar.T1;
                } else {
                    if (i != 2) {
                        return null;
                    }
                    syaVar.s2(true);
                    ez4 ez4Var2 = syaVar.Y1;
                    if (ez4Var2 == null) {
                        return null;
                    }
                    fxaVar = ez4Var2.T1;
                }
                hl.C2(fxaVar);
                FrameLayout frameLayout3 = new FrameLayout((Context) obj2);
                frameLayout3.addView(fxaVar, rwe.e(-1, -1, lq7.D1));
                return frameLayout3;
            case 8:
                FrameLayout frameLayout4 = new FrameLayout((Activity) obj2);
                frameLayout4.setOnClickListener(new iwa(this, (byte) 19));
                return frameLayout4;
            case 9:
                m3c m3cVar = (m3c) obj;
                r3c r3cVar = m3cVar.w0;
                if (i == 1) {
                    return m3cVar.W;
                }
                if (i == 2) {
                    i2 = ((e) r3cVar).currentAccount;
                    rz9 rz9Var2 = new rz9(i2, r3cVar);
                    rz9Var2.b.j(new l3c(b4));
                    rz9Var2.setUiCallback(m3cVar);
                    ci4Var = rz9Var2;
                } else {
                    ci4 ci4Var3 = new ci4(r3cVar);
                    ci4Var3.setChatPreviewDelegate(m3cVar.u0);
                    ci4Var3.setUiCallback(m3cVar);
                    ci4Var3.b.j(new l3c(b3));
                    ci4Var = ci4Var3;
                }
                return ci4Var;
            case 10:
                return new xu8((Context) obj2, (byte) 22);
            default:
                zuc zucVar = (zuc) obj;
                odc[] odcVarArr = zucVar.z0;
                odc odcVar = odcVarArr[i];
                if (odcVar != null) {
                    return odcVar;
                }
                Context context3 = (Context) obj2;
                i3 = ((e) zucVar).currentAccount;
                i4 = ((e) zucVar).classGuid;
                d0 d0Var = new d0(this, i, b3);
                htc htcVar = new htc(zucVar);
                htc htcVar2 = new htc(zucVar);
                trbVar3 = ((e) zucVar).resourceProvider;
                p34 p34Var = new p34(context3, i3, i4, false, d0Var, htcVar, htcVar2, trbVar3, i == 1 ? 3 : -1, 1);
                odcVarArr[i] = p34Var;
                zucVar.g1(i);
                n05Var = ((e) zucVar).glassEngine;
                n05Var.b(p34Var);
                p34Var.setFocusableInTouchMode(false);
                p34Var.setClipChildren(false);
                p34Var.setClipToPadding(false);
                if (i == 0) {
                    p34Var.u1();
                } else {
                    p34Var.setSelectorType(9);
                    p34Var.setSelectorDrawableColor(0);
                }
                p34Var.g3.r = false;
                p34Var.j(new j9c(this, i));
                odcVarArr[i] = p34Var;
                return p34Var;
        }
    }

    @Override // mmc
    public final int e() {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return 2;
            case 1:
                return ((vja) obj2).f.size() + 1;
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
                sya syaVar = (sya) obj2;
                return (syaVar.C1(true) ? 1 : 0) + (syaVar.C1(false) ? 1 : 0) + 1;
            case 8:
                return 2;
            case 9:
                return ((ArrayList) obj).size();
            case 10:
                return 4;
            default:
                return ((zuc) obj2).l0 ? 2 : 1;
        }
    }

    @Override // mmc
    public final int f(int i) {
        switch (this.a) {
            case 1:
                if (i == 0) {
                    return 0;
                }
                return ((m9b) ((vja) this.c).f.get(i - 1)).E.hashCode();
            default:
                return i;
        }
    }

    @Override // mmc
    public final CharSequence g(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                return i == 0 ? xd6.M0(2131746429, null) : p7c.L0(((m9b) ((vja) this.c).f.get(i - 1)).E);
            case 2:
                return i != 1 ? i != 2 ? xd6.M0(2131745429, null) : xd6.M0(2131745432, null) : xd6.M0(2131745458, null);
            case 6:
                ArrayList arrayList = (ArrayList) obj;
                if (((f1a) arrayList.get(i)).a == 0) {
                    return xd6.M0(2131745543, null);
                }
                if (((f1a) arrayList.get(i)).a == 1) {
                    return xd6.M0(2131752215, null);
                }
                if (((f1a) arrayList.get(i)).a == 4) {
                    return xd6.M0(2131754163, null);
                }
                if (((f1a) arrayList.get(i)).a == 6) {
                    return xd6.M0(2131745453, null);
                }
                if (((f1a) arrayList.get(i)).a == 2) {
                    return xd6.M0(2131751300, null);
                }
                if (((f1a) arrayList.get(i)).a == 5) {
                    return xd6.M0(2131746303, null);
                }
                ti4 ti4Var = vi4.k3[((f1a) arrayList.get(i)).b];
                String str = ti4Var.c;
                return str != null ? str : xd6.M0(ti4Var.b, null);
            case 9:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((j3c) arrayList2.get(i)).a == 0) {
                    return xd6.M0(2131745476, null);
                }
                if (((j3c) arrayList2.get(i)).a == 1) {
                    return xd6.M0(2131751300, null);
                }
                ti4 ti4Var2 = vi4.k3[((j3c) arrayList2.get(i)).b];
                String str2 = ti4Var2.c;
                return str2 != null ? str2 : xd6.M0(ti4Var2.b, null);
            case 11:
                return xd6.M0(i == 0 ? 2131742546 : 2131742813, null);
            default:
                return super.g(i);
        }
    }

    @Override // mmc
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
                if (((f1a) arrayList.get(i)).a == 0) {
                    return 1;
                }
                if (((f1a) arrayList.get(i)).a == 1) {
                    return 3;
                }
                if (((f1a) arrayList.get(i)).a == 4) {
                    return 4;
                }
                if (((f1a) arrayList.get(i)).a == 2) {
                    return 2;
                }
                if (((f1a) arrayList.get(i)).a == 5) {
                    return 5;
                }
                if (((f1a) arrayList.get(i)).a != 6) {
                    return ((f1a) arrayList.get(i)).a + i;
                }
                return 6;
            case 7:
                return (i - (((sya) this.c).C1(false) ? 1 : 0)) + 1;
            case 9:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((j3c) arrayList2.get(i)).a == 0) {
                    return 1;
                }
                if (((j3c) arrayList2.get(i)).a != 1) {
                    return ((j3c) arrayList2.get(i)).a + i;
                }
                return 2;
            case 11:
                return i;
        }
    }

    public final void l() {
        ArrayList arrayList = (ArrayList) this.b;
        arrayList.clear();
        arrayList.add(new f1a(0));
        mj3 mj3Var = (mj3) this.c;
        if (mj3Var.W0 == 0) {
            if (mj3Var.t0) {
                arrayList.add(new f1a(5));
            }
            arrayList.add(new f1a(1));
            arrayList.add(new f1a(4));
            arrayList.add(new f1a(6));
            if (mj3Var.R0) {
                return;
            }
            f1a f1aVar = new f1a(3);
            f1aVar.b = (byte) 0;
            arrayList.add(f1aVar);
            xi3 xi3Var = mj3Var.d1.H3;
            if (xi3Var == null || !xi3Var.c()) {
                arrayList.add(new f1a(2));
            }
            f1a f1aVar2 = new f1a(3);
            f1aVar2.b = (byte) 1;
            arrayList.add(f1aVar2);
            f1a f1aVar3 = new f1a(3);
            f1aVar3.b = (byte) 2;
            arrayList.add(f1aVar3);
            f1a f1aVar4 = new f1a(3);
            f1aVar4.b = (byte) 3;
            arrayList.add(f1aVar4);
            f1a f1aVar5 = new f1a(3);
            f1aVar5.b = (byte) 4;
            arrayList.add(f1aVar5);
        }
    }

    private final void i(View view, int i, int i2) {
    }

    private final void j(View view, int i, int i2) {
    }

    private final void k(View view, int i, int i2) {
    }

    public bn0(ao0 ao0Var, l6a l6aVar) {
        this.a = (byte) 0;
        this.b = ao0Var;
        this.c = l6aVar;
    }

    public bn0(mj3 mj3Var) {
        this.a = (byte) 6;
        this.c = mj3Var;
        this.b = new ArrayList();
        l();
    }

    public /* synthetic */ bn0(byte b, Context context, Object obj) {
        this.a = b;
        this.c = obj;
        this.b = context;
    }
}
