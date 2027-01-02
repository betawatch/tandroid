// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ci1 extends z79 {
    public final /* synthetic */ byte c;
    public int d;
    public final Context e;
    public final Object f;
    public final /* synthetic */ Object h;

    public ci1(yga ygaVar, Context context) {
        this.c = (byte) 2;
        this.h = ygaVar;
        this.f = new ArrayList();
        this.e = context;
        E(false);
    }

    @Override // d89
    public final void A(z89 z89Var) {
        switch (this.c) {
            case 1:
                if (z89Var.f == 2) {
                    ((xe5) z89Var.a).a.getImageReceiver().c();
                    break;
                }
                break;
        }
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        switch (this.c) {
            case 1:
                int i = z89Var.f;
                if (i != 3 && i != 4) {
                    if (i != 6 || !((ue5) this.h).S) {
                    }
                }
                break;
        }
        return true;
    }

    public final void E(boolean z) {
        ArrayList arrayList = (ArrayList) this.f;
        yga ygaVar = (yga) this.h;
        long j = ygaVar.c1;
        e eVar = ygaVar.k1;
        if (eVar != null) {
            if (pth.y(j)) {
                jlb O0 = rd7.w1(eVar.getCurrentAccount()).O0(Long.valueOf(-j));
                if (O0 == null || !lc2.V(O0)) {
                    return;
                }
            } else if (rd7.w1(eVar.getCurrentAccount()).b2(Long.valueOf(j)) == null) {
                return;
            }
            sc7 N0 = rd7.w1(eVar.getCurrentAccount()).N0(j);
            arrayList.clear();
            int i = 0;
            if (N0 != null) {
                ArrayList arrayList2 = N0.b;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    TLObject tLObject = (TLObject) arrayList2.get(i2);
                    if ((tLObject instanceof jlb) && lc2.r0((jlb) tLObject)) {
                        arrayList.add(tLObject);
                    } else {
                        arrayList.add(tLObject);
                    }
                }
            }
            if (!arrayList.isEmpty() && !yhf.h(eVar.getCurrentAccount()).p()) {
                i = N0.c;
            }
            this.d = i;
            if (z) {
                f();
            }
        }
    }

    @Override // d89
    public final int b() {
        byte b = this.c;
        Object obj = this.f;
        switch (b) {
            case 0:
                vz0 vz0Var = rd7.w1(this.d).K3;
                if (vz0Var != null) {
                    break;
                }
                break;
        }
        return ((ArrayList) obj).size();
    }

    @Override // d89
    public final int d(int i) {
        byte b = this.c;
        Object obj = this.f;
        switch (b) {
            case 1:
                return ((se5) ((ArrayList) obj).get(i)).a;
            case 2:
                return (this.d <= 0 || i != ((ArrayList) obj).size() + (-1)) ? 17 : 18;
            default:
                return super.d(i);
        }
    }

    @Override // d89
    public final void f() {
        switch (this.c) {
            case 1:
                ArrayList arrayList = (ArrayList) this.f;
                arrayList.clear();
                arrayList.add(new se5(7, true));
                arrayList.add(new se5(0, true));
                ue5 ue5Var = (ue5) this.h;
                if (ue5Var.R == 5) {
                    arrayList.add(new se5(6, true));
                    arrayList.add(new se5(5, md6.M0(2131750506, null)));
                } else {
                    arrayList.add(new se5(4, true));
                    arrayList.add(new se5(5, md6.M0(2131749097, null)));
                }
                if (ue5Var.V != null) {
                    arrayList.add(new se5(1, md6.M0(2131753914, null)));
                    arrayList.add(new se5(3, true));
                    arrayList.add(new se5(0, true));
                }
                if (ue5Var.M.size() > 0) {
                    arrayList.add(new se5(1, md6.G(ue5Var.M.size(), "Members", new Object[0])));
                    this.d = arrayList.size();
                    for (int i = 0; i < ue5Var.M.size(); i++) {
                        arrayList.add(new se5(2, true));
                    }
                }
                super.f();
                break;
            default:
                super.f();
                break;
        }
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        boolean z;
        byte b = this.c;
        Object obj = this.h;
        ww8 ww8Var = null;
        Object obj2 = this.f;
        switch (b) {
            case 0:
                di1 di1Var = (di1) z89Var.a;
                fwe.h(eve.X5, (ave) obj2, di1Var);
                boolean z2 = i == ((ei1) obj).e;
                di1Var.s = z2;
                di1Var.w.g(z2, true);
                di1Var.invalidate();
                vz0 vz0Var = rd7.w1(this.d).K3;
                if (vz0Var != null) {
                    ArrayList arrayList = (ArrayList) vz0Var.d;
                    if (i >= 0 && i < arrayList.size()) {
                        di1Var.a((hd7) arrayList.get(i));
                        break;
                    }
                }
                break;
            case 1:
                ArrayList arrayList2 = (ArrayList) obj2;
                ue5 ue5Var = (ue5) obj;
                int i2 = z89Var.f;
                View view = z89Var.a;
                switch (i2) {
                    case 1:
                        ((bh5) view).setText(((se5) arrayList2.get(i)).c);
                        break;
                    case 2:
                        xe5 xe5Var = (xe5) view;
                        xe5Var.d(ue5Var.getMessagesController().b2((Long) ue5Var.M.get(i - this.d)), null, null);
                        xe5Var.setDrawDivider(i != arrayList2.size() - 1);
                        break;
                    case 3:
                        ((tte) view).b(ue5Var.V, false);
                        break;
                    case 4:
                        wre wreVar = (wre) view;
                        int i3 = ue5Var.Y;
                        String M0 = i3 == 0 ? md6.M0(2131746971, null) : md6.c0(i3);
                        String M02 = md6.M0(2131753804, null);
                        z = ((e) ue5Var).fragmentBeginToShow;
                        wreVar.u(M02, M0, z, R.drawable.msg_autodelete, false);
                        break;
                    case 5:
                        ((mse) view).setText(((se5) arrayList2.get(i)).c);
                        break;
                    case 6:
                        wre wreVar2 = (wre) view;
                        wreVar2.n(R.drawable.msg_topics, md6.M0(2131752206, null), true);
                        wreVar2.getCheckBox().setAlpha(0.75f);
                        break;
                }
            default:
                ArrayList arrayList3 = (ArrayList) obj2;
                int i4 = z89Var.f;
                View view2 = z89Var.a;
                if (i4 == 17) {
                    if (view2 instanceof ww8) {
                        ww8Var = (ww8) view2;
                    }
                } else if (i4 == 18) {
                    if (view2 instanceof gga) {
                        ww8Var = ((gga) view2).b;
                    }
                }
                ww8 ww8Var2 = ww8Var;
                if (ww8Var2 != null) {
                    ww8Var2.v(arrayList3.get(i), null, null, null, false, false);
                    ww8Var2.P = i != arrayList3.size() - 1;
                    break;
                }
                break;
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        byte b = this.c;
        Context context = this.e;
        Object obj = this.h;
        switch (b) {
            case 0:
                return new k79(new di1((ei1) obj, (Activity) context));
            case 1:
                ue5 ue5Var = (ue5) obj;
                if (i == 0) {
                    view = new uba(context, (s98) null);
                } else if (i == 1) {
                    bh5 bh5Var = new bh5(context);
                    bh5Var.setHeight(46);
                    view = bh5Var;
                } else if (i == 2) {
                    view = new xe5(context, 0, 3, false);
                } else if (i == 4) {
                    view = new wre(context);
                } else if (i == 5) {
                    view = new mse(context);
                } else if (i == 6) {
                    view = new wre(23, ue5Var.getResourceProvider(), this.e, false, true);
                } else {
                    if (i == 7) {
                        pm.F2(ue5Var.s);
                        k79 k79Var = new k79(ue5Var.s);
                        k79Var.q(false);
                        return k79Var;
                    }
                    view = new tte(context);
                }
                return new k79(view);
            default:
                yga ygaVar = (yga) obj;
                if (i == 18) {
                    e eVar = ygaVar.k1;
                    view2 = new gga(eVar == null ? yhf.w0 : eVar.getCurrentAccount(), this.e, ygaVar.c1 > 0, ygaVar.u1, new j1a(this, (byte) 19));
                } else {
                    ww8 ww8Var = new ww8(context, ygaVar.u1);
                    ww8Var.I0 = true;
                    view2 = ww8Var;
                }
                view2.setLayoutParams(new l89(-1, -2));
                return new k79(view2);
        }
    }

    public ci1(ei1 ei1Var, Activity activity, ave aveVar, int i) {
        this.c = (byte) 0;
        this.h = ei1Var;
        this.e = activity;
        this.f = aveVar;
        this.d = i;
    }

    public ci1(ue5 ue5Var, Context context) {
        this.c = (byte) 1;
        this.h = ue5Var;
        this.f = new ArrayList();
        this.e = context;
    }
}
