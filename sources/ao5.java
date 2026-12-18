// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ao5 extends an9 {
    public final Context c;
    public int d;
    public final ArrayList e = new ArrayList();
    public final /* synthetic */ co5 f;

    public ao5(co5 co5Var, Context context) {
        this.f = co5Var;
        this.c = context;
    }

    @Override // gn9
    public final void A(co9 co9Var) {
        if (co9Var.f == 2) {
            ((fo5) co9Var.a).a.getImageReceiver().c();
        }
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
        if (i == 3 || i == 4) {
            return true;
        }
        return i == 6 && this.f.S;
    }

    @Override // gn9
    public final int b() {
        return this.e.size();
    }

    @Override // gn9
    public final int d(int i) {
        return ((zn5) this.e.get(i)).a;
    }

    @Override // gn9
    public final void f() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        arrayList.add(new zn5(7, true));
        arrayList.add(new zn5(0, true));
        co5 co5Var = this.f;
        if (co5Var.R == 5) {
            arrayList.add(new zn5(6, true));
            arrayList.add(new zn5(5, on6.M0(2131750542, null)));
        } else {
            arrayList.add(new zn5(4, true));
            arrayList.add(new zn5(5, on6.M0(2131749140, null)));
        }
        if (co5Var.V != null) {
            arrayList.add(new zn5(1, on6.M0(2131753946, null)));
            arrayList.add(new zn5(3, true));
            arrayList.add(new zn5(0, true));
        }
        if (co5Var.M.size() > 0) {
            arrayList.add(new zn5(1, on6.G(co5Var.M.size(), "Members", new Object[0])));
            this.d = arrayList.size();
            for (int i = 0; i < co5Var.M.size(); i++) {
                arrayList.add(new zn5(2, true));
            }
        }
        super.f();
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        boolean z;
        int i2 = co9Var.f;
        View view = co9Var.a;
        ArrayList arrayList = this.e;
        co5 co5Var = this.f;
        switch (i2) {
            case 1:
                ((qq5) view).setText(((zn5) arrayList.get(i)).c);
                break;
            case 2:
                fo5 fo5Var = (fo5) view;
                fo5Var.d(co5Var.getMessagesController().X1((Long) co5Var.M.get(i - this.d)), null, null);
                fo5Var.setDrawDivider(i != arrayList.size() - 1);
                break;
            case 3:
                ((z4c) view).b(co5Var.V, false);
                break;
            case 4:
                b3c b3cVar = (b3c) view;
                int i3 = co5Var.Y;
                String M0 = i3 == 0 ? on6.M0(2131747045, null) : on6.c0(i3);
                String M02 = on6.M0(2131753836, null);
                z = ((e) co5Var).fragmentBeginToShow;
                b3cVar.u(M02, M0, z, R.drawable.msg_autodelete, false);
                break;
            case 5:
                ((r3c) view).setText(((zn5) arrayList.get(i)).c);
                break;
            case 6:
                b3c b3cVar2 = (b3c) view;
                b3cVar2.n(R.drawable.msg_topics, on6.M0(2131752241, null), true);
                b3cVar2.getCheckBox().setAlpha(0.75f);
                break;
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 0) {
            view = new aua(context, (le9) null);
        } else if (i == 1) {
            qq5 qq5Var = new qq5(context);
            qq5Var.setHeight(46);
            view = qq5Var;
        } else if (i == 2) {
            view = new fo5(context, 0, 3, false);
        } else if (i == 4) {
            view = new b3c(context);
        } else if (i != 5) {
            co5 co5Var = this.f;
            if (i == 6) {
                view = new b3c(23, co5Var.getResourceProvider(), this.c, false, true);
            } else {
                if (i == 7) {
                    cm.E2(co5Var.s);
                    lm9 lm9Var = new lm9(co5Var.s);
                    lm9Var.q(false);
                    return lm9Var;
                }
                view = new z4c(context);
            }
        } else {
            view = new r3c(context);
        }
        return new lm9(view);
    }
}
