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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qo0 extends krf {
    public final /* synthetic */ byte a;
    public final Object b;
    public final /* synthetic */ Object c;

    public qo0(k6f k6fVar) {
        this.a = (byte) 10;
        this.c = k6fVar;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        arrayList.add(new j6f(0));
        j6f j6fVar = new j6f(2);
        j6fVar.b = (byte) 0;
        arrayList.add(j6fVar);
        j6f j6fVar2 = new j6f(2);
        j6fVar2.b = (byte) 1;
        arrayList.add(j6fVar2);
        j6f j6fVar3 = new j6f(2);
        j6fVar3.b = (byte) 2;
        arrayList.add(j6fVar3);
        j6f j6fVar4 = new j6f(2);
        j6fVar4.b = (byte) 3;
        arrayList.add(j6fVar4);
        j6f j6fVar5 = new j6f(2);
        j6fVar5.b = (byte) 4;
        arrayList.add(j6fVar5);
    }

    @Override // krf
    public final void b(View view, int i, int i2) {
        vz4 vz4Var;
        e eVar;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                break;
            case 1:
                ns0 ns0Var = (ns0) view;
                bfa bfaVar = (bfa) obj;
                a3b a3bVar = i == 0 ? bfaVar.e : (a3b) bfaVar.f.get(i - 1);
                a3bVar.H(null);
                ns0Var.setList(a3bVar);
                ns0Var.setVisibleHeight(bfaVar.w);
                break;
            case 2:
                if (view instanceof su1) {
                    ((su1) view).a.Md(((ku1) obj).N3);
                }
                WeakHashMap weakHashMap = eqf.a;
                upf.c(view);
                break;
            case 3:
                f67 f67Var = (f67) view;
                f67Var.i();
                f67Var.l(false);
                break;
            case 4:
                eo7 eo7Var = (eo7) obj;
                ao7[] ao7VarArr = eo7Var.b;
                ao7VarArr[i].h.j3.O(false);
                ao7 ao7Var = ao7VarArr[i];
                if (!ao7Var.u) {
                    boolean z = ao7Var.E;
                    if (z) {
                        eo7Var.y1(i, false);
                    } else if ((i == 0 || i == 1) && !ao7Var.D && !z && !eo7Var.h) {
                        ao7Var.D = true;
                        hg7 messagesStorage = eo7Var.getMessagesStorage();
                        messagesStorage.a.b(new x65((Object) messagesStorage, i, (Object) new j71((Object) eo7Var, (Object) ao7Var, i, (byte) 3), (byte) 17));
                    }
                }
                eo7Var.j2(i, false);
                break;
            case 5:
                break;
            case 6:
                ((hc9) view).a(i2);
                break;
            case 7:
                mj3 mj3Var = (mj3) obj;
                mj3Var.P(view, i, mj3Var.Q0, true);
                break;
            case 8:
                bta btaVar = (bta) obj;
                if (i2 == 0) {
                    btaVar.t2(false);
                    vz4Var = btaVar.W1;
                    if (vz4Var == null) {
                    }
                } else if (i2 == 2) {
                    btaVar.t2(true);
                    vz4Var = btaVar.X1;
                    if (vz4Var == null) {
                    }
                }
                qra qraVar = vz4Var.S1;
                FrameLayout frameLayout = (FrameLayout) view;
                frameLayout.removeAllViews();
                pm.F2(qraVar);
                frameLayout.addView(qraVar);
                break;
            case 9:
                break;
            case 10:
                k6f k6fVar = (k6f) obj;
                k6fVar.M(view, i, k6fVar.h0, true);
                break;
            case 11:
                dl6 dl6Var = (dl6) obj;
                SparseArray sparseArray = dl6Var.a;
                erf erfVar = (erf) sparseArray.get(i);
                if (erfVar != null) {
                    eVar = erfVar.a;
                } else {
                    e s0 = dl6Var.s0(i);
                    erf erfVar2 = new erf(s0);
                    sparseArray.put(i, erfVar2);
                    eVar = s0;
                    erfVar = erfVar2;
                }
                if (!erfVar.b) {
                    eVar.onFragmentCreate();
                    erfVar.b = true;
                }
                eVar.setParentLayout(dl6Var.getParentLayout());
                eVar.setSimpleMenuOverlayHost(dl6Var);
                if (eVar.getFragmentView() == null) {
                    eVar.performCreateView((Context) this.b);
                    eVar.setTitleOverlayText(dl6Var.n, dl6Var.r, dl6Var.s);
                }
                FrameLayout frameLayout2 = (FrameLayout) view;
                frameLayout2.removeAllViews();
                View fragmentView = eVar.getFragmentView();
                pm.F2(fragmentView);
                if (!eVar.hasOwnBackground() && fragmentView.getBackground() == null) {
                    fwe.h(eve.X5, null, fragmentView);
                }
                frameLayout2.addView(fragmentView, f2i.c(-1.0f, -1));
                if (eVar.getActionBar() != null && eVar.getActionBar().O) {
                    pm.F2(eVar.getActionBar());
                    frameLayout2.addView(eVar.getActionBar());
                }
                WeakHashMap weakHashMap2 = eqf.a;
                upf.c(frameLayout2);
                dl6Var.checkSystemBarColors();
                dl6Var.j0();
                break;
            default:
                szf.r1((ogf) view, false);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // krf
    public final View d(int i) {
        ave aveVar;
        ave aveVar2;
        qra qraVar;
        oh4 oh4Var;
        int i2;
        int i3;
        int i4;
        ave aveVar3;
        n15 n15Var;
        byte b = this.a;
        byte b2 = 29;
        byte b3 = 1;
        byte b4 = 2;
        byte b5 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return i == 0 ? ((op0) obj2).b : ((e2a) obj).b;
            case 1:
                return new ns0((bfa) obj, (Context) obj2);
            case 2:
                Context context = (Context) obj2;
                ku1 ku1Var = (ku1) obj;
                if (i == 0) {
                    return new yt1(ku1Var, context);
                }
                Bundle bundle = new Bundle();
                bundle.putInt("chatMode", 7);
                bundle.putInt("searchType", i);
                bundle.putString("searchHashtag", ku1Var.N3);
                mr1 mr1Var = new mr1(context, ku1Var.getParentLayout(), bundle, (byte) 0);
                mr1Var.h = false;
                bh1 bh1Var = mr1Var.a;
                bh1Var.R.a = ku1Var.R;
                bh1Var.La = ku1Var.Na;
                bh1Var.Ma = ku1Var;
                bh1Var.w9 = new pk6(this, (byte) 16);
                return mr1Var;
            case 3:
                return new f67((k67) obj, (Context) obj2, i);
            case 4:
                eo7 eo7Var = (eo7) obj;
                ao7 ao7Var = eo7Var.b[i];
                Context context2 = (Context) obj2;
                ao7Var.h = eo7Var.I0(context2, i);
                ao7Var.i = null;
                zn7 zn7Var = ao7Var.h;
                aveVar = ((e) eo7Var).resourceProvider;
                tn7 tn7Var = new tn7(this, (Context) obj2, zn7Var, aveVar, new ff7(this, i, b4), i);
                ao7Var.j = tn7Var;
                bn0 bn0Var = eo7Var.getBaseSimpleGlass().c;
                aveVar2 = ((e) eo7Var).resourceProvider;
                en0 s = n3h.s(aveVar2);
                FrameLayout frameLayout = tn7Var.d;
                frameLayout.setElevation(0.0f);
                zm0 c = bn0Var.c(frameLayout, null, false);
                c.q(s);
                c.s(pm.M(20.0f));
                frameLayout.setBackground(c);
                frameLayout.setClipToOutline(false);
                tn7Var.setClipChildren(false);
                tn7Var.setClipToPadding(false);
                eo7Var.J0(context2, i);
                ao7Var.j.addView(ao7Var.k, f2i.e(-2, 60, 49));
                eo7Var.k2(i);
                return ao7Var.j;
            case 5:
                FrameLayout frameLayout2 = new FrameLayout((Activity) obj2);
                frameLayout2.setOnClickListener(new gl6(this, b2));
                return frameLayout2;
            case 6:
                return new hc9((ic9) obj, (Context) obj2);
            case 7:
                mj3 mj3Var = (mj3) obj;
                dk3 dk3Var = mj3Var.P0;
                if (i == 1) {
                    return mj3Var.d0;
                }
                if (i == 3) {
                    return mj3Var.l0;
                }
                if (i == 4) {
                    return mj3Var.q0;
                }
                if (i == 5) {
                    return mj3Var.x0;
                }
                byte b6 = 22;
                if (i == 2) {
                    rv9 rv9Var = new rv9(mj3Var.N0, dk3Var);
                    mj3Var.M0 = rv9Var;
                    rv9Var.b(mj3Var.Z0, mj3Var.a1, false);
                    mj3Var.M0.b.setClipToPadding(false);
                    mj3Var.M0.b.l(new zw9(this, b5));
                    mj3Var.M0.b.J0(new vf9(mj3Var, b6));
                    mj3Var.M0.setUiCallback(mj3Var);
                    return mj3Var.M0;
                }
                if (i == 6) {
                    return mj3Var.v0;
                }
                oh4 oh4Var2 = new oh4(dk3Var);
                oh4Var2.setChatPreviewDelegate(mj3Var.V0);
                oh4Var2.setUiCallback(mj3Var);
                oh4Var2.j(mj3Var.Z0, mj3Var.a1, false);
                bn0 bn0Var2 = mj3Var.c1;
                if (bn0Var2 != null) {
                    oh4Var2.setBlurredBackgroundDrawableFactory(bn0Var2);
                }
                pv pvVar = oh4Var2.b;
                pvVar.setClipToPadding(false);
                pvVar.l(new zw9(this, b3));
                pvVar.J0(new vf9(mj3Var, b6));
                return oh4Var2;
            case 8:
                bta btaVar = (bta) obj;
                if (i == 0) {
                    btaVar.t2(false);
                    vz4 vz4Var = btaVar.W1;
                    if (vz4Var == null) {
                        return null;
                    }
                    qraVar = vz4Var.S1;
                } else if (i == 1) {
                    qraVar = btaVar.S1;
                } else {
                    if (i != 2) {
                        return null;
                    }
                    btaVar.t2(true);
                    vz4 vz4Var2 = btaVar.X1;
                    if (vz4Var2 == null) {
                        return null;
                    }
                    qraVar = vz4Var2.S1;
                }
                pm.F2(qraVar);
                FrameLayout frameLayout3 = new FrameLayout((Context) obj2);
                frameLayout3.addView(qraVar, f2i.e(-1, -1, jq7.D1));
                return frameLayout3;
            case 9:
                FrameLayout frameLayout4 = new FrameLayout((Activity) obj2);
                frameLayout4.setOnClickListener(new baa(this, (byte) 28));
                return frameLayout4;
            case 10:
                k6f k6fVar = (k6f) obj;
                n6f n6fVar = k6fVar.z0;
                if (i == 1) {
                    return k6fVar.c0;
                }
                if (i == 2) {
                    i2 = ((e) n6fVar).currentAccount;
                    rv9 rv9Var2 = new rv9(i2, n6fVar);
                    rv9Var2.setUiCallback(k6fVar);
                    oh4Var = rv9Var2;
                } else {
                    oh4 oh4Var3 = new oh4(n6fVar);
                    oh4Var3.setChatPreviewDelegate(k6fVar.x0);
                    oh4Var3.setUiCallback(k6fVar);
                    oh4Var = oh4Var3;
                }
                return oh4Var;
            case 11:
                return new eg8((Context) obj2, (byte) 29);
            default:
                szf szfVar = (szf) obj;
                ogf[] ogfVarArr = szfVar.C0;
                ogf ogfVar = ogfVarArr[i];
                if (ogfVar != null) {
                    return ogfVar;
                }
                Context context3 = (Context) obj2;
                i3 = ((e) szfVar).currentAccount;
                i4 = ((e) szfVar).classGuid;
                c0 c0Var = new c0(this, i, b4);
                fyf fyfVar = new fyf(szfVar);
                fyf fyfVar2 = new fyf(szfVar);
                aveVar3 = ((e) szfVar).resourceProvider;
                t24 t24Var = new t24(context3, i3, i4, false, c0Var, fyfVar, fyfVar2, aveVar3, i == 1 ? 3 : -1, 1);
                ogfVarArr[i] = t24Var;
                szfVar.s1(i);
                n15Var = ((e) szfVar).glassEngine;
                n15Var.b(t24Var);
                t24Var.setFocusableInTouchMode(false);
                t24Var.setClipChildren(false);
                t24Var.setClipToPadding(false);
                if (i == 0) {
                    t24Var.z1();
                } else {
                    t24Var.setSelectorType(9);
                    t24Var.setSelectorDrawableColor(0);
                }
                t24Var.j3.r = false;
                t24Var.l(new tcf(this, i));
                ogfVarArr[i] = t24Var;
                return t24Var;
        }
    }

    @Override // krf
    public final int e() {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return 2;
            case 1:
                return ((bfa) obj2).f.size() + 1;
            case 2:
                return 3;
            case 3:
                return ((k67) obj2).e.a.size();
            case 4:
            case 5:
                return 2;
            case 6:
                return 5;
            case 7:
                return ((ArrayList) obj).size();
            case 8:
                bta btaVar = (bta) obj2;
                return (btaVar.C1(true) ? 1 : 0) + (btaVar.C1(false) ? 1 : 0) + 1;
            case 9:
                return 2;
            case 10:
                return ((ArrayList) obj).size();
            case 11:
                return 4;
            default:
                return ((szf) obj2).o0 ? 2 : 1;
        }
    }

    @Override // krf
    public final int f(int i) {
        switch (this.a) {
            case 1:
                if (i == 0) {
                    return 0;
                }
                return ((a3b) ((bfa) this.c).f.get(i - 1)).E.hashCode();
            default:
                return i;
        }
    }

    @Override // krf
    public final CharSequence g(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                return i == 0 ? md6.M0(2131746241, null) : qaf.I0(((a3b) ((bfa) this.c).f.get(i - 1)).E);
            case 2:
                return i != 1 ? i != 2 ? md6.M0(2131745238, null) : md6.M0(2131745241, null) : md6.M0(2131745267, null);
            case 7:
                ArrayList arrayList = (ArrayList) obj;
                if (((ax9) arrayList.get(i)).a == 0) {
                    return md6.M0(2131745352, null);
                }
                if (((ax9) arrayList.get(i)).a == 1) {
                    return md6.M0(2131752182, null);
                }
                if (((ax9) arrayList.get(i)).a == 4) {
                    return md6.M0(2131754131, null);
                }
                if (((ax9) arrayList.get(i)).a == 6) {
                    return md6.M0(2131745262, null);
                }
                if (((ax9) arrayList.get(i)).a == 2) {
                    return md6.M0(2131751266, null);
                }
                if (((ax9) arrayList.get(i)).a == 5) {
                    return md6.M0(2131746115, null);
                }
                ei4 ei4Var = gi4.n3[((ax9) arrayList.get(i)).b];
                String str = ei4Var.c;
                return str != null ? str : md6.M0(ei4Var.b, null);
            case 10:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((j6f) arrayList2.get(i)).a == 0) {
                    return md6.M0(2131745285, null);
                }
                if (((j6f) arrayList2.get(i)).a == 1) {
                    return md6.M0(2131751266, null);
                }
                ei4 ei4Var2 = gi4.n3[((j6f) arrayList2.get(i)).b];
                String str2 = ei4Var2.c;
                return str2 != null ? str2 : md6.M0(ei4Var2.b, null);
            case 12:
                return md6.M0(i == 0 ? 2131742243 : 2131742514, null);
            default:
                return super.g(i);
        }
    }

    @Override // krf
    public final int h(int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
            case 2:
                return i;
            case 1:
            case 5:
            case 9:
            case 11:
            default:
                return super.h(i);
            case 3:
                return ((h67) ((k67) obj).e.a.get(i)).a;
            case 4:
                return i;
            case 6:
                return i != 0 ? 1 : 0;
            case 7:
                ArrayList arrayList = (ArrayList) obj2;
                if (((ax9) arrayList.get(i)).a == 0) {
                    return 1;
                }
                if (((ax9) arrayList.get(i)).a == 1) {
                    return 3;
                }
                if (((ax9) arrayList.get(i)).a == 4) {
                    return 4;
                }
                if (((ax9) arrayList.get(i)).a == 2) {
                    return 2;
                }
                if (((ax9) arrayList.get(i)).a == 5) {
                    return 5;
                }
                if (((ax9) arrayList.get(i)).a != 6) {
                    return ((ax9) arrayList.get(i)).a + i;
                }
                return 6;
            case 8:
                return (i - (((bta) obj).C1(false) ? 1 : 0)) + 1;
            case 10:
                ArrayList arrayList2 = (ArrayList) obj2;
                if (((j6f) arrayList2.get(i)).a == 0) {
                    return 1;
                }
                if (((j6f) arrayList2.get(i)).a != 1) {
                    return ((j6f) arrayList2.get(i)).a + i;
                }
                return 2;
            case 12:
                return i;
        }
    }

    public final void l() {
        ArrayList arrayList = (ArrayList) this.b;
        arrayList.clear();
        arrayList.add(new ax9(0));
        mj3 mj3Var = (mj3) this.c;
        if (mj3Var.Y0 == 0) {
            if (mj3Var.w0) {
                arrayList.add(new ax9(5));
            }
            arrayList.add(new ax9(1));
            arrayList.add(new ax9(4));
            arrayList.add(new ax9(6));
            if (mj3Var.U0) {
                return;
            }
            ax9 ax9Var = new ax9(3);
            ax9Var.b = (byte) 0;
            arrayList.add(ax9Var);
            aj3 aj3Var = mj3Var.f1.K3;
            if (aj3Var == null || !aj3Var.c()) {
                arrayList.add(new ax9(2));
            }
            ax9 ax9Var2 = new ax9(3);
            ax9Var2.b = (byte) 1;
            arrayList.add(ax9Var2);
            ax9 ax9Var3 = new ax9(3);
            ax9Var3.b = (byte) 2;
            arrayList.add(ax9Var3);
            ax9 ax9Var4 = new ax9(3);
            ax9Var4.b = (byte) 3;
            arrayList.add(ax9Var4);
            ax9 ax9Var5 = new ax9(3);
            ax9Var5.b = (byte) 4;
            arrayList.add(ax9Var5);
        }
    }

    public qo0(op0 op0Var, e2a e2aVar) {
        this.a = (byte) 0;
        this.b = op0Var;
        this.c = e2aVar;
    }

    private final void i(View view, int i, int i2) {
    }

    private final void j(View view, int i, int i2) {
    }

    private final void k(View view, int i, int i2) {
    }

    public qo0(mj3 mj3Var) {
        this.a = (byte) 7;
        this.c = mj3Var;
        this.b = new ArrayList();
        l();
    }

    public /* synthetic */ qo0(byte b, Context context, Object obj) {
        this.a = b;
        this.c = obj;
        this.b = context;
    }
}
