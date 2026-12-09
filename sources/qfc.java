// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class qfc extends gf9 {
    public final Context c;
    public final /* synthetic */ TwoStepVerificationActivity d;

    public qfc(TwoStepVerificationActivity twoStepVerificationActivity, Context context) {
        this.d = twoStepVerificationActivity;
        this.c = context;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return ig9Var.f == 0;
    }

    @Override // mf9
    public final int b() {
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (twoStepVerificationActivity.H || twoStepVerificationActivity.J == null) {
            return 0;
        }
        return twoStepVerificationActivity.U;
    }

    @Override // mf9
    public final int d(int i) {
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        return (i == twoStepVerificationActivity.Q || i == twoStepVerificationActivity.T) ? 1 : 0;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        int i2;
        int i3;
        int i4 = ig9Var.f;
        View view = ig9Var.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (i4 != 0) {
            if (i4 == 1) {
                wtb wtbVar = (wtb) view;
                if (i == twoStepVerificationActivity.Q) {
                    wtbVar.setText(kh6.M0(2131745212, null));
                    return;
                } else {
                    if (i == twoStepVerificationActivity.T) {
                        wtbVar.setText(kh6.M0(2131751100, null));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        evb evbVar = (evb) view;
        int i5 = nwb.G6;
        evbVar.setTag(Integer.valueOf(i5));
        lxb.X(evbVar.getTextView(), i5, null);
        i2 = twoStepVerificationActivity.changePasswordRow;
        if (i == i2) {
            evbVar.b(kh6.M0(2131752515, null), true);
            return;
        }
        if (i == twoStepVerificationActivity.P) {
            evbVar.b(kh6.M0(2131745213, null), true);
            return;
        }
        i3 = twoStepVerificationActivity.turnPasswordOffRow;
        if (i == i3) {
            evbVar.b(kh6.M0(2131743530, null), true);
        } else if (i == twoStepVerificationActivity.S) {
            evbVar.b(kh6.M0(2131752505, null), false);
        } else if (i == twoStepVerificationActivity.R) {
            evbVar.b(kh6.M0(2131745179, null), false);
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        View evbVar;
        Context context = this.c;
        if (i != 0) {
            evbVar = new wtb(context);
        } else {
            evbVar = new evb(context);
            lxb.h(nwb.d6, null, evbVar);
        }
        return new re9(evbVar);
    }
}
