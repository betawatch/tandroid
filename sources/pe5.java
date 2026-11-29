// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class pe5 extends t99 {
    public final Context c;
    public int d;
    public final ArrayList e = new ArrayList();
    public final /* synthetic */ re5 f;

    public pe5(re5 re5Var, Context context) {
        this.f = re5Var;
        this.c = context;
    }

    @Override // aa9
    public final void A(xa9 xa9Var) {
        if (xa9Var.f == 2) {
            ((ue5) xa9Var.a).a.getImageReceiver().c();
        }
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
        if (i == 3 || i == 4) {
            return true;
        }
        return i == 6 && this.f.R;
    }

    @Override // aa9
    public final int b() {
        return this.e.size();
    }

    @Override // aa9
    public final int d(int i) {
        return ((oe5) this.e.get(i)).a;
    }

    @Override // aa9
    public final void f() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        arrayList.add(new oe5(0, true));
        re5 re5Var = this.f;
        if (re5Var.Q == 5) {
            arrayList.add(new oe5(6, true));
            arrayList.add(new oe5(nd6.M0(2131750516, null)));
        } else {
            arrayList.add(new oe5(4, true));
            arrayList.add(new oe5(nd6.M0(2131749177, null)));
        }
        if (re5Var.U != null) {
            arrayList.add(new oe5(1, true));
            arrayList.add(new oe5(3, true));
            arrayList.add(new oe5(0, true));
        }
        if (re5Var.L.size() > 0) {
            arrayList.add(new oe5(1, true));
            this.d = arrayList.size();
            for (int i = 0; i < re5Var.L.size(); i++) {
                arrayList.add(new oe5(2, true));
            }
            arrayList.add(new oe5(7, true));
        }
        super.f();
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        boolean z;
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        ArrayList arrayList = this.e;
        re5 re5Var = this.f;
        switch (i2) {
            case 1:
                fh5 fh5Var = (fh5) view;
                if (re5Var.U != null && i == 1) {
                    fh5Var.setText(nd6.M0(2131753922, null));
                    break;
                } else {
                    fh5Var.setText(nd6.G(re5Var.L.size(), "Members", new Object[0]));
                    break;
                }
            case 2:
                ue5 ue5Var = (ue5) view;
                ue5Var.d(re5Var.getMessagesController().Y1((Long) re5Var.L.get(i - this.d)), null, null);
                ue5Var.setDrawDivider(i != arrayList.size() - 1);
                break;
            case 3:
                ((rpb) view).b(re5Var.U, false);
                break;
            case 4:
                tnb tnbVar = (tnb) view;
                int i3 = re5Var.X;
                String M0 = i3 == 0 ? nd6.M0(2131747134, null) : nd6.c0(i3);
                String M02 = nd6.M0(2131753811, null);
                z = ((e) re5Var).fragmentBeginToShow;
                tnbVar.u(M02, M0, z, R.drawable.msg_autodelete, false);
                break;
            case 5:
                ((job) view).setText(((oe5) arrayList.get(i)).c);
                break;
            case 6:
                tnb tnbVar2 = (tnb) view;
                tnbVar2.n(R.drawable.msg_topics, nd6.M0(2131752215, null), true);
                tnbVar2.getCheckBox().setAlpha(0.75f);
                break;
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 0) {
            view = new kfa(context, (mk9) null);
        } else if (i == 1) {
            fh5 fh5Var = new fh5(context);
            fh5Var.setHeight(46);
            view = fh5Var;
        } else if (i == 2) {
            view = new ue5(context, 0, 3, false);
        } else if (i == 4) {
            view = new tnb(context);
        } else if (i == 5) {
            view = new job(context);
        } else if (i == 6) {
            view = new tnb(23, this.f.getResourceProvider(), context, false, true);
        } else if (i != 7) {
            view = new rpb(context);
        } else {
            View view2 = new View(context);
            view2.setTag(-33024);
            view = view2;
        }
        return new e99(view);
    }
}
