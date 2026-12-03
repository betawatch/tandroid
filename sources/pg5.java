// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class pg5 extends kc9 {
    public final Context c;
    public int d;
    public final ArrayList e = new ArrayList();
    public final /* synthetic */ rg5 f;

    public pg5(rg5 rg5Var, Context context) {
        this.f = rg5Var;
        this.c = context;
    }

    @Override // rc9
    public final void A(od9 od9Var) {
        if (od9Var.f == 2) {
            ((ug5) od9Var.a).a.getImageReceiver().c();
        }
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        int i = od9Var.f;
        if (i == 3 || i == 4) {
            return true;
        }
        return i == 6 && this.f.R;
    }

    @Override // rc9
    public final int b() {
        return this.e.size();
    }

    @Override // rc9
    public final int d(int i) {
        return ((og5) this.e.get(i)).a;
    }

    @Override // rc9
    public final void f() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        arrayList.add(new og5(0, true));
        rg5 rg5Var = this.f;
        if (rg5Var.Q == 5) {
            arrayList.add(new og5(6, true));
            arrayList.add(new og5(of6.M0(2131750540, null)));
        } else {
            arrayList.add(new og5(4, true));
            arrayList.add(new og5(of6.M0(2131749201, null)));
        }
        if (rg5Var.U != null) {
            arrayList.add(new og5(1, true));
            arrayList.add(new og5(3, true));
            arrayList.add(new og5(0, true));
        }
        if (rg5Var.L.size() > 0) {
            arrayList.add(new og5(1, true));
            this.d = arrayList.size();
            for (int i = 0; i < rg5Var.L.size(); i++) {
                arrayList.add(new og5(2, true));
            }
            arrayList.add(new og5(7, true));
        }
        super.f();
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        boolean z;
        int i2 = od9Var.f;
        View view = od9Var.a;
        ArrayList arrayList = this.e;
        rg5 rg5Var = this.f;
        switch (i2) {
            case 1:
                fj5 fj5Var = (fj5) view;
                if (rg5Var.U != null && i == 1) {
                    fj5Var.setText(of6.M0(2131753946, null));
                    break;
                } else {
                    fj5Var.setText(of6.G(rg5Var.L.size(), "Members", new Object[0]));
                    break;
                }
            case 2:
                ug5 ug5Var = (ug5) view;
                ug5Var.d(rg5Var.getMessagesController().X1((Long) rg5Var.L.get(i - this.d)), null, null);
                ug5Var.setDrawDivider(i != arrayList.size() - 1);
                break;
            case 3:
                ((nsb) view).b(rg5Var.U, false);
                break;
            case 4:
                pqb pqbVar = (pqb) view;
                int i3 = rg5Var.X;
                String M0 = i3 == 0 ? of6.M0(2131747153, null) : of6.c0(i3);
                String M02 = of6.M0(2131753835, null);
                z = ((e) rg5Var).fragmentBeginToShow;
                pqbVar.u(M02, M0, z, R.drawable.msg_autodelete, false);
                break;
            case 5:
                ((frb) view).setText(((og5) arrayList.get(i)).c);
                break;
            case 6:
                pqb pqbVar2 = (pqb) view;
                pqbVar2.n(R.drawable.msg_topics, of6.M0(2131752239, null), true);
                pqbVar2.getCheckBox().setAlpha(0.75f);
                break;
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 0) {
            view = new eia(context, (cn9) null);
        } else if (i == 1) {
            fj5 fj5Var = new fj5(context);
            fj5Var.setHeight(46);
            view = fj5Var;
        } else if (i == 2) {
            view = new ug5(context, 0, 3, false);
        } else if (i == 4) {
            view = new pqb(context);
        } else if (i == 5) {
            view = new frb(context);
        } else if (i == 6) {
            view = new pqb(23, this.f.getResourceProvider(), context, false, true);
        } else if (i != 7) {
            view = new nsb(context);
        } else {
            View view2 = new View(context);
            view2.setTag(-33024);
            view = view2;
        }
        return new vb9(view);
    }
}
