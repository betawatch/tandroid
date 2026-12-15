// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.Locale;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class bhc extends zf9 {
    public final Context c;
    public final /* synthetic */ TwoStepVerificationActivity d;

    public bhc(TwoStepVerificationActivity twoStepVerificationActivity, Context context) {
        this.d = twoStepVerificationActivity;
        this.c = context;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return bh9Var.f == 0;
    }

    @Override // fg9
    public final int b() {
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (twoStepVerificationActivity.x || twoStepVerificationActivity.E == null) {
            return 0;
        }
        return twoStepVerificationActivity.W;
    }

    @Override // fg9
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

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        int i2;
        int i3;
        int i4 = bh9Var.f;
        View view = bh9Var.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (i4 != 0) {
            if (i4 == 1) {
                fvb fvbVar = (fvb) view;
                if (i == twoStepVerificationActivity.L) {
                    fvbVar.setText(fi6.M0(2131745182, null));
                    return;
                }
                if (i == twoStepVerificationActivity.O) {
                    fvbVar.setText(fi6.M0(2131751101, null));
                    return;
                } else {
                    if (i == twoStepVerificationActivity.V) {
                        int max = Math.max(1, twoStepVerificationActivity.E.pending_reset_date - twoStepVerificationActivity.getConnectionsManager().getCurrentTime());
                        fvbVar.setText(fi6.a0("RestorePasswordResetIn", null, 2131745708, max > 86400 ? fi6.G(max / 86400, "Days", new Object[0]) : max >= 3600 ? fi6.G(max / 3600, "Hours", new Object[0]) : String.format(Locale.US, "%02d:%02d", Integer.valueOf(max / 60), Integer.valueOf(max % 60))));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        nwb nwbVar = (nwb) view;
        if (i == twoStepVerificationActivity.T || i == twoStepVerificationActivity.U) {
            xyb.X(nwbVar.getTextView(), vxb.k6, null);
        } else {
            xyb.X(nwbVar.getTextView(), vxb.A6, null);
        }
        i2 = twoStepVerificationActivity.changePasswordRow;
        if (i == i2) {
            nwbVar.b(fi6.M0(2131752516, null), true);
            return;
        }
        if (i == twoStepVerificationActivity.K) {
            nwbVar.b(fi6.M0(2131745183, null), true);
            return;
        }
        i3 = twoStepVerificationActivity.turnPasswordOffRow;
        if (i == i3) {
            nwbVar.b(fi6.M0(2131743500, null), true);
            return;
        }
        if (i == twoStepVerificationActivity.N) {
            nwbVar.b(fi6.M0(2131752506, null), false);
            return;
        }
        if (i == twoStepVerificationActivity.M) {
            nwbVar.b(fi6.M0(2131745149, null), false);
        } else if (i == twoStepVerificationActivity.T) {
            nwbVar.b(fi6.M0(twoStepVerificationActivity.E.pending_reset_date == 0 ? 2131750545 : 2131745732, null), false);
        } else if (i == twoStepVerificationActivity.U) {
            nwbVar.b(fi6.M0(2131752546, null), false);
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        View nwbVar;
        Context context = this.c;
        if (i != 0) {
            TwoStepVerificationActivity twoStepVerificationActivity = this.d;
            if (i == 2) {
                nwbVar = twoStepVerificationActivity.d;
                bm.E2(nwbVar);
            } else if (i != 3) {
                nwbVar = i != 4 ? new fvb(context) : new wla(context, (ms9) null);
            } else {
                nwbVar = twoStepVerificationActivity.n;
                bm.E2(nwbVar);
            }
        } else {
            nwbVar = new nwb(context);
        }
        kf9 kf9Var = new kf9(nwbVar);
        if (i != 2 && i != 3) {
            return kf9Var;
        }
        kf9Var.q(false);
        return kf9Var;
    }
}
