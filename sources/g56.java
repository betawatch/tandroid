// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g56 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.User b;
    public final /* synthetic */ String c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ on9 h;

    public /* synthetic */ g56(on9 on9Var, TLRPC.User user, String str, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.h = on9Var;
        this.b = user;
        this.c = str;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        bqd bqdVar;
        byte b = this.a;
        on9 on9Var = this.h;
        switch (b) {
            case 0:
                q56 q56Var = ((l56) on9Var).c;
                xld.b(q56Var.getContext(), q56Var.a, -q56Var.Z1, this.b, this.c, this.d, this.e, this.f, q56Var.K0);
                break;
            case 1:
                ProfileActivity profileActivity = ((c89) on9Var).e;
                Activity parentActivity = profileActivity.getParentActivity();
                i = ((e) profileActivity).currentAccount;
                long a = profileActivity.a();
                bqdVar = ((e) profileActivity).resourceProvider;
                xld.b(parentActivity, i, a, this.b, this.c, this.d, this.e, this.f, bqdVar);
                break;
            default:
                t0b t0bVar = ((hza) on9Var).f;
                xld.b(t0bVar.getContext(), t0bVar.k1.getCurrentAccount(), t0bVar.c1, this.b, this.c, this.d, this.e, this.f, t0bVar.u1);
                break;
        }
    }
}
