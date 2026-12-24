// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class qh2 extends zo9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ rh2 d;

    public qh2(rh2 rh2Var, Context context) {
        this.d = rh2Var;
        this.c = context;
    }

    @Override // zo9
    public final int b() {
        rh2 rh2Var = this.d;
        return (!rh2Var.d.isEmpty() ? rh2Var.n.size() + 1 : 0) + 2;
    }

    @Override // zo9
    public final int d(int i) {
        if (i == 0) {
            return 3;
        }
        if (i == 1) {
            return 0;
        }
        return i == 2 ? 1 : 2;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        int i2;
        View view = vp9Var.a;
        int d = d(i);
        rh2 rh2Var = this.d;
        if (d != 0) {
            if (d == 1) {
                ((xr5) view).setText(xo6.M0(2131747384, null));
                return;
            } else {
                if (d == 2) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) rh2Var.n.get(i - 3);
                    boolean contains = rh2Var.d.contains(tL_availableReaction.reaction);
                    i2 = ((e) rh2Var).currentAccount;
                    ((rd0) view).a(tL_availableReaction, contains, i2);
                    return;
                }
                return;
            }
        }
        s5c s5cVar = (s5c) view;
        n9c.X(s5cVar.getTextView(), l8c.v6, null);
        int i3 = rh2Var.s;
        if (i3 == 1) {
            s5cVar.setText(xo6.M0(2131751070, null));
        } else if (i3 == 0) {
            s5cVar.setText(xo6.M0(2131751082, null));
        } else if (i3 == 2) {
            s5cVar.setText(xo6.M0(2131751352, null));
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i == 0) {
            return new eo9(new s5c(context));
        }
        if (i == 1) {
            return new eo9(new xr5(context, 23));
        }
        if (i != 3) {
            return new eo9(new rd0(context, false, false));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        rh2 rh2Var = this.d;
        cn.F2(rh2Var.r);
        frameLayout.addView(rh2Var.r);
        frameLayout.setLayoutParams(new hp9(-1, -2));
        return new eo9(frameLayout);
    }
}
