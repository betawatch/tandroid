// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class bac extends t99 {
    public final Context c;
    public final /* synthetic */ TwoStepVerificationActivity d;

    public bac(TwoStepVerificationActivity twoStepVerificationActivity, Context context) {
        this.d = twoStepVerificationActivity;
        this.c = context;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return xa9Var.f == 0;
    }

    @Override // aa9
    public final int b() {
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (twoStepVerificationActivity.H || twoStepVerificationActivity.J == null) {
            return 0;
        }
        return twoStepVerificationActivity.U;
    }

    @Override // aa9
    public final int d(int i) {
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        return (i == twoStepVerificationActivity.Q || i == twoStepVerificationActivity.T) ? 1 : 0;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        int i2;
        int i3;
        int i4 = xa9Var.f;
        View view = xa9Var.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (i4 != 0) {
            if (i4 == 1) {
                job jobVar = (job) view;
                if (i == twoStepVerificationActivity.Q) {
                    jobVar.setText(nd6.M0(2131745244, null));
                    return;
                } else {
                    if (i == twoStepVerificationActivity.T) {
                        jobVar.setText(nd6.M0(2131751075, null));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        rpb rpbVar = (rpb) view;
        int i5 = brb.G6;
        rpbVar.setTag(Integer.valueOf(i5));
        asb.X(rpbVar.getTextView(), i5, null);
        i2 = twoStepVerificationActivity.changePasswordRow;
        if (i == i2) {
            rpbVar.b(nd6.M0(2131752490, null), true);
            return;
        }
        if (i == twoStepVerificationActivity.P) {
            rpbVar.b(nd6.M0(2131745245, null), true);
            return;
        }
        i3 = twoStepVerificationActivity.turnPasswordOffRow;
        if (i == i3) {
            rpbVar.b(nd6.M0(2131743565, null), true);
        } else if (i == twoStepVerificationActivity.S) {
            rpbVar.b(nd6.M0(2131752480, null), false);
        } else if (i == twoStepVerificationActivity.R) {
            rpbVar.b(nd6.M0(2131745211, null), false);
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View rpbVar;
        Context context = this.c;
        if (i != 0) {
            rpbVar = new job(context);
        } else {
            rpbVar = new rpb(context);
            asb.h(brb.d6, null, rpbVar);
        }
        return new e99(rpbVar);
    }
}
