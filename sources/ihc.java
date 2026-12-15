// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.Locale;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ihc extends cg9 {
    public final Context c;
    public final /* synthetic */ TwoStepVerificationActivity d;

    public ihc(TwoStepVerificationActivity twoStepVerificationActivity, Context context) {
        this.d = twoStepVerificationActivity;
        this.c = context;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        return eh9Var.f == 0;
    }

    @Override // ig9
    public final int b() {
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (twoStepVerificationActivity.x || twoStepVerificationActivity.E == null) {
            return 0;
        }
        return twoStepVerificationActivity.W;
    }

    @Override // ig9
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

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        int i2;
        int i3;
        int i4 = eh9Var.f;
        View view = eh9Var.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (i4 != 0) {
            if (i4 == 1) {
                mvb mvbVar = (mvb) view;
                if (i == twoStepVerificationActivity.L) {
                    mvbVar.setText(hi6.M0(2131745182, null));
                    return;
                }
                if (i == twoStepVerificationActivity.O) {
                    mvbVar.setText(hi6.M0(2131751101, null));
                    return;
                } else {
                    if (i == twoStepVerificationActivity.V) {
                        int max = Math.max(1, twoStepVerificationActivity.E.pending_reset_date - twoStepVerificationActivity.getConnectionsManager().getCurrentTime());
                        mvbVar.setText(hi6.a0("RestorePasswordResetIn", null, 2131745708, max > 86400 ? hi6.G(max / 86400, "Days", new Object[0]) : max >= 3600 ? hi6.G(max / 3600, "Hours", new Object[0]) : String.format(Locale.US, "%02d:%02d", Integer.valueOf(max / 60), Integer.valueOf(max % 60))));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        uwb uwbVar = (uwb) view;
        if (i == twoStepVerificationActivity.T || i == twoStepVerificationActivity.U) {
            ezb.X(uwbVar.getTextView(), cyb.k6, null);
        } else {
            ezb.X(uwbVar.getTextView(), cyb.A6, null);
        }
        i2 = twoStepVerificationActivity.changePasswordRow;
        if (i == i2) {
            uwbVar.b(hi6.M0(2131752516, null), true);
            return;
        }
        if (i == twoStepVerificationActivity.K) {
            uwbVar.b(hi6.M0(2131745183, null), true);
            return;
        }
        i3 = twoStepVerificationActivity.turnPasswordOffRow;
        if (i == i3) {
            uwbVar.b(hi6.M0(2131743500, null), true);
            return;
        }
        if (i == twoStepVerificationActivity.N) {
            uwbVar.b(hi6.M0(2131752506, null), false);
            return;
        }
        if (i == twoStepVerificationActivity.M) {
            uwbVar.b(hi6.M0(2131745149, null), false);
        } else if (i == twoStepVerificationActivity.T) {
            uwbVar.b(hi6.M0(twoStepVerificationActivity.E.pending_reset_date == 0 ? 2131750545 : 2131745732, null), false);
        } else if (i == twoStepVerificationActivity.U) {
            uwbVar.b(hi6.M0(2131752546, null), false);
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        View uwbVar;
        Context context = this.c;
        if (i != 0) {
            TwoStepVerificationActivity twoStepVerificationActivity = this.d;
            if (i == 2) {
                uwbVar = twoStepVerificationActivity.d;
                bm.E2(uwbVar);
            } else if (i != 3) {
                uwbVar = i != 4 ? new mvb(context) : new zla(context, (ps9) null);
            } else {
                uwbVar = twoStepVerificationActivity.n;
                bm.E2(uwbVar);
            }
        } else {
            uwbVar = new uwb(context);
        }
        nf9 nf9Var = new nf9(uwbVar);
        if (i != 2 && i != 3) {
            return nf9Var;
        }
        nf9Var.q(false);
        return nf9Var;
    }
}
