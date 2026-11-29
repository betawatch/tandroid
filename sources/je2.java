// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class je2 extends aa9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ ke2 d;

    public je2(ke2 ke2Var, Context context) {
        this.d = ke2Var;
        this.c = context;
    }

    @Override // aa9
    public final int b() {
        ke2 ke2Var = this.d;
        return (!ke2Var.d.isEmpty() ? ke2Var.n.size() + 1 : 0) + 2;
    }

    @Override // aa9
    public final int d(int i) {
        if (i == 0) {
            return 3;
        }
        if (i == 1) {
            return 0;
        }
        return i == 2 ? 1 : 2;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        int i2;
        View view = xa9Var.a;
        int d = d(i);
        ke2 ke2Var = this.d;
        if (d != 0) {
            if (d == 1) {
                ((fh5) view).setText(nd6.M0(2131747517, null));
                return;
            } else {
                if (d == 2) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) ke2Var.n.get(i - 3);
                    boolean contains = ke2Var.d.contains(tL_availableReaction.reaction);
                    i2 = ((e) ke2Var).currentAccount;
                    ((xb0) view).a(tL_availableReaction, contains, i2);
                    return;
                }
                return;
            }
        }
        job jobVar = (job) view;
        asb.X(jobVar.getTextView(), brb.B6, null);
        int i3 = ke2Var.s;
        if (i3 == 1) {
            jobVar.setText(nd6.M0(2131751080, null));
        } else if (i3 == 0) {
            jobVar.setText(nd6.M0(2131751092, null));
        } else if (i3 == 2) {
            jobVar.setText(nd6.M0(2131751362, null));
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i == 0) {
            return new e99(new job(context));
        }
        if (i == 1) {
            return new e99(new fh5(context, 23));
        }
        if (i != 3) {
            return new e99(new xb0(context, false, false));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        ke2 ke2Var = this.d;
        hm.B2(ke2Var.r);
        frameLayout.addView(ke2Var.r);
        frameLayout.setLayoutParams(new ja9(-1, -2));
        return new e99(frameLayout);
    }
}
