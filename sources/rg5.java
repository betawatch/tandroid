// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class rg5 extends lc9 {
    public final Context c;
    public int d;
    public final ArrayList e = new ArrayList();
    public final /* synthetic */ tg5 f;

    public rg5(tg5 tg5Var, Context context) {
        this.f = tg5Var;
        this.c = context;
    }

    @Override // sc9
    public final void A(pd9 pd9Var) {
        if (pd9Var.f == 2) {
            ((wg5) pd9Var.a).a.getImageReceiver().c();
        }
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        if (i == 3 || i == 4) {
            return true;
        }
        return i == 6 && this.f.R;
    }

    @Override // sc9
    public final int b() {
        return this.e.size();
    }

    @Override // sc9
    public final int d(int i) {
        return ((qg5) this.e.get(i)).a;
    }

    @Override // sc9
    public final void f() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        arrayList.add(new qg5(0, true));
        tg5 tg5Var = this.f;
        if (tg5Var.Q == 5) {
            arrayList.add(new qg5(6, true));
            arrayList.add(new qg5(qf6.M0(2131750540, null)));
        } else {
            arrayList.add(new qg5(4, true));
            arrayList.add(new qg5(qf6.M0(2131749201, null)));
        }
        if (tg5Var.U != null) {
            arrayList.add(new qg5(1, true));
            arrayList.add(new qg5(3, true));
            arrayList.add(new qg5(0, true));
        }
        if (tg5Var.L.size() > 0) {
            arrayList.add(new qg5(1, true));
            this.d = arrayList.size();
            for (int i = 0; i < tg5Var.L.size(); i++) {
                arrayList.add(new qg5(2, true));
            }
            arrayList.add(new qg5(7, true));
        }
        super.f();
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        boolean z;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        ArrayList arrayList = this.e;
        tg5 tg5Var = this.f;
        switch (i2) {
            case 1:
                hj5 hj5Var = (hj5) view;
                if (tg5Var.U != null && i == 1) {
                    hj5Var.setText(qf6.M0(2131753946, null));
                    break;
                } else {
                    hj5Var.setText(qf6.G(tg5Var.L.size(), "Members", new Object[0]));
                    break;
                }
            case 2:
                wg5 wg5Var = (wg5) view;
                wg5Var.d(tg5Var.getMessagesController().X1((Long) tg5Var.L.get(i - this.d)), null, null);
                wg5Var.setDrawDivider(i != arrayList.size() - 1);
                break;
            case 3:
                ((osb) view).b(tg5Var.U, false);
                break;
            case 4:
                qqb qqbVar = (qqb) view;
                int i3 = tg5Var.X;
                String M0 = i3 == 0 ? qf6.M0(2131747153, null) : qf6.c0(i3);
                String M02 = qf6.M0(2131753835, null);
                z = ((e) tg5Var).fragmentBeginToShow;
                qqbVar.u(M02, M0, z, R.drawable.msg_autodelete, false);
                break;
            case 5:
                ((grb) view).setText(((qg5) arrayList.get(i)).c);
                break;
            case 6:
                qqb qqbVar2 = (qqb) view;
                qqbVar2.n(R.drawable.msg_topics, qf6.M0(2131752239, null), true);
                qqbVar2.getCheckBox().setAlpha(0.75f);
                break;
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 0) {
            view = new fia(context, (ep9) null);
        } else if (i == 1) {
            hj5 hj5Var = new hj5(context);
            hj5Var.setHeight(46);
            view = hj5Var;
        } else if (i == 2) {
            view = new wg5(context, 0, 3, false);
        } else if (i == 4) {
            view = new qqb(context);
        } else if (i == 5) {
            view = new grb(context);
        } else if (i == 6) {
            view = new qqb(23, this.f.getResourceProvider(), context, false, true);
        } else if (i != 7) {
            view = new osb(context);
        } else {
            View view2 = new View(context);
            view2.setTag(-33024);
            view = view2;
        }
        return new wb9(view);
    }
}
