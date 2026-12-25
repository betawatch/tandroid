// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class oh2 extends zn9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ ph2 d;

    public oh2(ph2 ph2Var, Context context) {
        this.d = ph2Var;
        this.c = context;
    }

    @Override // zn9
    public final int b() {
        ph2 ph2Var = this.d;
        return (!ph2Var.d.isEmpty() ? ph2Var.n.size() + 1 : 0) + 2;
    }

    @Override // zn9
    public final int d(int i) {
        if (i == 0) {
            return 3;
        }
        if (i == 1) {
            return 0;
        }
        return i == 2 ? 1 : 2;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        int i2;
        View view = vo9Var.a;
        int d = d(i);
        ph2 ph2Var = this.d;
        if (d != 0) {
            if (d == 1) {
                ((tr5) view).setText(uo6.M0(2131747387, null));
                return;
            } else {
                if (d == 2) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) ph2Var.n.get(i - 3);
                    boolean contains = ph2Var.d.contains(tL_availableReaction.reaction);
                    i2 = ((e) ph2Var).currentAccount;
                    ((rd0) view).a(tL_availableReaction, contains, i2);
                    return;
                }
                return;
            }
        }
        m4c m4cVar = (m4c) view;
        f8c.X(m4cVar.getTextView(), d7c.v6, null);
        int i3 = ph2Var.s;
        if (i3 == 1) {
            m4cVar.setText(uo6.M0(2131751070, null));
        } else if (i3 == 0) {
            m4cVar.setText(uo6.M0(2131751082, null));
        } else if (i3 == 2) {
            m4cVar.setText(uo6.M0(2131751352, null));
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i == 0) {
            return new en9(new m4c(context));
        }
        if (i == 1) {
            return new en9(new tr5(context, 23));
        }
        if (i != 3) {
            return new en9(new rd0(context, false, false));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        ph2 ph2Var = this.d;
        cn.F2(ph2Var.r);
        frameLayout.addView(ph2Var.r);
        frameLayout.setLayoutParams(new ho9(-1, -2));
        return new en9(frameLayout);
    }
}
