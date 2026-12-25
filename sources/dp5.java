// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class dp5 extends tn9 {
    public final Context c;
    public int d;
    public final ArrayList e = new ArrayList();
    public final /* synthetic */ fp5 f;

    public dp5(fp5 fp5Var, Context context) {
        this.f = fp5Var;
        this.c = context;
    }

    @Override // zn9
    public final void A(vo9 vo9Var) {
        if (vo9Var.f == 2) {
            ((ip5) vo9Var.a).a.getImageReceiver().c();
        }
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
        if (i == 3 || i == 4) {
            return true;
        }
        return i == 6 && this.f.S;
    }

    @Override // zn9
    public final int b() {
        return this.e.size();
    }

    @Override // zn9
    public final int d(int i) {
        return ((cp5) this.e.get(i)).a;
    }

    @Override // zn9
    public final void f() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        arrayList.add(new cp5(7, true));
        arrayList.add(new cp5(0, true));
        fp5 fp5Var = this.f;
        if (fp5Var.R == 5) {
            arrayList.add(new cp5(6, true));
            arrayList.add(new cp5(5, uo6.M0(2131750506, null)));
        } else {
            arrayList.add(new cp5(4, true));
            arrayList.add(new cp5(5, uo6.M0(2131749097, null)));
        }
        if (fp5Var.V != null) {
            arrayList.add(new cp5(1, uo6.M0(2131753914, null)));
            arrayList.add(new cp5(3, true));
            arrayList.add(new cp5(0, true));
        }
        if (fp5Var.M.size() > 0) {
            arrayList.add(new cp5(1, uo6.G(fp5Var.M.size(), "Members", new Object[0])));
            this.d = arrayList.size();
            for (int i = 0; i < fp5Var.M.size(); i++) {
                arrayList.add(new cp5(2, true));
            }
        }
        super.f();
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        boolean z;
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        ArrayList arrayList = this.e;
        fp5 fp5Var = this.f;
        switch (i2) {
            case 1:
                ((tr5) view).setText(((cp5) arrayList.get(i)).c);
                break;
            case 2:
                ip5 ip5Var = (ip5) view;
                ip5Var.d(fp5Var.getMessagesController().b2((Long) fp5Var.M.get(i - this.d)), null, null);
                ip5Var.setDrawDivider(i != arrayList.size() - 1);
                break;
            case 3:
                ((u5c) view).b(fp5Var.V, false);
                break;
            case 4:
                w3c w3cVar = (w3c) view;
                int i3 = fp5Var.Y;
                String M0 = i3 == 0 ? uo6.M0(2131747004, null) : uo6.c0(i3);
                String M02 = uo6.M0(2131753804, null);
                z = ((e) fp5Var).fragmentBeginToShow;
                w3cVar.u(M02, M0, z, R.drawable.msg_autodelete, false);
                break;
            case 5:
                ((m4c) view).setText(((cp5) arrayList.get(i)).c);
                break;
            case 6:
                w3c w3cVar2 = (w3c) view;
                w3cVar2.n(R.drawable.msg_topics, uo6.M0(2131752206, null), true);
                w3cVar2.getCheckBox().setAlpha(0.75f);
                break;
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 0) {
            view = new qua(context, (hd9) null);
        } else if (i == 1) {
            tr5 tr5Var = new tr5(context);
            tr5Var.setHeight(46);
            view = tr5Var;
        } else if (i == 2) {
            view = new ip5(context, 0, 3, false);
        } else if (i == 4) {
            view = new w3c(context);
        } else if (i != 5) {
            fp5 fp5Var = this.f;
            if (i == 6) {
                view = new w3c(23, fp5Var.getResourceProvider(), this.c, false, true);
            } else {
                if (i == 7) {
                    cn.F2(fp5Var.s);
                    en9 en9Var = new en9(fp5Var.s);
                    en9Var.q(false);
                    return en9Var;
                }
                view = new u5c(context);
            }
        } else {
            view = new m4c(context);
        }
        return new en9(view);
    }
}
