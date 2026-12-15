// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ej5 extends cg9 {
    public final Context c;
    public int d;
    public final ArrayList e = new ArrayList();
    public final /* synthetic */ gj5 f;

    public ej5(gj5 gj5Var, Context context) {
        this.f = gj5Var;
        this.c = context;
    }

    @Override // ig9
    public final void A(eh9 eh9Var) {
        if (eh9Var.f == 2) {
            ((jj5) eh9Var.a).a.getImageReceiver().c();
        }
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
        if (i == 3 || i == 4) {
            return true;
        }
        return i == 6 && this.f.P;
    }

    @Override // ig9
    public final int b() {
        return this.e.size();
    }

    @Override // ig9
    public final int d(int i) {
        return ((dj5) this.e.get(i)).a;
    }

    @Override // ig9
    public final void f() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        arrayList.add(new dj5(7, true));
        arrayList.add(new dj5(0, true));
        gj5 gj5Var = this.f;
        if (gj5Var.O == 5) {
            arrayList.add(new dj5(6, true));
            arrayList.add(new dj5(5, hi6.M0(2131750542, null)));
        } else {
            arrayList.add(new dj5(4, true));
            arrayList.add(new dj5(5, hi6.M0(2131749176, null)));
        }
        if (gj5Var.S != null) {
            arrayList.add(new dj5(1, hi6.M0(2131753946, null)));
            arrayList.add(new dj5(3, true));
            arrayList.add(new dj5(0, true));
        }
        if (gj5Var.J.size() > 0) {
            arrayList.add(new dj5(1, hi6.G(gj5Var.J.size(), "Members", new Object[0])));
            this.d = arrayList.size();
            for (int i = 0; i < gj5Var.J.size(); i++) {
                arrayList.add(new dj5(2, true));
            }
        }
        super.f();
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        boolean z;
        int i2 = eh9Var.f;
        View view = eh9Var.a;
        ArrayList arrayList = this.e;
        gj5 gj5Var = this.f;
        switch (i2) {
            case 1:
                ((vl5) view).setText(((dj5) arrayList.get(i)).c);
                break;
            case 2:
                jj5 jj5Var = (jj5) view;
                jj5Var.d(gj5Var.getMessagesController().X1((Long) gj5Var.J.get(i - this.d)), null, null);
                jj5Var.setDrawDivider(i != arrayList.size() - 1);
                break;
            case 3:
                ((uwb) view).b(gj5Var.S, false);
                break;
            case 4:
                wub wubVar = (wub) view;
                int i3 = gj5Var.V;
                String M0 = i3 == 0 ? hi6.M0(2131747081, null) : hi6.c0(i3);
                String M02 = hi6.M0(2131753836, null);
                z = ((e) gj5Var).fragmentBeginToShow;
                wubVar.u(M02, M0, z, R.drawable.msg_autodelete, false);
                break;
            case 5:
                ((mvb) view).setText(((dj5) arrayList.get(i)).c);
                break;
            case 6:
                wub wubVar2 = (wub) view;
                wubVar2.n(R.drawable.msg_topics, hi6.M0(2131752241, null), true);
                wubVar2.getCheckBox().setAlpha(0.75f);
                break;
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 0) {
            view = new zla(context, (ps9) null);
        } else if (i == 1) {
            vl5 vl5Var = new vl5(context);
            vl5Var.setHeight(46);
            view = vl5Var;
        } else if (i == 2) {
            view = new jj5(context, 0, 3, false);
        } else if (i == 4) {
            view = new wub(context);
        } else if (i != 5) {
            gj5 gj5Var = this.f;
            if (i == 6) {
                view = new wub(23, gj5Var.getResourceProvider(), this.c, false, true);
            } else {
                if (i == 7) {
                    bm.E2(gj5Var.s);
                    nf9 nf9Var = new nf9(gj5Var.s);
                    nf9Var.q(false);
                    return nf9Var;
                }
                view = new uwb(context);
            }
        } else {
            view = new mvb(context);
        }
        return new nf9(view);
    }
}
