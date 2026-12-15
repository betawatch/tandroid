// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class hj5 extends fg9 {
    public final Context c;
    public int d;
    public final ArrayList e = new ArrayList();
    public final /* synthetic */ jj5 f;

    public hj5(jj5 jj5Var, Context context) {
        this.f = jj5Var;
        this.c = context;
    }

    @Override // lg9
    public final void A(hh9 hh9Var) {
        if (hh9Var.f == 2) {
            ((mj5) hh9Var.a).a.getImageReceiver().c();
        }
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        int i = hh9Var.f;
        if (i == 3 || i == 4) {
            return true;
        }
        return i == 6 && this.f.P;
    }

    @Override // lg9
    public final int b() {
        return this.e.size();
    }

    @Override // lg9
    public final int d(int i) {
        return ((gj5) this.e.get(i)).a;
    }

    @Override // lg9
    public final void f() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        arrayList.add(new gj5(7, true));
        arrayList.add(new gj5(0, true));
        jj5 jj5Var = this.f;
        if (jj5Var.O == 5) {
            arrayList.add(new gj5(6, true));
            arrayList.add(new gj5(5, ki6.M0(2131750542, null)));
        } else {
            arrayList.add(new gj5(4, true));
            arrayList.add(new gj5(5, ki6.M0(2131749176, null)));
        }
        if (jj5Var.S != null) {
            arrayList.add(new gj5(1, ki6.M0(2131753946, null)));
            arrayList.add(new gj5(3, true));
            arrayList.add(new gj5(0, true));
        }
        if (jj5Var.J.size() > 0) {
            arrayList.add(new gj5(1, ki6.G(jj5Var.J.size(), "Members", new Object[0])));
            this.d = arrayList.size();
            for (int i = 0; i < jj5Var.J.size(); i++) {
                arrayList.add(new gj5(2, true));
            }
        }
        super.f();
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        boolean z;
        int i2 = hh9Var.f;
        View view = hh9Var.a;
        ArrayList arrayList = this.e;
        jj5 jj5Var = this.f;
        switch (i2) {
            case 1:
                ((yl5) view).setText(((gj5) arrayList.get(i)).c);
                break;
            case 2:
                mj5 mj5Var = (mj5) view;
                mj5Var.d(jj5Var.getMessagesController().X1((Long) jj5Var.J.get(i - this.d)), null, null);
                mj5Var.setDrawDivider(i != arrayList.size() - 1);
                break;
            case 3:
                ((ywb) view).b(jj5Var.S, false);
                break;
            case 4:
                avb avbVar = (avb) view;
                int i3 = jj5Var.V;
                String M0 = i3 == 0 ? ki6.M0(2131747081, null) : ki6.c0(i3);
                String M02 = ki6.M0(2131753836, null);
                z = ((e) jj5Var).fragmentBeginToShow;
                avbVar.u(M02, M0, z, R.drawable.msg_autodelete, false);
                break;
            case 5:
                ((qvb) view).setText(((gj5) arrayList.get(i)).c);
                break;
            case 6:
                avb avbVar2 = (avb) view;
                avbVar2.n(R.drawable.msg_topics, ki6.M0(2131752241, null), true);
                avbVar2.getCheckBox().setAlpha(0.75f);
                break;
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 0) {
            view = new cma(context, (ss9) null);
        } else if (i == 1) {
            yl5 yl5Var = new yl5(context);
            yl5Var.setHeight(46);
            view = yl5Var;
        } else if (i == 2) {
            view = new mj5(context, 0, 3, false);
        } else if (i == 4) {
            view = new avb(context);
        } else if (i != 5) {
            jj5 jj5Var = this.f;
            if (i == 6) {
                view = new avb(23, jj5Var.getResourceProvider(), this.c, false, true);
            } else {
                if (i == 7) {
                    bm.E2(jj5Var.s);
                    qf9 qf9Var = new qf9(jj5Var.s);
                    qf9Var.q(false);
                    return qf9Var;
                }
                view = new ywb(context);
            }
        } else {
            view = new qvb(context);
        }
        return new qf9(view);
    }
}
