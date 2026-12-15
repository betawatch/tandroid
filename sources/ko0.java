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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ko0 extends zsc {
    public final /* synthetic */ byte a;
    public final Object b;
    public final /* synthetic */ Object c;

    public ko0(z9c z9cVar) {
        this.a = (byte) 9;
        this.c = z9cVar;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        arrayList.add(new x9c(0));
        x9c x9cVar = new x9c(2);
        x9cVar.b = (byte) 0;
        arrayList.add(x9cVar);
        x9c x9cVar2 = new x9c(2);
        x9cVar2.b = (byte) 1;
        arrayList.add(x9cVar2);
        x9c x9cVar3 = new x9c(2);
        x9cVar3.b = (byte) 2;
        arrayList.add(x9cVar3);
        x9c x9cVar4 = new x9c(2);
        x9cVar4.b = (byte) 3;
        arrayList.add(x9cVar4);
        x9c x9cVar5 = new x9c(2);
        x9cVar5.b = (byte) 4;
        arrayList.add(x9cVar5);
    }

    @Override // zsc
    public final void b(View view, int i, int i2) {
        g35 g35Var;
        e eVar;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                break;
            case 1:
                ps0 ps0Var = (ps0) view;
                npa npaVar = (npa) obj;
                rfb rfbVar = i == 0 ? npaVar.e : (rfb) npaVar.f.get(i - 1);
                rfbVar.H(null);
                ps0Var.setList(rfbVar);
                ps0Var.setVisibleHeight(npaVar.w);
                break;
            case 2:
                if (view instanceof pw1) {
                    ((pw1) view).a.sd(((gw1) obj).J3);
                }
                WeakHashMap weakHashMap = vrc.a;
                lrc.c(view);
                break;
            case 3:
                pt7 pt7Var = (pt7) obj;
                lt7[] lt7VarArr = pt7Var.b;
                lt7VarArr[i].g.h3.O(false);
                lt7 lt7Var = lt7VarArr[i];
                if (!lt7Var.t) {
                    if (lt7Var.B) {
                        pt7Var.t1(i, false);
                    } else {
                        pt7Var.u1(i);
                    }
                }
                pt7Var.c2(i, false);
                break;
            case 4:
                break;
            case 5:
                ((qk9) view).a(i2);
                break;
            case 6:
                vl3 vl3Var = (vl3) obj;
                vl3Var.P(view, i, vl3Var.N0, true);
                break;
            case 7:
                v4b v4bVar = (v4b) obj;
                if (i2 == 0) {
                    v4bVar.o2(false);
                    g35Var = v4bVar.T1;
                    if (g35Var == null) {
                    }
                } else if (i2 == 2) {
                    v4bVar.o2(true);
                    g35Var = v4bVar.U1;
                    if (g35Var == null) {
                    }
                }
                g3b g3bVar = g35Var.P1;
                FrameLayout frameLayout = (FrameLayout) view;
                frameLayout.removeAllViews();
                bm.E2(g3bVar);
                frameLayout.addView(g3bVar);
                break;
            case 8:
                break;
            case 9:
                z9c z9cVar = (z9c) obj;
                z9cVar.M(view, i, z9cVar.e0, true);
                break;
            case 10:
                usc uscVar = (usc) obj;
                SparseArray sparseArray = uscVar.a;
                ssc sscVar = (ssc) sparseArray.get(i);
                if (sscVar != null) {
                    eVar = sscVar.a;
                } else {
                    e b0 = uscVar.b0(i);
                    ssc sscVar2 = new ssc(b0);
                    sparseArray.put(i, sscVar2);
                    eVar = b0;
                    sscVar = sscVar2;
                }
                if (!sscVar.b) {
                    eVar.onFragmentCreate();
                    sscVar.b = true;
                }
                eVar.setParentLayout(uscVar.getParentLayout());
                eVar.setSimpleMenuOverlayHost(uscVar);
                if (eVar.getFragmentView() == null) {
                    eVar.performCreateView((Context) this.b);
                    eVar.setTitleOverlayText(uscVar.n, uscVar.r, uscVar.s);
                }
                FrameLayout frameLayout2 = (FrameLayout) view;
                frameLayout2.removeAllViews();
                View fragmentView = eVar.getFragmentView();
                bm.E2(fragmentView);
                if (!eVar.hasOwnBackground() && fragmentView.getBackground() == null) {
                    izb.h(gyb.X5, null, fragmentView);
                }
                frameLayout2.addView(fragmentView, l3f.c(-1.0f, -1));
                if (eVar.getActionBar() != null && eVar.getActionBar().L) {
                    bm.E2(eVar.getActionBar());
                    frameLayout2.addView(eVar.getActionBar());
                }
                WeakHashMap weakHashMap2 = vrc.a;
                lrc.c(frameLayout2);
                uscVar.checkSystemBarColors();
                uscVar.a0();
                break;
            default:
                m1d.h1((akc) view, false);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // zsc
    public final View d(int i) {
        cyb cybVar;
        cyb cybVar2;
        g3b g3bVar;
        zk4 zk4Var;
        int i2;
        int i3;
        int i4;
        cyb cybVar3;
        o45 o45Var;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 1;
        byte b4 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return i == 0 ? ((jp0) obj2).b : ((uba) obj).b;
            case 1:
                return new ps0((npa) obj, (Context) obj2);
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
                ow1Var.p9 = new bw9((Object) this, (byte) 18);
                return ss1Var;
            case 3:
                pt7 pt7Var = (pt7) obj;
                lt7 lt7Var = pt7Var.b[i];
                Context context2 = (Context) obj2;
                lt7Var.g = pt7Var.C0(context2, i);
                lt7Var.h = null;
                kt7 kt7Var = lt7Var.g;
                cybVar = ((e) pt7Var).resourceProvider;
                et7 et7Var = new et7(this, (Context) obj2, kt7Var, cybVar, new mi7(this, i, b2), i);
                lt7Var.i = et7Var;
                tm0 tm0Var = pt7Var.getBaseSimpleGlass().c;
                cybVar2 = ((e) pt7Var).resourceProvider;
                xm0 r = u4e.r(cybVar2);
                FrameLayout frameLayout = et7Var.d;
                frameLayout.setElevation(0.0f);
                rm0 c = tm0Var.c(frameLayout, null, false);
                c.q(r);
                c.s(bm.M(20.0f));
                frameLayout.setBackground(c);
                frameLayout.setClipToOutline(false);
                et7Var.setClipChildren(false);
                et7Var.setClipToPadding(false);
                pt7Var.D0(context2, i);
                lt7Var.i.addView(lt7Var.j, l3f.e(-2, 60, 49));
                pt7Var.d2(i);
                return lt7Var.i;
            case 4:
                FrameLayout frameLayout2 = new FrameLayout((Activity) obj2);
                frameLayout2.setOnClickListener(new gc7(this, (byte) 26));
                return frameLayout2;
            case 5:
                return new qk9((rk9) obj, (Context) obj2);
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
                byte b5 = 16;
                if (i == 2) {
                    a5a a5aVar = new a5a(vl3Var.K0, om3Var);
                    vl3Var.J0 = a5aVar;
                    a5aVar.b(vl3Var.W0, vl3Var.X0, false);
                    vl3Var.J0.b.setClipToPadding(false);
                    vl3Var.J0.b.k(new k6a(this, b4));
                    vl3Var.J0.b.I0(new du9(vl3Var, b5));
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
                cvVar.k(new k6a(this, b3));
                cvVar.I0(new du9(vl3Var, b5));
                return zk4Var2;
            case 7:
                v4b v4bVar = (v4b) obj;
                if (i == 0) {
                    v4bVar.o2(false);
                    g35 g35Var = v4bVar.T1;
                    if (g35Var == null) {
                        return null;
                    }
                    g3bVar = g35Var.P1;
                } else if (i == 1) {
                    g3bVar = v4bVar.P1;
                } else {
                    if (i != 2) {
                        return null;
                    }
                    v4bVar.o2(true);
                    g35 g35Var2 = v4bVar.U1;
                    if (g35Var2 == null) {
                        return null;
                    }
                    g3bVar = g35Var2.P1;
                }
                bm.E2(g3bVar);
                FrameLayout frameLayout3 = new FrameLayout((Context) obj2);
                frameLayout3.addView(g3bVar, l3f.e(-1, -1, uv7.D1));
                return frameLayout3;
            case 8:
                FrameLayout frameLayout4 = new FrameLayout((Activity) obj2);
                frameLayout4.setOnClickListener(new pra(this, (byte) 23));
                return frameLayout4;
            case 9:
                z9c z9cVar = (z9c) obj;
                dac dacVar = z9cVar.w0;
                if (i == 1) {
                    return z9cVar.W;
                }
                if (i == 2) {
                    i2 = ((e) dacVar).currentAccount;
                    a5a a5aVar2 = new a5a(i2, dacVar);
                    a5aVar2.setUiCallback(z9cVar);
                    zk4Var = a5aVar2;
                } else {
                    zk4 zk4Var3 = new zk4(dacVar);
                    zk4Var3.setChatPreviewDelegate(z9cVar.u0);
                    zk4Var3.setUiCallback(z9cVar);
                    zk4Var = zk4Var3;
                }
                return zk4Var;
            case 10:
                return new m09((Context) obj2, (byte) 22);
            default:
                m1d m1dVar = (m1d) obj;
                akc[] akcVarArr = m1dVar.z0;
                akc akcVar = akcVarArr[i];
                if (akcVar != null) {
                    return akcVar;
                }
                Context context3 = (Context) obj2;
                i3 = ((e) m1dVar).currentAccount;
                i4 = ((e) m1dVar).classGuid;
                d0 d0Var = new d0(this, i, b3);
                uzc uzcVar = new uzc(m1dVar);
                uzc uzcVar2 = new uzc(m1dVar);
                cybVar3 = ((e) m1dVar).resourceProvider;
                e64 e64Var = new e64(context3, i3, i4, false, d0Var, uzcVar, uzcVar2, cybVar3, i == 1 ? 3 : -1, 1);
                akcVarArr[i] = e64Var;
                m1dVar.i1(i);
                o45Var = ((e) m1dVar).glassEngine;
                o45Var.b(e64Var);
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
                e64Var.k(new xfc(this, i));
                akcVarArr[i] = e64Var;
                return e64Var;
        }
    }

    @Override // zsc
    public final int e() {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return 2;
            case 1:
                return ((npa) obj2).f.size() + 1;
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
                v4b v4bVar = (v4b) obj2;
                return (v4bVar.y1(true) ? 1 : 0) + (v4bVar.y1(false) ? 1 : 0) + 1;
            case 8:
                return 2;
            case 9:
                return ((ArrayList) obj).size();
            case 10:
                return 4;
            default:
                return ((m1d) obj2).l0 ? 2 : 1;
        }
    }

    @Override // zsc
    public final int f(int i) {
        switch (this.a) {
            case 1:
                if (i == 0) {
                    return 0;
                }
                return ((rfb) ((npa) this.c).f.get(i - 1)).E.hashCode();
            default:
                return i;
        }
    }

    @Override // zsc
    public final CharSequence g(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                return i == 0 ? ki6.M0(2131746352, null) : bec.G0(((rfb) ((npa) this.c).f.get(i - 1)).E);
            case 2:
                return i != 1 ? i != 2 ? ki6.M0(2131745349, null) : ki6.M0(2131745352, null) : ki6.M0(2131745378, null);
            case 6:
                ArrayList arrayList = (ArrayList) obj;
                if (((l6a) arrayList.get(i)).a == 0) {
                    return ki6.M0(2131745463, null);
                }
                if (((l6a) arrayList.get(i)).a == 1) {
                    return ki6.M0(2131752217, null);
                }
                if (((l6a) arrayList.get(i)).a == 4) {
                    return ki6.M0(2131754163, null);
                }
                if (((l6a) arrayList.get(i)).a == 6) {
                    return ki6.M0(2131745373, null);
                }
                if (((l6a) arrayList.get(i)).a == 2) {
                    return ki6.M0(2131751302, null);
                }
                if (((l6a) arrayList.get(i)).a == 5) {
                    return ki6.M0(2131746226, null);
                }
                ql4 ql4Var = sl4.l3[((l6a) arrayList.get(i)).b];
                String str = ql4Var.c;
                return str != null ? str : ki6.M0(ql4Var.b, null);
            case 9:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((x9c) arrayList2.get(i)).a == 0) {
                    return ki6.M0(2131745396, null);
                }
                if (((x9c) arrayList2.get(i)).a == 1) {
                    return ki6.M0(2131751302, null);
                }
                ql4 ql4Var2 = sl4.l3[((x9c) arrayList2.get(i)).b];
                String str2 = ql4Var2.c;
                return str2 != null ? str2 : ki6.M0(ql4Var2.b, null);
            case 11:
                return ki6.M0(i == 0 ? 2131742453 : 2131742723, null);
            default:
                return super.g(i);
        }
    }

    @Override // zsc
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
                if (((l6a) arrayList.get(i)).a == 0) {
                    return 1;
                }
                if (((l6a) arrayList.get(i)).a == 1) {
                    return 3;
                }
                if (((l6a) arrayList.get(i)).a == 4) {
                    return 4;
                }
                if (((l6a) arrayList.get(i)).a == 2) {
                    return 2;
                }
                if (((l6a) arrayList.get(i)).a == 5) {
                    return 5;
                }
                if (((l6a) arrayList.get(i)).a != 6) {
                    return ((l6a) arrayList.get(i)).a + i;
                }
                return 6;
            case 7:
                return (i - (((v4b) this.c).y1(false) ? 1 : 0)) + 1;
            case 9:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((x9c) arrayList2.get(i)).a == 0) {
                    return 1;
                }
                if (((x9c) arrayList2.get(i)).a != 1) {
                    return ((x9c) arrayList2.get(i)).a + i;
                }
                return 2;
            case 11:
                return i;
        }
    }

    public final void l() {
        ArrayList arrayList = (ArrayList) this.b;
        arrayList.clear();
        arrayList.add(new l6a(0));
        vl3 vl3Var = (vl3) this.c;
        if (vl3Var.V0 == 0) {
            if (vl3Var.t0) {
                arrayList.add(new l6a(5));
            }
            arrayList.add(new l6a(1));
            arrayList.add(new l6a(4));
            arrayList.add(new l6a(6));
            if (vl3Var.R0) {
                return;
            }
            l6a l6aVar = new l6a(3);
            l6aVar.b = (byte) 0;
            arrayList.add(l6aVar);
            gl3 gl3Var = vl3Var.c1.H3;
            if (gl3Var == null || !gl3Var.c()) {
                arrayList.add(new l6a(2));
            }
            l6a l6aVar2 = new l6a(3);
            l6aVar2.b = (byte) 1;
            arrayList.add(l6aVar2);
            l6a l6aVar3 = new l6a(3);
            l6aVar3.b = (byte) 2;
            arrayList.add(l6aVar3);
            l6a l6aVar4 = new l6a(3);
            l6aVar4.b = (byte) 3;
            arrayList.add(l6aVar4);
            l6a l6aVar5 = new l6a(3);
            l6aVar5.b = (byte) 4;
            arrayList.add(l6aVar5);
        }
    }

    public ko0(jp0 jp0Var, uba ubaVar) {
        this.a = (byte) 0;
        this.b = jp0Var;
        this.c = ubaVar;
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
