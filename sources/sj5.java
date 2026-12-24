// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class sj5 extends ai9 {
    public final Context c;
    public int d;
    public final ArrayList e = new ArrayList();
    public final /* synthetic */ uj5 f;

    public sj5(uj5 uj5Var, Context context) {
        this.f = uj5Var;
        this.c = context;
    }

    @Override // gi9
    public final void A(cj9 cj9Var) {
        if (cj9Var.f == 2) {
            ((xj5) cj9Var.a).a.getImageReceiver().c();
        }
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
        if (i == 3 || i == 4) {
            return true;
        }
        return i == 6 && this.f.P;
    }

    @Override // gi9
    public final int b() {
        return this.e.size();
    }

    @Override // gi9
    public final int d(int i) {
        return ((rj5) this.e.get(i)).a;
    }

    @Override // gi9
    public final void f() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        arrayList.add(new rj5(7, true));
        arrayList.add(new rj5(0, true));
        uj5 uj5Var = this.f;
        if (uj5Var.O == 5) {
            arrayList.add(new rj5(6, true));
            arrayList.add(new rj5(5, wi6.M0(2131750539, null)));
        } else {
            arrayList.add(new rj5(4, true));
            arrayList.add(new rj5(5, wi6.M0(2131749127, null)));
        }
        if (uj5Var.S != null) {
            arrayList.add(new rj5(1, wi6.M0(2131753946, null)));
            arrayList.add(new rj5(3, true));
            arrayList.add(new rj5(0, true));
        }
        if (uj5Var.J.size() > 0) {
            arrayList.add(new rj5(1, wi6.G(uj5Var.J.size(), "Members", new Object[0])));
            this.d = arrayList.size();
            for (int i = 0; i < uj5Var.J.size(); i++) {
                arrayList.add(new rj5(2, true));
            }
        }
        super.f();
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        boolean z;
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        ArrayList arrayList = this.e;
        uj5 uj5Var = this.f;
        switch (i2) {
            case 1:
                ((jm5) view).setText(((rj5) arrayList.get(i)).c);
                break;
            case 2:
                xj5 xj5Var = (xj5) view;
                xj5Var.d(uj5Var.getMessagesController().Z1((Long) uj5Var.J.get(i - this.d)), null, null);
                xj5Var.setDrawDivider(i != arrayList.size() - 1);
                break;
            case 3:
                ((fzb) view).b(uj5Var.S, false);
                break;
            case 4:
                gxb gxbVar = (gxb) view;
                int i3 = uj5Var.V;
                String M0 = i3 == 0 ? wi6.M0(2131747032, null) : wi6.c0(i3);
                String M02 = wi6.M0(2131753836, null);
                z = ((e) uj5Var).fragmentBeginToShow;
                gxbVar.u(M02, M0, z, R.drawable.msg_autodelete, false);
                break;
            case 5:
                ((wxb) view).setText(((rj5) arrayList.get(i)).c);
                break;
            case 6:
                gxb gxbVar2 = (gxb) view;
                gxbVar2.n(R.drawable.msg_topics, wi6.M0(2131752238, null), true);
                gxbVar2.getCheckBox().setAlpha(0.75f);
                break;
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 0) {
            view = new aoa(context, (nu9) null);
        } else if (i == 1) {
            jm5 jm5Var = new jm5(context);
            jm5Var.setHeight(46);
            view = jm5Var;
        } else if (i == 2) {
            view = new xj5(context, 0, 3, false);
        } else if (i == 4) {
            view = new gxb(context);
        } else if (i != 5) {
            uj5 uj5Var = this.f;
            if (i == 6) {
                view = new gxb(23, uj5Var.getResourceProvider(), this.c, false, true);
            } else {
                if (i == 7) {
                    bm.F2(uj5Var.s);
                    lh9 lh9Var = new lh9(uj5Var.s);
                    lh9Var.q(false);
                    return lh9Var;
                }
                view = new fzb(context);
            }
        } else {
            view = new wxb(context);
        }
        return new lh9(view);
    }
}
