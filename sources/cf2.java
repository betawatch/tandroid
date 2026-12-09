// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class cf2 extends mf9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ df2 d;

    public cf2(df2 df2Var, Context context) {
        this.d = df2Var;
        this.c = context;
    }

    @Override // mf9
    public final int b() {
        df2 df2Var = this.d;
        return (!df2Var.d.isEmpty() ? df2Var.n.size() + 1 : 0) + 2;
    }

    @Override // mf9
    public final int d(int i) {
        if (i == 0) {
            return 3;
        }
        if (i == 1) {
            return 0;
        }
        return i == 2 ? 1 : 2;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        int i2;
        View view = ig9Var.a;
        int d = d(i);
        df2 df2Var = this.d;
        if (d != 0) {
            if (d == 1) {
                ((zk5) view).setText(kh6.M0(2131747488, null));
                return;
            } else {
                if (d == 2) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) df2Var.n.get(i - 3);
                    boolean contains = df2Var.d.contains(tL_availableReaction.reaction);
                    i2 = ((e) df2Var).currentAccount;
                    ((fc0) view).a(tL_availableReaction, contains, i2);
                    return;
                }
                return;
            }
        }
        wtb wtbVar = (wtb) view;
        lxb.X(wtbVar.getTextView(), nwb.B6, null);
        int i3 = df2Var.s;
        if (i3 == 1) {
            wtbVar.setText(kh6.M0(2131751105, null));
        } else if (i3 == 0) {
            wtbVar.setText(kh6.M0(2131751117, null));
        } else if (i3 == 2) {
            wtbVar.setText(kh6.M0(2131751387, null));
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i == 0) {
            return new re9(new wtb(context));
        }
        if (i == 1) {
            return new re9(new zk5(context, 23));
        }
        if (i != 3) {
            return new re9(new fc0(context, false, false));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        df2 df2Var = this.d;
        bm.E2(df2Var.r);
        frameLayout.addView(df2Var.r);
        frameLayout.setLayoutParams(new uf9(-1, -2));
        return new re9(frameLayout);
    }
}
