// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.Locale;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class bqc extends an9 {
    public final Context c;
    public final /* synthetic */ TwoStepVerificationActivity d;

    public bqc(TwoStepVerificationActivity twoStepVerificationActivity, Context context) {
        this.d = twoStepVerificationActivity;
        this.c = context;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return co9Var.f == 0;
    }

    @Override // gn9
    public final int b() {
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (twoStepVerificationActivity.x || twoStepVerificationActivity.H == null) {
            return 0;
        }
        return twoStepVerificationActivity.Z;
    }

    @Override // gn9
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

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        int i2;
        int i3;
        int i4 = co9Var.f;
        View view = co9Var.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (i4 != 0) {
            if (i4 == 1) {
                r3c r3cVar = (r3c) view;
                if (i == twoStepVerificationActivity.O) {
                    r3cVar.setText(on6.M0(2131745146, null));
                    return;
                }
                if (i == twoStepVerificationActivity.R) {
                    r3cVar.setText(on6.M0(2131751101, null));
                    return;
                } else {
                    if (i == twoStepVerificationActivity.Y) {
                        int max = Math.max(1, twoStepVerificationActivity.H.pending_reset_date - twoStepVerificationActivity.getConnectionsManager().getCurrentTime());
                        r3cVar.setText(on6.a0("RestorePasswordResetIn", null, 2131745672, max > 86400 ? on6.G(max / 86400, "Days", new Object[0]) : max >= 3600 ? on6.G(max / 3600, "Hours", new Object[0]) : String.format(Locale.US, "%02d:%02d", Integer.valueOf(max / 60), Integer.valueOf(max % 60))));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        z4c z4cVar = (z4c) view;
        if (i == twoStepVerificationActivity.W || i == twoStepVerificationActivity.X) {
            m7c.X(z4cVar.getTextView(), j6c.k6, null);
        } else {
            m7c.X(z4cVar.getTextView(), j6c.A6, null);
        }
        i2 = twoStepVerificationActivity.changePasswordRow;
        if (i == i2) {
            z4cVar.b(on6.M0(2131752516, null), true);
            return;
        }
        if (i == twoStepVerificationActivity.N) {
            z4cVar.b(on6.M0(2131745147, null), true);
            return;
        }
        i3 = twoStepVerificationActivity.turnPasswordOffRow;
        if (i == i3) {
            z4cVar.b(on6.M0(2131743464, null), true);
            return;
        }
        if (i == twoStepVerificationActivity.Q) {
            z4cVar.b(on6.M0(2131752506, null), false);
            return;
        }
        if (i == twoStepVerificationActivity.P) {
            z4cVar.b(on6.M0(2131745113, null), false);
        } else if (i == twoStepVerificationActivity.W) {
            z4cVar.b(on6.M0(twoStepVerificationActivity.H.pending_reset_date == 0 ? 2131750545 : 2131745696, null), false);
        } else if (i == twoStepVerificationActivity.X) {
            z4cVar.b(on6.M0(2131752546, null), false);
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View z4cVar;
        Context context = this.c;
        if (i != 0) {
            TwoStepVerificationActivity twoStepVerificationActivity = this.d;
            if (i == 2) {
                z4cVar = twoStepVerificationActivity.d;
                cm.E2(z4cVar);
            } else if (i != 3) {
                z4cVar = i != 4 ? new r3c(context) : new aua(context, (le9) null);
            } else {
                z4cVar = twoStepVerificationActivity.n;
                cm.E2(z4cVar);
            }
        } else {
            z4cVar = new z4c(context);
        }
        lm9 lm9Var = new lm9(z4cVar);
        if (i != 2 && i != 3) {
            return lm9Var;
        }
        lm9Var.q(false);
        return lm9Var;
    }
}
