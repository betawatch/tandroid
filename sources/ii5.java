// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ii5 extends gf9 {
    public final Context c;
    public int d;
    public final ArrayList e = new ArrayList();
    public final /* synthetic */ ki5 f;

    public ii5(ki5 ki5Var, Context context) {
        this.f = ki5Var;
        this.c = context;
    }

    @Override // mf9
    public final void A(ig9 ig9Var) {
        if (ig9Var.f == 2) {
            ((ni5) ig9Var.a).a.getImageReceiver().c();
        }
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
        if (i == 3 || i == 4) {
            return true;
        }
        return i == 6 && this.f.R;
    }

    @Override // mf9
    public final int b() {
        return this.e.size();
    }

    @Override // mf9
    public final int d(int i) {
        return ((hi5) this.e.get(i)).a;
    }

    @Override // mf9
    public final void f() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        arrayList.add(new hi5(0, true));
        ki5 ki5Var = this.f;
        if (ki5Var.Q == 5) {
            arrayList.add(new hi5(6, true));
            arrayList.add(new hi5(kh6.M0(2131750541, null)));
        } else {
            arrayList.add(new hi5(4, true));
            arrayList.add(new hi5(kh6.M0(2131749193, null)));
        }
        if (ki5Var.U != null) {
            arrayList.add(new hi5(1, true));
            arrayList.add(new hi5(3, true));
            arrayList.add(new hi5(0, true));
        }
        if (ki5Var.L.size() > 0) {
            arrayList.add(new hi5(1, true));
            this.d = arrayList.size();
            for (int i = 0; i < ki5Var.L.size(); i++) {
                arrayList.add(new hi5(2, true));
            }
            arrayList.add(new hi5(7, true));
        }
        super.f();
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        boolean z;
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        ArrayList arrayList = this.e;
        ki5 ki5Var = this.f;
        switch (i2) {
            case 1:
                zk5 zk5Var = (zk5) view;
                if (ki5Var.U != null && i == 1) {
                    zk5Var.setText(kh6.M0(2131753946, null));
                    break;
                } else {
                    zk5Var.setText(kh6.G(ki5Var.L.size(), "Members", new Object[0]));
                    break;
                }
            case 2:
                ni5 ni5Var = (ni5) view;
                ni5Var.d(ki5Var.getMessagesController().X1((Long) ki5Var.L.get(i - this.d)), null, null);
                ni5Var.setDrawDivider(i != arrayList.size() - 1);
                break;
            case 3:
                ((evb) view).b(ki5Var.U, false);
                break;
            case 4:
                gtb gtbVar = (gtb) view;
                int i3 = ki5Var.X;
                String M0 = i3 == 0 ? kh6.M0(2131747105, null) : kh6.c0(i3);
                String M02 = kh6.M0(2131753835, null);
                z = ((e) ki5Var).fragmentBeginToShow;
                gtbVar.u(M02, M0, z, R.drawable.msg_autodelete, false);
                break;
            case 5:
                ((wtb) view).setText(((hi5) arrayList.get(i)).c);
                break;
            case 6:
                gtb gtbVar2 = (gtb) view;
                gtbVar2.n(R.drawable.msg_topics, kh6.M0(2131752240, null), true);
                gtbVar2.getCheckBox().setAlpha(0.75f);
                break;
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 0) {
            view = new ska(context, (op9) null);
        } else if (i == 1) {
            zk5 zk5Var = new zk5(context);
            zk5Var.setHeight(46);
            view = zk5Var;
        } else if (i == 2) {
            view = new ni5(context, 0, 3, false);
        } else if (i == 4) {
            view = new gtb(context);
        } else if (i == 5) {
            view = new wtb(context);
        } else if (i == 6) {
            view = new gtb(23, this.f.getResourceProvider(), context, false, true);
        } else if (i != 7) {
            view = new evb(context);
        } else {
            View view2 = new View(context);
            view2.setTag(-33024);
            view = view2;
        }
        return new re9(view);
    }
}
