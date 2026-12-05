// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class pec extends sd9 {
    public final Context c;
    public final /* synthetic */ TwoStepVerificationActivity d;

    public pec(TwoStepVerificationActivity twoStepVerificationActivity, Context context) {
        this.d = twoStepVerificationActivity;
        this.c = context;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return ue9Var.f == 0;
    }

    @Override // yd9
    public final int b() {
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (twoStepVerificationActivity.H || twoStepVerificationActivity.J == null) {
            return 0;
        }
        return twoStepVerificationActivity.U;
    }

    @Override // yd9
    public final int d(int i) {
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        return (i == twoStepVerificationActivity.Q || i == twoStepVerificationActivity.T) ? 1 : 0;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        int i2;
        int i3;
        int i4 = ue9Var.f;
        View view = ue9Var.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (i4 != 0) {
            if (i4 == 1) {
                tsb tsbVar = (tsb) view;
                if (i == twoStepVerificationActivity.Q) {
                    tsbVar.setText(ag6.M0(2131745220, null));
                    return;
                } else {
                    if (i == twoStepVerificationActivity.T) {
                        tsbVar.setText(ag6.M0(2131751099, null));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        bub bubVar = (bub) view;
        int i5 = lvb.G6;
        bubVar.setTag(Integer.valueOf(i5));
        jwb.X(bubVar.getTextView(), i5, null);
        i2 = twoStepVerificationActivity.changePasswordRow;
        if (i == i2) {
            bubVar.b(ag6.M0(2131752514, null), true);
            return;
        }
        if (i == twoStepVerificationActivity.P) {
            bubVar.b(ag6.M0(2131745221, null), true);
            return;
        }
        i3 = twoStepVerificationActivity.turnPasswordOffRow;
        if (i == i3) {
            bubVar.b(ag6.M0(2131743538, null), true);
        } else if (i == twoStepVerificationActivity.S) {
            bubVar.b(ag6.M0(2131752504, null), false);
        } else if (i == twoStepVerificationActivity.R) {
            bubVar.b(ag6.M0(2131745187, null), false);
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View bubVar;
        Context context = this.c;
        if (i != 0) {
            bubVar = new tsb(context);
        } else {
            bubVar = new bub(context);
            jwb.h(lvb.d6, null, bubVar);
        }
        return new dd9(bubVar);
    }
}
