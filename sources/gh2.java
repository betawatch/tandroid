// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gh2 extends un9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ hh2 d;

    public gh2(hh2 hh2Var, Context context) {
        this.d = hh2Var;
        this.c = context;
    }

    @Override // un9
    public final int b() {
        hh2 hh2Var = this.d;
        return (!hh2Var.d.isEmpty() ? hh2Var.n.size() + 1 : 0) + 2;
    }

    @Override // un9
    public final int d(int i) {
        if (i == 0) {
            return 3;
        }
        if (i == 1) {
            return 0;
        }
        return i == 2 ? 1 : 2;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        int i2;
        View view = qo9Var.a;
        int d = d(i);
        hh2 hh2Var = this.d;
        if (d != 0) {
            if (d == 1) {
                ((mr5) view).setText(oo6.M0(2131747387, null));
                return;
            } else {
                if (d == 2) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) hh2Var.n.get(i - 3);
                    boolean contains = hh2Var.d.contains(tL_availableReaction.reaction);
                    i2 = ((e) hh2Var).currentAccount;
                    ((pd0) view).a(tL_availableReaction, contains, i2);
                    return;
                }
                return;
            }
        }
        ond ondVar = (ond) view;
        hrd.X(ondVar.getTextView(), fqd.v6, null);
        int i3 = hh2Var.s;
        if (i3 == 1) {
            ondVar.setText(oo6.M0(2131751070, null));
        } else if (i3 == 0) {
            ondVar.setText(oo6.M0(2131751082, null));
        } else if (i3 == 2) {
            ondVar.setText(oo6.M0(2131751352, null));
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i == 0) {
            return new zm9(new ond(context));
        }
        if (i == 1) {
            return new zm9(new mr5(context, 23));
        }
        if (i != 3) {
            return new zm9(new pd0(context, false, false));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        hh2 hh2Var = this.d;
        an.F2(hh2Var.r);
        frameLayout.addView(hh2Var.r);
        frameLayout.setLayoutParams(new co9(-1, -2));
        return new zm9(frameLayout);
    }
}
