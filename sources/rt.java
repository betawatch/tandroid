// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class rt extends bh9 {
    public final Context c;
    public final /* synthetic */ st d;

    public rt(st stVar, Context context) {
        this.d = stVar;
        this.c = context;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        return ci9Var.f == 0;
    }

    @Override // gh9
    public final int b() {
        return this.d.K;
    }

    @Override // gh9
    public final int d(int i) {
        st stVar = this.d;
        if (i >= stVar.y && i < stVar.H) {
            return 0;
        }
        if (i == stVar.I) {
            return 1;
        }
        return (i == stVar.J || i == stVar.x) ? 2 : 0;
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        int i2;
        View view = ci9Var.a;
        st stVar = this.d;
        ArrayList arrayList = stVar.h;
        if (d(i) != 0) {
            if (d(i) == 2) {
                fje fjeVar = (fje) view;
                if (i == stVar.x) {
                    fjeVar.setTopPadding(17);
                    fjeVar.setBottomPadding(10);
                    fjeVar.setText(fj6.M0(stVar.L == 5 ? 2131754088 : 2131754077, null));
                    return;
                } else {
                    fjeVar.setTopPadding(10);
                    fjeVar.setBottomPadding(17);
                    fjeVar.setText(null);
                    return;
                }
            }
            return;
        }
        int i3 = i - stVar.y;
        pt ptVar = (pt) view;
        juc jucVar = (juc) arrayList.get(i3);
        ptVar.b(jucVar, i3 != arrayList.size() - 1);
        d69 d69Var = ptVar.f;
        i2 = ((e) stVar).currentAccount;
        boolean E0 = zz6.e0(i2).E0(jucVar.set.id, true);
        ptVar.a(E0, false, false);
        sp6 sp6Var = stVar.a;
        if (E0) {
            sp6Var.l(jucVar.set.id);
            if (d69Var != null) {
                d69Var.a(false, false);
            }
        } else {
            boolean z = sp6Var.h(jucVar.set.id) >= 0;
            if (d69Var != null) {
                d69Var.a(z, false);
            }
        }
        ptVar.setOnCheckedChangeListener(new n(this, jucVar, (byte) 13));
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        View view = null;
        if (i == 0) {
            pt ptVar = new pt(context, true);
            ane.h(yle.X5, null, ptVar);
            view = ptVar;
        } else if (i == 1) {
            view = new th6(context);
        } else if (i == 2) {
            view = new fje(context);
        }
        view.setLayoutParams(new oh9(-1, -2));
        return new mg9(view);
    }
}
