// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class hp5 extends to9 {
    public final Context c;
    public int d;
    public final ArrayList e = new ArrayList();
    public final /* synthetic */ jp5 f;

    public hp5(jp5 jp5Var, Context context) {
        this.f = jp5Var;
        this.c = context;
    }

    @Override // zo9
    public final void A(vp9 vp9Var) {
        if (vp9Var.f == 2) {
            ((mp5) vp9Var.a).a.getImageReceiver().c();
        }
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
        if (i == 3 || i == 4) {
            return true;
        }
        return i == 6 && this.f.S;
    }

    @Override // zo9
    public final int b() {
        return this.e.size();
    }

    @Override // zo9
    public final int d(int i) {
        return ((gp5) this.e.get(i)).a;
    }

    @Override // zo9
    public final void f() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        arrayList.add(new gp5(7, true));
        arrayList.add(new gp5(0, true));
        jp5 jp5Var = this.f;
        if (jp5Var.R == 5) {
            arrayList.add(new gp5(6, true));
            arrayList.add(new gp5(5, xo6.M0(2131750506, null)));
        } else {
            arrayList.add(new gp5(4, true));
            arrayList.add(new gp5(5, xo6.M0(2131749094, null)));
        }
        if (jp5Var.V != null) {
            arrayList.add(new gp5(1, xo6.M0(2131753914, null)));
            arrayList.add(new gp5(3, true));
            arrayList.add(new gp5(0, true));
        }
        if (jp5Var.M.size() > 0) {
            arrayList.add(new gp5(1, xo6.G(jp5Var.M.size(), "Members", new Object[0])));
            this.d = arrayList.size();
            for (int i = 0; i < jp5Var.M.size(); i++) {
                arrayList.add(new gp5(2, true));
            }
        }
        super.f();
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        boolean z;
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        ArrayList arrayList = this.e;
        jp5 jp5Var = this.f;
        switch (i2) {
            case 1:
                ((xr5) view).setText(((gp5) arrayList.get(i)).c);
                break;
            case 2:
                mp5 mp5Var = (mp5) view;
                mp5Var.d(jp5Var.getMessagesController().a2((Long) jp5Var.M.get(i - this.d)), null, null);
                mp5Var.setDrawDivider(i != arrayList.size() - 1);
                break;
            case 3:
                ((b7c) view).b(jp5Var.V, false);
                break;
            case 4:
                c5c c5cVar = (c5c) view;
                int i3 = jp5Var.Y;
                String M0 = i3 == 0 ? xo6.M0(2131747001, null) : xo6.c0(i3);
                String M02 = xo6.M0(2131753804, null);
                z = ((e) jp5Var).fragmentBeginToShow;
                c5cVar.u(M02, M0, z, R.drawable.msg_autodelete, false);
                break;
            case 5:
                ((s5c) view).setText(((gp5) arrayList.get(i)).c);
                break;
            case 6:
                c5c c5cVar2 = (c5c) view;
                c5cVar2.n(R.drawable.msg_topics, xo6.M0(2131752206, null), true);
                c5cVar2.getCheckBox().setAlpha(0.75f);
                break;
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 0) {
            view = new qva(context, (dg9) null);
        } else if (i == 1) {
            xr5 xr5Var = new xr5(context);
            xr5Var.setHeight(46);
            view = xr5Var;
        } else if (i == 2) {
            view = new mp5(context, 0, 3, false);
        } else if (i == 4) {
            view = new c5c(context);
        } else if (i != 5) {
            jp5 jp5Var = this.f;
            if (i == 6) {
                view = new c5c(23, jp5Var.getResourceProvider(), this.c, false, true);
            } else {
                if (i == 7) {
                    cn.F2(jp5Var.s);
                    eo9 eo9Var = new eo9(jp5Var.s);
                    eo9Var.q(false);
                    return eo9Var;
                }
                view = new b7c(context);
            }
        } else {
            view = new s5c(context);
        }
        return new eo9(view);
    }
}
