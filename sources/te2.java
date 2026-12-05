// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class te2 extends yd9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ ue2 d;

    public te2(ue2 ue2Var, Context context) {
        this.d = ue2Var;
        this.c = context;
    }

    @Override // yd9
    public final int b() {
        ue2 ue2Var = this.d;
        return (!ue2Var.d.isEmpty() ? ue2Var.n.size() + 1 : 0) + 2;
    }

    @Override // yd9
    public final int d(int i) {
        if (i == 0) {
            return 3;
        }
        if (i == 1) {
            return 0;
        }
        return i == 2 ? 1 : 2;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        int i2;
        View view = ue9Var.a;
        int d = d(i);
        ue2 ue2Var = this.d;
        if (d != 0) {
            if (d == 1) {
                ((pj5) view).setText(ag6.M0(2131747496, null));
                return;
            } else {
                if (d == 2) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) ue2Var.n.get(i - 3);
                    boolean contains = ue2Var.d.contains(tL_availableReaction.reaction);
                    i2 = ((e) ue2Var).currentAccount;
                    ((vb0) view).a(tL_availableReaction, contains, i2);
                    return;
                }
                return;
            }
        }
        tsb tsbVar = (tsb) view;
        jwb.X(tsbVar.getTextView(), lvb.B6, null);
        int i3 = ue2Var.s;
        if (i3 == 1) {
            tsbVar.setText(ag6.M0(2131751104, null));
        } else if (i3 == 0) {
            tsbVar.setText(ag6.M0(2131751116, null));
        } else if (i3 == 2) {
            tsbVar.setText(ag6.M0(2131751386, null));
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i == 0) {
            return new dd9(new tsb(context));
        }
        if (i == 1) {
            return new dd9(new pj5(context, 23));
        }
        if (i != 3) {
            return new dd9(new vb0(context, false, false));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        ue2 ue2Var = this.d;
        pl.D2(ue2Var.r);
        frameLayout.addView(ue2Var.r);
        frameLayout.setLayoutParams(new ge9(-1, -2));
        return new dd9(frameLayout);
    }
}
