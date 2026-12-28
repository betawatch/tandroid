// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class rt extends jf9 {
    public final Context c;
    public final /* synthetic */ st d;

    public rt(st stVar, Context context) {
        this.d = stVar;
        this.c = context;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        return kg9Var.f == 0;
    }

    @Override // of9
    public final int b() {
        return this.d.K;
    }

    @Override // of9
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

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        int i2;
        View view = kg9Var.a;
        st stVar = this.d;
        ArrayList arrayList = stVar.h;
        if (d(i) != 0) {
            if (d(i) == 2) {
                jge jgeVar = (jge) view;
                if (i == stVar.x) {
                    jgeVar.setTopPadding(17);
                    jgeVar.setBottomPadding(10);
                    jgeVar.setText(ki6.M0(stVar.L == 5 ? 2131754088 : 2131754077, null));
                    return;
                } else {
                    jgeVar.setTopPadding(10);
                    jgeVar.setBottomPadding(17);
                    jgeVar.setText(null);
                    return;
                }
            }
            return;
        }
        int i3 = i - stVar.y;
        pt ptVar = (pt) view;
        rrc rrcVar = (rrc) arrayList.get(i3);
        ptVar.b(rrcVar, i3 != arrayList.size() - 1);
        l49 l49Var = ptVar.f;
        i2 = ((e) stVar).currentAccount;
        boolean E0 = sy6.e0(i2).E0(rrcVar.set.id, true);
        ptVar.a(E0, false, false);
        xo6 xo6Var = stVar.a;
        if (E0) {
            xo6Var.l(rrcVar.set.id);
            if (l49Var != null) {
                l49Var.a(false, false);
            }
        } else {
            boolean z = xo6Var.h(rrcVar.set.id) >= 0;
            if (l49Var != null) {
                l49Var.a(z, false);
            }
        }
        ptVar.setOnCheckedChangeListener(new n(this, rrcVar, (byte) 13));
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        View view = null;
        if (i == 0) {
            pt ptVar = new pt(context, true);
            cke.h(aje.X5, null, ptVar);
            view = ptVar;
        } else if (i == 1) {
            view = new ph6(context);
        } else if (i == 2) {
            view = new jge(context);
        }
        view.setLayoutParams(new wf9(-1, -2));
        return new ue9(view);
    }
}
