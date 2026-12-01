// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ge2 extends bc9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ he2 d;

    public ge2(he2 he2Var, Context context) {
        this.d = he2Var;
        this.c = context;
    }

    @Override // bc9
    public final int b() {
        he2 he2Var = this.d;
        return (!he2Var.d.isEmpty() ? he2Var.n.size() + 1 : 0) + 2;
    }

    @Override // bc9
    public final int d(int i) {
        if (i == 0) {
            return 3;
        }
        if (i == 1) {
            return 0;
        }
        return i == 2 ? 1 : 2;
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        int i2;
        View view = yc9Var.a;
        int d = d(i);
        he2 he2Var = this.d;
        if (d != 0) {
            if (d == 1) {
                ((mi5) view).setText(ve6.M0(2131747541, null));
                return;
            } else {
                if (d == 2) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) he2Var.n.get(i - 3);
                    boolean contains = he2Var.d.contains(tL_availableReaction.reaction);
                    i2 = ((e) he2Var).currentAccount;
                    ((hb0) view).a(tL_availableReaction, contains, i2);
                    return;
                }
                return;
            }
        }
        lqb lqbVar = (lqb) view;
        aub.X(lqbVar.getTextView(), ctb.B6, null);
        int i3 = he2Var.s;
        if (i3 == 1) {
            lqbVar.setText(ve6.M0(2131751104, null));
        } else if (i3 == 0) {
            lqbVar.setText(ve6.M0(2131751116, null));
        } else if (i3 == 2) {
            lqbVar.setText(ve6.M0(2131751386, null));
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i == 0) {
            return new db9(new lqb(context));
        }
        if (i == 1) {
            return new db9(new mi5(context, 23));
        }
        if (i != 3) {
            return new db9(new hb0(context, false, false));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        he2 he2Var = this.d;
        gl.C2(he2Var.r);
        frameLayout.addView(he2Var.r);
        frameLayout.setLayoutParams(new kc9(-1, -2));
        return new db9(frameLayout);
    }
}
