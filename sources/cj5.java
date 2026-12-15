// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class cj5 extends zf9 {
    public final Context c;
    public int d;
    public final ArrayList e = new ArrayList();
    public final /* synthetic */ ej5 f;

    public cj5(ej5 ej5Var, Context context) {
        this.f = ej5Var;
        this.c = context;
    }

    @Override // fg9
    public final void A(bh9 bh9Var) {
        if (bh9Var.f == 2) {
            ((hj5) bh9Var.a).a.getImageReceiver().c();
        }
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        int i = bh9Var.f;
        if (i == 3 || i == 4) {
            return true;
        }
        return i == 6 && this.f.P;
    }

    @Override // fg9
    public final int b() {
        return this.e.size();
    }

    @Override // fg9
    public final int d(int i) {
        return ((bj5) this.e.get(i)).a;
    }

    @Override // fg9
    public final void f() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        arrayList.add(new bj5(7, true));
        arrayList.add(new bj5(0, true));
        ej5 ej5Var = this.f;
        if (ej5Var.O == 5) {
            arrayList.add(new bj5(6, true));
            arrayList.add(new bj5(5, fi6.M0(2131750542, null)));
        } else {
            arrayList.add(new bj5(4, true));
            arrayList.add(new bj5(5, fi6.M0(2131749176, null)));
        }
        if (ej5Var.S != null) {
            arrayList.add(new bj5(1, fi6.M0(2131753946, null)));
            arrayList.add(new bj5(3, true));
            arrayList.add(new bj5(0, true));
        }
        if (ej5Var.J.size() > 0) {
            arrayList.add(new bj5(1, fi6.G(ej5Var.J.size(), "Members", new Object[0])));
            this.d = arrayList.size();
            for (int i = 0; i < ej5Var.J.size(); i++) {
                arrayList.add(new bj5(2, true));
            }
        }
        super.f();
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        boolean z;
        int i2 = bh9Var.f;
        View view = bh9Var.a;
        ArrayList arrayList = this.e;
        ej5 ej5Var = this.f;
        switch (i2) {
            case 1:
                ((tl5) view).setText(((bj5) arrayList.get(i)).c);
                break;
            case 2:
                hj5 hj5Var = (hj5) view;
                hj5Var.d(ej5Var.getMessagesController().X1((Long) ej5Var.J.get(i - this.d)), null, null);
                hj5Var.setDrawDivider(i != arrayList.size() - 1);
                break;
            case 3:
                ((nwb) view).b(ej5Var.S, false);
                break;
            case 4:
                pub pubVar = (pub) view;
                int i3 = ej5Var.V;
                String M0 = i3 == 0 ? fi6.M0(2131747081, null) : fi6.c0(i3);
                String M02 = fi6.M0(2131753836, null);
                z = ((e) ej5Var).fragmentBeginToShow;
                pubVar.u(M02, M0, z, R.drawable.msg_autodelete, false);
                break;
            case 5:
                ((fvb) view).setText(((bj5) arrayList.get(i)).c);
                break;
            case 6:
                pub pubVar2 = (pub) view;
                pubVar2.n(R.drawable.msg_topics, fi6.M0(2131752241, null), true);
                pubVar2.getCheckBox().setAlpha(0.75f);
                break;
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 0) {
            view = new wla(context, (ms9) null);
        } else if (i == 1) {
            tl5 tl5Var = new tl5(context);
            tl5Var.setHeight(46);
            view = tl5Var;
        } else if (i == 2) {
            view = new hj5(context, 0, 3, false);
        } else if (i == 4) {
            view = new pub(context);
        } else if (i != 5) {
            ej5 ej5Var = this.f;
            if (i == 6) {
                view = new pub(23, ej5Var.getResourceProvider(), this.c, false, true);
            } else {
                if (i == 7) {
                    bm.E2(ej5Var.s);
                    kf9 kf9Var = new kf9(ej5Var.s);
                    kf9Var.q(false);
                    return kf9Var;
                }
                view = new nwb(context);
            }
        } else {
            view = new fvb(context);
        }
        return new kf9(view);
    }
}
