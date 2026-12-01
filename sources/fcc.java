// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class fcc extends tb9 {
    public final Context c;
    public final /* synthetic */ TwoStepVerificationActivity d;

    public fcc(TwoStepVerificationActivity twoStepVerificationActivity, Context context) {
        this.d = twoStepVerificationActivity;
        this.c = context;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return zc9Var.f == 0;
    }

    @Override // cc9
    public final int b() {
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (twoStepVerificationActivity.H || twoStepVerificationActivity.J == null) {
            return 0;
        }
        return twoStepVerificationActivity.U;
    }

    @Override // cc9
    public final int d(int i) {
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        return (i == twoStepVerificationActivity.Q || i == twoStepVerificationActivity.T) ? 1 : 0;
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        int i2;
        int i3;
        int i4 = zc9Var.f;
        View view = zc9Var.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (i4 != 0) {
            if (i4 == 1) {
                nqb nqbVar = (nqb) view;
                if (i == twoStepVerificationActivity.Q) {
                    nqbVar.setText(ue6.M0(2131745266, null));
                    return;
                } else {
                    if (i == twoStepVerificationActivity.T) {
                        nqbVar.setText(ue6.M0(2131751099, null));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        vrb vrbVar = (vrb) view;
        int i5 = etb.G6;
        vrbVar.setTag(Integer.valueOf(i5));
        cub.X(vrbVar.getTextView(), i5, null);
        i2 = twoStepVerificationActivity.changePasswordRow;
        if (i == i2) {
            vrbVar.b(ue6.M0(2131752514, null), true);
            return;
        }
        if (i == twoStepVerificationActivity.P) {
            vrbVar.b(ue6.M0(2131745267, null), true);
            return;
        }
        i3 = twoStepVerificationActivity.turnPasswordOffRow;
        if (i == i3) {
            vrbVar.b(ue6.M0(2131743587, null), true);
        } else if (i == twoStepVerificationActivity.S) {
            vrbVar.b(ue6.M0(2131752504, null), false);
        } else if (i == twoStepVerificationActivity.R) {
            vrbVar.b(ue6.M0(2131745233, null), false);
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View vrbVar;
        Context context = this.c;
        if (i != 0) {
            vrbVar = new nqb(context);
        } else {
            vrbVar = new vrb(context);
            cub.h(etb.d6, null, vrbVar);
        }
        return new eb9(vrbVar);
    }
}
