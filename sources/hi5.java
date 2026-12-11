// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class hi5 extends xe9 {
    public final Context c;
    public int d;
    public final ArrayList e = new ArrayList();
    public final /* synthetic */ ji5 f;

    public hi5(ji5 ji5Var, Context context) {
        this.f = ji5Var;
        this.c = context;
    }

    @Override // df9
    public final void A(zf9 zf9Var) {
        if (zf9Var.f == 2) {
            ((mi5) zf9Var.a).a.getImageReceiver().c();
        }
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
        if (i == 3 || i == 4) {
            return true;
        }
        return i == 6 && this.f.P;
    }

    @Override // df9
    public final int b() {
        return this.e.size();
    }

    @Override // df9
    public final int d(int i) {
        return ((gi5) this.e.get(i)).a;
    }

    @Override // df9
    public final void f() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        arrayList.add(new gi5(7, true));
        arrayList.add(new gi5(0, true));
        ji5 ji5Var = this.f;
        if (ji5Var.O == 5) {
            arrayList.add(new gi5(6, true));
            arrayList.add(new gi5(5, jh6.M0(2131750542, null)));
        } else {
            arrayList.add(new gi5(4, true));
            arrayList.add(new gi5(5, jh6.M0(2131749185, null)));
        }
        if (ji5Var.S != null) {
            arrayList.add(new gi5(1, jh6.M0(2131753946, null)));
            arrayList.add(new gi5(3, true));
            arrayList.add(new gi5(0, true));
        }
        if (ji5Var.J.size() > 0) {
            arrayList.add(new gi5(1, jh6.G(ji5Var.J.size(), "Members", new Object[0])));
            this.d = arrayList.size();
            for (int i = 0; i < ji5Var.J.size(); i++) {
                arrayList.add(new gi5(2, true));
            }
        }
        super.f();
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        boolean z;
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        ArrayList arrayList = this.e;
        ji5 ji5Var = this.f;
        switch (i2) {
            case 1:
                ((yk5) view).setText(((gi5) arrayList.get(i)).c);
                break;
            case 2:
                mi5 mi5Var = (mi5) view;
                mi5Var.d(ji5Var.getMessagesController().X1((Long) ji5Var.J.get(i - this.d)), null, null);
                mi5Var.setDrawDivider(i != arrayList.size() - 1);
                break;
            case 3:
                ((avb) view).b(ji5Var.S, false);
                break;
            case 4:
                btb btbVar = (btb) view;
                int i3 = ji5Var.V;
                String M0 = i3 == 0 ? jh6.M0(2131747097, null) : jh6.c0(i3);
                String M02 = jh6.M0(2131753836, null);
                z = ((e) ji5Var).fragmentBeginToShow;
                btbVar.u(M02, M0, z, R.drawable.msg_autodelete, false);
                break;
            case 5:
                ((rtb) view).setText(((gi5) arrayList.get(i)).c);
                break;
            case 6:
                btb btbVar2 = (btb) view;
                btbVar2.n(R.drawable.msg_topics, jh6.M0(2131752241, null), true);
                btbVar2.getCheckBox().setAlpha(0.75f);
                break;
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 0) {
            view = new mka(context, (gp9) null);
        } else if (i == 1) {
            yk5 yk5Var = new yk5(context);
            yk5Var.setHeight(46);
            view = yk5Var;
        } else if (i == 2) {
            view = new mi5(context, 0, 3, false);
        } else if (i == 4) {
            view = new btb(context);
        } else if (i != 5) {
            ji5 ji5Var = this.f;
            if (i == 6) {
                view = new btb(23, ji5Var.getResourceProvider(), this.c, false, true);
            } else {
                if (i == 7) {
                    am.E2(ji5Var.s);
                    ie9 ie9Var = new ie9(ji5Var.s);
                    ie9Var.q(false);
                    return ie9Var;
                }
                view = new avb(context);
            }
        } else {
            view = new rtb(context);
        }
        return new ie9(view);
    }
}
