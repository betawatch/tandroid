// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.Locale;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class aae extends on9 {
    public final Context c;
    public final /* synthetic */ TwoStepVerificationActivity d;

    public aae(TwoStepVerificationActivity twoStepVerificationActivity, Context context) {
        this.d = twoStepVerificationActivity;
        this.c = context;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return qo9Var.f == 0;
    }

    @Override // un9
    public final int b() {
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (twoStepVerificationActivity.x || twoStepVerificationActivity.H == null) {
            return 0;
        }
        return twoStepVerificationActivity.Z;
    }

    @Override // un9
    public final int d(int i) {
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (i == twoStepVerificationActivity.O || i == twoStepVerificationActivity.R || i == twoStepVerificationActivity.Y) {
            return 1;
        }
        if (i == twoStepVerificationActivity.S) {
            return 2;
        }
        if (i == twoStepVerificationActivity.U) {
            return 3;
        }
        return i == twoStepVerificationActivity.V ? 4 : 0;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        int i2;
        int i3;
        int i4 = qo9Var.f;
        View view = qo9Var.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (i4 != 0) {
            if (i4 == 1) {
                ond ondVar = (ond) view;
                if (i == twoStepVerificationActivity.O) {
                    ondVar.setText(oo6.M0(2131745104, null));
                    return;
                }
                if (i == twoStepVerificationActivity.R) {
                    ondVar.setText(oo6.M0(2131751065, null));
                    return;
                } else {
                    if (i == twoStepVerificationActivity.Y) {
                        int max = Math.max(1, twoStepVerificationActivity.H.pending_reset_date - twoStepVerificationActivity.getConnectionsManager().getCurrentTime());
                        ondVar.setText(oo6.a0("RestorePasswordResetIn", null, 2131745630, max > 86400 ? oo6.G(max / 86400, "Days", new Object[0]) : max >= 3600 ? oo6.G(max / 3600, "Hours", new Object[0]) : String.format(Locale.US, "%02d:%02d", Integer.valueOf(max / 60), Integer.valueOf(max % 60))));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        wod wodVar = (wod) view;
        if (i == twoStepVerificationActivity.W || i == twoStepVerificationActivity.X) {
            hrd.X(wodVar.getTextView(), fqd.k6, null);
        } else {
            hrd.X(wodVar.getTextView(), fqd.A6, null);
        }
        i2 = twoStepVerificationActivity.changePasswordRow;
        if (i == i2) {
            wodVar.b(oo6.M0(2131752484, null), true);
            return;
        }
        if (i == twoStepVerificationActivity.N) {
            wodVar.b(oo6.M0(2131745105, null), true);
            return;
        }
        i3 = twoStepVerificationActivity.turnPasswordOffRow;
        if (i == i3) {
            wodVar.b(oo6.M0(2131743391, null), true);
            return;
        }
        if (i == twoStepVerificationActivity.Q) {
            wodVar.b(oo6.M0(2131752474, null), false);
            return;
        }
        if (i == twoStepVerificationActivity.P) {
            wodVar.b(oo6.M0(2131745071, null), false);
        } else if (i == twoStepVerificationActivity.W) {
            wodVar.b(oo6.M0(twoStepVerificationActivity.H.pending_reset_date == 0 ? 2131750509 : 2131745654, null), false);
        } else if (i == twoStepVerificationActivity.X) {
            wodVar.b(oo6.M0(2131752514, null), false);
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View wodVar;
        Context context = this.c;
        if (i != 0) {
            TwoStepVerificationActivity twoStepVerificationActivity = this.d;
            if (i == 2) {
                wodVar = twoStepVerificationActivity.d;
                an.F2(wodVar);
            } else if (i != 3) {
                wodVar = i != 4 ? new ond(context) : new iua(context, (dd9) null);
            } else {
                wodVar = twoStepVerificationActivity.n;
                an.F2(wodVar);
            }
        } else {
            wodVar = new wod(context);
        }
        zm9 zm9Var = new zm9(wodVar);
        if (i != 2 && i != 3) {
            return zm9Var;
        }
        zm9Var.q(false);
        return zm9Var;
    }
}
