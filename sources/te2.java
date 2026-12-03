// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class te2 extends rc9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ ue2 d;

    public te2(ue2 ue2Var, Context context) {
        this.d = ue2Var;
        this.c = context;
    }

    @Override // rc9
    public final int b() {
        ue2 ue2Var = this.d;
        return (!ue2Var.d.isEmpty() ? ue2Var.n.size() + 1 : 0) + 2;
    }

    @Override // rc9
    public final int d(int i) {
        if (i == 0) {
            return 3;
        }
        if (i == 1) {
            return 0;
        }
        return i == 2 ? 1 : 2;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        int i2;
        View view = od9Var.a;
        int d = d(i);
        ue2 ue2Var = this.d;
        if (d != 0) {
            if (d == 1) {
                ((fj5) view).setText(of6.M0(2131747536, null));
                return;
            } else {
                if (d == 2) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) ue2Var.n.get(i - 3);
                    boolean contains = ue2Var.d.contains(tL_availableReaction.reaction);
                    i2 = ((e) ue2Var).currentAccount;
                    ((ub0) view).a(tL_availableReaction, contains, i2);
                    return;
                }
                return;
            }
        }
        frb frbVar = (frb) view;
        uub.X(frbVar.getTextView(), wtb.B6, null);
        int i3 = ue2Var.s;
        if (i3 == 1) {
            frbVar.setText(of6.M0(2131751104, null));
        } else if (i3 == 0) {
            frbVar.setText(of6.M0(2131751116, null));
        } else if (i3 == 2) {
            frbVar.setText(of6.M0(2131751386, null));
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i == 0) {
            return new vb9(new frb(context));
        }
        if (i == 1) {
            return new vb9(new fj5(context, 23));
        }
        if (i != 3) {
            return new vb9(new ub0(context, false, false));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        ue2 ue2Var = this.d;
        ol.C2(ue2Var.r);
        frameLayout.addView(ue2Var.r);
        frameLayout.setLayoutParams(new ad9(-1, -2));
        return new vb9(frameLayout);
    }
}
