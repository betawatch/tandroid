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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ko0 extends xsc {
    public final /* synthetic */ byte a;
    public final Object b;
    public final /* synthetic */ Object c;

    public ko0(x9c x9cVar) {
        this.a = (byte) 9;
        this.c = x9cVar;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        arrayList.add(new v9c(0));
        v9c v9cVar = new v9c(2);
        v9cVar.b = (byte) 0;
        arrayList.add(v9cVar);
        v9c v9cVar2 = new v9c(2);
        v9cVar2.b = (byte) 1;
        arrayList.add(v9cVar2);
        v9c v9cVar3 = new v9c(2);
        v9cVar3.b = (byte) 2;
        arrayList.add(v9cVar3);
        v9c v9cVar4 = new v9c(2);
        v9cVar4.b = (byte) 3;
        arrayList.add(v9cVar4);
        v9c v9cVar5 = new v9c(2);
        v9cVar5.b = (byte) 4;
        arrayList.add(v9cVar5);
    }

    @Override // xsc
    public final void b(View view, int i, int i2) {
        e35 e35Var;
        e eVar;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                break;
            case 1:
                ps0 ps0Var = (ps0) view;
                lpa lpaVar = (lpa) obj;
                pfb pfbVar = i == 0 ? lpaVar.e : (pfb) lpaVar.f.get(i - 1);
                pfbVar.H(null);
                ps0Var.setList(pfbVar);
                ps0Var.setVisibleHeight(lpaVar.w);
                break;
            case 2:
                if (view instanceof pw1) {
                    ((pw1) view).a.sd(((gw1) obj).J3);
                }
                WeakHashMap weakHashMap = trc.a;
                jrc.c(view);
                break;
            case 3:
                nt7 nt7Var = (nt7) obj;
                jt7[] jt7VarArr = nt7Var.b;
                jt7VarArr[i].g.h3.O(false);
                jt7 jt7Var = jt7VarArr[i];
                if (!jt7Var.t) {
                    if (jt7Var.B) {
                        nt7Var.t1(i, false);
                    } else {
                        nt7Var.u1(i);
                    }
                }
                nt7Var.c2(i, false);
                break;
            case 4:
                break;
            case 5:
                ((ok9) view).a(i2);
                break;
            case 6:
                vl3 vl3Var = (vl3) obj;
                vl3Var.P(view, i, vl3Var.N0, true);
                break;
            case 7:
                t4b t4bVar = (t4b) obj;
                if (i2 == 0) {
                    t4bVar.o2(false);
                    e35Var = t4bVar.T1;
                    if (e35Var == null) {
                    }
                } else if (i2 == 2) {
                    t4bVar.o2(true);
                    e35Var = t4bVar.U1;
                    if (e35Var == null) {
                    }
                }
                e3b e3bVar = e35Var.P1;
                FrameLayout frameLayout = (FrameLayout) view;
                frameLayout.removeAllViews();
                bm.E2(e3bVar);
                frameLayout.addView(e3bVar);
                break;
            case 8:
                break;
            case 9:
                x9c x9cVar = (x9c) obj;
                x9cVar.M(view, i, x9cVar.e0, true);
                break;
            case 10:
                ssc sscVar = (ssc) obj;
                SparseArray sparseArray = sscVar.a;
                qsc qscVar = (qsc) sparseArray.get(i);
                if (qscVar != null) {
                    eVar = qscVar.a;
                } else {
                    e b0 = sscVar.b0(i);
                    qsc qscVar2 = new qsc(b0);
                    sparseArray.put(i, qscVar2);
                    eVar = b0;
                    qscVar = qscVar2;
                }
                if (!qscVar.b) {
                    eVar.onFragmentCreate();
                    qscVar.b = true;
                }
                eVar.setParentLayout(sscVar.getParentLayout());
                eVar.setSimpleMenuOverlayHost(sscVar);
                if (eVar.getFragmentView() == null) {
                    eVar.performCreateView((Context) this.b);
                    eVar.setTitleOverlayText(sscVar.n, sscVar.r, sscVar.s);
                }
                FrameLayout frameLayout2 = (FrameLayout) view;
                frameLayout2.removeAllViews();
                View fragmentView = eVar.getFragmentView();
                bm.E2(fragmentView);
                if (!eVar.hasOwnBackground() && fragmentView.getBackground() == null) {
                    gzb.h(eyb.X5, null, fragmentView);
                }
                frameLayout2.addView(fragmentView, j3f.c(-1.0f, -1));
                if (eVar.getActionBar() != null && eVar.getActionBar().L) {
                    bm.E2(eVar.getActionBar());
                    frameLayout2.addView(eVar.getActionBar());
                }
                WeakHashMap weakHashMap2 = trc.a;
                jrc.c(frameLayout2);
                sscVar.checkSystemBarColors();
                sscVar.a0();
                break;
            default:
                k1d.h1((yjc) view, false);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xsc
    public final View d(int i) {
        ayb aybVar;
        ayb aybVar2;
        e3b e3bVar;
        zk4 zk4Var;
        int i2;
        int i3;
        int i4;
        ayb aybVar3;
        m45 m45Var;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 1;
        byte b4 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return i == 0 ? ((jp0) obj2).b : ((sba) obj).b;
            case 1:
                return new ps0((lpa) obj, (Context) obj2);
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
                ss1 ss1Var = new ss1(context, gw1Var.getParentLayout(), bundle, (byte) 0);
                ss1Var.h = false;
                ow1 ow1Var = ss1Var.a;
                ow1Var.N.a = gw1Var.N;
                ow1Var.Ea = gw1Var.Ga;
                ow1Var.Fa = gw1Var;
                ow1Var.p9 = new zv9((Object) this, (byte) 18);
                return ss1Var;
            case 3:
                nt7 nt7Var = (nt7) obj;
                jt7 jt7Var = nt7Var.b[i];
                Context context2 = (Context) obj2;
                jt7Var.g = nt7Var.C0(context2, i);
                jt7Var.h = null;
                it7 it7Var = jt7Var.g;
                aybVar = ((e) nt7Var).resourceProvider;
                ct7 ct7Var = new ct7(this, (Context) obj2, it7Var, aybVar, new ki7(this, i, b2), i);
                jt7Var.i = ct7Var;
                tm0 tm0Var = nt7Var.getBaseSimpleGlass().c;
                aybVar2 = ((e) nt7Var).resourceProvider;
                xm0 r = s4e.r(aybVar2);
                FrameLayout frameLayout = ct7Var.d;
                frameLayout.setElevation(0.0f);
                rm0 c = tm0Var.c(frameLayout, null, false);
                c.q(r);
                c.s(bm.M(20.0f));
                frameLayout.setBackground(c);
                frameLayout.setClipToOutline(false);
                ct7Var.setClipChildren(false);
                ct7Var.setClipToPadding(false);
                nt7Var.D0(context2, i);
                jt7Var.i.addView(jt7Var.j, j3f.e(-2, 60, 49));
                nt7Var.d2(i);
                return jt7Var.i;
            case 4:
                FrameLayout frameLayout2 = new FrameLayout((Activity) obj2);
                frameLayout2.setOnClickListener(new ec7(this, (byte) 26));
                return frameLayout2;
            case 5:
                return new ok9((pk9) obj, (Context) obj2);
            case 6:
                vl3 vl3Var = (vl3) obj;
                om3 om3Var = vl3Var.M0;
                if (i == 1) {
                    return vl3Var.a0;
                }
                if (i == 3) {
                    return vl3Var.i0;
                }
                if (i == 4) {
                    return vl3Var.n0;
                }
                if (i == 5) {
                    return vl3Var.u0;
                }
                byte b5 = 15;
                if (i == 2) {
                    y4a y4aVar = new y4a(vl3Var.K0, om3Var);
                    vl3Var.J0 = y4aVar;
                    y4aVar.b(vl3Var.W0, vl3Var.X0, false);
                    vl3Var.J0.b.setClipToPadding(false);
                    vl3Var.J0.b.k(new i6a(this, b4));
                    vl3Var.J0.b.I0(new jv9(vl3Var, b5));
                    vl3Var.J0.setUiCallback(vl3Var);
                    return vl3Var.J0;
                }
                if (i == 6) {
                    return vl3Var.s0;
                }
                zk4 zk4Var2 = new zk4(om3Var);
                zk4Var2.setChatPreviewDelegate(vl3Var.S0);
                zk4Var2.setUiCallback(vl3Var);
                zk4Var2.j(vl3Var.W0, vl3Var.X0, false);
                tm0 tm0Var2 = vl3Var.Z0;
                if (tm0Var2 != null) {
                    zk4Var2.setBlurredBackgroundDrawableFactory(tm0Var2);
                }
                cv cvVar = zk4Var2.b;
                cvVar.setClipToPadding(false);
                cvVar.k(new i6a(this, b3));
                cvVar.I0(new jv9(vl3Var, b5));
                return zk4Var2;
            case 7:
                t4b t4bVar = (t4b) obj;
                if (i == 0) {
                    t4bVar.o2(false);
                    e35 e35Var = t4bVar.T1;
                    if (e35Var == null) {
                        return null;
                    }
                    e3bVar = e35Var.P1;
                } else if (i == 1) {
                    e3bVar = t4bVar.P1;
                } else {
                    if (i != 2) {
                        return null;
                    }
                    t4bVar.o2(true);
                    e35 e35Var2 = t4bVar.U1;
                    if (e35Var2 == null) {
                        return null;
                    }
                    e3bVar = e35Var2.P1;
                }
                bm.E2(e3bVar);
                FrameLayout frameLayout3 = new FrameLayout((Context) obj2);
                frameLayout3.addView(e3bVar, j3f.e(-1, -1, sv7.D1));
                return frameLayout3;
            case 8:
                FrameLayout frameLayout4 = new FrameLayout((Activity) obj2);
                frameLayout4.setOnClickListener(new nra(this, (byte) 23));
                return frameLayout4;
            case 9:
                x9c x9cVar = (x9c) obj;
                bac bacVar = x9cVar.w0;
                if (i == 1) {
                    return x9cVar.W;
                }
                if (i == 2) {
                    i2 = ((e) bacVar).currentAccount;
                    y4a y4aVar2 = new y4a(i2, bacVar);
                    y4aVar2.setUiCallback(x9cVar);
                    zk4Var = y4aVar2;
                } else {
                    zk4 zk4Var3 = new zk4(bacVar);
                    zk4Var3.setChatPreviewDelegate(x9cVar.u0);
                    zk4Var3.setUiCallback(x9cVar);
                    zk4Var = zk4Var3;
                }
                return zk4Var;
            case 10:
                return new k09((Context) obj2, (byte) 22);
            default:
                k1d k1dVar = (k1d) obj;
                yjc[] yjcVarArr = k1dVar.z0;
                yjc yjcVar = yjcVarArr[i];
                if (yjcVar != null) {
                    return yjcVar;
                }
                Context context3 = (Context) obj2;
                i3 = ((e) k1dVar).currentAccount;
                i4 = ((e) k1dVar).classGuid;
                d0 d0Var = new d0(this, i, b3);
                szc szcVar = new szc(k1dVar);
                szc szcVar2 = new szc(k1dVar);
                aybVar3 = ((e) k1dVar).resourceProvider;
                e64 e64Var = new e64(context3, i3, i4, false, d0Var, szcVar, szcVar2, aybVar3, i == 1 ? 3 : -1, 1);
                yjcVarArr[i] = e64Var;
                k1dVar.i1(i);
                m45Var = ((e) k1dVar).glassEngine;
                m45Var.b(e64Var);
                e64Var.setFocusableInTouchMode(false);
                e64Var.setClipChildren(false);
                e64Var.setClipToPadding(false);
                if (i == 0) {
                    e64Var.y1();
                } else {
                    e64Var.setSelectorType(9);
                    e64Var.setSelectorDrawableColor(0);
                }
                e64Var.h3.r = false;
                e64Var.k(new vfc(this, i));
                yjcVarArr[i] = e64Var;
                return e64Var;
        }
    }

    @Override // xsc
    public final int e() {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return 2;
            case 1:
                return ((lpa) obj2).f.size() + 1;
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
                t4b t4bVar = (t4b) obj2;
                return (t4bVar.y1(true) ? 1 : 0) + (t4bVar.y1(false) ? 1 : 0) + 1;
            case 8:
                return 2;
            case 9:
                return ((ArrayList) obj).size();
            case 10:
                return 4;
            default:
                return ((k1d) obj2).l0 ? 2 : 1;
        }
    }

    @Override // xsc
    public final int f(int i) {
        switch (this.a) {
            case 1:
                if (i == 0) {
                    return 0;
                }
                return ((pfb) ((lpa) this.c).f.get(i - 1)).E.hashCode();
            default:
                return i;
        }
    }

    @Override // xsc
    public final CharSequence g(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                return i == 0 ? ii6.M0(2131746352, null) : zdc.G0(((pfb) ((lpa) this.c).f.get(i - 1)).E);
            case 2:
                return i != 1 ? i != 2 ? ii6.M0(2131745349, null) : ii6.M0(2131745352, null) : ii6.M0(2131745378, null);
            case 6:
                ArrayList arrayList = (ArrayList) obj;
                if (((j6a) arrayList.get(i)).a == 0) {
                    return ii6.M0(2131745463, null);
                }
                if (((j6a) arrayList.get(i)).a == 1) {
                    return ii6.M0(2131752217, null);
                }
                if (((j6a) arrayList.get(i)).a == 4) {
                    return ii6.M0(2131754163, null);
                }
                if (((j6a) arrayList.get(i)).a == 6) {
                    return ii6.M0(2131745373, null);
                }
                if (((j6a) arrayList.get(i)).a == 2) {
                    return ii6.M0(2131751302, null);
                }
                if (((j6a) arrayList.get(i)).a == 5) {
                    return ii6.M0(2131746226, null);
                }
                ql4 ql4Var = sl4.l3[((j6a) arrayList.get(i)).b];
                String str = ql4Var.c;
                return str != null ? str : ii6.M0(ql4Var.b, null);
            case 9:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((v9c) arrayList2.get(i)).a == 0) {
                    return ii6.M0(2131745396, null);
                }
                if (((v9c) arrayList2.get(i)).a == 1) {
                    return ii6.M0(2131751302, null);
                }
                ql4 ql4Var2 = sl4.l3[((v9c) arrayList2.get(i)).b];
                String str2 = ql4Var2.c;
                return str2 != null ? str2 : ii6.M0(ql4Var2.b, null);
            case 11:
                return ii6.M0(i == 0 ? 2131742453 : 2131742723, null);
            default:
                return super.g(i);
        }
    }

    @Override // xsc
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
                if (((j6a) arrayList.get(i)).a == 0) {
                    return 1;
                }
                if (((j6a) arrayList.get(i)).a == 1) {
                    return 3;
                }
                if (((j6a) arrayList.get(i)).a == 4) {
                    return 4;
                }
                if (((j6a) arrayList.get(i)).a == 2) {
                    return 2;
                }
                if (((j6a) arrayList.get(i)).a == 5) {
                    return 5;
                }
                if (((j6a) arrayList.get(i)).a != 6) {
                    return ((j6a) arrayList.get(i)).a + i;
                }
                return 6;
            case 7:
                return (i - (((t4b) this.c).y1(false) ? 1 : 0)) + 1;
            case 9:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((v9c) arrayList2.get(i)).a == 0) {
                    return 1;
                }
                if (((v9c) arrayList2.get(i)).a != 1) {
                    return ((v9c) arrayList2.get(i)).a + i;
                }
                return 2;
            case 11:
                return i;
        }
    }

    public final void l() {
        ArrayList arrayList = (ArrayList) this.b;
        arrayList.clear();
        arrayList.add(new j6a(0));
        vl3 vl3Var = (vl3) this.c;
        if (vl3Var.V0 == 0) {
            if (vl3Var.t0) {
                arrayList.add(new j6a(5));
            }
            arrayList.add(new j6a(1));
            arrayList.add(new j6a(4));
            arrayList.add(new j6a(6));
            if (vl3Var.R0) {
                return;
            }
            j6a j6aVar = new j6a(3);
            j6aVar.b = (byte) 0;
            arrayList.add(j6aVar);
            gl3 gl3Var = vl3Var.c1.H3;
            if (gl3Var == null || !gl3Var.c()) {
                arrayList.add(new j6a(2));
            }
            j6a j6aVar2 = new j6a(3);
            j6aVar2.b = (byte) 1;
            arrayList.add(j6aVar2);
            j6a j6aVar3 = new j6a(3);
            j6aVar3.b = (byte) 2;
            arrayList.add(j6aVar3);
            j6a j6aVar4 = new j6a(3);
            j6aVar4.b = (byte) 3;
            arrayList.add(j6aVar4);
            j6a j6aVar5 = new j6a(3);
            j6aVar5.b = (byte) 4;
            arrayList.add(j6aVar5);
        }
    }

    public ko0(jp0 jp0Var, sba sbaVar) {
        this.a = (byte) 0;
        this.b = jp0Var;
        this.c = sbaVar;
    }

    private final void i(View view, int i, int i2) {
    }

    private final void j(View view, int i, int i2) {
    }

    private final void k(View view, int i, int i2) {
    }

    public ko0(vl3 vl3Var) {
        this.a = (byte) 6;
        this.c = vl3Var;
        this.b = new ArrayList();
        l();
    }

    public /* synthetic */ ko0(byte b, Context context, Object obj) {
        this.a = b;
        this.c = obj;
        this.b = context;
    }
}
