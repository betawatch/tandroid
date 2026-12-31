// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ji1 extends qb9 {
    public final /* synthetic */ byte c;
    public int d;
    public final Context e;
    public final Object f;
    public final /* synthetic */ Object h;

    public ji1(qg5 qg5Var, Context context) {
        this.c = (byte) 1;
        this.h = qg5Var;
        this.f = new ArrayList();
        this.e = context;
    }

    @Override // vb9
    public final void A(rc9 rc9Var) {
        switch (this.c) {
            case 1:
                if (rc9Var.f == 2) {
                    ((tg5) rc9Var.a).a.getImageReceiver().c();
                    break;
                }
                break;
        }
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        switch (this.c) {
            case 0:
                break;
            default:
                int i = rc9Var.f;
                if (i != 3 && i != 4) {
                    if (i != 6 || !((qg5) this.h).S) {
                    }
                }
                break;
        }
        return true;
    }

    @Override // vb9
    public final int b() {
        switch (this.c) {
            case 0:
                a01 a01Var = gg7.w1(this.d).K3;
                if (a01Var == null) {
                    return 0;
                }
                return ((ArrayList) a01Var.d).size();
            default:
                return ((ArrayList) this.f).size();
        }
    }

    @Override // vb9
    public final int d(int i) {
        switch (this.c) {
            case 1:
                return ((og5) ((ArrayList) this.f).get(i)).a;
            default:
                return super.d(i);
        }
    }

    @Override // vb9
    public final void f() {
        switch (this.c) {
            case 1:
                ArrayList arrayList = (ArrayList) this.f;
                arrayList.clear();
                arrayList.add(new og5(7, true));
                arrayList.add(new og5(0, true));
                qg5 qg5Var = (qg5) this.h;
                if (qg5Var.R == 5) {
                    arrayList.add(new og5(6, true));
                    arrayList.add(new og5(5, rf6.M0(2131750506, null)));
                } else {
                    arrayList.add(new og5(4, true));
                    arrayList.add(new og5(5, rf6.M0(2131749097, null)));
                }
                if (qg5Var.V != null) {
                    arrayList.add(new og5(1, rf6.M0(2131753914, null)));
                    arrayList.add(new og5(3, true));
                    arrayList.add(new og5(0, true));
                }
                if (qg5Var.M.size() > 0) {
                    arrayList.add(new og5(1, rf6.G(qg5Var.M.size(), "Members", new Object[0])));
                    this.d = arrayList.size();
                    for (int i = 0; i < qg5Var.M.size(); i++) {
                        arrayList.add(new og5(2, true));
                    }
                }
                super.f();
                break;
            default:
                super.f();
                break;
        }
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        boolean z;
        byte b = this.c;
        Object obj = this.h;
        Object obj2 = this.f;
        switch (b) {
            case 0:
                ki1 ki1Var = (ki1) rc9Var.a;
                bwe.h(ave.X5, (wue) obj2, ki1Var);
                boolean z2 = i == ((li1) obj).e;
                ki1Var.s = z2;
                ki1Var.w.g(z2, true);
                ki1Var.invalidate();
                a01 a01Var = gg7.w1(this.d).K3;
                if (a01Var != null) {
                    ArrayList arrayList = (ArrayList) a01Var.d;
                    if (i >= 0 && i < arrayList.size()) {
                        ki1Var.a((wf7) arrayList.get(i));
                        break;
                    }
                }
                break;
            default:
                ArrayList arrayList2 = (ArrayList) obj2;
                qg5 qg5Var = (qg5) obj;
                int i2 = rc9Var.f;
                View view = rc9Var.a;
                switch (i2) {
                    case 1:
                        ((xi5) view).setText(((og5) arrayList2.get(i)).c);
                        break;
                    case 2:
                        tg5 tg5Var = (tg5) view;
                        tg5Var.d(qg5Var.getMessagesController().b2((Long) qg5Var.M.get(i - this.d)), null, null);
                        tg5Var.setDrawDivider(i != arrayList2.size() - 1);
                        break;
                    case 3:
                        ((pte) view).b(qg5Var.V, false);
                        break;
                    case 4:
                        rre rreVar = (rre) view;
                        int i3 = qg5Var.Y;
                        String M0 = i3 == 0 ? rf6.M0(2131746971, null) : rf6.c0(i3);
                        String M02 = rf6.M0(2131753804, null);
                        z = ((e) qg5Var).fragmentBeginToShow;
                        rreVar.u(M02, M0, z, R.drawable.msg_autodelete, false);
                        break;
                    case 5:
                        ((hse) view).setText(((og5) arrayList2.get(i)).c);
                        break;
                    case 6:
                        rre rreVar2 = (rre) view;
                        rreVar2.n(R.drawable.msg_topics, rf6.M0(2131752206, null), true);
                        rreVar2.getCheckBox().setAlpha(0.75f);
                        break;
                }
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        View view;
        byte b = this.c;
        Context context = this.e;
        Object obj = this.h;
        switch (b) {
            case 0:
                return new bb9(new ki1((li1) obj, (Activity) context));
            default:
                qg5 qg5Var = (qg5) obj;
                if (i == 0) {
                    view = new iga(context, (dd8) null);
                } else if (i == 1) {
                    xi5 xi5Var = new xi5(context);
                    xi5Var.setHeight(46);
                    view = xi5Var;
                } else if (i == 2) {
                    view = new tg5(context, 0, 3, false);
                } else if (i == 4) {
                    view = new rre(context);
                } else if (i == 5) {
                    view = new hse(context);
                } else if (i == 6) {
                    view = new rre(23, qg5Var.getResourceProvider(), this.e, false, true);
                } else {
                    if (i == 7) {
                        pm.F2(qg5Var.s);
                        bb9 bb9Var = new bb9(qg5Var.s);
                        bb9Var.q(false);
                        return bb9Var;
                    }
                    view = new pte(context);
                }
                return new bb9(view);
        }
    }

    public ji1(li1 li1Var, Activity activity, wue wueVar, int i) {
        this.c = (byte) 0;
        this.h = li1Var;
        this.e = activity;
        this.f = wueVar;
        this.d = i;
    }
}
