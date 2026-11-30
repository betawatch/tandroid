// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class md2 extends xa9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ nd2 d;

    public md2(nd2 nd2Var, Context context) {
        this.d = nd2Var;
        this.c = context;
    }

    @Override // xa9
    public final int b() {
        nd2 nd2Var = this.d;
        return (!nd2Var.d.isEmpty() ? nd2Var.n.size() + 1 : 0) + 2;
    }

    @Override // xa9
    public final int d(int i) {
        if (i == 0) {
            return 3;
        }
        if (i == 1) {
            return 0;
        }
        return i == 2 ? 1 : 2;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        int i2;
        View view = ub9Var.a;
        int d = d(i);
        nd2 nd2Var = this.d;
        if (d != 0) {
            if (d == 1) {
                ((oh5) view).setText(xd6.M0(2131747541, null));
                return;
            } else {
                if (d == 2) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) nd2Var.n.get(i - 3);
                    boolean contains = nd2Var.d.contains(tL_availableReaction.reaction);
                    i2 = ((e) nd2Var).currentAccount;
                    ((xa0) view).a(tL_availableReaction, contains, i2);
                    return;
                }
                return;
            }
        }
        fpb fpbVar = (fpb) view;
        vsb.X(fpbVar.getTextView(), xrb.B6, null);
        int i3 = nd2Var.s;
        if (i3 == 1) {
            fpbVar.setText(xd6.M0(2131751104, null));
        } else if (i3 == 0) {
            fpbVar.setText(xd6.M0(2131751116, null));
        } else if (i3 == 2) {
            fpbVar.setText(xd6.M0(2131751386, null));
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i == 0) {
            return new ba9(new fpb(context));
        }
        if (i == 1) {
            return new ba9(new oh5(context, 23));
        }
        if (i != 3) {
            return new ba9(new xa0(context, false, false));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        nd2 nd2Var = this.d;
        hl.C2(nd2Var.r);
        frameLayout.addView(nd2Var.r);
        frameLayout.setLayoutParams(new gb9(-1, -2));
        return new ba9(frameLayout);
    }
}
