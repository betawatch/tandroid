// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class fj5 extends dg9 {
    public final Context c;
    public int d;
    public final ArrayList e = new ArrayList();
    public final /* synthetic */ hj5 f;

    public fj5(hj5 hj5Var, Context context) {
        this.f = hj5Var;
        this.c = context;
    }

    @Override // jg9
    public final void A(fh9 fh9Var) {
        if (fh9Var.f == 2) {
            ((kj5) fh9Var.a).a.getImageReceiver().c();
        }
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        int i = fh9Var.f;
        if (i == 3 || i == 4) {
            return true;
        }
        return i == 6 && this.f.P;
    }

    @Override // jg9
    public final int b() {
        return this.e.size();
    }

    @Override // jg9
    public final int d(int i) {
        return ((ej5) this.e.get(i)).a;
    }

    @Override // jg9
    public final void f() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        arrayList.add(new ej5(7, true));
        arrayList.add(new ej5(0, true));
        hj5 hj5Var = this.f;
        if (hj5Var.O == 5) {
            arrayList.add(new ej5(6, true));
            arrayList.add(new ej5(5, ii6.M0(2131750542, null)));
        } else {
            arrayList.add(new ej5(4, true));
            arrayList.add(new ej5(5, ii6.M0(2131749176, null)));
        }
        if (hj5Var.S != null) {
            arrayList.add(new ej5(1, ii6.M0(2131753946, null)));
            arrayList.add(new ej5(3, true));
            arrayList.add(new ej5(0, true));
        }
        if (hj5Var.J.size() > 0) {
            arrayList.add(new ej5(1, ii6.G(hj5Var.J.size(), "Members", new Object[0])));
            this.d = arrayList.size();
            for (int i = 0; i < hj5Var.J.size(); i++) {
                arrayList.add(new ej5(2, true));
            }
        }
        super.f();
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        boolean z;
        int i2 = fh9Var.f;
        View view = fh9Var.a;
        ArrayList arrayList = this.e;
        hj5 hj5Var = this.f;
        switch (i2) {
            case 1:
                ((wl5) view).setText(((ej5) arrayList.get(i)).c);
                break;
            case 2:
                kj5 kj5Var = (kj5) view;
                kj5Var.d(hj5Var.getMessagesController().X1((Long) hj5Var.J.get(i - this.d)), null, null);
                kj5Var.setDrawDivider(i != arrayList.size() - 1);
                break;
            case 3:
                ((wwb) view).b(hj5Var.S, false);
                break;
            case 4:
                yub yubVar = (yub) view;
                int i3 = hj5Var.V;
                String M0 = i3 == 0 ? ii6.M0(2131747081, null) : ii6.c0(i3);
                String M02 = ii6.M0(2131753836, null);
                z = ((e) hj5Var).fragmentBeginToShow;
                yubVar.u(M02, M0, z, R.drawable.msg_autodelete, false);
                break;
            case 5:
                ((ovb) view).setText(((ej5) arrayList.get(i)).c);
                break;
            case 6:
                yub yubVar2 = (yub) view;
                yubVar2.n(R.drawable.msg_topics, ii6.M0(2131752241, null), true);
                yubVar2.getCheckBox().setAlpha(0.75f);
                break;
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 0) {
            view = new ama(context, (qs9) null);
        } else if (i == 1) {
            wl5 wl5Var = new wl5(context);
            wl5Var.setHeight(46);
            view = wl5Var;
        } else if (i == 2) {
            view = new kj5(context, 0, 3, false);
        } else if (i == 4) {
            view = new yub(context);
        } else if (i != 5) {
            hj5 hj5Var = this.f;
            if (i == 6) {
                view = new yub(23, hj5Var.getResourceProvider(), this.c, false, true);
            } else {
                if (i == 7) {
                    bm.E2(hj5Var.s);
                    of9 of9Var = new of9(hj5Var.s);
                    of9Var.q(false);
                    return of9Var;
                }
                view = new wwb(context);
            }
        } else {
            view = new ovb(context);
        }
        return new of9(view);
    }
}
