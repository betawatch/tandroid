// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class qg5 extends lc9 {
    public final Context c;
    public int d;
    public final ArrayList e = new ArrayList();
    public final /* synthetic */ sg5 f;

    public qg5(sg5 sg5Var, Context context) {
        this.f = sg5Var;
        this.c = context;
    }

    @Override // sc9
    public final void A(pd9 pd9Var) {
        if (pd9Var.f == 2) {
            ((vg5) pd9Var.a).a.getImageReceiver().c();
        }
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        if (i == 3 || i == 4) {
            return true;
        }
        return i == 6 && this.f.R;
    }

    @Override // sc9
    public final int b() {
        return this.e.size();
    }

    @Override // sc9
    public final int d(int i) {
        return ((pg5) this.e.get(i)).a;
    }

    @Override // sc9
    public final void f() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        arrayList.add(new pg5(0, true));
        sg5 sg5Var = this.f;
        if (sg5Var.Q == 5) {
            arrayList.add(new pg5(6, true));
            arrayList.add(new pg5(pf6.M0(2131750540, null)));
        } else {
            arrayList.add(new pg5(4, true));
            arrayList.add(new pg5(pf6.M0(2131749201, null)));
        }
        if (sg5Var.U != null) {
            arrayList.add(new pg5(1, true));
            arrayList.add(new pg5(3, true));
            arrayList.add(new pg5(0, true));
        }
        if (sg5Var.L.size() > 0) {
            arrayList.add(new pg5(1, true));
            this.d = arrayList.size();
            for (int i = 0; i < sg5Var.L.size(); i++) {
                arrayList.add(new pg5(2, true));
            }
            arrayList.add(new pg5(7, true));
        }
        super.f();
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        boolean z;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        ArrayList arrayList = this.e;
        sg5 sg5Var = this.f;
        switch (i2) {
            case 1:
                gj5 gj5Var = (gj5) view;
                if (sg5Var.U != null && i == 1) {
                    gj5Var.setText(pf6.M0(2131753946, null));
                    break;
                } else {
                    gj5Var.setText(pf6.G(sg5Var.L.size(), "Members", new Object[0]));
                    break;
                }
            case 2:
                vg5 vg5Var = (vg5) view;
                vg5Var.d(sg5Var.getMessagesController().X1((Long) sg5Var.L.get(i - this.d)), null, null);
                vg5Var.setDrawDivider(i != arrayList.size() - 1);
                break;
            case 3:
                ((osb) view).b(sg5Var.U, false);
                break;
            case 4:
                qqb qqbVar = (qqb) view;
                int i3 = sg5Var.X;
                String M0 = i3 == 0 ? pf6.M0(2131747153, null) : pf6.c0(i3);
                String M02 = pf6.M0(2131753835, null);
                z = ((e) sg5Var).fragmentBeginToShow;
                qqbVar.u(M02, M0, z, R.drawable.msg_autodelete, false);
                break;
            case 5:
                ((grb) view).setText(((pg5) arrayList.get(i)).c);
                break;
            case 6:
                qqb qqbVar2 = (qqb) view;
                qqbVar2.n(R.drawable.msg_topics, pf6.M0(2131752239, null), true);
                qqbVar2.getCheckBox().setAlpha(0.75f);
                break;
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 0) {
            view = new fia(context, (dn9) null);
        } else if (i == 1) {
            gj5 gj5Var = new gj5(context);
            gj5Var.setHeight(46);
            view = gj5Var;
        } else if (i == 2) {
            view = new vg5(context, 0, 3, false);
        } else if (i == 4) {
            view = new qqb(context);
        } else if (i == 5) {
            view = new grb(context);
        } else if (i == 6) {
            view = new qqb(23, this.f.getResourceProvider(), context, false, true);
        } else if (i != 7) {
            view = new osb(context);
        } else {
            View view2 = new View(context);
            view2.setTag(-33024);
            view = view2;
        }
        return new wb9(view);
    }
}
