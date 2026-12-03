// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class adc extends lc9 {
    public final Context c;
    public final /* synthetic */ TwoStepVerificationActivity d;

    public adc(TwoStepVerificationActivity twoStepVerificationActivity, Context context) {
        this.d = twoStepVerificationActivity;
        this.c = context;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return pd9Var.f == 0;
    }

    @Override // sc9
    public final int b() {
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (twoStepVerificationActivity.H || twoStepVerificationActivity.J == null) {
            return 0;
        }
        return twoStepVerificationActivity.U;
    }

    @Override // sc9
    public final int d(int i) {
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        return (i == twoStepVerificationActivity.Q || i == twoStepVerificationActivity.T) ? 1 : 0;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        int i2;
        int i3;
        int i4 = pd9Var.f;
        View view = pd9Var.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (i4 != 0) {
            if (i4 == 1) {
                grb grbVar = (grb) view;
                if (i == twoStepVerificationActivity.Q) {
                    grbVar.setText(qf6.M0(2131745260, null));
                    return;
                } else {
                    if (i == twoStepVerificationActivity.T) {
                        grbVar.setText(qf6.M0(2131751099, null));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        osb osbVar = (osb) view;
        int i5 = wtb.G6;
        osbVar.setTag(Integer.valueOf(i5));
        uub.X(osbVar.getTextView(), i5, null);
        i2 = twoStepVerificationActivity.changePasswordRow;
        if (i == i2) {
            osbVar.b(qf6.M0(2131752514, null), true);
            return;
        }
        if (i == twoStepVerificationActivity.P) {
            osbVar.b(qf6.M0(2131745261, null), true);
            return;
        }
        i3 = twoStepVerificationActivity.turnPasswordOffRow;
        if (i == i3) {
            osbVar.b(qf6.M0(2131743580, null), true);
        } else if (i == twoStepVerificationActivity.S) {
            osbVar.b(qf6.M0(2131752504, null), false);
        } else if (i == twoStepVerificationActivity.R) {
            osbVar.b(qf6.M0(2131745227, null), false);
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View osbVar;
        Context context = this.c;
        if (i != 0) {
            osbVar = new grb(context);
        } else {
            osbVar = new osb(context);
            uub.h(wtb.d6, null, osbVar);
        }
        return new wb9(osbVar);
    }
}
