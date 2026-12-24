// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.Locale;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class isc extends to9 {
    public final Context c;
    public final /* synthetic */ TwoStepVerificationActivity d;

    public isc(TwoStepVerificationActivity twoStepVerificationActivity, Context context) {
        this.d = twoStepVerificationActivity;
        this.c = context;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return vp9Var.f == 0;
    }

    @Override // zo9
    public final int b() {
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (twoStepVerificationActivity.x || twoStepVerificationActivity.H == null) {
            return 0;
        }
        return twoStepVerificationActivity.Z;
    }

    @Override // zo9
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

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        int i2;
        int i3;
        int i4 = vp9Var.f;
        View view = vp9Var.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (i4 != 0) {
            if (i4 == 1) {
                s5c s5cVar = (s5c) view;
                if (i == twoStepVerificationActivity.O) {
                    s5cVar.setText(xo6.M0(2131745101, null));
                    return;
                }
                if (i == twoStepVerificationActivity.R) {
                    s5cVar.setText(xo6.M0(2131751065, null));
                    return;
                } else {
                    if (i == twoStepVerificationActivity.Y) {
                        int max = Math.max(1, twoStepVerificationActivity.H.pending_reset_date - twoStepVerificationActivity.getConnectionsManager().getCurrentTime());
                        s5cVar.setText(xo6.a0("RestorePasswordResetIn", null, 2131745627, max > 86400 ? xo6.G(max / 86400, "Days", new Object[0]) : max >= 3600 ? xo6.G(max / 3600, "Hours", new Object[0]) : String.format(Locale.US, "%02d:%02d", Integer.valueOf(max / 60), Integer.valueOf(max % 60))));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        b7c b7cVar = (b7c) view;
        if (i == twoStepVerificationActivity.W || i == twoStepVerificationActivity.X) {
            n9c.X(b7cVar.getTextView(), l8c.k6, null);
        } else {
            n9c.X(b7cVar.getTextView(), l8c.A6, null);
        }
        i2 = twoStepVerificationActivity.changePasswordRow;
        if (i == i2) {
            b7cVar.b(xo6.M0(2131752484, null), true);
            return;
        }
        if (i == twoStepVerificationActivity.N) {
            b7cVar.b(xo6.M0(2131745102, null), true);
            return;
        }
        i3 = twoStepVerificationActivity.turnPasswordOffRow;
        if (i == i3) {
            b7cVar.b(xo6.M0(2131743388, null), true);
            return;
        }
        if (i == twoStepVerificationActivity.Q) {
            b7cVar.b(xo6.M0(2131752474, null), false);
            return;
        }
        if (i == twoStepVerificationActivity.P) {
            b7cVar.b(xo6.M0(2131745068, null), false);
        } else if (i == twoStepVerificationActivity.W) {
            b7cVar.b(xo6.M0(twoStepVerificationActivity.H.pending_reset_date == 0 ? 2131750509 : 2131745651, null), false);
        } else if (i == twoStepVerificationActivity.X) {
            b7cVar.b(xo6.M0(2131752514, null), false);
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View b7cVar;
        Context context = this.c;
        if (i != 0) {
            TwoStepVerificationActivity twoStepVerificationActivity = this.d;
            if (i == 2) {
                b7cVar = twoStepVerificationActivity.d;
                cn.F2(b7cVar);
            } else if (i != 3) {
                b7cVar = i != 4 ? new s5c(context) : new qva(context, (dg9) null);
            } else {
                b7cVar = twoStepVerificationActivity.n;
                cn.F2(b7cVar);
            }
        } else {
            b7cVar = new b7c(context);
        }
        eo9 eo9Var = new eo9(b7cVar);
        if (i != 2 && i != 3) {
            return eo9Var;
        }
        eo9Var.q(false);
        return eo9Var;
    }
}
