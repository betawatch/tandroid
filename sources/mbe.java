// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.Locale;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class mbe extends no9 {
    public final Context c;
    public final /* synthetic */ TwoStepVerificationActivity d;

    public mbe(TwoStepVerificationActivity twoStepVerificationActivity, Context context) {
        this.d = twoStepVerificationActivity;
        this.c = context;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return pp9Var.f == 0;
    }

    @Override // to9
    public final int b() {
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (twoStepVerificationActivity.x || twoStepVerificationActivity.H == null) {
            return 0;
        }
        return twoStepVerificationActivity.Z;
    }

    @Override // to9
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

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        int i2;
        int i3;
        int i4 = pp9Var.f;
        View view = pp9Var.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (i4 != 0) {
            if (i4 == 1) {
                xod xodVar = (xod) view;
                if (i == twoStepVerificationActivity.O) {
                    xodVar.setText(qo6.M0(2131745104, null));
                    return;
                }
                if (i == twoStepVerificationActivity.R) {
                    xodVar.setText(qo6.M0(2131751065, null));
                    return;
                } else {
                    if (i == twoStepVerificationActivity.Y) {
                        int max = Math.max(1, twoStepVerificationActivity.H.pending_reset_date - twoStepVerificationActivity.getConnectionsManager().getCurrentTime());
                        xodVar.setText(qo6.a0("RestorePasswordResetIn", null, 2131745630, max > 86400 ? qo6.G(max / 86400, "Days", new Object[0]) : max >= 3600 ? qo6.G(max / 3600, "Hours", new Object[0]) : String.format(Locale.US, "%02d:%02d", Integer.valueOf(max / 60), Integer.valueOf(max % 60))));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        fqd fqdVar = (fqd) view;
        if (i == twoStepVerificationActivity.W || i == twoStepVerificationActivity.X) {
            qsd.X(fqdVar.getTextView(), ord.k6, null);
        } else {
            qsd.X(fqdVar.getTextView(), ord.A6, null);
        }
        i2 = twoStepVerificationActivity.changePasswordRow;
        if (i == i2) {
            fqdVar.b(qo6.M0(2131752484, null), true);
            return;
        }
        if (i == twoStepVerificationActivity.N) {
            fqdVar.b(qo6.M0(2131745105, null), true);
            return;
        }
        i3 = twoStepVerificationActivity.turnPasswordOffRow;
        if (i == i3) {
            fqdVar.b(qo6.M0(2131743391, null), true);
            return;
        }
        if (i == twoStepVerificationActivity.Q) {
            fqdVar.b(qo6.M0(2131752474, null), false);
            return;
        }
        if (i == twoStepVerificationActivity.P) {
            fqdVar.b(qo6.M0(2131745071, null), false);
        } else if (i == twoStepVerificationActivity.W) {
            fqdVar.b(qo6.M0(twoStepVerificationActivity.H.pending_reset_date == 0 ? 2131750509 : 2131745654, null), false);
        } else if (i == twoStepVerificationActivity.X) {
            fqdVar.b(qo6.M0(2131752514, null), false);
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View fqdVar;
        Context context = this.c;
        if (i != 0) {
            TwoStepVerificationActivity twoStepVerificationActivity = this.d;
            if (i == 2) {
                fqdVar = twoStepVerificationActivity.d;
                an.F2(fqdVar);
            } else if (i != 3) {
                fqdVar = i != 4 ? new xod(context) : new iva(context, (de9) null);
            } else {
                fqdVar = twoStepVerificationActivity.n;
                an.F2(fqdVar);
            }
        } else {
            fqdVar = new fqd(context);
        }
        yn9 yn9Var = new yn9(fqdVar);
        if (i != 2 && i != 3) {
            return yn9Var;
        }
        yn9Var.q(false);
        return yn9Var;
    }
}
