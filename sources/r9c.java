// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class r9c extends k99 {
    public final Context c;
    public final /* synthetic */ TwoStepVerificationActivity d;

    public r9c(TwoStepVerificationActivity twoStepVerificationActivity, Context context) {
        this.d = twoStepVerificationActivity;
        this.c = context;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return na9Var.f == 0;
    }

    @Override // r99
    public final int b() {
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (twoStepVerificationActivity.H || twoStepVerificationActivity.J == null) {
            return 0;
        }
        return twoStepVerificationActivity.U;
    }

    @Override // r99
    public final int d(int i) {
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        return (i == twoStepVerificationActivity.Q || i == twoStepVerificationActivity.T) ? 1 : 0;
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        int i2;
        int i3;
        int i4 = na9Var.f;
        View view = na9Var.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (i4 != 0) {
            if (i4 == 1) {
                xnb xnbVar = (xnb) view;
                if (i == twoStepVerificationActivity.Q) {
                    xnbVar.setText(sc6.M0(2131745268, null));
                    return;
                } else {
                    if (i == twoStepVerificationActivity.T) {
                        xnbVar.setText(sc6.M0(2131751099, null));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        gpb gpbVar = (gpb) view;
        int i5 = pqb.G6;
        gpbVar.setTag(Integer.valueOf(i5));
        nrb.X(gpbVar.getTextView(), i5, null);
        i2 = twoStepVerificationActivity.changePasswordRow;
        if (i == i2) {
            gpbVar.b(sc6.M0(2131752514, null), true);
            return;
        }
        if (i == twoStepVerificationActivity.P) {
            gpbVar.b(sc6.M0(2131745269, null), true);
            return;
        }
        i3 = twoStepVerificationActivity.turnPasswordOffRow;
        if (i == i3) {
            gpbVar.b(sc6.M0(2131743589, null), true);
        } else if (i == twoStepVerificationActivity.S) {
            gpbVar.b(sc6.M0(2131752504, null), false);
        } else if (i == twoStepVerificationActivity.R) {
            gpbVar.b(sc6.M0(2131745235, null), false);
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View gpbVar;
        Context context = this.c;
        if (i != 0) {
            gpbVar = new xnb(context);
        } else {
            gpbVar = new gpb(context);
            nrb.h(pqb.d6, null, gpbVar);
        }
        return new v89(gpbVar);
    }
}
