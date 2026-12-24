// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class kf2 extends gi9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ lf2 d;

    public kf2(lf2 lf2Var, Context context) {
        this.d = lf2Var;
        this.c = context;
    }

    @Override // gi9
    public final int b() {
        lf2 lf2Var = this.d;
        return (!lf2Var.d.isEmpty() ? lf2Var.n.size() + 1 : 0) + 2;
    }

    @Override // gi9
    public final int d(int i) {
        if (i == 0) {
            return 3;
        }
        if (i == 1) {
            return 0;
        }
        return i == 2 ? 1 : 2;
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        int i2;
        View view = cj9Var.a;
        int d = d(i);
        lf2 lf2Var = this.d;
        if (d != 0) {
            if (d == 1) {
                ((jm5) view).setText(wi6.M0(2131747415, null));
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
        wxb wxbVar = (wxb) view;
        r1c.X(wxbVar.getTextView(), p0c.v6, null);
        int i3 = lf2Var.s;
        if (i3 == 1) {
            wxbVar.setText(wi6.M0(2131751103, null));
        } else if (i3 == 0) {
            wxbVar.setText(wi6.M0(2131751115, null));
        } else if (i3 == 2) {
            wxbVar.setText(wi6.M0(2131751385, null));
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i == 0) {
            return new lh9(new wxb(context));
        }
        if (i == 1) {
            return new lh9(new jm5(context, 23));
        }
        if (i != 3) {
            return new lh9(new gc0(context, false, false));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        lf2 lf2Var = this.d;
        bm.F2(lf2Var.r);
        frameLayout.addView(lf2Var.r);
        frameLayout.setLayoutParams(new oi9(-1, -2));
        return new lh9(frameLayout);
    }
}
