// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class bf2 extends df9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ cf2 d;

    public bf2(cf2 cf2Var, Context context) {
        this.d = cf2Var;
        this.c = context;
    }

    @Override // df9
    public final int b() {
        cf2 cf2Var = this.d;
        return (!cf2Var.d.isEmpty() ? cf2Var.n.size() + 1 : 0) + 2;
    }

    @Override // df9
    public final int d(int i) {
        if (i == 0) {
            return 3;
        }
        if (i == 1) {
            return 0;
        }
        return i == 2 ? 1 : 2;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        int i2;
        View view = zf9Var.a;
        int d = d(i);
        cf2 cf2Var = this.d;
        if (d != 0) {
            if (d == 1) {
                ((yk5) view).setText(jh6.M0(2131747480, null));
                return;
            } else {
                if (d == 2) {
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) cf2Var.n.get(i - 3);
                    boolean contains = cf2Var.d.contains(tL_availableReaction.reaction);
                    i2 = ((e) cf2Var).currentAccount;
                    ((fc0) view).a(tL_availableReaction, contains, i2);
                    return;
                }
                return;
            }
        }
        rtb rtbVar = (rtb) view;
        hxb.X(rtbVar.getTextView(), jwb.B6, null);
        int i3 = cf2Var.s;
        if (i3 == 1) {
            rtbVar.setText(jh6.M0(2131751106, null));
        } else if (i3 == 0) {
            rtbVar.setText(jh6.M0(2131751118, null));
        } else if (i3 == 2) {
            rtbVar.setText(jh6.M0(2131751388, null));
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i == 0) {
            return new ie9(new rtb(context));
        }
        if (i == 1) {
            return new ie9(new yk5(context, 23));
        }
        if (i != 3) {
            return new ie9(new fc0(context, false, false));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        cf2 cf2Var = this.d;
        am.E2(cf2Var.r);
        frameLayout.addView(cf2Var.r);
        frameLayout.setLayoutParams(new lf9(-1, -2));
        return new ie9(frameLayout);
    }
}
