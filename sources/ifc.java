// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.Locale;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ifc extends xe9 {
    public final Context c;
    public final /* synthetic */ TwoStepVerificationActivity d;

    public ifc(TwoStepVerificationActivity twoStepVerificationActivity, Context context) {
        this.d = twoStepVerificationActivity;
        this.c = context;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return zf9Var.f == 0;
    }

    @Override // df9
    public final int b() {
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (twoStepVerificationActivity.x || twoStepVerificationActivity.E == null) {
            return 0;
        }
        return twoStepVerificationActivity.W;
    }

    @Override // df9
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

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        int i2;
        int i3;
        int i4 = zf9Var.f;
        View view = zf9Var.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (i4 != 0) {
            if (i4 == 1) {
                rtb rtbVar = (rtb) view;
                if (i == twoStepVerificationActivity.L) {
                    rtbVar.setText(jh6.M0(2131745198, null));
                    return;
                }
                if (i == twoStepVerificationActivity.O) {
                    rtbVar.setText(jh6.M0(2131751101, null));
                    return;
                } else {
                    if (i == twoStepVerificationActivity.V) {
                        int max = Math.max(1, twoStepVerificationActivity.E.pending_reset_date - twoStepVerificationActivity.getConnectionsManager().getCurrentTime());
                        rtbVar.setText(jh6.a0("RestorePasswordResetIn", null, 2131745724, max > 86400 ? jh6.G(max / 86400, "Days", new Object[0]) : max >= 3600 ? jh6.G(max / 3600, "Hours", new Object[0]) : String.format(Locale.US, "%02d:%02d", Integer.valueOf(max / 60), Integer.valueOf(max % 60))));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        avb avbVar = (avb) view;
        if (i == twoStepVerificationActivity.T || i == twoStepVerificationActivity.U) {
            hxb.X(avbVar.getTextView(), jwb.q6, null);
        } else {
            hxb.X(avbVar.getTextView(), jwb.G6, null);
        }
        i2 = twoStepVerificationActivity.changePasswordRow;
        if (i == i2) {
            avbVar.b(jh6.M0(2131752516, null), true);
            return;
        }
        if (i == twoStepVerificationActivity.K) {
            avbVar.b(jh6.M0(2131745199, null), true);
            return;
        }
        i3 = twoStepVerificationActivity.turnPasswordOffRow;
        if (i == i3) {
            avbVar.b(jh6.M0(2131743516, null), true);
            return;
        }
        if (i == twoStepVerificationActivity.N) {
            avbVar.b(jh6.M0(2131752506, null), false);
            return;
        }
        if (i == twoStepVerificationActivity.M) {
            avbVar.b(jh6.M0(2131745165, null), false);
        } else if (i == twoStepVerificationActivity.T) {
            avbVar.b(jh6.M0(twoStepVerificationActivity.E.pending_reset_date == 0 ? 2131750545 : 2131745748, null), false);
        } else if (i == twoStepVerificationActivity.U) {
            avbVar.b(jh6.M0(2131752546, null), false);
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View avbVar;
        Context context = this.c;
        if (i != 0) {
            TwoStepVerificationActivity twoStepVerificationActivity = this.d;
            if (i == 2) {
                avbVar = twoStepVerificationActivity.d;
                am.E2(avbVar);
            } else if (i != 3) {
                avbVar = i != 4 ? new rtb(context) : new mka(context, (gp9) null);
            } else {
                avbVar = twoStepVerificationActivity.n;
                am.E2(avbVar);
            }
        } else {
            avbVar = new avb(context);
        }
        ie9 ie9Var = new ie9(avbVar);
        if (i != 2 && i != 3) {
            return ie9Var;
        }
        ie9Var.q(false);
        return ie9Var;
    }
}
