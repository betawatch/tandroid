// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class td5 extends k99 {
    public final Context c;
    public int d;
    public final ArrayList e = new ArrayList();
    public final /* synthetic */ vd5 f;

    public td5(vd5 vd5Var, Context context) {
        this.f = vd5Var;
        this.c = context;
    }

    @Override // r99
    public final void A(na9 na9Var) {
        if (na9Var.f == 2) {
            ((zd5) na9Var.a).a.getImageReceiver().c();
        }
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
        if (i == 3 || i == 4) {
            return true;
        }
        return i == 6 && this.f.R;
    }

    @Override // r99
    public final int b() {
        return this.e.size();
    }

    @Override // r99
    public final int d(int i) {
        return ((sd5) this.e.get(i)).a;
    }

    @Override // r99
    public final void f() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        arrayList.add(new sd5(0, true));
        vd5 vd5Var = this.f;
        if (vd5Var.Q == 5) {
            arrayList.add(new sd5(6, true));
            arrayList.add(new sd5(sc6.M0(2131750540, null)));
        } else {
            arrayList.add(new sd5(4, true));
            arrayList.add(new sd5(sc6.M0(2131749201, null)));
        }
        if (vd5Var.U != null) {
            arrayList.add(new sd5(1, true));
            arrayList.add(new sd5(3, true));
            arrayList.add(new sd5(0, true));
        }
        if (vd5Var.L.size() > 0) {
            arrayList.add(new sd5(1, true));
            this.d = arrayList.size();
            for (int i = 0; i < vd5Var.L.size(); i++) {
                arrayList.add(new sd5(2, true));
            }
            arrayList.add(new sd5(7, true));
        }
        super.f();
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        boolean z;
        int i2 = na9Var.f;
        View view = na9Var.a;
        ArrayList arrayList = this.e;
        vd5 vd5Var = this.f;
        switch (i2) {
            case 1:
                kg5 kg5Var = (kg5) view;
                if (vd5Var.U != null && i == 1) {
                    kg5Var.setText(sc6.M0(2131753946, null));
                    break;
                } else {
                    kg5Var.setText(sc6.G(vd5Var.L.size(), "Members", new Object[0]));
                    break;
                }
            case 2:
                zd5 zd5Var = (zd5) view;
                zd5Var.d(vd5Var.getMessagesController().X1((Long) vd5Var.L.get(i - this.d)), null, null);
                zd5Var.setDrawDivider(i != arrayList.size() - 1);
                break;
            case 3:
                ((gpb) view).b(vd5Var.U, false);
                break;
            case 4:
                hnb hnbVar = (hnb) view;
                int i3 = vd5Var.X;
                String M0 = i3 == 0 ? sc6.M0(2131747158, null) : sc6.c0(i3);
                String M02 = sc6.M0(2131753835, null);
                z = ((e) vd5Var).fragmentBeginToShow;
                hnbVar.u(M02, M0, z, R.drawable.msg_autodelete, false);
                break;
            case 5:
                ((xnb) view).setText(((sd5) arrayList.get(i)).c);
                break;
            case 6:
                hnb hnbVar2 = (hnb) view;
                hnbVar2.n(R.drawable.msg_topics, sc6.M0(2131752239, null), true);
                hnbVar2.getCheckBox().setAlpha(0.75f);
                break;
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 0) {
            view = new efa(context, (ck9) null);
        } else if (i == 1) {
            kg5 kg5Var = new kg5(context);
            kg5Var.setHeight(46);
            view = kg5Var;
        } else if (i == 2) {
            view = new zd5(context, 0, 3, false);
        } else if (i == 4) {
            view = new hnb(context);
        } else if (i == 5) {
            view = new xnb(context);
        } else if (i == 6) {
            view = new hnb(23, this.f.getResourceProvider(), context, false, true);
        } else if (i != 7) {
            view = new gpb(context);
        } else {
            View view2 = new View(context);
            view2.setTag(-33024);
            view = view2;
        }
        return new v89(view);
    }
}
