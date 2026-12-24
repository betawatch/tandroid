// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.Locale;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class akc extends ai9 {
    public final Context c;
    public final /* synthetic */ TwoStepVerificationActivity d;

    public akc(TwoStepVerificationActivity twoStepVerificationActivity, Context context) {
        this.d = twoStepVerificationActivity;
        this.c = context;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return cj9Var.f == 0;
    }

    @Override // gi9
    public final int b() {
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (twoStepVerificationActivity.x || twoStepVerificationActivity.E == null) {
            return 0;
        }
        return twoStepVerificationActivity.W;
    }

    @Override // gi9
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

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        int i2;
        int i3;
        int i4 = cj9Var.f;
        View view = cj9Var.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (i4 != 0) {
            if (i4 == 1) {
                wxb wxbVar = (wxb) view;
                if (i == twoStepVerificationActivity.L) {
                    wxbVar.setText(wi6.M0(2131745132, null));
                    return;
                }
                if (i == twoStepVerificationActivity.O) {
                    wxbVar.setText(wi6.M0(2131751098, null));
                    return;
                } else {
                    if (i == twoStepVerificationActivity.V) {
                        int max = Math.max(1, twoStepVerificationActivity.E.pending_reset_date - twoStepVerificationActivity.getConnectionsManager().getCurrentTime());
                        wxbVar.setText(wi6.a0("RestorePasswordResetIn", null, 2131745658, max > 86400 ? wi6.G(max / 86400, "Days", new Object[0]) : max >= 3600 ? wi6.G(max / 3600, "Hours", new Object[0]) : String.format(Locale.US, "%02d:%02d", Integer.valueOf(max / 60), Integer.valueOf(max % 60))));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        fzb fzbVar = (fzb) view;
        if (i == twoStepVerificationActivity.T || i == twoStepVerificationActivity.U) {
            r1c.X(fzbVar.getTextView(), p0c.k6, null);
        } else {
            r1c.X(fzbVar.getTextView(), p0c.A6, null);
        }
        i2 = twoStepVerificationActivity.changePasswordRow;
        if (i == i2) {
            fzbVar.b(wi6.M0(2131752516, null), true);
            return;
        }
        if (i == twoStepVerificationActivity.K) {
            fzbVar.b(wi6.M0(2131745133, null), true);
            return;
        }
        i3 = twoStepVerificationActivity.turnPasswordOffRow;
        if (i == i3) {
            fzbVar.b(wi6.M0(2131743419, null), true);
            return;
        }
        if (i == twoStepVerificationActivity.N) {
            fzbVar.b(wi6.M0(2131752506, null), false);
            return;
        }
        if (i == twoStepVerificationActivity.M) {
            fzbVar.b(wi6.M0(2131745099, null), false);
        } else if (i == twoStepVerificationActivity.T) {
            fzbVar.b(wi6.M0(twoStepVerificationActivity.E.pending_reset_date == 0 ? 2131750542 : 2131745682, null), false);
        } else if (i == twoStepVerificationActivity.U) {
            fzbVar.b(wi6.M0(2131752546, null), false);
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View fzbVar;
        Context context = this.c;
        if (i != 0) {
            TwoStepVerificationActivity twoStepVerificationActivity = this.d;
            if (i == 2) {
                fzbVar = twoStepVerificationActivity.d;
                bm.F2(fzbVar);
            } else if (i != 3) {
                fzbVar = i != 4 ? new wxb(context) : new aoa(context, (nu9) null);
            } else {
                fzbVar = twoStepVerificationActivity.n;
                bm.F2(fzbVar);
            }
        } else {
            fzbVar = new fzb(context);
        }
        lh9 lh9Var = new lh9(fzbVar);
        if (i != 2 && i != 3) {
            return lh9Var;
        }
        lh9Var.q(false);
        return lh9Var;
    }
}
