// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n2b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v4b b;

    public /* synthetic */ n2b(v4b v4bVar, byte b) {
        this.a = b;
        this.b = v4bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v4b v4bVar = this.b;
        switch (b) {
            case 0:
                v4bVar.dismiss();
                e S = LaunchActivity.S();
                TL_stars.TL_starGiftUnique x1 = v4bVar.x1();
                if (S != null && x1 != null) {
                    om3 om3Var = new om3(jo4.j(4, "onlySelect", "dialogsType", true));
                    om3Var.E2 = new hd8((Object) v4bVar, (Object) x1, (Object) om3Var, (byte) 14);
                    S.presentFragment(om3Var);
                    break;
                }
                break;
            case 1:
                v4bVar.X1();
                break;
            case 2:
                v4bVar.onBackPressed();
                break;
            case 3:
                my0 my0Var = v4bVar.c;
                e41.a(my0Var, new b3b(v4bVar, my0Var));
                e41 Q = new m41(my0Var, v4bVar.H0).Q(R.raw.timer_toast, 24, ki6.M0(2131749708, null));
                t3b.a(Q);
                Q.j();
                break;
            default:
                new jk5(v4bVar.getContext()).show();
                break;
        }
    }
}
