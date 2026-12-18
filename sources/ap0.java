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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ap0 extends h3d {
    public final /* synthetic */ byte a;
    public final Object b;
    public final /* synthetic */ Object c;

    public ap0(hic hicVar) {
        this.a = (byte) 9;
        this.c = hicVar;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        arrayList.add(new fic(0));
        fic ficVar = new fic(2);
        ficVar.b = (byte) 0;
        arrayList.add(ficVar);
        fic ficVar2 = new fic(2);
        ficVar2.b = (byte) 1;
        arrayList.add(ficVar2);
        fic ficVar3 = new fic(2);
        ficVar3.b = (byte) 2;
        arrayList.add(ficVar3);
        fic ficVar4 = new fic(2);
        ficVar4.b = (byte) 3;
        arrayList.add(ficVar4);
        fic ficVar5 = new fic(2);
        ficVar5.b = (byte) 4;
        arrayList.add(ficVar5);
    }

    @Override // h3d
    public final void b(View view, int i, int i2) {
        i75 i75Var;
        e eVar;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                break;
            case 1:
                dt0 dt0Var = (dt0) view;
                lxa lxaVar = (lxa) obj;
                inb inbVar = i == 0 ? lxaVar.e : (inb) lxaVar.f.get(i - 1);
                inbVar.H(null);
                dt0Var.setList(inbVar);
                dt0Var.setVisibleHeight(lxaVar.w);
                break;
            case 2:
                if (view instanceof ix1) {
                    ((ix1) view).a.zd(((zw1) obj).M3);
                }
                WeakHashMap weakHashMap = c2d.a;
                s1d.c(view);
                break;
            case 3:
                pz7 pz7Var = (pz7) obj;
                lz7[] lz7VarArr = pz7Var.b;
                lz7VarArr[i].g.k3.O(false);
                lz7 lz7Var = lz7VarArr[i];
                if (!lz7Var.t) {
                    if (lz7Var.B) {
                        pz7Var.A1(i, false);
                    } else {
                        pz7Var.B1(i);
                    }
                }
                pz7Var.j2(i, false);
                break;
            case 4:
                break;
            case 5:
                ((nr9) view).a(i2);
                break;
            case 6:
                io3 io3Var = (io3) obj;
                io3Var.P(view, i, io3Var.Q0, true);
                break;
            case 7:
                pcb pcbVar = (pcb) obj;
                if (i2 == 0) {
                    pcbVar.p2(false);
                    i75Var = pcbVar.W1;
                    if (i75Var == null) {
                    }
                } else if (i2 == 2) {
                    pcbVar.p2(true);
                    i75Var = pcbVar.X1;
                    if (i75Var == null) {
                    }
                }
                abb abbVar = i75Var.S1;
                FrameLayout frameLayout = (FrameLayout) view;
                frameLayout.removeAllViews();
                cm.E2(abbVar);
                frameLayout.addView(abbVar);
                break;
            case 8:
                break;
            case 9:
                hic hicVar = (hic) obj;
                hicVar.M(view, i, hicVar.h0, true);
                break;
            case 10:
                c3d c3dVar = (c3d) obj;
                SparseArray sparseArray = c3dVar.a;
                a3d a3dVar = (a3d) sparseArray.get(i);
                if (a3dVar != null) {
                    eVar = a3dVar.a;
                } else {
                    e h0 = c3dVar.h0(i);
                    a3d a3dVar2 = new a3d(h0);
                    sparseArray.put(i, a3dVar2);
                    eVar = h0;
                    a3dVar = a3dVar2;
                }
                if (!a3dVar.b) {
                    eVar.onFragmentCreate();
                    a3dVar.b = true;
                }
                eVar.setParentLayout(c3dVar.getParentLayout());
                eVar.setSimpleMenuOverlayHost(c3dVar);
                if (eVar.getFragmentView() == null) {
                    eVar.performCreateView((Context) this.b);
                    eVar.setTitleOverlayText(c3dVar.n, c3dVar.r, c3dVar.s);
                }
                FrameLayout frameLayout2 = (FrameLayout) view;
                frameLayout2.removeAllViews();
                View fragmentView = eVar.getFragmentView();
                cm.E2(fragmentView);
                if (!eVar.hasOwnBackground() && fragmentView.getBackground() == null) {
                    m7c.h(j6c.X5, null, fragmentView);
                }
                frameLayout2.addView(fragmentView, zdf.c(-1.0f, -1));
                if (eVar.getActionBar() != null && eVar.getActionBar().O) {
                    cm.E2(eVar.getActionBar());
                    frameLayout2.addView(eVar.getActionBar());
                }
                WeakHashMap weakHashMap2 = c2d.a;
                s1d.c(frameLayout2);
                c3dVar.checkSystemBarColors();
                c3dVar.g0();
                break;
            default:
                vbd.o1((qsc) view, false);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // h3d
    public final View d(int i) {
        f6c f6cVar;
        f6c f6cVar2;
        abb abbVar;
        po4 po4Var;
        int i2;
        int i3;
        int i4;
        f6c f6cVar3;
        b95 b95Var;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 1;
        byte b4 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return i == 0 ? ((zp0) obj2).b : ((nja) obj).b;
            case 1:
                return new dt0((lxa) obj, (Context) obj2);
            case 2:
                Context context = (Context) obj2;
                zw1 zw1Var = (zw1) obj;
                if (i == 0) {
                    return new lw1(zw1Var, context);
                }
                Bundle bundle = new Bundle();
                bundle.putInt("chatMode", 7);
                bundle.putInt("searchType", i);
                bundle.putString("searchHashtag", zw1Var.M3);
                kt1 kt1Var = new kt1(context, zw1Var.getParentLayout(), bundle, (byte) 0);
                kt1Var.h = false;
                hx1 hx1Var = kt1Var.a;
                hx1Var.Q.a = zw1Var.Q;
                hx1Var.Ia = zw1Var.Ka;
                hx1Var.Ja = zw1Var;
                hx1Var.t9 = new y2a((Object) this, (byte) 18);
                return kt1Var;
            case 3:
                pz7 pz7Var = (pz7) obj;
                lz7 lz7Var = pz7Var.b[i];
                Context context2 = (Context) obj2;
                lz7Var.g = pz7Var.J0(context2, i);
                lz7Var.h = null;
                kz7 kz7Var = lz7Var.g;
                f6cVar = ((e) pz7Var).resourceProvider;
                ez7 ez7Var = new ez7(this, (Context) obj2, kz7Var, f6cVar, new do7(this, i, b2), i);
                lz7Var.i = ez7Var;
                jn0 jn0Var = pz7Var.getBaseSimpleGlass().c;
                f6cVar2 = ((e) pz7Var).resourceProvider;
                nn0 r = pfe.r(f6cVar2);
                FrameLayout frameLayout = ez7Var.d;
                frameLayout.setElevation(0.0f);
                hn0 c = jn0Var.c(frameLayout, null, false);
                c.q(r);
                c.s(cm.M(20.0f));
                frameLayout.setBackground(c);
                frameLayout.setClipToOutline(false);
                ez7Var.setClipChildren(false);
                ez7Var.setClipToPadding(false);
                pz7Var.K0(context2, i);
                lz7Var.i.addView(lz7Var.j, zdf.e(-2, 60, 49));
                pz7Var.k2(i);
                return lz7Var.i;
            case 4:
                FrameLayout frameLayout2 = new FrameLayout((Activity) obj2);
                frameLayout2.setOnClickListener(new k67(this, (byte) 27));
                return frameLayout2;
            case 5:
                return new nr9((or9) obj, (Context) obj2);
            case 6:
                io3 io3Var = (io3) obj;
                bp3 bp3Var = io3Var.P0;
                if (i == 1) {
                    return io3Var.d0;
                }
                if (i == 3) {
                    return io3Var.l0;
                }
                if (i == 4) {
                    return io3Var.q0;
                }
                if (i == 5) {
                    return io3Var.x0;
                }
                byte b5 = 17;
                if (i == 2) {
                    rca rcaVar = new rca(io3Var.N0, bp3Var);
                    io3Var.M0 = rcaVar;
                    rcaVar.b(io3Var.Z0, io3Var.a1, false);
                    io3Var.M0.b.setClipToPadding(false);
                    io3Var.M0.b.l(new bea(this, b4));
                    io3Var.M0.b.J0(new w0a(io3Var, b5));
                    io3Var.M0.setUiCallback(io3Var);
                    return io3Var.M0;
                }
                if (i == 6) {
                    return io3Var.v0;
                }
                po4 po4Var2 = new po4(bp3Var);
                po4Var2.setChatPreviewDelegate(io3Var.V0);
                po4Var2.setUiCallback(io3Var);
                po4Var2.j(io3Var.Z0, io3Var.a1, false);
                jn0 jn0Var2 = io3Var.c1;
                if (jn0Var2 != null) {
                    po4Var2.setBlurredBackgroundDrawableFactory(jn0Var2);
                }
                ev evVar = po4Var2.b;
                evVar.setClipToPadding(false);
                evVar.l(new bea(this, b3));
                evVar.J0(new w0a(io3Var, b5));
                return po4Var2;
            case 7:
                pcb pcbVar = (pcb) obj;
                if (i == 0) {
                    pcbVar.p2(false);
                    i75 i75Var = pcbVar.W1;
                    if (i75Var == null) {
                        return null;
                    }
                    abbVar = i75Var.S1;
                } else if (i == 1) {
                    abbVar = pcbVar.S1;
                } else {
                    if (i != 2) {
                        return null;
                    }
                    pcbVar.p2(true);
                    i75 i75Var2 = pcbVar.X1;
                    if (i75Var2 == null) {
                        return null;
                    }
                    abbVar = i75Var2.S1;
                }
                cm.E2(abbVar);
                FrameLayout frameLayout3 = new FrameLayout((Context) obj2);
                frameLayout3.addView(abbVar, zdf.e(-1, -1, v18.D1));
                return frameLayout3;
            case 8:
                FrameLayout frameLayout4 = new FrameLayout((Activity) obj2);
                frameLayout4.setOnClickListener(new wya(this, (byte) 24));
                return frameLayout4;
            case 9:
                hic hicVar = (hic) obj;
                lic licVar = hicVar.z0;
                if (i == 1) {
                    return hicVar.c0;
                }
                if (i == 2) {
                    i2 = ((e) licVar).currentAccount;
                    rca rcaVar2 = new rca(i2, licVar);
                    rcaVar2.setUiCallback(hicVar);
                    po4Var = rcaVar2;
                } else {
                    po4 po4Var3 = new po4(licVar);
                    po4Var3.setChatPreviewDelegate(hicVar.x0);
                    po4Var3.setUiCallback(hicVar);
                    po4Var = po4Var3;
                }
                return po4Var;
            case 10:
                return new d79((Context) obj2, (byte) 22);
            default:
                vbd vbdVar = (vbd) obj;
                qsc[] qscVarArr = vbdVar.C0;
                qsc qscVar = qscVarArr[i];
                if (qscVar != null) {
                    return qscVar;
                }
                Context context3 = (Context) obj2;
                i3 = ((e) vbdVar).currentAccount;
                i4 = ((e) vbdVar).classGuid;
                c0 c0Var = new c0(this, i, b3);
                ead eadVar = new ead(vbdVar);
                ead eadVar2 = new ead(vbdVar);
                f6cVar3 = ((e) vbdVar).resourceProvider;
                x84 x84Var = new x84(context3, i3, i4, false, c0Var, eadVar, eadVar2, f6cVar3, i == 1 ? 3 : -1, 1);
                qscVarArr[i] = x84Var;
                vbdVar.p1(i);
                b95Var = ((e) vbdVar).glassEngine;
                b95Var.b(x84Var);
                x84Var.setFocusableInTouchMode(false);
                x84Var.setClipChildren(false);
                x84Var.setClipToPadding(false);
                if (i == 0) {
                    x84Var.y1();
                } else {
                    x84Var.setSelectorType(9);
                    x84Var.setSelectorDrawableColor(0);
                }
                x84Var.k3.r = false;
                x84Var.l(new moc(this, i));
                qscVarArr[i] = x84Var;
                return x84Var;
        }
    }

    @Override // h3d
    public final int e() {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return 2;
            case 1:
                return ((lxa) obj2).f.size() + 1;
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
                pcb pcbVar = (pcb) obj2;
                return (pcbVar.z1(true) ? 1 : 0) + (pcbVar.z1(false) ? 1 : 0) + 1;
            case 8:
                return 2;
            case 9:
                return ((ArrayList) obj).size();
            case 10:
                return 4;
            default:
                return ((vbd) obj2).o0 ? 2 : 1;
        }
    }

    @Override // h3d
    public final int f(int i) {
        switch (this.a) {
            case 1:
                if (i == 0) {
                    return 0;
                }
                return ((inb) ((lxa) this.c).f.get(i - 1)).E.hashCode();
            default:
                return i;
        }
    }

    @Override // h3d
    public final CharSequence g(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                return i == 0 ? on6.M0(2131746316, null) : rmc.G0(((inb) ((lxa) this.c).f.get(i - 1)).E);
            case 2:
                return i != 1 ? i != 2 ? on6.M0(2131745313, null) : on6.M0(2131745316, null) : on6.M0(2131745342, null);
            case 6:
                ArrayList arrayList = (ArrayList) obj;
                if (((cea) arrayList.get(i)).a == 0) {
                    return on6.M0(2131745427, null);
                }
                if (((cea) arrayList.get(i)).a == 1) {
                    return on6.M0(2131752217, null);
                }
                if (((cea) arrayList.get(i)).a == 4) {
                    return on6.M0(2131754163, null);
                }
                if (((cea) arrayList.get(i)).a == 6) {
                    return on6.M0(2131745337, null);
                }
                if (((cea) arrayList.get(i)).a == 2) {
                    return on6.M0(2131751302, null);
                }
                if (((cea) arrayList.get(i)).a == 5) {
                    return on6.M0(2131746190, null);
                }
                hp4 hp4Var = jp4.o3[((cea) arrayList.get(i)).b];
                String str = hp4Var.c;
                return str != null ? str : on6.M0(hp4Var.b, null);
            case 9:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((fic) arrayList2.get(i)).a == 0) {
                    return on6.M0(2131745360, null);
                }
                if (((fic) arrayList2.get(i)).a == 1) {
                    return on6.M0(2131751302, null);
                }
                hp4 hp4Var2 = jp4.o3[((fic) arrayList2.get(i)).b];
                String str2 = hp4Var2.c;
                return str2 != null ? str2 : on6.M0(hp4Var2.b, null);
            case 11:
                return on6.M0(i == 0 ? 2131742415 : 2131742686, null);
            default:
                return super.g(i);
        }
    }

    @Override // h3d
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
                if (((cea) arrayList.get(i)).a == 0) {
                    return 1;
                }
                if (((cea) arrayList.get(i)).a == 1) {
                    return 3;
                }
                if (((cea) arrayList.get(i)).a == 4) {
                    return 4;
                }
                if (((cea) arrayList.get(i)).a == 2) {
                    return 2;
                }
                if (((cea) arrayList.get(i)).a == 5) {
                    return 5;
                }
                if (((cea) arrayList.get(i)).a != 6) {
                    return ((cea) arrayList.get(i)).a + i;
                }
                return 6;
            case 7:
                return (i - (((pcb) this.c).z1(false) ? 1 : 0)) + 1;
            case 9:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((fic) arrayList2.get(i)).a == 0) {
                    return 1;
                }
                if (((fic) arrayList2.get(i)).a != 1) {
                    return ((fic) arrayList2.get(i)).a + i;
                }
                return 2;
            case 11:
                return i;
        }
    }

    public final void l() {
        ArrayList arrayList = (ArrayList) this.b;
        arrayList.clear();
        arrayList.add(new cea(0));
        io3 io3Var = (io3) this.c;
        if (io3Var.Y0 == 0) {
            if (io3Var.w0) {
                arrayList.add(new cea(5));
            }
            arrayList.add(new cea(1));
            arrayList.add(new cea(4));
            arrayList.add(new cea(6));
            if (io3Var.U0) {
                return;
            }
            cea ceaVar = new cea(3);
            ceaVar.b = (byte) 0;
            arrayList.add(ceaVar);
            tn3 tn3Var = io3Var.f1.K3;
            if (tn3Var == null || !tn3Var.c()) {
                arrayList.add(new cea(2));
            }
            cea ceaVar2 = new cea(3);
            ceaVar2.b = (byte) 1;
            arrayList.add(ceaVar2);
            cea ceaVar3 = new cea(3);
            ceaVar3.b = (byte) 2;
            arrayList.add(ceaVar3);
            cea ceaVar4 = new cea(3);
            ceaVar4.b = (byte) 3;
            arrayList.add(ceaVar4);
            cea ceaVar5 = new cea(3);
            ceaVar5.b = (byte) 4;
            arrayList.add(ceaVar5);
        }
    }

    private final void i(View view, int i, int i2) {
    }

    private final void j(View view, int i, int i2) {
    }

    private final void k(View view, int i, int i2) {
    }

    public ap0(zp0 zp0Var, nja njaVar) {
        this.a = (byte) 0;
        this.b = zp0Var;
        this.c = njaVar;
    }

    public ap0(io3 io3Var) {
        this.a = (byte) 6;
        this.c = io3Var;
        this.b = new ArrayList();
        l();
    }

    public /* synthetic */ ap0(byte b, Context context, Object obj) {
        this.a = b;
        this.c = obj;
        this.b = context;
    }
}
