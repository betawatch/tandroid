// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class eh5 extends be9 {
    public final Context c;
    public int d;
    public final ArrayList e = new ArrayList();
    public final /* synthetic */ gh5 f;

    public eh5(gh5 gh5Var, Context context) {
        this.f = gh5Var;
        this.c = context;
    }

    @Override // ie9
    public final void A(ef9 ef9Var) {
        if (ef9Var.f == 2) {
            ((jh5) ef9Var.a).a.getImageReceiver().c();
        }
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
        if (i == 3 || i == 4) {
            return true;
        }
        return i == 6 && this.f.R;
    }

    @Override // ie9
    public final int b() {
        return this.e.size();
    }

    @Override // ie9
    public final int d(int i) {
        return ((dh5) this.e.get(i)).a;
    }

    @Override // ie9
    public final void f() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        arrayList.add(new dh5(0, true));
        gh5 gh5Var = this.f;
        if (gh5Var.Q == 5) {
            arrayList.add(new dh5(6, true));
            arrayList.add(new dh5(fg6.M0(2131750541, null)));
        } else {
            arrayList.add(new dh5(4, true));
            arrayList.add(new dh5(fg6.M0(2131749202, null)));
        }
        if (gh5Var.U != null) {
            arrayList.add(new dh5(1, true));
            arrayList.add(new dh5(3, true));
            arrayList.add(new dh5(0, true));
        }
        if (gh5Var.L.size() > 0) {
            arrayList.add(new dh5(1, true));
            this.d = arrayList.size();
            for (int i = 0; i < gh5Var.L.size(); i++) {
                arrayList.add(new dh5(2, true));
            }
            arrayList.add(new dh5(7, true));
        }
        super.f();
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        boolean z;
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        ArrayList arrayList = this.e;
        gh5 gh5Var = this.f;
        switch (i2) {
            case 1:
                vj5 vj5Var = (vj5) view;
                if (gh5Var.U != null && i == 1) {
                    vj5Var.setText(fg6.M0(2131753946, null));
                    break;
                } else {
                    vj5Var.setText(fg6.G(gh5Var.L.size(), "Members", new Object[0]));
                    break;
                }
            case 2:
                jh5 jh5Var = (jh5) view;
                jh5Var.d(gh5Var.getMessagesController().X1((Long) gh5Var.L.get(i - this.d)), null, null);
                jh5Var.setDrawDivider(i != arrayList.size() - 1);
                break;
            case 3:
                ((iub) view).b(gh5Var.U, false);
                break;
            case 4:
                ksb ksbVar = (ksb) view;
                int i3 = gh5Var.X;
                String M0 = i3 == 0 ? fg6.M0(2131747114, null) : fg6.c0(i3);
                String M02 = fg6.M0(2131753835, null);
                z = ((e) gh5Var).fragmentBeginToShow;
                ksbVar.u(M02, M0, z, R.drawable.msg_autodelete, false);
                break;
            case 5:
                ((atb) view).setText(((dh5) arrayList.get(i)).c);
                break;
            case 6:
                ksb ksbVar2 = (ksb) view;
                ksbVar2.n(R.drawable.msg_topics, fg6.M0(2131752240, null), true);
                ksbVar2.getCheckBox().setAlpha(0.75f);
                break;
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 0) {
            view = new xja(context, (to9) null);
        } else if (i == 1) {
            vj5 vj5Var = new vj5(context);
            vj5Var.setHeight(46);
            view = vj5Var;
        } else if (i == 2) {
            view = new jh5(context, 0, 3, false);
        } else if (i == 4) {
            view = new ksb(context);
        } else if (i == 5) {
            view = new atb(context);
        } else if (i == 6) {
            view = new ksb(23, this.f.getResourceProvider(), context, false, true);
        } else if (i != 7) {
            view = new iub(context);
        } else {
            View view2 = new View(context);
            view2.setTag(-33024);
            view = view2;
        }
        return new md9(view);
    }
}
