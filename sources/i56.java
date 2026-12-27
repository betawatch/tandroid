// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i56 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.User b;
    public final /* synthetic */ String c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ no9 h;

    public /* synthetic */ i56(no9 no9Var, TLRPC.User user, String str, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.h = no9Var;
        this.b = user;
        this.c = str;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        krd krdVar;
        byte b = this.a;
        no9 no9Var = this.h;
        switch (b) {
            case 0:
                s56 s56Var = ((n56) no9Var).c;
                gnd.b(s56Var.getContext(), s56Var.a, -s56Var.Z1, this.b, this.c, this.d, this.e, this.f, s56Var.K0);
                break;
            case 1:
                ProfileActivity profileActivity = ((b99) no9Var).e;
                Activity parentActivity = profileActivity.getParentActivity();
                i = ((e) profileActivity).currentAccount;
                long a = profileActivity.a();
                krdVar = ((e) profileActivity).resourceProvider;
                gnd.b(parentActivity, i, a, this.b, this.c, this.d, this.e, this.f, krdVar);
                break;
            default:
                s1b s1bVar = ((g0b) no9Var).f;
                gnd.b(s1bVar.getContext(), s1bVar.k1.getCurrentAccount(), s1bVar.c1, this.b, this.c, this.d, this.e, this.f, s1bVar.u1);
                break;
        }
    }
}
