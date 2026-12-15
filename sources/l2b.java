// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l2b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t4b b;

    public /* synthetic */ l2b(t4b t4bVar, byte b) {
        this.a = b;
        this.b = t4bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t4b t4bVar = this.b;
        switch (b) {
            case 0:
                t4bVar.dismiss();
                e S = LaunchActivity.S();
                TL_stars.TL_starGiftUnique x1 = t4bVar.x1();
                if (S != null && x1 != null) {
                    om3 om3Var = new om3(jo4.j(4, "onlySelect", "dialogsType", true));
                    om3Var.E2 = new fd8((Object) t4bVar, (Object) x1, (Object) om3Var, (byte) 14);
                    S.presentFragment(om3Var);
                    break;
                }
                break;
            case 1:
                t4bVar.X1();
                break;
            case 2:
                t4bVar.onBackPressed();
                break;
            case 3:
                my0 my0Var = t4bVar.c;
                e41.a(my0Var, new z2b(t4bVar, my0Var));
                e41 Q = new m41(my0Var, t4bVar.H0).Q(R.raw.timer_toast, 24, ii6.M0(2131749708, null));
                r3b.a(Q);
                Q.j();
                break;
            default:
                new hk5(t4bVar.getContext()).show();
                break;
        }
    }
}
