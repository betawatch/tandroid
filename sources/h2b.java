// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h2b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p4b b;

    public /* synthetic */ h2b(p4b p4bVar, byte b) {
        this.a = b;
        this.b = p4bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p4b p4bVar = this.b;
        switch (b) {
            case 0:
                p4bVar.dismiss();
                e S = LaunchActivity.S();
                TL_stars.TL_starGiftUnique x1 = p4bVar.x1();
                if (S != null && x1 != null) {
                    nm3 nm3Var = new nm3(go4.j(4, "onlySelect", "dialogsType", true));
                    nm3Var.E2 = new bd8((Object) p4bVar, (Object) x1, (Object) nm3Var, (byte) 14);
                    S.presentFragment(nm3Var);
                    break;
                }
                break;
            case 1:
                p4bVar.X1();
                break;
            case 2:
                p4bVar.onBackPressed();
                break;
            case 3:
                my0 my0Var = p4bVar.c;
                e41.a(my0Var, new v2b(p4bVar, my0Var));
                e41 Q = new m41(my0Var, p4bVar.H0).Q(R.raw.timer_toast, 24, fi6.M0(2131749708, null));
                n3b.a(Q);
                Q.j();
                break;
            default:
                new ek5(p4bVar.getContext()).show();
                break;
        }
    }
}
