// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class dcc extends sb9 {
    public final Context c;
    public final /* synthetic */ TwoStepVerificationActivity d;

    public dcc(TwoStepVerificationActivity twoStepVerificationActivity, Context context) {
        this.d = twoStepVerificationActivity;
        this.c = context;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return yc9Var.f == 0;
    }

    @Override // bc9
    public final int b() {
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (twoStepVerificationActivity.H || twoStepVerificationActivity.J == null) {
            return 0;
        }
        return twoStepVerificationActivity.U;
    }

    @Override // bc9
    public final int d(int i) {
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        return (i == twoStepVerificationActivity.Q || i == twoStepVerificationActivity.T) ? 1 : 0;
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        int i2;
        int i3;
        int i4 = yc9Var.f;
        View view = yc9Var.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (i4 != 0) {
            if (i4 == 1) {
                lqb lqbVar = (lqb) view;
                if (i == twoStepVerificationActivity.Q) {
                    lqbVar.setText(ve6.M0(2131745268, null));
                    return;
                } else {
                    if (i == twoStepVerificationActivity.T) {
                        lqbVar.setText(ve6.M0(2131751099, null));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        trb trbVar = (trb) view;
        int i5 = ctb.G6;
        trbVar.setTag(Integer.valueOf(i5));
        aub.X(trbVar.getTextView(), i5, null);
        i2 = twoStepVerificationActivity.changePasswordRow;
        if (i == i2) {
            trbVar.b(ve6.M0(2131752514, null), true);
            return;
        }
        if (i == twoStepVerificationActivity.P) {
            trbVar.b(ve6.M0(2131745269, null), true);
            return;
        }
        i3 = twoStepVerificationActivity.turnPasswordOffRow;
        if (i == i3) {
            trbVar.b(ve6.M0(2131743589, null), true);
        } else if (i == twoStepVerificationActivity.S) {
            trbVar.b(ve6.M0(2131752504, null), false);
        } else if (i == twoStepVerificationActivity.R) {
            trbVar.b(ve6.M0(2131745235, null), false);
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        View trbVar;
        Context context = this.c;
        if (i != 0) {
            trbVar = new lqb(context);
        } else {
            trbVar = new trb(context);
            aub.h(ctb.d6, null, trbVar);
        }
        return new db9(trbVar);
    }
}
