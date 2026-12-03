// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ue2 extends sc9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ ve2 d;

    public ue2(ve2 ve2Var, Context context) {
        this.d = ve2Var;
        this.c = context;
    }

    @Override // sc9
    public final int b() {
        ve2 ve2Var = this.d;
        return (!ve2Var.d.isEmpty() ? ve2Var.n.size() + 1 : 0) + 2;
    }

    @Override // sc9
    public final int d(int i) {
        if (i == 0) {
            return 3;
        }
        if (i == 1) {
            return 0;
        }
        return i == 2 ? 1 : 2;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        int i2;
        View view = pd9Var.a;
        int d = d(i);
        ve2 ve2Var = this.d;
        if (d != 0) {
            if (d == 1) {
                ((hj5) view).setText(qf6.M0(2131747536, null));
                return;
            } else {
                if (d == 2) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) ve2Var.n.get(i - 3);
                    boolean contains = ve2Var.d.contains(tL_availableReaction.reaction);
                    i2 = ((e) ve2Var).currentAccount;
                    ((vb0) view).a(tL_availableReaction, contains, i2);
                    return;
                }
                return;
            }
        }
        grb grbVar = (grb) view;
        uub.X(grbVar.getTextView(), wtb.B6, null);
        int i3 = ve2Var.s;
        if (i3 == 1) {
            grbVar.setText(qf6.M0(2131751104, null));
        } else if (i3 == 0) {
            grbVar.setText(qf6.M0(2131751116, null));
        } else if (i3 == 2) {
            grbVar.setText(qf6.M0(2131751386, null));
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i == 0) {
            return new wb9(new grb(context));
        }
        if (i == 1) {
            return new wb9(new hj5(context, 23));
        }
        if (i != 3) {
            return new wb9(new vb0(context, false, false));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        ve2 ve2Var = this.d;
        pl.D2(ve2Var.r);
        frameLayout.addView(ve2Var.r);
        frameLayout.setLayoutParams(new bd9(-1, -2));
        return new wb9(frameLayout);
    }
}
