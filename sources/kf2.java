// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class kf2 extends lg9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ lf2 d;

    public kf2(lf2 lf2Var, Context context) {
        this.d = lf2Var;
        this.c = context;
    }

    @Override // lg9
    public final int b() {
        lf2 lf2Var = this.d;
        return (!lf2Var.d.isEmpty() ? lf2Var.n.size() + 1 : 0) + 2;
    }

    @Override // lg9
    public final int d(int i) {
        if (i == 0) {
            return 3;
        }
        if (i == 1) {
            return 0;
        }
        return i == 2 ? 1 : 2;
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        int i2;
        View view = hh9Var.a;
        int d = d(i);
        lf2 lf2Var = this.d;
        if (d != 0) {
            if (d == 1) {
                ((yl5) view).setText(ki6.M0(2131747464, null));
                return;
            } else {
                if (d == 2) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) lf2Var.n.get(i - 3);
                    boolean contains = lf2Var.d.contains(tL_availableReaction.reaction);
                    i2 = ((e) lf2Var).currentAccount;
                    ((gc0) view).a(tL_availableReaction, contains, i2);
                    return;
                }
                return;
            }
        }
        qvb qvbVar = (qvb) view;
        izb.X(qvbVar.getTextView(), gyb.v6, null);
        int i3 = lf2Var.s;
        if (i3 == 1) {
            qvbVar.setText(ki6.M0(2131751106, null));
        } else if (i3 == 0) {
            qvbVar.setText(ki6.M0(2131751118, null));
        } else if (i3 == 2) {
            qvbVar.setText(ki6.M0(2131751388, null));
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i == 0) {
            return new qf9(new qvb(context));
        }
        if (i == 1) {
            return new qf9(new yl5(context, 23));
        }
        if (i != 3) {
            return new qf9(new gc0(context, false, false));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        lf2 lf2Var = this.d;
        bm.E2(lf2Var.r);
        frameLayout.addView(lf2Var.r);
        frameLayout.setLayoutParams(new tg9(-1, -2));
        return new qf9(frameLayout);
    }
}
