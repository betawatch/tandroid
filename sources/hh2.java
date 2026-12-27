// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class hh2 extends to9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ ih2 d;

    public hh2(ih2 ih2Var, Context context) {
        this.d = ih2Var;
        this.c = context;
    }

    @Override // to9
    public final int b() {
        ih2 ih2Var = this.d;
        return (!ih2Var.d.isEmpty() ? ih2Var.n.size() + 1 : 0) + 2;
    }

    @Override // to9
    public final int d(int i) {
        if (i == 0) {
            return 3;
        }
        if (i == 1) {
            return 0;
        }
        return i == 2 ? 1 : 2;
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        int i2;
        View view = pp9Var.a;
        int d = d(i);
        ih2 ih2Var = this.d;
        if (d != 0) {
            if (d == 1) {
                ((or5) view).setText(qo6.M0(2131747387, null));
                return;
            } else {
                if (d == 2) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) ih2Var.n.get(i - 3);
                    boolean contains = ih2Var.d.contains(tL_availableReaction.reaction);
                    i2 = ((e) ih2Var).currentAccount;
                    ((pd0) view).a(tL_availableReaction, contains, i2);
                    return;
                }
                return;
            }
        }
        xod xodVar = (xod) view;
        qsd.X(xodVar.getTextView(), ord.v6, null);
        int i3 = ih2Var.s;
        if (i3 == 1) {
            xodVar.setText(qo6.M0(2131751070, null));
        } else if (i3 == 0) {
            xodVar.setText(qo6.M0(2131751082, null));
        } else if (i3 == 2) {
            xodVar.setText(qo6.M0(2131751352, null));
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i == 0) {
            return new yn9(new xod(context));
        }
        if (i == 1) {
            return new yn9(new or5(context, 23));
        }
        if (i != 3) {
            return new yn9(new pd0(context, false, false));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        ih2 ih2Var = this.d;
        an.F2(ih2Var.r);
        frameLayout.addView(ih2Var.r);
        frameLayout.setLayoutParams(new bp9(-1, -2));
        return new yn9(frameLayout);
    }
}
