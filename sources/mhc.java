// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.Locale;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class mhc extends fg9 {
    public final Context c;
    public final /* synthetic */ TwoStepVerificationActivity d;

    public mhc(TwoStepVerificationActivity twoStepVerificationActivity, Context context) {
        this.d = twoStepVerificationActivity;
        this.c = context;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        return hh9Var.f == 0;
    }

    @Override // lg9
    public final int b() {
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (twoStepVerificationActivity.x || twoStepVerificationActivity.E == null) {
            return 0;
        }
        return twoStepVerificationActivity.W;
    }

    @Override // lg9
    public final int d(int i) {
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (i == twoStepVerificationActivity.L || i == twoStepVerificationActivity.O || i == twoStepVerificationActivity.V) {
            return 1;
        }
        if (i == twoStepVerificationActivity.P) {
            return 2;
        }
        if (i == twoStepVerificationActivity.R) {
            return 3;
        }
        return i == twoStepVerificationActivity.S ? 4 : 0;
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        int i2;
        int i3;
        int i4 = hh9Var.f;
        View view = hh9Var.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (i4 != 0) {
            if (i4 == 1) {
                qvb qvbVar = (qvb) view;
                if (i == twoStepVerificationActivity.L) {
                    qvbVar.setText(ki6.M0(2131745182, null));
                    return;
                }
                if (i == twoStepVerificationActivity.O) {
                    qvbVar.setText(ki6.M0(2131751101, null));
                    return;
                } else {
                    if (i == twoStepVerificationActivity.V) {
                        int max = Math.max(1, twoStepVerificationActivity.E.pending_reset_date - twoStepVerificationActivity.getConnectionsManager().getCurrentTime());
                        qvbVar.setText(ki6.a0("RestorePasswordResetIn", null, 2131745708, max > 86400 ? ki6.G(max / 86400, "Days", new Object[0]) : max >= 3600 ? ki6.G(max / 3600, "Hours", new Object[0]) : String.format(Locale.US, "%02d:%02d", Integer.valueOf(max / 60), Integer.valueOf(max % 60))));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        ywb ywbVar = (ywb) view;
        if (i == twoStepVerificationActivity.T || i == twoStepVerificationActivity.U) {
            izb.X(ywbVar.getTextView(), gyb.k6, null);
        } else {
            izb.X(ywbVar.getTextView(), gyb.A6, null);
        }
        i2 = twoStepVerificationActivity.changePasswordRow;
        if (i == i2) {
            ywbVar.b(ki6.M0(2131752516, null), true);
            return;
        }
        if (i == twoStepVerificationActivity.K) {
            ywbVar.b(ki6.M0(2131745183, null), true);
            return;
        }
        i3 = twoStepVerificationActivity.turnPasswordOffRow;
        if (i == i3) {
            ywbVar.b(ki6.M0(2131743500, null), true);
            return;
        }
        if (i == twoStepVerificationActivity.N) {
            ywbVar.b(ki6.M0(2131752506, null), false);
            return;
        }
        if (i == twoStepVerificationActivity.M) {
            ywbVar.b(ki6.M0(2131745149, null), false);
        } else if (i == twoStepVerificationActivity.T) {
            ywbVar.b(ki6.M0(twoStepVerificationActivity.E.pending_reset_date == 0 ? 2131750545 : 2131745732, null), false);
        } else if (i == twoStepVerificationActivity.U) {
            ywbVar.b(ki6.M0(2131752546, null), false);
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View ywbVar;
        Context context = this.c;
        if (i != 0) {
            TwoStepVerificationActivity twoStepVerificationActivity = this.d;
            if (i == 2) {
                ywbVar = twoStepVerificationActivity.d;
                bm.E2(ywbVar);
            } else if (i != 3) {
                ywbVar = i != 4 ? new qvb(context) : new cma(context, (ss9) null);
            } else {
                ywbVar = twoStepVerificationActivity.n;
                bm.E2(ywbVar);
            }
        } else {
            ywbVar = new ywb(context);
        }
        qf9 qf9Var = new qf9(ywbVar);
        if (i != 2 && i != 3) {
            return qf9Var;
        }
        qf9Var.q(false);
        return qf9Var;
    }
}
