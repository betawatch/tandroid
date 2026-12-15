// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.Locale;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class khc extends dg9 {
    public final Context c;
    public final /* synthetic */ TwoStepVerificationActivity d;

    public khc(TwoStepVerificationActivity twoStepVerificationActivity, Context context) {
        this.d = twoStepVerificationActivity;
        this.c = context;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        return fh9Var.f == 0;
    }

    @Override // jg9
    public final int b() {
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (twoStepVerificationActivity.x || twoStepVerificationActivity.E == null) {
            return 0;
        }
        return twoStepVerificationActivity.W;
    }

    @Override // jg9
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

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        int i2;
        int i3;
        int i4 = fh9Var.f;
        View view = fh9Var.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (i4 != 0) {
            if (i4 == 1) {
                ovb ovbVar = (ovb) view;
                if (i == twoStepVerificationActivity.L) {
                    ovbVar.setText(ii6.M0(2131745182, null));
                    return;
                }
                if (i == twoStepVerificationActivity.O) {
                    ovbVar.setText(ii6.M0(2131751101, null));
                    return;
                } else {
                    if (i == twoStepVerificationActivity.V) {
                        int max = Math.max(1, twoStepVerificationActivity.E.pending_reset_date - twoStepVerificationActivity.getConnectionsManager().getCurrentTime());
                        ovbVar.setText(ii6.a0("RestorePasswordResetIn", null, 2131745708, max > 86400 ? ii6.G(max / 86400, "Days", new Object[0]) : max >= 3600 ? ii6.G(max / 3600, "Hours", new Object[0]) : String.format(Locale.US, "%02d:%02d", Integer.valueOf(max / 60), Integer.valueOf(max % 60))));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        wwb wwbVar = (wwb) view;
        if (i == twoStepVerificationActivity.T || i == twoStepVerificationActivity.U) {
            gzb.X(wwbVar.getTextView(), eyb.k6, null);
        } else {
            gzb.X(wwbVar.getTextView(), eyb.A6, null);
        }
        i2 = twoStepVerificationActivity.changePasswordRow;
        if (i == i2) {
            wwbVar.b(ii6.M0(2131752516, null), true);
            return;
        }
        if (i == twoStepVerificationActivity.K) {
            wwbVar.b(ii6.M0(2131745183, null), true);
            return;
        }
        i3 = twoStepVerificationActivity.turnPasswordOffRow;
        if (i == i3) {
            wwbVar.b(ii6.M0(2131743500, null), true);
            return;
        }
        if (i == twoStepVerificationActivity.N) {
            wwbVar.b(ii6.M0(2131752506, null), false);
            return;
        }
        if (i == twoStepVerificationActivity.M) {
            wwbVar.b(ii6.M0(2131745149, null), false);
        } else if (i == twoStepVerificationActivity.T) {
            wwbVar.b(ii6.M0(twoStepVerificationActivity.E.pending_reset_date == 0 ? 2131750545 : 2131745732, null), false);
        } else if (i == twoStepVerificationActivity.U) {
            wwbVar.b(ii6.M0(2131752546, null), false);
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        View wwbVar;
        Context context = this.c;
        if (i != 0) {
            TwoStepVerificationActivity twoStepVerificationActivity = this.d;
            if (i == 2) {
                wwbVar = twoStepVerificationActivity.d;
                bm.E2(wwbVar);
            } else if (i != 3) {
                wwbVar = i != 4 ? new ovb(context) : new ama(context, (qs9) null);
            } else {
                wwbVar = twoStepVerificationActivity.n;
                bm.E2(wwbVar);
            }
        } else {
            wwbVar = new wwb(context);
        }
        of9 of9Var = new of9(wwbVar);
        if (i != 2 && i != 3) {
            return of9Var;
        }
        of9Var.q(false);
        return of9Var;
    }
}
