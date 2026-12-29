// default package

import android.app.Activity;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class tz5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k2d b;
    public final /* synthetic */ String c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ bh9 h;

    public /* synthetic */ tz5(bh9 bh9Var, k2d k2dVar, String str, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.h = bh9Var;
        this.b = k2dVar;
        this.c = str;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        ule uleVar;
        byte b = this.a;
        bh9 bh9Var = this.h;
        switch (b) {
            case 0:
                c06 c06Var = ((xz5) bh9Var).c;
                phe.b(c06Var.getContext(), c06Var.a, -c06Var.Z1, this.b, this.c, this.d, this.e, this.f, c06Var.K0);
                break;
            case 1:
                ProfileActivity profileActivity = ((z19) bh9Var).e;
                Activity parentActivity = profileActivity.getParentActivity();
                i = ((e) profileActivity).currentAccount;
                long a = profileActivity.a();
                uleVar = ((e) profileActivity).resourceProvider;
                phe.b(parentActivity, i, a, this.b, this.c, this.d, this.e, this.f, uleVar);
                break;
            default:
                nsa nsaVar = ((cra) bh9Var).f;
                phe.b(nsaVar.getContext(), nsaVar.k1.getCurrentAccount(), nsaVar.c1, this.b, this.c, this.d, this.e, this.f, nsaVar.u1);
                break;
        }
    }
}
