// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k2b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s4b b;

    public /* synthetic */ k2b(s4b s4bVar, byte b) {
        this.a = b;
        this.b = s4bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s4b s4bVar = this.b;
        switch (b) {
            case 0:
                s4bVar.dismiss();
                e S = LaunchActivity.S();
                TL_stars.TL_starGiftUnique x1 = s4bVar.x1();
                if (S != null && x1 != null) {
                    om3 om3Var = new om3(io4.j(4, "onlySelect", "dialogsType", true));
                    om3Var.E2 = new ed8((Object) s4bVar, (Object) x1, (Object) om3Var, (byte) 14);
                    S.presentFragment(om3Var);
                    break;
                }
                break;
            case 1:
                s4bVar.X1();
                break;
            case 2:
                s4bVar.onBackPressed();
                break;
            case 3:
                my0 my0Var = s4bVar.c;
                e41.a(my0Var, new y2b(s4bVar, my0Var));
                e41 Q = new m41(my0Var, s4bVar.H0).Q(R.raw.timer_toast, 24, hi6.M0(2131749708, null));
                q3b.a(Q);
                Q.j();
                break;
            default:
                new gk5(s4bVar.getContext()).show();
                break;
        }
    }
}
